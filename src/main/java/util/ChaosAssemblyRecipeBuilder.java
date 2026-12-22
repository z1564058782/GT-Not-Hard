package util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import gregtech.api.enums.GTValues;
import gregtech.api.interfaces.IRecipeMap;
import gregtech.api.util.GTRecipe;
import gregtech.api.util.GTRecipeBuilder;
import gregtech.api.util.GTUtility.FluidId;
import gregtech.api.util.GTUtility.ItemId;

/**
 * Delegating builder for GT Not Hard's six assembly recipe groups.
 * Required FluidStack templates are checked before copying and are never modified.
 * A missing required fluid skips the WHOLE recipe before GT can discard a null input.
 */
public final class ChaosAssemblyRecipeBuilder {

    private static final Logger LOG = LogManager.getLogger("gtnothard");
    private static final AtomicInteger SKIPPED_RECIPES = new AtomicInteger();

    private final GTRecipeBuilder delegate;
    private final String recipeId;
    private final List<String> missingFluids = new ArrayList<>();
    private int fluidInputIndex;
    private boolean submitted;

    private ChaosAssemblyRecipeBuilder(String recipeId) {
        this.recipeId = Objects.requireNonNull(recipeId, "recipeId");
        delegate = GTValues.RA.stdBuilder();
    }

    public static ChaosAssemblyRecipeBuilder builder(String recipeId) {
        return new ChaosAssemblyRecipeBuilder(recipeId);
    }

    /**
     * Accept an existing EnumFluidList constant without calling .copy() at the call site.
     * A null template is recorded as a missing requirement, not passed through to GT.
     * The defensive snapshot preserves FluidStack NBT and the requested amount, including zero.
     * A static constant that already contains null has lost its registry name: this overload
     * cannot recover it or retry its original lookup. Such a recipe is safely skipped.
     */
    public static FluidRequirement requiredFluid(FluidStack template, int amount) {
        checkAmount(amount);
        if (template == null) {
            return new FluidRequirement(null, null, amount, "template is null");
        }
        if (template.getFluid() == null) {
            return new FluidRequirement(null, null, amount, "template has no fluid");
        }
        String registryName = template.getFluid()
            .getName();
        FluidStack snapshot = template.copy();
        if (snapshot == null || snapshot.getFluid() == null) {
            return new FluidRequirement(null, registryName, amount, "template copy is invalid");
        }
        snapshot.amount = amount;
        return new FluidRequirement(snapshot, registryName, amount, null);
    }

    /**
     * Retain compatibility with earlier callers that have an explicit registry name.
     * Only this overload can resolve a fluid registered after requirement creation.
     */
    public static FluidRequirement requiredFluid(String registryName, int amount) {
        if (registryName == null || registryName.isEmpty()) {
            throw new IllegalArgumentException("Empty required fluid registry name");
        }
        checkAmount(amount);
        return new FluidRequirement(null, registryName, amount, null);
    }

    /**
     * 为输出复制一次物品模板及其 NBT，保留原始元数据和完整的 int 数量。
     * 直接在掉落表等静态数组里使用，便可省去调用点的额外 copy 和对应的初始化字节码。
     * 模板缺失时返回 null，由使用者决定这个输出是否必需。
     */
    public static ItemStack itemOutput(ItemStack template, int amount) {
        return Utils.setStackSize(template, amount);
    }

    /** 为输出复制一次流体模板及其 NBT，并设置以 mB 为单位的完整 int 数量。 */
    public static FluidStack fluidOutput(FluidStack template, int amount) {
        return Utils.setStackSize(template, amount);
    }

    private static void checkAmount(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Negative required fluid amount: " + amount);
    }

    public ChaosAssemblyRecipeBuilder itemInputsUnsafe(ItemStack... inputs) {
        delegate.itemInputsUnsafe(inputs);
        return this;
    }

    public ChaosAssemblyRecipeBuilder fluidInputs(FluidRequirement... requirements) {
        Objects.requireNonNull(requirements, "requirements");
        FluidStack[] resolved = new FluidStack[requirements.length];
        for (int i = 0; i < requirements.length; i++) {
            FluidRequirement requirement = Objects.requireNonNull(requirements[i], "required fluid");
            int inputIndex = ++fluidInputIndex;
            FluidStack fluid = requirement.resolve();
            if (fluid == null || fluid.getFluid() == null) {
                missingFluids.add(requirement.describeMissing(inputIndex));
            } else {
                resolved[i] = fluid;
            }
        }
        // GTRecipeBuilder.fluidInputs filters out nulls, which would reduce recipe costs.
        // Once any required input fails, later setters cannot unblock this builder.
        if (missingFluids.isEmpty()) delegate.fluidInputs(resolved);
        return this;
    }

    public ChaosAssemblyRecipeBuilder itemOutputs(ItemStack... outputs) {
        delegate.itemOutputs(outputs);
        return this;
    }

    public ChaosAssemblyRecipeBuilder fluidOutputs(FluidStack... outputs) {
        delegate.fluidOutputs(outputs);
        return this;
    }

    /**
     * 一次线性遍历整理必定产出的物品。仅合并物品、元数据和完整 NBT 都相同的条目。
     * 每个输出槽只复制一次，数量可以超过物品的普通堆叠上限。总量超出一个 int 时，
     * 先填满当前输出槽，再创建下一槽，因此无需按 64 个一组展开。
     *
     * <p>
     * 不同身份首次出现的顺序保留。调用方应使用允许足够输出槽的配方表。
     * 概率输出需要保持各自的槽位，使用普通的输出设置路径。
     */
    public ChaosAssemblyRecipeBuilder bulkItemOutputs(ItemStack... outputs) {
        Objects.requireNonNull(outputs, "outputs");
        List<ItemStack> compact = new ArrayList<>();
        Map<ItemId, ItemStack> lastStackById = new HashMap<>();

        for (int i = 0; i < outputs.length; i++) {
            ItemStack output = outputs[i];
            if (output == null || output.getItem() == null || output.stackSize <= 0) {
                throw new IllegalArgumentException(recipeId + ": invalid item output #" + (i + 1));
            }

            // 查找键仅在本次调用存活。数量由输出槽单独记录，键里不包含数量。
            ItemId id = ItemId.createNoCopy(output);
            ItemStack lastStack = lastStackById.get(id);
            int remaining = output.stackSize;
            if (lastStack != null) {
                int merged = Math.min(remaining, Integer.MAX_VALUE - lastStack.stackSize);
                lastStack.stackSize += merged;
                remaining -= merged;
            }
            if (remaining > 0) {
                ItemStack stack = itemOutput(output, remaining);
                compact.add(stack);
                lastStackById.put(id, stack);
            }
        }

        return itemOutputs(compact.toArray(new ItemStack[0]));
    }

    /**
     * 一次线性遍历整理必定产出的流体。流体和完整 NBT 一致时合并，
     * 保留完整 mB 数量及首次出现顺序。只在超过 int 上限时增加同一流体的输出槽。
     * 调用方应使用允许足够输出槽的配方表。
     */
    public ChaosAssemblyRecipeBuilder bulkFluidOutputs(FluidStack... outputs) {
        Objects.requireNonNull(outputs, "outputs");
        List<FluidStack> compact = new ArrayList<>();
        Map<FluidId, FluidStack> lastStackById = new HashMap<>();

        for (int i = 0; i < outputs.length; i++) {
            FluidStack output = outputs[i];
            if (output == null || output.getFluid() == null || output.amount <= 0) {
                throw new IllegalArgumentException(recipeId + ": invalid fluid output #" + (i + 1));
            }

            FluidId id = FluidId.createNoCopy(output.getFluid(), null, output.tag);
            FluidStack lastStack = lastStackById.get(id);
            int remaining = output.amount;
            if (lastStack != null) {
                int merged = Math.min(remaining, Integer.MAX_VALUE - lastStack.amount);
                lastStack.amount += merged;
                remaining -= merged;
            }
            if (remaining > 0) {
                FluidStack stack = fluidOutput(output, remaining);
                compact.add(stack);
                lastStackById.put(id, stack);
            }
        }

        return fluidOutputs(compact.toArray(new FluidStack[0]));
    }

    public ChaosAssemblyRecipeBuilder eut(long eut) {
        delegate.eut(eut);
        return this;
    }

    public ChaosAssemblyRecipeBuilder duration(int ticks) {
        delegate.duration(ticks);
        return this;
    }

    public Collection<GTRecipe> addTo(IRecipeMap recipeMap) {
        Objects.requireNonNull(recipeMap, "recipeMap");
        if (submitted) throw new IllegalStateException("Recipe builder already submitted: " + recipeId);
        submitted = true;
        if (!missingFluids.isEmpty()) {
            SKIPPED_RECIPES.incrementAndGet();
            LOG.warn(
                "[assembly-recipes] Skipped recipe {} (output={}): missing required fluids {}",
                recipeId,
                outputName(),
                missingFluids);
            return Collections.emptyList();
        }
        return delegate.addTo(recipeMap);
    }

    public static int getSkippedRecipeCount() {
        return SKIPPED_RECIPES.get();
    }

    private String outputName() {
        ItemStack[] outputs = delegate.getItemOutputs();
        return outputs == null || outputs.length == 0 || outputs[0] == null ? "<none>"
            : outputs[0].getUnlocalizedName();
    }

    public static final class FluidRequirement {

        private final FluidStack snapshot;
        private final String registryName;
        private final int amount;
        private final String missingReason;

        private FluidRequirement(FluidStack snapshot, String registryName, int amount, String missingReason) {
            this.snapshot = snapshot;
            this.registryName = registryName;
            this.amount = amount;
            this.missingReason = missingReason;
        }

        private FluidStack resolve() {
            if (missingReason != null) return null;
            FluidStack fluid = snapshot == null ? FluidRegistry.getFluidStack(registryName, amount) : snapshot.copy();
            if (fluid != null) fluid.amount = amount;
            return fluid;
        }

        private String describeMissing(int inputIndex) {
            String name = registryName == null ? "<unknown fluid>" : registryName;
            String reason = missingReason == null ? "lookup or defensive copy returned no valid fluid" : missingReason;
            return "input #" + inputIndex + ": " + name + " (" + amount + " mB; " + reason + ")";
        }
    }
}
