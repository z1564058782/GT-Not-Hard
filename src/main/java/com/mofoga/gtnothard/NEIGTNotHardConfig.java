package com.mofoga.gtnothard;

import codechicken.nei.NEIClientConfig;
import codechicken.nei.api.IConfigureNEI;
import gregtech.api.recipe.RecipeMap;
import util.MachineRecipeCatalog;
import util.OriginGeneratorRegistry;

public final class NEIGTNotHardConfig implements IConfigureNEI {

    @Override
    public void loadConfig() {
        orderHandlers(MachineRecipeCatalog.getChaosRecipeMaps(), Integer.MAX_VALUE - 2);
        orderHandlers(OriginGeneratorRegistry.getAvailableRecipeMaps(), Integer.MAX_VALUE - 1);
        orderHandlers(MachineRecipeCatalog.getSingularityRecipeMaps(), Integer.MAX_VALUE);
    }

    private static void orderHandlers(Iterable<RecipeMap<?>> maps, int order) {
        for (RecipeMap<?> map : maps) {
            NEIClientConfig.handlerOrdering.put(map.getDefaultRecipeCategory().unlocalizedName, order);
        }
    }

    @Override
    public String getName() {
        return "GT Not Hard";
    }

    @Override
    public String getVersion() {
        return Tags.VERSION;
    }
}
