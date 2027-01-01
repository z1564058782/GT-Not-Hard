package Recipes.ChaosRecipes;

import gregtech.api.gui.modularui.GTUITextures;
import gregtech.api.recipe.RecipeMap;
import gregtech.api.recipe.RecipeMapBackend;
import gregtech.api.recipe.RecipeMapBuilder;
import gregtech.api.recipe.maps.AssemblyLineFrontend;
import gregtech.api.recipe.maps.ZhuhaiFrontend;
import util.GTNotHardLargeRecipeBackend;
import util.RecipesFrontend.*;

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

    public static final RecipeMap<RecipeMapBackend> ArcaneWorktableRecipes = RecipeMapBuilder
        .of("Chaos of Arcane Worktable")
        .maxIO(20, 1, 0, 0)
        .minInputs(1, 0)
        .neiHandlerInfo(builder -> builder.setHeight(126))
        .frontend(ArcaneWorktableOfChaosFrontend::new)
        .neiTransferRect(105, 40, 20, 16)
        .build();

    public static final RecipeMap<RecipeMapBackend> CircuitAssemblerLineRecipes = RecipeMapBuilder
        .of("Chaos of Circuit Assembly Line")
        .maxIO(6, 1, 1, 0)
        .minInputs(1, 1)
        .progressBar(GTUITextures.PROGRESSBAR_CIRCUIT_ASSEMBLER)
        .build();

    public static final RecipeMap<RecipeMapBackend> MobDropsRecipes = RecipeMapBuilder.of("Chaos of Mob Drops")
        .maxIO(1, 78, 0, 2)
        .minInputs(1, 0)
        .neiHandlerInfo(builder -> builder.setHeight(246))
        .frontend(MobDropsOfChaosFrontend::new)
        .build();

    public static final RecipeMap<RecipeMapBackend> MobSpawnRecipes = RecipeMapBuilder.of("Chaos of Mob Spawn")
        .maxIO(2, 27, 0, 0)
        .minInputs(1, 0)
        .neiHandlerInfo(builder -> builder.setHeight(165))
        .frontend(OneToManyItemsFrontend_Small::new)
        .neiTransferRect(81, 27, 14, 16)
        .build();

    public static final RecipeMap<RecipeMapBackend> ReplicatorRecipes_Fluid = RecipeMapBuilder
        .of("Chaos of Replicator with Fluid")
        .maxIO(1, 1, 2, 1)
        .minInputs(0, 1)
        .neiHandlerInfo(builder -> builder.setHeight(64))
        .frontend(ReplicatorOfChaosFrontend::new)
        .neiTransferRect(94, 9, 20, 16)
        .build();

    public static final RecipeMap<RecipeMapBackend> ReplicatorRecipes_Item = RecipeMapBuilder
        .of("Chaos of Replicator with Item")
        .maxIO(1, 1, 2, 1)
        .minInputs(1, 1)
        .neiHandlerInfo(builder -> builder.setHeight(64))
        .frontend(ReplicatorOfChaosFrontend::new)
        .neiTransferRect(94, 9, 20, 16)
        .build();

    public static final RecipeMap<RecipeMapBackend> SpecialCompressRecipes_HIP = RecipeMapBuilder
        .of("Chaos of Compress with HIP")
        .maxIO(1, 1, 0, 0)
        .minInputs(1, 0)
        .neiHandlerInfo(builder -> builder.setHeight(64))
        .frontend(SpecialCompressOfChaosFrontend::new)
        .neiTransferRect(80, 10, 20, 16)
        .build();

    public static final RecipeMap<RecipeMapBackend> SpecialCompressRecipes_BHC = RecipeMapBuilder
        .of("Chaos of Compress with BHC")
        .maxIO(1, 1, 0, 0)
        .minInputs(1, 0)
        .neiHandlerInfo(builder -> builder.setHeight(64))
        .frontend(SpecialCompressOfChaosFrontend::new)
        .neiTransferRect(80, 10, 20, 16)
        .build();

    public static final RecipeMap<RecipeMapBackend> XtremeCraftingRecipes = RecipeMapBuilder
        .of("Chaos of Xtreme Crafting", RecipeMapBackend::new)
        .maxIO(16, 1, 4, 0)
        .minInputs(1, 0)
        .neiTransferRect(88, 8, 18, 72)
        .neiTransferRect(124, 8, 18, 72)
        .neiTransferRect(142, 26, 18, 18)
        .frontend(AssemblyLineFrontend::new)
        .build();

    public static final RecipeMap<RecipeMapBackend> ZhuHaiFisheryRecipes = RecipeMapBuilder
        .of("Chaos of ZhuHai Fishery")
        .maxIO(1, 25, 0, 0)
        .minInputs(1, 0)
        .logoPos(7, 81)
        .progressBarPos(52, 44)
        .progressBar(GTUITextures.PROGRESSBAR_FISHING)
        .frontend(ZhuhaiFrontend::new)
        .neiTransferRect(52, 44, 18, 18)
        .build();
}
