package com.mofoga.gtnothard;

import java.util.ArrayList;
import java.util.List;

import codechicken.nei.NEIClientConfig;
import codechicken.nei.api.IConfigureNEI;
import gregtech.api.recipe.RecipeMap;
import util.MachineRecipeCatalog;
import util.OriginGeneratorRegistry;

public final class NEIGTNotHardConfig implements IConfigureNEI {

    @Override
    public void loadConfig() {
        List<RecipeMap<?>> maps = new ArrayList<>(MachineRecipeCatalog.getChaosRecipeMaps());
        maps.addAll(OriginGeneratorRegistry.getAvailableRecipeMaps());
        maps.addAll(MachineRecipeCatalog.getSingularityRecipeMaps());

        int firstOrder = Integer.MAX_VALUE - maps.size() + 1;
        for (int i = 0; i < maps.size(); i++) {
            RecipeMap<?> map = maps.get(i);
            NEIClientConfig.handlerOrdering.put(map.getDefaultRecipeCategory().unlocalizedName, firstOrder + i);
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
