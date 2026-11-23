package hatch;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

import machines.ChaosParallel;

/** 仅含 XVII 实物视图时使用大整数分配；I～XVI 沿用原来的 long 区间实现。 */
final class SuperInputBigRecipePlan {

    private final ItemStack[] items;
    private final FluidStack[] fluids;
    private final SuperInputRecipePlan.Requirement[] itemNeeds;
    private final SuperInputRecipePlan.Requirement[][] fluidNeeds;
    private final SuperInputRecipePlan.Requirement[] selectedFluids;
    private final SuperInputBigBuffer.Entry[] itemEntries;
    private final SuperInputBigBuffer.Entry[] fluidEntries;
    private final BigInteger[] initialItems, initialFluids, remainingItems, remainingFluids;
    private final boolean[] itemTools, fluidTools;

    static SuperInputBigRecipePlan create(ItemStack[] items, FluidStack[] fluids,
        SuperInputRecipePlan.Requirement[] itemNeeds, SuperInputRecipePlan.Requirement[][] fluidNeeds) {
        boolean big = false;
        for (ItemStack item : items) if (SuperInputBigBuffer.find(item) != null) big = true;
        for (FluidStack fluid : fluids) if (SuperInputBigBuffer.find(fluid) != null) big = true;
        return big ? new SuperInputBigRecipePlan(items, fluids, itemNeeds, fluidNeeds) : null;
    }

    private SuperInputBigRecipePlan(ItemStack[] items, FluidStack[] fluids,
        SuperInputRecipePlan.Requirement[] itemNeeds, SuperInputRecipePlan.Requirement[][] fluidNeeds) {
        this.items = items;
        this.fluids = fluids;
        this.itemNeeds = itemNeeds;
        this.fluidNeeds = fluidNeeds;
        selectedFluids = new SuperInputRecipePlan.Requirement[fluidNeeds.length];
        itemEntries = new SuperInputBigBuffer.Entry[items.length];
        fluidEntries = new SuperInputBigBuffer.Entry[fluids.length];
        for (int i = 0; i < items.length; i++) itemEntries[i] = SuperInputBigBuffer.find(items[i]);
        for (int i = 0; i < fluids.length; i++) fluidEntries[i] = SuperInputBigBuffer.find(fluids[i]);
        initialItems = new BigInteger[items.length];
        remainingItems = new BigInteger[items.length];
        initialFluids = new BigInteger[fluids.length];
        remainingFluids = new BigInteger[fluids.length];
        itemTools = new boolean[items.length];
        fluidTools = new boolean[fluids.length];
    }

    List<SuperInputBigBuffer.Entry> entries() {
        List<SuperInputBigBuffer.Entry> result = new ArrayList<>();
        for (SuperInputBigBuffer.Entry entry : itemEntries) if (entry != null) result.add(entry);
        for (SuperInputBigBuffer.Entry entry : fluidEntries) if (entry != null) result.add(entry);
        return result;
    }

    /** limited=null 为真实库存；空集合为备料试算；短提取来源按其真实余额重新限制并行。 */
    long maxParallel(long maximum, Set<SuperInputBigBuffer.Entry> limited) {
        if (maximum <= 0) return 0;
        read(maximum, limited);
        if (allocate(maximum, false)) return maximum;
        if (maximum == 1 || !allocate(1, false)) return 0;
        long low = 1, high = maximum;
        while (high - low > 1) {
            long middle = low + (high - low) / 2;
            if (allocate(middle, false)) low = middle;
            else high = middle;
        }
        return low;
    }

    List<SuperInputPreparation.Need> needs(long parallel, Set<SuperInputBigBuffer.Entry> limited) {
        if (parallel <= 0) return Collections.emptyList();
        read(parallel, limited);
        if (!allocate(parallel, false)) throw new IllegalStateException("XVII preparation allocation changed");
        List<SuperInputPreparation.Need> result = new ArrayList<>();
        appendNeeds(result, itemEntries, initialItems, remainingItems, itemTools);
        appendNeeds(result, fluidEntries, initialFluids, remainingFluids, fluidTools);
        return result;
    }

    private static void appendNeeds(List<SuperInputPreparation.Need> result, SuperInputBigBuffer.Entry[] entries,
        BigInteger[] initial, BigInteger[] remaining, boolean[] tools) {
        for (int i = 0; i < entries.length; i++) if (entries[i] != null) {
            BigInteger amount = initial[i].subtract(remaining[i]);
            if (tools[i]) amount = amount.max(BigInteger.ONE);
            if (amount.signum() > 0) result.add(new SuperInputPreparation.Need(entries[i], amount));
        }
    }

    private void read(long parallel, Set<SuperInputBigBuffer.Entry> limited) {
        // 上界只用于选择配方和备料，永不作为实物消费。真实扣料始终从 getAmount 重新读取。
        BigInteger perRecipe = BigInteger.ONE;
        for (SuperInputRecipePlan.Requirement need : itemNeeds)
            perRecipe = perRecipe.add(BigInteger.valueOf(Math.max(0, need.amount)));
        for (SuperInputRecipePlan.Requirement[] alternatives : fluidNeeds)
            for (SuperInputRecipePlan.Requirement need : alternatives)
                if (need != null) perRecipe = perRecipe.add(BigInteger.valueOf(Math.max(0, need.amount)));
        BigInteger bound = perRecipe.multiply(BigInteger.valueOf(parallel))
            .add(BigInteger.ONE);
        for (int i = 0; i < items.length; i++) {
            if (itemEntries[i] != null) initialItems[i] = limited != null && !limited.contains(itemEntries[i]) ? bound
                : itemEntries[i].getAmount();
            else {
                SuperInputAmountHelper.Snapshot<ItemStack> snapshot = SuperInputAmountHelper.getItemSnapshot(items[i]);
                long amount = snapshot != null ? snapshot.getRemainingAmount() : items[i].stackSize;
                if (amount < 0) throw new IllegalStateException("Negative item input");
                initialItems[i] = BigInteger.valueOf(amount);
            }
        }
        for (int i = 0; i < fluids.length; i++) {
            if (fluidEntries[i] != null)
                initialFluids[i] = limited != null && !limited.contains(fluidEntries[i]) ? bound
                    : fluidEntries[i].getAmount();
            else {
                long amount = fluids[i] instanceof SuperInputAmountHelper.FluidView
                    ? ((SuperInputAmountHelper.FluidView) fluids[i]).snapshot.getRemainingAmount()
                    : fluids[i].amount;
                if (amount < 0) throw new IllegalStateException("Negative fluid input");
                initialFluids[i] = BigInteger.valueOf(amount);
            }
        }
    }

    private boolean allocate(long parallel, boolean chance) {
        System.arraycopy(initialItems, 0, remainingItems, 0, items.length);
        System.arraycopy(initialFluids, 0, remainingFluids, 0, fluids.length);
        Arrays.fill(itemTools, false);
        Arrays.fill(fluidTools, false);
        for (SuperInputRecipePlan.Requirement need : itemNeeds) if (!transfer(
            need,
            multiplier(need, parallel, chance),
            remainingItems,
            initialItems,
            itemEntries,
            itemTools,
            true)) return false;
        for (int i = 0; i < fluidNeeds.length; i++) {
            SuperInputRecipePlan.Requirement selected = chance ? selectedFluids[i] : null;
            if (!chance) for (SuperInputRecipePlan.Requirement need : fluidNeeds[i]) if (need != null
                && transfer(need, parallel, remainingFluids, initialFluids, fluidEntries, fluidTools, false)) {
                    selected = need;
                    break;
                }
            if (selected == null) return false;
            if (!chance) selectedFluids[i] = selected;
            if (!transfer(
                selected,
                multiplier(selected, parallel, chance),
                remainingFluids,
                initialFluids,
                fluidEntries,
                fluidTools,
                true)) return false;
        }
        return true;
    }

    private static long multiplier(SuperInputRecipePlan.Requirement need, long parallel, boolean chance) {
        return !chance || need.chance >= 10000 ? parallel
            : ChaosParallel.chanceMultiplier(Math.max(0, need.chance), parallel);
    }

    private static boolean transfer(SuperInputRecipePlan.Requirement need, long parallel, BigInteger[] remaining,
        BigInteger[] initial, SuperInputBigBuffer.Entry[] entries, boolean[] tools, boolean apply) {
        if (need.amount < 0) return false;
        if (need.amount == 0) {
            for (int i = 0; i < remaining.length; i++)
                if (need.matches[i] && (entries[i] == null || initial[i].signum() > 0)) {
                    if (apply && entries[i] != null) tools[i] = true;
                    return true;
                }
            return false;
        }
        BigInteger pending = BigInteger.valueOf(need.amount)
            .multiply(BigInteger.valueOf(parallel));
        for (int i = 0; i < remaining.length && pending.signum() > 0; i++) if (need.matches[i]) {
            BigInteger taken = pending.min(remaining[i]);
            if (apply) remaining[i] = remaining[i].subtract(taken);
            pending = pending.subtract(taken);
        }
        return pending.signum() == 0;
    }

    void consume(long parallel) {
        if (parallel <= 0) return;
        read(parallel, null);
        if (!allocate(parallel, false) || !allocate(parallel, true))
            throw new IllegalStateException("XVII physical inputs changed before consumption");
        for (int i = 0; i < items.length; i++) {
            BigInteger amount = initialItems[i].subtract(remainingItems[i]);
            if (amount.signum() == 0) continue;
            if (itemEntries[i] != null) itemEntries[i].consume(amount);
            else {
                SuperInputAmountHelper.Snapshot<ItemStack> snapshot = SuperInputAmountHelper.getItemSnapshot(items[i]);
                if (snapshot != null) snapshot.consume(amount.longValueExact());
                else items[i].stackSize -= amount.intValueExact();
            }
        }
        for (int i = 0; i < fluids.length; i++) {
            BigInteger amount = initialFluids[i].subtract(remainingFluids[i]);
            if (amount.signum() == 0) continue;
            if (fluidEntries[i] != null) fluidEntries[i].consume(amount);
            else if (fluids[i] instanceof SuperInputAmountHelper.FluidView)
                ((SuperInputAmountHelper.FluidView) fluids[i]).snapshot.consume(amount.longValueExact());
            else fluids[i].amount -= amount.intValueExact();
        }
    }
}
