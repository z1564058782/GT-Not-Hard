package util.RecipesFrontend;

import java.util.Comparator;
import java.util.List;

import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;

import com.gtnewhorizons.modularui.api.math.Pos2d;
import com.gtnewhorizons.modularui.common.widget.ProgressBar;

import codechicken.nei.PositionedStack;
import gregtech.api.gui.modularui.GTUITextures;
import gregtech.api.recipe.BasicUIPropertiesBuilder;
import gregtech.api.recipe.NEIRecipePropertiesBuilder;
import gregtech.api.recipe.RecipeMap;
import gregtech.api.recipe.RecipeMapBackend;
import gregtech.api.recipe.RecipeMapBuilder;
import gregtech.api.util.GTRecipe;
import gregtech.common.gui.modularui.UIHelper;
import gregtech.nei.GTNEIDefaultHandler.CachedDefaultRecipe;
import gregtech.nei.NEIScrollArea;
import gregtech.nei.RecipeDisplayInfo;

public final class ResourceCatalogFrontend extends LocalizedRecipeFrontend {

    private static final int SLOT_SIZE = 18;
    private static final int OUTPUT_X = 5;
    private static final int OUTPUT_Y = 44;
    private static final int OUTPUT_COLUMNS = 9;
    private static final int OUTPUT_ROWS = 8;
    private static final int WIDTH = OUTPUT_COLUMNS * SLOT_SIZE + 8;
    private static final int HEIGHT = OUTPUT_Y + OUTPUT_ROWS * SLOT_SIZE + 2;
    public static final int OUTPUTS_PER_PAGE = OUTPUT_COLUMNS * OUTPUT_ROWS;

    public static RecipeMap<RecipeMapBackend> itemMap(String name) {
        return createMap(name, OUTPUTS_PER_PAGE, 0);
    }

    public static RecipeMap<RecipeMapBackend> fluidMap(String name) {
        return createMap(name, 0, OUTPUTS_PER_PAGE);
    }

    private static RecipeMap<RecipeMapBackend> createMap(String name, int items, int fluids) {
        return RecipeMapBuilder.of(name)
            .maxIO(1, items, 0, fluids)
            .minInputs(1, 0)
            .neiRecipeBackgroundSize(WIDTH, HEIGHT)
            .neiHandlerInfo(
                handler -> handler.setWidth(WIDTH)
                    .setHeight(HEIGHT + 16)
                    .setMultipleWidgetsAllowed(false))
            .progressBar(GTUITextures.PROGRESSBAR_HAMMER, ProgressBar.Direction.DOWN)
            .progressBarPos(81, 27)
            .progressBarSize(14, 16)
            .neiTransferRect(81, 27, 14, 16)
            .frontend(ResourceCatalogFrontend::new)
            .build();
    }

    private ResourceCatalogFrontend(BasicUIPropertiesBuilder uiPropertiesBuilder,
        NEIRecipePropertiesBuilder neiRecipePropertiesBuilder) {
        super(
            uiPropertiesBuilder.logoPos(new Pos2d(8, 8)),
            neiRecipePropertiesBuilder.recipeComparator(
                Comparator.comparing(ResourceCatalogFrontend::selectorName)
                    .thenComparingInt(ResourceCatalogFrontend::selectorMetadata)));
    }

    @Override
    public List<Pos2d> getItemInputPositions(int count) {
        return UIHelper.getGridPositions(count, 79, 8, 1, 1);
    }

    @Override
    public List<Pos2d> getItemOutputPositions(int count) {
        return outputPositions(count);
    }

    @Override
    public List<Pos2d> getFluidOutputPositions(int count) {
        return outputPositions(count);
    }

    private static List<Pos2d> outputPositions(int count) {
        int rows = (count + OUTPUT_COLUMNS - 1) / OUTPUT_COLUMNS;
        return UIHelper.getGridPositions(count, OUTPUT_X, OUTPUT_Y, OUTPUT_COLUMNS, rows);
    }

    @Override
    public void drawNEIOverlays(CachedDefaultRecipe recipe) {
        for (PositionedStack stack : recipe.mInputs) {
            drawNEIOverlayText(StatCollector.translateToLocal("gtnothard.nei.not_consumed"), stack);
        }
    }

    @Override
    public void prepareRecipe(CachedDefaultRecipe recipe) {
        if (recipe.mOutputs.size() > OUTPUTS_PER_PAGE) {
            recipe.addScrollArea(
                new NEIScrollArea(OUTPUT_X, OUTPUT_Y, OUTPUT_COLUMNS, OUTPUT_ROWS).setStacks(recipe.mOutputs));
        }
    }

    @Override
    public void drawDescription(RecipeDisplayInfo recipeInfo) {
        drawSpecialInfo(recipeInfo);
    }

    private static String selectorName(GTRecipe recipe) {
        ItemStack selector = recipe.mInputs.length == 0 ? null : recipe.mInputs[0];
        return selector == null ? "" : selector.getUnlocalizedName();
    }

    private static int selectorMetadata(GTRecipe recipe) {
        ItemStack selector = recipe.mInputs.length == 0 ? null : recipe.mInputs[0];
        return selector == null ? 0 : selector.getItemDamage();
    }
}
