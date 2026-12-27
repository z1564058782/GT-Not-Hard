package Recipes.ChaosRecipes;

import static Recipes.ChaosRecipes.ChaosRecipeMap.MobDropsRecipes;
import static Recipes.ChaosRecipes.ChaosRecipeMap.MobSpawnRecipes;
import static gregtech.api.enums.Mods.EnderIO;
import static gregtech.api.enums.Mods.Minecraft;
import static gregtech.api.enums.TierEU.RECIPE_LV;
import static gregtech.api.util.GTModHandler.getModItem;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;
import static util.AggregateItemStackArray.addSplitAggregateArray;
import static util.AggregateItemStackArray.checkItemStack;
import static util.Utils.setStackSize;

import EnumList.EnumItemList.EnumBiologyList.MobDropList;
import EnumList.EnumItemList.EnumBiologyList.SoulVialList;
import EnumList.EnumItemList.EnumModList.EnderIOList;
import EnumList.EnumItemList.EnumOreProductList.IngotList;
import gregtech.api.enums.GTValues;
import gregtech.api.util.GTUtility;
import net.minecraft.item.ItemStack;

public class ChaosOfMobRecipes {

    public static void addChaosMobDropsRecipes() {
        for (int i = 0; i < SoulVialList.SoulVial_List.length; i++) {
            GTValues.RA.stdBuilder()
                .itemInputs(SoulVialList.SoulVial_List[i])
                .itemOutputs(MobDropList.Mob_Drop_Item[i])
                .fluidOutputs(MobDropList.Mob_Drop_Fluid[i])
                .duration(SECONDS)
                .eut(RECIPE_LV)
                .addTo(MobDropsRecipes);
        }
    }
    public static void addChaosMobSpawnRecipes() {
        ItemStack[][] SoulVial_List_Split = addSplitAggregateArray(SoulVialList.SoulVial_List, 27);
        for (int i = 0; i < SoulVial_List_Split.length; i++) {
            GTValues.RA.stdBuilder()
                .itemInputs(
                    GTUtility.getIntegratedCircuit(i + 1),
                    setStackSize(EnderIOList.Soul_Vial.copy(), 27))
                .itemOutputs(SoulVial_List_Split[i])
                .duration(SECONDS)
                .eut(RECIPE_LV)
                .addTo(MobSpawnRecipes);
    }
}
