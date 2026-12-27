package Recipes;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;

import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.interfaces.IOreMaterial;
import gregtech.api.objects.ItemData;
import gregtech.api.util.GTOreDictUnificator;
import gregtech.common.ores.OreInfo;
import gregtech.common.ores.OreManager;
import gtneioreplugin.util.GT5UndergroundFluidHelper;
import util.AggregateFluidStackArray;
import util.RegisteredResourceCatalog;

final class SingularityVoidProducts {

    private final Set<IOreMaterial> materials = new LinkedHashSet<>();

    SingularityVoidProducts(ItemStack[] ores) {
        Set<IOreMaterial> sources = new LinkedHashSet<>();
        for (ItemStack ore : ores) {
            IOreMaterial material = materialOf(ore);
            if (material != null && material != Materials._NULL) sources.add(material);
        }
        for (IOreMaterial source : sources) {
            materials.add(source);
            Materials gt = source.getGTMaterial();
            if (gt == null || gt == Materials._NULL) continue;
            materials.add(gt.mMacerateInto);
            materials.add(gt.mDirectSmelting);
            materials.addAll(gt.mOreByProducts);
        }
        materials.remove(null);
        materials.remove(Materials._NULL);
    }

    private static IOreMaterial materialOf(ItemStack ore) {
        try (OreInfo<IOreMaterial> info = OreManager.getOreInfo(ore)) {
            if (info != null && info.material != null) return info.material;
        }
        ItemData data = GTOreDictUnificator.getAssociation(ore);
        return data != null && data.hasValidPrefixMaterialData()
            && data.mPrefix.name()
                .startsWith("ore") ? data.mMaterial.mMaterial : null;
    }

    ItemStack[] items(OrePrefixes... prefixes) {
        List<ItemStack> items = new ArrayList<>();
        for (IOreMaterial material : materials) {
            for (OrePrefixes prefix : prefixes) {
                items.add(material.getPart(prefix, 1));
            }
        }
        return RegisteredResourceCatalog.normalizeItems(items);
    }

    FluidStack[] fluids(String dimension) {
        List<FluidStack> fluids = new ArrayList<>();
        for (IOreMaterial material : materials) {
            Materials gt = material.getGTMaterial();
            if (gt == null || gt == Materials._NULL) continue;
            fluids.add(gt.getMolten(1));
            fluids.add(gt.getGas(1));
            fluids.add(gt.getFluid(1));
        }
        GT5UndergroundFluidHelper.getAllEntries()
            .forEach((name, entries) -> {
                for (GT5UndergroundFluidHelper.UndergroundFluidWrapper entry : entries) {
                    if (entry.chance > 0 && dimension.equals(entry.dimension)) {
                        fluids.add(FluidRegistry.getFluidStack(name, 1));
                        break;
                    }
                }
            });
        return AggregateFluidStackArray.addCompressAggregateArray(fluids.toArray(new FluidStack[0]));
    }
}
