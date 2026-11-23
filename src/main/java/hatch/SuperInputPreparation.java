package hatch;

import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.function.BooleanSupplier;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

import gregtech.api.interfaces.tileentity.IGregTechTileEntity;
import gregtech.api.metatileentity.implementations.MTEMultiBlockBase;
import gregtech.api.recipe.RecipeMap;
import gregtech.api.recipe.check.SingleRecipeCheck;
import gregtech.api.util.GTRecipe;
import gregtech.api.util.GTUtility;
import gregtech.common.tileentities.machines.RecipeCheckReason;

/** 一个控制器共用的有界备料调度器；短提取后收紧实际并行，不等待无限补齐理论数量。 */
public final class SuperInputPreparation {

    public static final int MAX_CALLS_PER_TICK = 32;
    public static final int BLOCKED_RETRY_TICKS = 20;
    public static final long WAITING = -1;
    private static final BigInteger LONG_MAX = BigInteger.valueOf(Long.MAX_VALUE);

    static final class Need {

        final SuperInputBigBuffer.Entry entry;
        final BigInteger amount;
        final byte color;
        long blockedTick = Long.MIN_VALUE;

        Need(SuperInputBigBuffer.Entry entry, BigInteger amount) {
            this.entry = entry;
            this.amount = amount;
            color = entry.buffer.access.getColor();
        }
    }

    private final Set<SuperInputBigBuffer.Entry> limited = Collections.newSetFromMap(new IdentityHashMap<>());
    private final Set<SuperInputBigBuffer.Entry> sourceGroup = Collections.newSetFromMap(new IdentityHashMap<>());
    private List<Need> needs = Collections.emptyList();
    private Set<SuperInputBigBuffer> buffers = Collections.emptySet();
    private WeakReference<MTEMultiBlockBase> controller = new WeakReference<>(null);
    private GTRecipe recipe;
    private RecipeMap<?> map;
    private BooleanSupplier contextValid = () -> true;
    private ItemStack controllerSlot;
    private int machineMode;
    private boolean separated;
    private boolean locked;
    private boolean active;
    private boolean replan;
    private long lastTick = Long.MIN_VALUE;
    private long nextAttempt;
    private int cursor;
    private long theoretical;
    private long actual;

    public boolean isActive() {
        return active;
    }

    public long getTheoretical() {
        return theoretical;
    }

    public long getActual() {
        return actual;
    }

    /** 就绪返回真实可运行并行；WAITING 表示仍在预算内备料；0 表示不足一份。 */
    public long prepare(SuperInputRecipePlan plan, long maximum, GTRecipe candidate, RecipeMap<?> recipeMap,
        MTEMultiBlockBase host, BooleanSupplier valid) {
        if (!plan.hasBigInputs()) return plan.getMaxParallel(maximum);
        if (host != null) host.mMaxProgresstime = 0;
        if (active && !validContext()) cancel();
        if (active && (recipe != candidate || map != recipeMap || controller.get() != host)) return WAITING;
        if (active) {
            Set<SuperInputBigBuffer.Entry> group = Collections.newSetFromMap(new IdentityHashMap<>());
            group.addAll(plan.getBigEntries());
            if (!sourceGroup.equals(group)) return WAITING;
        }
        if (!active) {
            recipe = candidate;
            map = recipeMap;
            controller = new WeakReference<>(host);
            contextValid = valid;
            ItemStack slot = host == null ? null : host.getControllerSlot();
            controllerSlot = slot == null ? null : slot.copy();
            machineMode = host == null ? 0 : host.getMachineMode();
            separated = host != null && host.isInputSeparationEnabled();
            locked = host != null && host.isRecipeLockingEnabled();
            limited.clear();
            cursor = 0;
            sourceGroup.clear();
            sourceGroup.addAll(plan.getBigEntries());
        }
        theoretical = Math.max(0, maximum);
        actual = plan.getPreparationParallel(theoretical, limited);
        if (actual == 0) {
            cancel();
            return 0;
        }
        List<Need> requested = plan.getPreparationNeeds(actual, limited);
        Set<SuperInputBigBuffer> requestedBuffers = new HashSet<>();
        for (Need need : requested) {
            if (!need.entry.buffer.canClaim(this)) return WAITING;
            requestedBuffers.add(need.entry.buffer);
        }
        // 外层颜色/输入分离轮次不能用另一组库存替换已选择的实物来源。
        if (active && !sameSources(requested)) return WAITING;
        Set<SuperInputBigBuffer.Entry> wanted = Collections.newSetFromMap(new IdentityHashMap<>());
        for (Need need : requested) wanted.add(need.entry);
        for (Need need : needs) if (!wanted.contains(need.entry)) need.entry.setTarget(BigInteger.ZERO);
        for (SuperInputBigBuffer buffer : buffers) if (!requestedBuffers.contains(buffer)) buffer.release(this);
        buffers = requestedBuffers;
        needs = requested;
        for (SuperInputBigBuffer buffer : buffers) buffer.claim(this);
        for (Need need : needs) need.entry.setTarget(need.amount);
        active = true;
        replan = false;
        boolean ready = true;
        for (Need need : needs) if (need.entry.getAmount()
            .compareTo(need.amount) < 0) ready = false;
        if (ready) return Math.min(actual, plan.getMaxParallel(actual));
        // 原生某些 validateRecipe 会暂写进度；备料阶段不能因此被当成已启动配方。
        if (host != null) host.mMaxProgresstime = 0;
        return WAITING;
    }

    private boolean sameSources(List<Need> requested) {
        for (Need need : requested) if (!sourceGroup.contains(need.entry)) return false;
        return true;
    }

    public void tick(long worldTick) {
        if (!active || lastTick == worldTick) return;
        lastTick = worldTick;
        if (!validContext()) {
            cancel();
            return;
        }
        if (replan || worldTick < nextAttempt) return;
        boolean progress = false;
        nextAttempt = worldTick + BLOCKED_RETRY_TICKS;
        int visits = 0;
        while (visits++ < MAX_CALLS_PER_TICK && !needs.isEmpty()) {
            Need need = needs.get(Math.floorMod(cursor++, needs.size()));
            BigInteger missing = need.amount.subtract(need.entry.getAmount());
            if (missing.signum() <= 0 || need.blockedTick == worldTick) continue;
            if (!need.entry.buffer.access.isAvailable()) {
                shortSource(need, worldTick);
                break;
            }
            long requested = SuperInputNetworkExtraction.safeRequest(
                missing.min(LONG_MAX)
                    .longValueExact(),
                need.entry.item != null ? 1 : 1000);
            long received = need.entry.buffer.access.extract(need.entry, requested);
            need.entry.receipt(received, requested);
            if (received > 0) progress = true;
            if (received < requested) {
                // 网络/电量/库存目前只能给出这些实物。其余来源仍可按收紧后的需求继续备料。
                shortSource(need, worldTick);
                break;
            }
        }
        nextAttempt = worldTick + (progress ? 1 : BLOCKED_RETRY_TICKS);
        boolean ready = true;
        for (Need need : needs) if (need.entry.getAmount()
            .compareTo(need.amount) < 0) ready = false;
        if (progress || replan || ready) notifyController();
    }

    private void shortSource(Need need, long tick) {
        limited.add(need.entry);
        need.blockedTick = tick;
        replan = true;
        notifyController();
    }

    private void notifyController() {
        MTEMultiBlockBase host = controller.get();
        if (host != null) host.scheduleRecipeCheck(RecipeCheckReason.IMMEDIATE);
    }

    private boolean validContext() {
        if (!contextValid.getAsBoolean()) return false;
        MTEMultiBlockBase host = controller.get();
        if (host != null) {
            IGregTechTileEntity base = host.getBaseMetaTileEntity();
            if (base == null || base.isDead()
                || !base.isAllowedToWork()
                || !host.mMachine
                || host.mMaxProgresstime > 0
                || host.getRecipeMap() != map
                || host.getMachineMode() != machineMode) return false;
            if (host.isInputSeparationEnabled() != separated || host.isRecipeLockingEnabled() != locked
                || (locked && host.getSingleRecipeCheck() != null
                    && host.getSingleRecipeCheck()
                        .getRecipe() != recipe))
                return false;
            ItemStack current = host.getControllerSlot();
            if (!GTUtility.areStacksEqualOrNull(controllerSlot, current)
                || (current != null && controllerSlot != null && current.stackSize != controllerSlot.stackSize))
                return false;
        }
        for (Need need : needs) if (!need.entry.buffer.access.isConfigured(need.entry)
            || (host != null && !need.entry.buffer.access.isConnectedTo(host))
            || need.entry.buffer.access.getColor() != need.color) return false;
        return true;
    }

    /** 只解除需求，不销毁已从 AE 取出的原料。 */
    public void cancel() {
        for (SuperInputBigBuffer buffer : buffers) buffer.release(this);
        buffers = Collections.emptySet();
        needs = Collections.emptyList();
        limited.clear();
        sourceGroup.clear();
        active = false;
        replan = false;
        actual = 0;
    }

    public GTRecipe preferredRecipe(RecipeMap<?> requestedMap, ItemStack[] items,
        net.minecraftforge.fluids.FluidStack[] fluids) {
        if (active && validContext() && map == requestedMap) return recipe;
        if (active) cancel();
        if (items != null) for (ItemStack item : items) {
            GTRecipe saved = savedRecipe(SuperInputBigBuffer.find(item), requestedMap);
            if (saved != null) return saved;
        }
        if (fluids != null) for (net.minecraftforge.fluids.FluidStack fluid : fluids) {
            GTRecipe saved = savedRecipe(SuperInputBigBuffer.find(fluid), requestedMap);
            if (saved != null) return saved;
        }
        return null;
    }

    private static GTRecipe savedRecipe(SuperInputBigBuffer.Entry entry, RecipeMap<?> map) {
        if (entry == null || entry.buffer.getSavedContext() == null) return null;
        try {
            SingleRecipeCheck check = SingleRecipeCheck.tryLoad(
                map,
                entry.buffer.getSavedContext()
                    .getCompoundTag("recipe"));
            return check != null && check.getRecipeMap() == map ? check.getRecipe() : null;
        } catch (RuntimeException obsolete) {
            return null;
        }
    }

    NBTTagCompound saveContext() {
        NBTTagCompound data = new NBTTagCompound();
        data.setLong("theoretical", theoretical);
        data.setLong("actual", actual);
        if (map != null && recipe != null) data.setTag(
            "recipe",
            SingleRecipeCheck.builder(map)
                .setRecipe(recipe)
                .setBefore(new ItemStack[0], new net.minecraftforge.fluids.FluidStack[0])
                .setAfter(new ItemStack[0], new net.minecraftforge.fluids.FluidStack[0])
                .build()
                .writeToNBT());
        return data;
    }
}
