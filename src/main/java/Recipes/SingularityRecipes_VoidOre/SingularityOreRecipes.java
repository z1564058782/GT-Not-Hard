package Recipes.SingularityRecipes_VoidOre;

import java.util.Arrays;
import java.util.Random;

import net.minecraft.item.ItemStack;

import bwcrossmod.galacticgreg.VoidMinerUtility;
import bwcrossmod.galacticgreg.VoidMinerUtility.DropMap;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.util.GTUtility.ItemId;
import gtneioreplugin.util.DimensionHelper;
import util.RegisteredResourceCatalog;

public final class SingularityOreRecipes {

    private final DropMap drops;
    public final ItemStack[] ores;

    public SingularityOreRecipes(DimensionHelper.Dimension dimension) {
        if ("DD".equals(dimension.abbr())) {
            drops = null;
            ores = RegisteredResourceCatalog.collectOreItems(OrePrefixes.ore, Vein.T10_Ore);
            return;
        }
        String name = dimension.internalName();
        DropMap normal = VoidMinerUtility.dropMapsByDimName.get(name);
        DropMap sources = new DropMap();
        copyDrops(normal, sources);
        if (normal == null || normal.getOres() == null) {
            copyDrops(VoidMinerUtility.extraDropsByDimName.get(name), sources);
        }
        drops = new DropMap();
        drops.isDistributionCached(sources);
        ItemId[] entries = drops.getOres();
        ores = entries == null ? new ItemStack[0]
            : Arrays.stream(entries)
                .map(id -> id.getItemStack(1))
                .toArray(ItemStack[]::new);
    }

    private static void copyDrops(DropMap source, DropMap target) {
        if (source == null) return;
        source.getInternalMap()
            .forEach(
                (id, weight) -> {
                    if (weight > 0 && Float.isFinite(weight)) target.getInternalMap()
                        .merge(id, weight, Float::sum);
                });
    }

    public ItemStack nextOre(Random random) {
        return drops == null ? ores[random.nextInt(ores.length)]
            : drops.nextOre()
                .getItemStack(1);
    }
}
