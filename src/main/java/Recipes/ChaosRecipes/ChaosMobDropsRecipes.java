package Recipes.ChaosRecipes;

import static Recipes.ChaosRecipes.ChaosRecipeMap.MobDropsRecipes;
import static gregtech.api.enums.TierEU.RECIPE_LV;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;

import EnumList.EnumItemList.EnumBiologyList.MobDropList;
import EnumList.EnumItemList.EnumBiologyList.SoulVialList;
import gregtech.api.enums.GTValues;

public class ChaosMobDropsRecipes {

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
}
