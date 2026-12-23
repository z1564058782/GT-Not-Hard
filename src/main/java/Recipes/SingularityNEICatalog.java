package Recipes;

import static gregtech.api.enums.Mods.GregTech;
import static gregtech.api.enums.Mods.NEIOrePlugin;
import static gregtech.api.util.GTModHandler.getModItem;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

import Recipes.SingularityRecipes_Ecosystem.SingularityEcosystemRecipes;
import Recipes.SingularityRecipes_ModItem.SingularityModItemRecipes_Generate;
import Recipes.SingularityRecipes_Pachinko.SingularityPachinkoRecipes;
import Recipes.SingularityRecipes_VoidDust.SingularityDustRecipes;
import Recipes.SingularityRecipes_VoidFluid.SingularityFluidRecipes;
import Recipes.SingularityRecipes_VoidGem.SingularityGemRecipes;
import Recipes.SingularityRecipes_VoidIngot.SingularityIngotRecipes;
import Recipes.SingularityRecipes_VoidOre.SingularityOreRecipes;
import gregtech.api.enums.GTValues;
import gregtech.api.recipe.RecipeMap;
import gregtech.api.util.GTRecipeBuilder;
import util.AggregateFluidStackArray;
import util.AggregateItemStackArray;
import util.RecipesFrontend.ResourceCatalogFrontend;
import util.RegisteredResourceCatalog;

public enum SingularityNEICatalog {

    ALGAE_FARM("Ecosystem AlgaeFarm", "Ecosystem"),
    COMB("Ecosystem Comb", "Ecosystem"),
    FOOD("Ecosystem Food", "Ecosystem"),
    TREE_GROWTH("Ecosystem TreeGrowth", "Ecosystem"),
    MOD_ITEM("Mod Item", "Mod"),
    GT_ITEM("Pachinko_GT_Item", "Pachinko"),
    GT_MACHINE("Pachinko_GT_Machine", "Pachinko"),
    SPECIAL_MACHINE("Pachinko_GT_Machine_Special", "Pachinko"),
    STORAGE("Pachinko_Storage", "Pachinko"),
    VOID_DUST("Void Dust"),
    VOID_FLUID(ResourceCatalogFrontend.fluidMap("Singularity of Void Fluid"), "Void Fluid"),
    VOID_GEM("Void Gem"),
    VOID_INGOT("Void Ingot"),
    VOID_ORE("Void Ore");

    private final RecipeMap<?> map;
    private final String description;

    SingularityNEICatalog(String mode) {
        this(mode, mode);
    }

    SingularityNEICatalog(String name, String mode) {
        this(ResourceCatalogFrontend.itemMap("Singularity of " + name), mode);
    }

    SingularityNEICatalog(RecipeMap<?> map, String mode) {
        this.map = map;
        this.description = "Singularity with " + mode + " Mode";
    }

    public static List<RecipeMap<?>> getRecipeMaps() {
        List<RecipeMap<?>> maps = new ArrayList<>();
        for (SingularityNEICatalog category : values()) {
            maps.add(category.map);
        }
        return Collections.unmodifiableList(maps);
    }

    public static void rebuild() {
        for (SingularityNEICatalog category : values()) {
            category.map.getBackend()
                .clearRecipes();
        }

        addDimensions(
            VOID_ORE::addItems,
            SingularityOreRecipes.VoidOreRecipes_T0,
            SingularityOreRecipes.VoidOreRecipes_T1,
            SingularityOreRecipes.VoidOreRecipes_T2,
            SingularityOreRecipes.VoidOreRecipes_T3,
            SingularityOreRecipes.VoidOreRecipes_T4,
            SingularityOreRecipes.VoidOreRecipes_T5,
            SingularityOreRecipes.VoidOreRecipes_T6,
            SingularityOreRecipes.VoidOreRecipes_T7,
            SingularityOreRecipes.VoidOreRecipes_T8,
            SingularityOreRecipes.VoidOreRecipes_T9,
            SingularityOreRecipes.VoidOreRecipes_T10);
        addDimensions(
            VOID_GEM::addItems,
            SingularityGemRecipes.VoidGemRecipes_T0,
            SingularityGemRecipes.VoidGemRecipes_T1,
            SingularityGemRecipes.VoidGemRecipes_T2,
            SingularityGemRecipes.VoidGemRecipes_T3,
            SingularityGemRecipes.VoidGemRecipes_T4,
            SingularityGemRecipes.VoidGemRecipes_T5,
            SingularityGemRecipes.VoidGemRecipes_T6,
            SingularityGemRecipes.VoidGemRecipes_T7,
            SingularityGemRecipes.VoidGemRecipes_T8,
            SingularityGemRecipes.VoidGemRecipes_T9,
            SingularityGemRecipes.VoidGemRecipes_T10);
        addDimensions(
            VOID_DUST::addItems,
            SingularityDustRecipes.VoidDustRecipes_T0,
            SingularityDustRecipes.VoidDustRecipes_T1,
            SingularityDustRecipes.VoidDustRecipes_T2,
            SingularityDustRecipes.VoidDustRecipes_T3,
            SingularityDustRecipes.VoidDustRecipes_T4,
            SingularityDustRecipes.VoidDustRecipes_T5,
            SingularityDustRecipes.VoidDustRecipes_T6,
            SingularityDustRecipes.VoidDustRecipes_T7,
            SingularityDustRecipes.VoidDustRecipes_T8,
            SingularityDustRecipes.VoidDustRecipes_T9,
            SingularityDustRecipes.VoidDustRecipes_T10);
        addDimensions(
            VOID_FLUID::addFluids,
            SingularityFluidRecipes.VoidFluidRecipes_T0,
            SingularityFluidRecipes.VoidFluidRecipes_T1,
            SingularityFluidRecipes.VoidFluidRecipes_T2,
            SingularityFluidRecipes.VoidFluidRecipes_T3,
            SingularityFluidRecipes.VoidFluidRecipes_T4,
            SingularityFluidRecipes.VoidFluidRecipes_T5,
            SingularityFluidRecipes.VoidFluidRecipes_T6,
            SingularityFluidRecipes.VoidFluidRecipes_T7,
            SingularityFluidRecipes.VoidFluidRecipes_T8,
            SingularityFluidRecipes.VoidFluidRecipes_T9,
            SingularityFluidRecipes.VoidFluidRecipes_T10);
        addDimensions(
            VOID_INGOT::addItems,
            SingularityIngotRecipes.VoidIngotRecipes_T0,
            SingularityIngotRecipes.VoidIngotRecipes_T1,
            SingularityIngotRecipes.VoidIngotRecipes_T2,
            SingularityIngotRecipes.VoidIngotRecipes_T3,
            SingularityIngotRecipes.VoidIngotRecipes_T4,
            SingularityIngotRecipes.VoidIngotRecipes_T5,
            SingularityIngotRecipes.VoidIngotRecipes_T6,
            SingularityIngotRecipes.VoidIngotRecipes_T7,
            SingularityIngotRecipes.VoidIngotRecipes_T8,
            SingularityIngotRecipes.VoidIngotRecipes_T9,
            SingularityIngotRecipes.VoidIngotRecipes_T10);

        ALGAE_FARM.addMachines(SingularityEcosystemRecipes.EcosystemRecipes_AlgaeFarm);
        COMB.addMachines(SingularityEcosystemRecipes.EcosystemRecipes_Comb);
        FOOD.addMachines(SingularityEcosystemRecipes.EcosystemRecipes_Food);
        TREE_GROWTH.addMachines(SingularityEcosystemRecipes.EcosystemRecipes_TreeGrowth);
        GT_ITEM.addMachines(SingularityPachinkoRecipes.PachinkoRecipes_GT_Item);
        STORAGE.addMachines(SingularityPachinkoRecipes.PachinkoRecipes_Storage);
        SingularityPachinkoRecipes.PachinkoRecipes_GT_Machine.forEach((id, outputs) -> {
            SingularityNEICatalog category = switch (id) {
                case 9402, 15410, 15411 -> SPECIAL_MACHINE;
                default -> GT_MACHINE;
            };
            category.addItems(machine(id), outputs);
        });

        SingularityModItemRecipes_Generate.refreshCatalog();
        MOD_ITEM.addItems(machine(15498), SingularityModItemRecipes_Generate.getModItemSelectors());
    }

    @SafeVarargs
    private static <T> void addDimensions(BiConsumer<ItemStack, T[]> register, Map<String, T[]>... tiers) {
        for (Map<String, T[]> tier : tiers) {
            tier.forEach(
                (id, outputs) -> register
                    .accept(getModItem(NEIOrePlugin.ID, "blockDimensionDisplay_" + id, 1L), outputs));
        }
    }

    private static ItemStack machine(int id) {
        return getModItem(GregTech.ID, "gt.blockmachines", 1L, id);
    }

    private void addMachines(Map<Integer, ItemStack[]> machines) {
        machines.forEach((id, outputs) -> addItems(machine(id), outputs));
    }

    private void addItems(ItemStack selector, ItemStack[] outputs) {
        if (selector == null) return;
        ItemStack[] items = AggregateItemStackArray.addCompressAggregateArray(outputs);
        if (items.length > 0) {
            displayRecipe(selector).itemOutputs(RegisteredResourceCatalog.copyItems(items))
                .addTo(map);
        }
    }

    private void addFluids(ItemStack selector, FluidStack[] outputs) {
        if (selector == null) return;
        FluidStack[] fluids = AggregateFluidStackArray.addCompressAggregateArray(outputs);
        if (fluids.length > 0) {
            displayRecipe(selector).fluidOutputs(RegisteredResourceCatalog.copyFluids(fluids))
                .addTo(map);
        }
    }

    private GTRecipeBuilder displayRecipe(ItemStack selector) {
        return GTValues.RA.stdBuilder()
            .itemInputs(selector)
            .fake()
            .duration(3 * SECONDS)
            .setNEIDesc(description)
            .eut(0);
    }
}
