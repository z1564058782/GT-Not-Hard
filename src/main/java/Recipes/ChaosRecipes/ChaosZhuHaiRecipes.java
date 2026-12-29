package Recipes.ChaosRecipes;

import static Recipes.ChaosRecipes.ChaosRecipeMap.ZhuHaiFisheryRecipes;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;
import static util.Utils.setStackSize;

import EnumList.EnumItemList.EcosystemList.PamsHarvestCraftList;
import EnumList.EnumItemList.EnumModList.MinecraftList;
import gregtech.api.enums.GTValues;
import gregtech.api.util.GTUtility;

public class ChaosZhuHaiRecipes {

    public static void addChaosZhuHaiFisheryRecipes() {
        GTValues.RA.stdBuilder()
            .itemInputs(GTUtility.getIntegratedCircuit(14))
            .itemOutputs(
                setStackSize(MinecraftList.Raw_Cod.copy(), 1),
                setStackSize(MinecraftList.Raw_Salmon.copy(), 1),
                setStackSize(MinecraftList.Clownfish.copy(), 1),
                setStackSize(MinecraftList.Pufferfish.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Anchovy.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Bass.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Calamari.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Carp.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Catfish.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Charr.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Clam.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Crab.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Crayfish.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Eel.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Frog.copy(), 1),
                setStackSize(PamsHarvestCraftList.Green_Heart_Fish.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Grouper.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Herring.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Jellyfish.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Mudfish.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Octopus.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Perch.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Scallop.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Shrimp.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Snail.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Snapper.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Tilapia.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Trout.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Tuna.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Turtle.copy(), 1),
                setStackSize(PamsHarvestCraftList.Raw_Walleye.copy(), 1))
            .eut(15)
            .duration(10 * SECONDS)
            .addTo(ZhuHaiFisheryRecipes);

        GTValues.RA.stdBuilder()
            .itemInputs(GTUtility.getIntegratedCircuit(15))
            .itemOutputs(
                setStackSize(MinecraftList.Leather_Boots.copy(), 1),
                setStackSize(MinecraftList.Leather.copy(), 1),
                setStackSize(MinecraftList.Bone.copy(), 1),
                setStackSize(MinecraftList.Water_Bottle.copy(), 1),
                setStackSize(MinecraftList.String.copy(), 1),
                setStackSize(MinecraftList.Fishing_Rod.copy(), 1),
                setStackSize(MinecraftList.Bowl.copy(), 1),
                setStackSize(MinecraftList.Stick.copy(), 1),
                setStackSize(MinecraftList.Ink_Sac.copy(), 10),
                setStackSize(MinecraftList.Tripwire_Hook.copy(), 1),
                setStackSize(MinecraftList.Rotten_Flesh.copy(), 1),
                setStackSize(PamsHarvestCraftList.Seaweed.copy(), 1))
            .eut(15)
            .duration(10 * SECONDS)
            .addTo(ZhuHaiFisheryRecipes);

        GTValues.RA.stdBuilder()
            .itemInputs(GTUtility.getIntegratedCircuit(16))
            .itemOutputs(
                setStackSize(MinecraftList.Lily_Pad.copy(), 1),
                setStackSize(MinecraftList.Name_Tag.copy(), 1),
                setStackSize(MinecraftList.Saddle.copy(), 1),
                setStackSize(MinecraftList.Bow.copy(), 1),
                setStackSize(MinecraftList.Fishing_Rod.copy(), 1),
                setStackSize(MinecraftList.Book.copy(), 1))
            .eut(15)
            .duration(10 * SECONDS)
            .addTo(ZhuHaiFisheryRecipes);
    }
}
