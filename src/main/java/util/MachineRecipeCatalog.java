package util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;

import Recipes.SingularityNEICatalog;
import gregtech.api.recipe.RecipeMap;

public final class MachineRecipeCatalog {

    private static final String[] RECIPE_MAP_CLASSES = { "loader.ChaosRecipeLoader",
        "Recipes.ChaosRecipes.ChaosRecipeMap", "Recipes.ChaosRecipes.ChaosAntimatterRecipes",
        "Recipes.ChaosRecipes.ChaosArcaneWorktableRecipes", "Recipes.ChaosRecipes.ChaosBloodMagicRecipes",
        "Recipes.ChaosRecipes.ChaosBotaniaRecipes", "Recipes.ChaosRecipes.ChaosCircuitAssemblerRecipes",
        "Recipes.ChaosRecipes.ChaosCrucibleRecipes", "Recipes.ChaosRecipes.ChaosEssenceFarmRecipes",
        "Recipes.ChaosRecipes.ChaosExoticRecipes", "Recipes.ChaosRecipes.ChaosFallingTowerRecipes",
        "Recipes.ChaosRecipes.ChaosOreRecipes", "Recipes.ChaosRecipes.ChaosReplicatorRecipes",
        "Recipes.ChaosRecipes.ChaosRunicMatrixRecipes", "Recipes.ChaosRecipes.ChaosSpecialCompressRecipes",
        "Recipes.ChaosRecipes.ChaosXtremeCraftingRecipes", "Recipes.ChaosRecipes.ChaosZhuHaiRecipes" };

    private static final List<RecipeMap<?>> SINGULARITY_RECIPE_MAPS = SingularityNEICatalog.getRecipeMaps();
    private static boolean recipeMapClassesLoaded;

    private MachineRecipeCatalog() {}

    public static void initialize() {
        ensureRecipeMapClassesLoaded();
    }

    public static List<RecipeMap<?>> getChaosRecipeMaps() {
        ensureRecipeMapClassesLoaded();
        return collectRecipeMaps(RecipeMap.ALL_RECIPE_MAPS.values(), "Chaos of ");
    }

    public static List<RecipeMap<?>> getSingularityRecipeMaps() {
        return SINGULARITY_RECIPE_MAPS;
    }

    private static synchronized void ensureRecipeMapClassesLoaded() {
        if (recipeMapClassesLoaded) {
            return;
        }
        ClassLoader classLoader = MachineRecipeCatalog.class.getClassLoader();
        for (String className : RECIPE_MAP_CLASSES) {
            try {
                Class.forName(className, true, classLoader);
            } catch (ClassNotFoundException exception) {
                throw new IllegalStateException("Missing recipe map class: " + className, exception);
            }
        }
        recipeMapClassesLoaded = true;
    }

    static List<RecipeMap<?>> collectRecipeMaps(Collection<RecipeMap<?>> registeredMaps, String prefix) {
        LinkedHashSet<RecipeMap<?>> maps = new LinkedHashSet<>();
        for (RecipeMap<?> recipeMap : registeredMaps) {
            if (recipeMap != null && recipeMap.unlocalizedName.startsWith(prefix)) {
                maps.add(recipeMap);
            }
        }
        ArrayList<RecipeMap<?>> snapshot = new ArrayList<>(maps);
        snapshot.sort(Comparator.comparing(recipeMap -> recipeMap.unlocalizedName));
        return Collections.unmodifiableList(snapshot);
    }
}
