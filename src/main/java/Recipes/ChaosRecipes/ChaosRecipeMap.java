package Recipes.ChaosRecipes;

import gregtech.api.recipe.RecipeMap;
import gregtech.api.recipe.RecipeMapBuilder;
import gregtech.api.recipe.maps.AssemblyLineFrontend;
import util.GTNotHardLargeRecipeBackend;
import util.RecipesFrontend.SpecialAssemblyLineFluidFrontend;
import util.RecipesFrontend.SpecialAssemblyLineItemFrontend;

public class ChaosRecipeMap {

    public static final RecipeMap<GTNotHardLargeRecipeBackend> AssemblyLineNormalRecipe = RecipeMapBuilder
        .of("Chaos of AssemblyLine Normal", GTNotHardLargeRecipeBackend::new)
        .maxIO(16, 1, 4, 0)
        .minInputs(1, 0)
        .useSpecialSlot()
        .neiTransferRect(88, 8, 18, 72)
        .neiTransferRect(124, 8, 18, 72)
        .neiTransferRect(142, 26, 18, 18)
        .frontend(AssemblyLineFrontend::new)
        .build();

    public static final RecipeMap<GTNotHardLargeRecipeBackend> AssemblyLineItemRecipe = RecipeMapBuilder
        .of("Chaos of AssemblyLine Item", GTNotHardLargeRecipeBackend::new)
        .maxIO(26, 1, 6, 0)
        .minInputs(1, 0)
        .neiHandlerInfo(builder -> builder.setHeight(164))
        .neiTransferRect(120, 45, 20, 16)
        .frontend(SpecialAssemblyLineItemFrontend::new)
        .build();

    public static final RecipeMap<GTNotHardLargeRecipeBackend> AssemblyLineFluidRecipe = RecipeMapBuilder
        .of("Chaos of AssemblyLine Fluid", GTNotHardLargeRecipeBackend::new)
        .maxIO(8, 1, 24, 0)
        .minInputs(1, 0)
        .neiHandlerInfo(builder -> builder.setHeight(164))
        .neiTransferRect(120, 45, 20, 16)
        .frontend(SpecialAssemblyLineFluidFrontend::new)
        .build();

    static {
        AssemblyLineNormalRecipe.getBackend()
            .bindRecipeMap(AssemblyLineNormalRecipe);
        AssemblyLineItemRecipe.getBackend()
            .bindRecipeMap(AssemblyLineItemRecipe);
    }
}
