package Recipes.ChaosRecipes;

import gregtech.api.gui.modularui.GTUITextures;
import gregtech.api.recipe.RecipeMap;
import gregtech.api.recipe.RecipeMapBackend;
import gregtech.api.recipe.RecipeMapBuilder;
import gregtech.api.recipe.maps.AssemblyLineFrontend;
import util.GTNotHardLargeRecipeBackend;
import util.RecipesFrontend.MobDropsOfChaosFrontend;
import util.RecipesFrontend.OneToManyItemsFrontend_Small;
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
        .maxIO(18, 1, 4, 0)
        .minInputs(1, 0)
        .neiHandlerInfo(builder -> builder.setHeight(138))
        .neiTransferRect(124, 49, 20, 16)
        .frontend(SpecialAssemblyLineItemFrontend::new)
        .build();

    public static final RecipeMap<GTNotHardLargeRecipeBackend> AssemblyLineFluidRecipe = RecipeMapBuilder
        .of("Chaos of AssemblyLine Fluid", GTNotHardLargeRecipeBackend::new)
        .maxIO(6, 1, 16, 0)
        .minInputs(1, 0)
        .neiHandlerInfo(builder -> builder.setHeight(138))
        .neiTransferRect(124, 49, 20, 16)
        .frontend(SpecialAssemblyLineFluidFrontend::new)
        .build();

    static {
        AssemblyLineNormalRecipe.getBackend()
            .bindRecipeMap(AssemblyLineNormalRecipe);
        AssemblyLineItemRecipe.getBackend()
            .bindRecipeMap(AssemblyLineItemRecipe);
        AssemblyLineFluidRecipe.getBackend()
            .bindRecipeMap(AssemblyLineFluidRecipe);
    }

    public static final RecipeMap<RecipeMapBackend> CircuitAssemblerLineRecipes = RecipeMapBuilder
        .of("Chaos of Circuit Assembly Line")
        .maxIO(6, 1, 1, 0)
        .minInputs(1, 1)
        .progressBar(GTUITextures.PROGRESSBAR_CIRCUIT_ASSEMBLER)
        .build();

    public static final RecipeMap<RecipeMapBackend> MobDropsRecipes = RecipeMapBuilder.of("Mob Drops")
        .maxIO(1, 78, 0, 2)
        .minInputs(1, 0)
        .neiHandlerInfo(builder -> builder.setHeight(246))
        .frontend(MobDropsOfChaosFrontend::new)
        .build();

    public static final RecipeMap<RecipeMapBackend> MobSpawnRecipes = RecipeMapBuilder
        .of("Mob Spawn")
        .maxIO(2, 27, 0, 0)
        .minInputs(1, 0)
        .neiHandlerInfo(builder -> builder.setHeight(165))
        .frontend(OneToManyItemsFrontend_Small::new)
        .neiTransferRect(81, 27, 14, 16)
        .build();
}
