package hatch;

import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.StatCollector;
import net.minecraftforge.fluids.FluidStack;

import gregtech.api.util.GTUtility;

/** XVII 专用实物账本。只有真实 AE 提取回执可以加量，数量与唯一原型分开保存。 */
public final class SuperInputBigBuffer {

    public static final String NBT_KEY = "superInputBigBuffer";
    public static final int MAX_IDENTITIES = 256;
    private static final BigInteger INT_MAX = BigInteger.valueOf(Integer.MAX_VALUE);
    private static final Map<ItemStack, WeakReference<Entry>> ITEM_VIEWS = new WeakHashMap<>();

    public interface Access {

        boolean isConfigured(Entry entry);

        default boolean isConnectedTo(gregtech.api.metatileentity.implementations.MTEMultiBlockBase host) {
            return true;
        }

        boolean isAvailable();

        byte getColor();

        long extract(Entry entry, long requested);

        void markDirty();
    }

    public static final class Entry {

        final SuperInputBigBuffer buffer;
        public final ItemStack item;
        public final FluidStack fluid;
        public final Object identity;
        private final ItemStack itemView;
        private final FluidStack fluidView;
        private BigInteger amount = BigInteger.ZERO;
        BigInteger target = BigInteger.ZERO;
        private int displayed;

        private Entry(SuperInputBigBuffer buffer, ItemStack item, FluidStack fluid) {
            this.buffer = buffer;
            this.item = item == null ? null : item.copy();
            this.fluid = fluid == null ? null : fluid.copy();
            if (this.item != null) {
                this.item.stackSize = 1;
                identity = GTUtility.ItemId.createNoCopy(this.item);
                itemView = this.item.copy();
                fluidView = null;
                ITEM_VIEWS.put(itemView, new WeakReference<>(this));
            } else {
                this.fluid.amount = 1;
                identity = GTUtility.FluidId.createNoCopy(this.fluid.getFluid(), null, this.fluid.tag);
                itemView = null;
                fluidView = new FluidView(this);
            }
            refresh();
        }

        public BigInteger getAmount() {
            synchronizeView();
            return amount;
        }

        public ItemStack getItemView() {
            synchronizeView();
            return itemView;
        }

        public FluidStack getFluidView() {
            synchronizeView();
            return fluidView;
        }

        public void consume(BigInteger quantity) {
            synchronizeView();
            if (quantity.signum() < 0 || quantity.compareTo(amount) > 0)
                throw new IllegalArgumentException("Insufficient XVII physical input");
            if (quantity.signum() == 0) return;
            amount = amount.subtract(quantity);
            refresh();
            buffer.changed();
        }

        /** 原生 int 控制器的合法减量也必须扣实物；空过滤器视图的数量严格为零。 */
        private void synchronizeView() {
            int current = itemView != null ? itemView.stackSize : fluidView.amount;
            if (current < 0 || current > displayed) throw new IllegalStateException("Invalid XVII input view mutation");
            if (current != displayed) {
                amount = amount.subtract(BigInteger.valueOf((long) displayed - current));
                refresh();
                buffer.changed();
            }
        }

        private void refresh() {
            displayed = amount.min(INT_MAX)
                .intValueExact();
            if (itemView != null) itemView.stackSize = displayed;
            else fluidView.amount = displayed;
        }

        void receipt(long quantity, long requested) {
            if (quantity < 0 || quantity > requested) throw new IllegalStateException("Invalid AE extraction receipt");
            if (quantity == 0) return;
            synchronizeView();
            amount = amount.add(BigInteger.valueOf(quantity));
            refresh();
            // 回执立即落账；下一次 AE 调用出错也不会漏记此前已取出的实物。
            buffer.changed();
        }

        void setTarget(BigInteger target) {
            if (this.target.equals(target)) return;
            this.target = target;
            buffer.changed();
        }
    }

    private static final class FluidView extends FluidStack {

        final Entry entry;

        FluidView(Entry entry) {
            super(entry.fluid, 0);
            this.entry = entry;
        }
    }

    public static Entry find(ItemStack stack) {
        WeakReference<Entry> reference = ITEM_VIEWS.get(stack);
        return reference == null ? null : reference.get();
    }

    public static Entry find(FluidStack stack) {
        return stack instanceof FluidView ? ((FluidView) stack).entry : null;
    }

    final Access access;
    private final boolean items;
    private final Map<Object, Entry> entries = new LinkedHashMap<>();
    private WeakReference<SuperInputPreparation> owner = new WeakReference<>(null);
    private NBTTagCompound invalidData;
    private NBTTagCompound savedContext;
    private long revision;
    private long summaryRevision = -1;
    private String summary = "";

    private void changed() {
        revision++;
        access.markDirty();
    }

    public SuperInputBigBuffer(boolean items, Access access) {
        this.items = items;
        this.access = access;
    }

    public boolean isInvalid() {
        return invalidData != null;
    }

    public boolean hasData() {
        if (isInvalid()) return true;
        for (Entry entry : entries.values()) if (entry.getAmount()
            .signum() > 0) return true;
        SuperInputPreparation preparation = owner.get();
        return preparation != null && preparation.isActive();
    }

    /** 清理从未取到实物的旧配置，避免反复改过滤器造成对象累积。 */
    public void beginConfiguration() {
        SuperInputPreparation preparation = owner.get();
        if (preparation != null && preparation.isActive()) return;
        Iterator<Entry> iterator = entries.values()
            .iterator();
        while (iterator.hasNext()) if (iterator.next()
            .getAmount()
            .signum() == 0) iterator.remove();
    }

    public Entry configure(ItemStack prototype) {
        if (!items || prototype == null || prototype.getItem() == null || isInvalid()) return null;
        Entry existing = entries.get(GTUtility.ItemId.createNoCopy(prototype));
        if (existing != null) return existing;
        return configure(new Entry(this, prototype, null));
    }

    public Entry configure(FluidStack prototype) {
        if (items || prototype == null || prototype.getFluid() == null || isInvalid()) return null;
        Entry existing = entries.get(GTUtility.FluidId.createNoCopy(prototype.getFluid(), null, prototype.tag));
        if (existing != null) return existing;
        return configure(new Entry(this, null, prototype));
    }

    private Entry configure(Entry candidate) {
        Entry existing = entries.get(candidate.identity);
        if (existing != null) return existing;
        if (entries.size() >= MAX_IDENTITIES) return null;
        entries.put(candidate.identity, candidate);
        return candidate;
    }

    boolean canClaim(SuperInputPreparation preparation) {
        SuperInputPreparation previous = owner.get();
        return previous == null || previous == preparation || !previous.isActive();
    }

    void claim(SuperInputPreparation preparation) {
        if (!canClaim(preparation)) throw new IllegalStateException("XVII buffer is already preparing another batch");
        owner = new WeakReference<>(preparation);
        savedContext = null;
    }

    void release(SuperInputPreparation preparation) {
        if (owner.get() != preparation) return;
        owner.clear();
        for (Entry entry : entries.values()) entry.setTarget(BigInteger.ZERO);
        changed();
    }

    public void tick(long worldTick) {
        SuperInputPreparation preparation = owner.get();
        if (preparation != null) preparation.tick(worldTick);
    }

    NBTTagCompound getSavedContext() {
        return savedContext;
    }

    public void synchronizeViews() {
        for (Entry entry : entries.values()) entry.synchronizeView();
    }

    public void save(NBTTagCompound root) {
        if (invalidData != null) {
            root.setTag(NBT_KEY, invalidData.copy());
            return;
        }
        synchronizeViews();
        NBTTagCompound data = new NBTTagCompound();
        data.setInteger("version", 1);
        data.setBoolean("items", items);
        NBTTagList records = new NBTTagList();
        for (Entry entry : entries.values()) {
            if (entry.amount.signum() == 0 && entry.target.signum() == 0) continue;
            NBTTagCompound record = new NBTTagCompound();
            NBTTagCompound prototype = new NBTTagCompound();
            if (items) entry.item.writeToNBT(prototype);
            else entry.fluid.writeToNBT(prototype);
            record.setTag("prototype", prototype);
            record.setByteArray("amount", entry.amount.toByteArray());
            record.setByteArray("target", entry.target.toByteArray());
            records.appendTag(record);
        }
        data.setTag("entries", records);
        SuperInputPreparation preparation = owner.get();
        NBTTagCompound context = preparation != null && preparation.isActive() ? preparation.saveContext()
            : savedContext;
        if (context != null) data.setTag("context", context.copy());
        if (records.tagCount() == 0) root.removeTag(NBT_KEY);
        else root.setTag(NBT_KEY, data);
    }

    public void load(NBTTagCompound root) {
        entries.clear();
        owner.clear();
        invalidData = null;
        savedContext = null;
        revision++;
        if (!root.hasKey(NBT_KEY)) return;
        NBTTagCompound data = root.getCompoundTag(NBT_KEY);
        try {
            if (data.getInteger("version") != 1 || data.getBoolean("items") != items || !data.hasKey("entries", 9))
                throw new IllegalArgumentException("Unknown XVII buffer format");
            NBTTagList records = data.getTagList("entries", 10);
            if (records.tagCount() > MAX_IDENTITIES) throw new IllegalArgumentException("Too many XVII identities");
            for (int i = 0; i < records.tagCount(); i++) {
                NBTTagCompound record = records.getCompoundTagAt(i);
                NBTTagCompound prototype = record.getCompoundTag("prototype");
                BigInteger amount = readQuantity(record, "amount");
                BigInteger target = readQuantity(record, "target");
                Entry entry = items ? configure(ItemStack.loadItemStackFromNBT(prototype))
                    : configure(FluidStack.loadFluidStackFromNBT(prototype));
                if (entry == null) throw new IllegalArgumentException("Missing XVII resource");
                entry.amount = entry.amount.add(amount);
                entry.target = entry.target.add(target);
                entry.refresh();
            }
            if (data.hasKey("context", 10)) savedContext = (NBTTagCompound) data.getCompoundTag("context")
                .copy();
            // 目标仅作为恢复提示；必须由控制器重新验证配方、等级和过滤器后才恢复真实取料。
        } catch (RuntimeException invalid) {
            entries.clear();
            invalidData = (NBTTagCompound) data.copy();
        }
    }

    private static BigInteger readQuantity(NBTTagCompound tag, String key) {
        byte[] bytes = tag.getByteArray(key);
        if (bytes.length == 0 || bytes.length > 128) throw new IllegalArgumentException("Invalid XVII quantity");
        BigInteger amount = new BigInteger(bytes);
        if (amount.signum() < 0) throw new IllegalArgumentException("Negative XVII quantity");
        return amount;
    }

    /** 摘要只传数量和名称，不同步账本或物品 NBT。 */
    public String getSummary() {
        synchronizeViews();
        if (summaryRevision == revision) return summary;
        summaryRevision = revision;
        if (isInvalid()) {
            summary = StatCollector.translateToLocal("gtnothard.superInputMe.big_invalid");
            return summary;
        }
        StringBuilder text = new StringBuilder(StatCollector.translateToLocal("gtnothard.superInputMe.big_stored"));
        int shown = 0;
        for (Entry entry : entries.values()) {
            BigInteger amount = entry.getAmount();
            if (amount.signum() == 0 && entry.target.signum() == 0) continue;
            if (shown++ == 16) {
                text.append("\n…");
                break;
            }
            String name = items ? entry.item.getDisplayName() : entry.fluid.getLocalizedName();
            text.append('\n')
                .append(SuperInputOutputSummary.limitUtf8(name, 192))
                .append(" × ")
                .append(amount);
            if (entry.target.signum() > 0) text.append(" / ")
                .append(entry.target);
            if (!items) text.append(" mB");
        }
        summary = SuperInputOutputSummary.limitUtf8(text.toString(), 2048);
        return summary;
    }
}
