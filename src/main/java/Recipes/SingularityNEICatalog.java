package Recipes;

import static gregtech.api.enums.Mods.GregTech;
import static gregtech.api.util.GTModHandler.getModItem;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

import Recipes.SingularityRecipes_Ecosystem.SingularityEcosystemRecipes;
import Recipes.SingularityRecipes_ModItem.SingularityModItemRecipes_Generate;
import Recipes.SingularityRecipes_Pachinko.SingularityPachinkoRecipes;
import gregtech.api.enums.GTValues;
import gregtech.api.recipe.RecipeMap;
import gregtech.api.util.GTRecipeBuilder;
import gtneioreplugin.plugin.block.ModBlocks;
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

        SingularityVoidCatalog.forEach((id, resources) -> {
            Block block = ModBlocks.getBlock(id);
            if (block == null) return;
            ItemStack selector = new ItemStack(block);
            VOID_ORE.addItems(selector, resources.mining.ores);
            VOID_GEM.addItems(selector, resources.gems);
            VOID_DUST.addItems(selector, resources.dusts);
            VOID_FLUID.addFluids(selector, resources.fluids);
            VOID_INGOT.addItems(selector, resources.ingots);
        });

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
