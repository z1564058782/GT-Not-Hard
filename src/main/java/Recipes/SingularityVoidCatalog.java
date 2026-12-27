package Recipes;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

import Recipes.SingularityRecipes_VoidDust.SingularityDustRecipes;
import Recipes.SingularityRecipes_VoidFluid.SingularityFluidRecipes;
import Recipes.SingularityRecipes_VoidGem.SingularityGemRecipes;
import Recipes.SingularityRecipes_VoidIngot.SingularityIngotRecipes;
import Recipes.SingularityRecipes_VoidOre.SingularityOreRecipes;
import gregtech.api.enums.OrePrefixes;
import gtneioreplugin.util.DimensionHelper;
import util.AggregateFluidStackArray;
import util.AggregateItemStackArray;

public final class SingularityVoidCatalog {

    private static final Map<String, SingularityVoidCatalog> DIMENSIONS = new LinkedHashMap<>();

    public final SingularityOreRecipes mining;
    public final ItemStack[] gems;
    public final ItemStack[] dusts;
    public final ItemStack[] ingots;
    public final FluidStack[] fluids;

    private SingularityVoidCatalog(SingularityOreRecipes mining, ItemStack[] gems, ItemStack[] dusts,
        ItemStack[] ingots, FluidStack[] fluids) {
        this.mining = mining;
        this.gems = AggregateItemStackArray.checkItemStack(gems);
        this.dusts = AggregateItemStackArray.checkItemStack(dusts);
        this.ingots = AggregateItemStackArray.checkItemStack(ingots);
        this.fluids = AggregateFluidStackArray.checkFluidStack(fluids);
    }

    public static void rebuild() {
        Map<String, ItemStack[]> gems = SingularityGemRecipes.create();
        Map<String, ItemStack[]> dusts = SingularityDustRecipes.create();
        Map<String, ItemStack[]> ingots = SingularityIngotRecipes.create();
        Map<String, FluidStack[]> fluids = SingularityFluidRecipes.create();
        DIMENSIONS.clear();
        for (DimensionHelper.Dimension dimension : DimensionHelper.getAllDim()) {
            String id = dimension.abbr();
            SingularityOreRecipes mining = new SingularityOreRecipes(dimension);
            if (!gems.containsKey(id) || !dusts.containsKey(id) || !ingots.containsKey(id) || !fluids.containsKey(id)) {
                SingularityVoidProducts products = new SingularityVoidProducts(mining.ores);
                gems.computeIfAbsent(
                    id,
                    key -> products.items(
                        OrePrefixes.gemChipped,
                        OrePrefixes.gemFlawed,
                        OrePrefixes.gem,
                        OrePrefixes.gemFlawless,
                        OrePrefixes.gemExquisite));
                dusts.computeIfAbsent(id, key -> products.items(OrePrefixes.dust));
                ingots.computeIfAbsent(id, key -> products.items(OrePrefixes.ingot));
                fluids.computeIfAbsent(id, products::fluids);
            }
            DIMENSIONS.put(
                id,
                new SingularityVoidCatalog(mining, gems.get(id), dusts.get(id), ingots.get(id), fluids.get(id)));
        }
    }

    public static SingularityVoidCatalog get(String id) {
        return DIMENSIONS.get(id);
    }

    static void forEach(BiConsumer<String, SingularityVoidCatalog> consumer) {
        DIMENSIONS.forEach(consumer);
    }
}
