package Recipes.ChaosRecipes;

import static Recipes.ChaosRecipes.ChaosRecipeMap.XtremeCraftingRecipes;
import static gregtech.api.enums.Mods.CompactKineticGenerators;
import static gregtech.api.enums.Mods.IndustrialCraft2;
import static gregtech.api.enums.TierEU.RECIPE_LV;
import static gregtech.api.util.GTModHandler.getModItem;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;
import static util.Utils.getMaterialInput;
import static util.Utils.setStackSize;

import EnumList.EnumFluidList.MoltenList;
import EnumList.EnumItemList.EnumGTList.CircuitList;
import EnumList.EnumItemList.EnumGTList.GTBlockList;
import EnumList.EnumItemList.EnumGTList.GTItemList;
import EnumList.EnumItemList.EnumGTList.HatchList;
import EnumList.EnumItemList.EnumMaterialList.BlockList;
import EnumList.EnumItemList.EnumMaterialList.PlateList;
import EnumList.EnumItemList.EnumMaterialList.SuperdensePlateList;
import EnumList.EnumItemList.EnumMiscList.SingularityList;
import EnumList.EnumItemList.EnumModList.AE2FluidCraftingList;
import EnumList.EnumItemList.EnumModList.Appliedenergistics2List;
import EnumList.EnumItemList.EnumModList.AvaritiaList;
import EnumList.EnumItemList.EnumModList.BotaniaList;
import EnumList.EnumItemList.EnumModList.DraconicEvolutionList;
import EnumList.EnumItemList.EnumModList.ForbiddenMagicList;
import EnumList.EnumItemList.EnumModList.MinecraftList;
import EnumList.EnumItemList.EnumModList.NewHorizonsCoreModList;
import EnumList.EnumItemList.EnumOreProductList.GemList;
import EnumList.EnumItemList.EnumOreProductList.IngotList;
import gregtech.api.enums.GTValues;
import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.util.GTUtility;

public class ChaosXtremeCraftingRecipes {

    public static void addChaosXtremeCraftingRecipes() {
        // Mana Tablet
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BotaniaList.Black_Hole_Talisman.copy(), 1),
                setStackSize(BotaniaList.Block_of_Mana_Diamond.copy(), 8),
                setStackSize(BotaniaList.Charm_of_the_Diva.copy(), 1),
                setStackSize(BotaniaList.Mana_Pearl.copy(), 4),
                setStackSize(BotaniaList.Mana_Tablet.copy(), 8),
                setStackSize(BotaniaList.Rune_of_Air.copy(), 1),
                setStackSize(BotaniaList.Rune_of_Autumn.copy(), 1),
                setStackSize(BotaniaList.Rune_of_Earth.copy(), 1),
                setStackSize(BotaniaList.Rune_of_Fire.copy(), 1),
                setStackSize(BotaniaList.Rune_of_Spring.copy(), 1),
                setStackSize(BotaniaList.Rune_of_Summer.copy(), 1),
                setStackSize(BotaniaList.Rune_of_Water.copy(), 1),
                setStackSize(BotaniaList.Rune_of_Winter.copy(), 1),
                setStackSize(BotaniaList.Shard_of_Laputa_I.copy(), 2),
                setStackSize(BotaniaList.Shimmerrock.copy(), 16))
            .fluidInputs(
                GTUtility.copyAmount(144 * 8, MoltenList.Molten_Infinity),
                GTUtility.copyAmount(144 * 4, MoltenList.Molten_Gaia_Spirit),
                GTUtility.copyAmount(144 * (64 * 2 + 52), MoltenList.Molten_Manasteel))
            .itemOutputs(setStackSize(BotaniaList.Mana_Tablet_Creative.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // The Everlasting Guilty Pool
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BotaniaList.Block_of_Mana_Diamond.copy(), 8),
                setStackSize(BotaniaList.Fabulous_Mana_Pool.copy(), 8),
                setStackSize(BotaniaList.Mana_Pearl.copy(), 4),
                setStackSize(BotaniaList.Manastorm_Charge.copy(), 1),
                setStackSize(BotaniaList.Rod_of_the_Unstable_Reservoir.copy(), 1),
                setStackSize(BotaniaList.Rune_of_Air.copy(), 1),
                setStackSize(BotaniaList.Rune_of_Autumn.copy(), 1),
                setStackSize(BotaniaList.Rune_of_Earth.copy(), 1),
                setStackSize(BotaniaList.Rune_of_Fire.copy(), 1),
                setStackSize(BotaniaList.Rune_of_Spring.copy(), 1),
                setStackSize(BotaniaList.Rune_of_Summer.copy(), 1),
                setStackSize(BotaniaList.Rune_of_Water.copy(), 1),
                setStackSize(BotaniaList.Rune_of_Winter.copy(), 1),
                setStackSize(BotaniaList.Shard_of_Laputa_I.copy(), 2),
                setStackSize(BotaniaList.Shimmerrock.copy(), 16))
            .fluidInputs(
                GTUtility.copyAmount(144 * 8, MoltenList.Molten_Infinity),
                GTUtility.copyAmount(144 * 4, MoltenList.Molten_Gaia_Spirit),
                GTUtility.copyAmount(144 * (64 * 2 + 52), MoltenList.Molten_Manasteel))
            .itemOutputs(setStackSize(BotaniaList.The_Everlasting_Guilty_Pool.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Infinity Ingot
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(IngotList.Crystal_Matrix_Ingot.copy(), 10),
                setStackSize(IngotList.Infinity_Catalyst_Ingot.copy(), 11))
            .fluidInputs(GTUtility.copyAmount(144 * 24, MoltenList.Molten_Cosmic_Neutronium))
            .itemOutputs(setStackSize(IngotList.Infinity_Ingot.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Endest Pearl
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(MinecraftList.End_Stone.copy(), 24),
                setStackSize(MinecraftList.Ender_Pearl.copy(), 32),
                setStackSize(MinecraftList.Nether_Star.copy(), 1))
            .fluidInputs(GTUtility.copyAmount(144 * 4, MoltenList.Molten_Cosmic_Neutronium))
            .itemOutputs(setStackSize(AvaritiaList.Endest_Pearl.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Matter Cluster Decompressor
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BlockList.Block_of_Emerald.copy(), 6),
                setStackSize(AvaritiaList.Crystal_Matrix_Ingot.copy(), 6),
                setStackSize(MinecraftList.Hopper.copy(), 3))
            .fluidInputs(GTUtility.copyAmount(144 * (64 * 2 + 9), MoltenList.Molten_Iron_GregTech))
            .itemOutputs(setStackSize(AvaritiaList.Matter_Cluster_Decompressor.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Infinitato
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BotaniaList.Tiny_Potato.copy(), 64 + 9),
                setStackSize(MinecraftList.Diamond.copy(), 7),
                setStackSize(IngotList.Infinity_Catalyst_Ingot.copy(), 1))
            .itemOutputs(setStackSize(AvaritiaList.Infinitato.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // ME Fluid Infinity Water Storage Cell
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(AE2FluidCraftingList.ME_Advanced_Fluid_Storage_Housing.copy(), 1),
                setStackSize(GTItemList.Field_Generator_UV.copy(), 4),
                setStackSize(HatchList.Reservoir_Hatch.copy(), 4),
                setStackSize(IngotList.Infinity_Catalyst_Ingot.copy(), 4),
                setStackSize(SingularityList.Water_Singularity.copy(), 24),
                setStackSize(SuperdensePlateList.Superdense_Callisto_Ice_Plate.copy(), 4),
                setStackSize(SuperdensePlateList.Superdense_Ceruclase_Plate.copy(), 4),
                setStackSize(SuperdensePlateList.Superdense_Enriched_Holmium_Plate.copy(), 4),
                setStackSize(SuperdensePlateList.Superdense_Ledox_Plate.copy(), 4),
                setStackSize(SuperdensePlateList.Superdense_Osmiridium_Plate.copy(), 4),
                setStackSize(SuperdensePlateList.Superdense_Osmium_Plate.copy(), 4))
            .fluidInputs(GTUtility.copyAmount(144 * (64 + 8), MoltenList.Molten_Cosmic_Neutronium))
            .itemOutputs(setStackSize(AE2FluidCraftingList.ME_Fluid_Infinity_Water_Storage_Cell.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // ME Fluid Quantum Storage Cell
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 4),
                setStackSize(AE2FluidCraftingList.ME_Advanced_Fluid_Storage_Housing.copy(), 1),
                setStackSize(AE2FluidCraftingList.ME_Fluid_Storage_Component_16384k.copy(), 8)

            )
            .fluidInputs(
                GTUtility.copyAmount(144 * 36, MoltenList.Molten_Cosmic_Neutronium),
                GTUtility.copyAmount(144 * (64 + 8), MoltenList.Molten_Neutronium))
            .itemOutputs(setStackSize(AE2FluidCraftingList.ME_Fluid_Quantum_Storage_Cell.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Infinity Booster Card
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(Appliedenergistics2List.Wireless_Booster.copy(), 45),
                setStackSize(IngotList.Infinity_Catalyst_Ingot.copy(), 4))
            .fluidInputs(
                GTUtility.copyAmount(144 * 16, MoltenList.Molten_Cosmic_Neutronium),
                GTUtility.copyAmount(144 * 16, MoltenList.Molten_Infinity))
            .itemOutputs(setStackSize(AE2FluidCraftingList.Infinity_Booster_Card.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Quantum ME Storage Cell
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 4),
                setStackSize(Appliedenergistics2List.ME_Advanced_Storage_Housing.copy(), 1),
                setStackSize(Appliedenergistics2List.ME_Storage_Component_16384k.copy(), 8))
            .fluidInputs(
                GTUtility.copyAmount(144 * 36, MoltenList.Molten_Cosmic_Neutronium),
                GTUtility.copyAmount(144 * (64 + 8), MoltenList.Molten_Neutronium))
            .itemOutputs(setStackSize(Appliedenergistics2List.Quantum_ME_Storage_Cell.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Singularity Crafting Storage
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(Appliedenergistics2List.Crafting_Unit.copy(), 4),
                setStackSize(Appliedenergistics2List.Digital_Singularity_ME_Storage_Cell.copy(), 1),
                setStackSize(Appliedenergistics2List.Neutronium_Energy_Cell.copy(), 4),
                setStackSize(CircuitList.Pico_Circuit.copy(), 8),
                setStackSize(DraconicEvolutionList.Reactor_Stabilizer.copy(), 8),
                setStackSize(GTItemList.Field_Generator_UIV.copy(), 12),
                setStackSize(GTItemList.Transcendent_Metal_Nanites.copy(), 4))
            .fluidInputs(
                GTUtility.copyAmount(144 * 24, MoltenList.Molten_Infinity),
                GTUtility.copyAmount(144 * 14, MoltenList.Molten_SpaceTime))
            .itemOutputs(setStackSize(Appliedenergistics2List.Singularity_Crafting_Storage.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Neutronium Energy Cell
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(Appliedenergistics2List.Dense_Energy_Cell.copy(), 36),
                setStackSize(NewHorizonsCoreModList.Item_Processor_Tier_IV.copy(), 12))
            .fluidInputs(
                GTUtility.copyAmount(144 * 9, MoltenList.Molten_Cosmic_Neutronium),
                GTUtility.copyAmount(144 * 32, MoltenList.Molten_Infinity))
            .itemOutputs(setStackSize(Appliedenergistics2List.Neutronium_Energy_Cell.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Infinity Chest
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(Appliedenergistics2List.ME_Storage_Component_16384k.copy(), 10),
                setStackSize(AvaritiaList.Diamond_Lattice.copy(), 36),
                setStackSize(IngotList.Infinity_Catalyst_Ingot.copy(), 2),
                setStackSize(GTBlockList.Quantum_Chest_V.copy(), 18),
                setStackSize(SingularityList.Eternal_Singularity.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * (64 + 8), MoltenList.Molten_Cosmic_Neutronium),
                GTUtility.copyAmount(144 * 40, MoltenList.Molten_Infinity))
            .itemOutputs(setStackSize(AvaritiaList.Infinity_Chest.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Asgardandelion
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(AvaritiaList.Infinitato.copy(), 1),
                setStackSize(BotaniaList.Bifrost_Pane.copy(), 14),
                setStackSize(BotaniaList.Black_Lotus.copy(), 1),
                setStackSize(BotaniaList.Detector_Luminizer.copy(), 1),
                setStackSize(BotaniaList.Master_Corporea_Spark.copy(), 1),
                setStackSize(ForbiddenMagicList.Dreamwood_Rod.copy(), 1),
                setStackSize(ForbiddenMagicList.Elementium_Cap.copy(), 1),
                setStackSize(ForbiddenMagicList.Livingwood_Rod.copy(), 1),
                setStackSize(ForbiddenMagicList.Manasteel_Cap.copy(), 1),
                setStackSize(ForbiddenMagicList.Terrasteel_Cap.copy(), 1),
                setStackSize(GemList.Exquisite_Dragonstone.copy(), 1),
                setStackSize(GemList.Exquisite_Mana_Diamond.copy(), 1),
                setStackSize(PlateList.Livingrock_Plate.copy(), 1),
                setStackSize(PlateList.Livingwood_Plate.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144, MoltenList.Molten_Terrasteel),
                GTUtility.copyAmount(144 * 20, MoltenList.Molten_Cosmic_Neutronium),
                GTUtility.copyAmount(144 * 5, MoltenList.Molten_Infinity))
            .itemOutputs(setStackSize(BotaniaList.Asgardandelion.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Low Kinetic Wind Generator
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 2),
                getModItem(IndustrialCraft2.ID, "blockKineticGenerator", 4L),
                setStackSize(GTBlockList.Machine_Hull_EV.copy(), 1),
                setStackSize(GTItemList.Electric_Motor_EV.copy(), 1),
                setStackSize(GTItemList.Electric_Motor_EV.copy(), 1)
                )
            .fluidInputs(
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Desh),
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Tungsten),
                GTUtility.copyAmount(144 * 26, MoltenList.Molten_Tungstensteel)
            )
            .itemOutputs(
                getModItem(CompactKineticGenerators.ID, "BlockCkg", 1L)
            )
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Medium Kinetic Wind Generator
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 2),
                getModItem(CompactKineticGenerators.ID, "BlockCkg", 4L),
                setStackSize(GTBlockList.Machine_Hull_IV.copy(), 1),
                setStackSize(GTItemList.Electric_Motor_IV.copy(), 1),
                setStackSize(GTItemList.Electric_Motor_IV.copy(), 1)
                )
            .fluidInputs(
                GTUtility.copyAmount(144 * 4, MoltenList.Molten_HSS_G),
                GTUtility.copyAmount(144 * 26, MoltenList.Molten_Iridium),
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Oriharukon)
            )
            .itemOutputs(
                getModItem(CompactKineticGenerators.ID, "BlockCkg", 1L, 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // High Kinetic Wind Generator
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 2),
                getModItem(CompactKineticGenerators.ID, "BlockCkg", 4L, 1),
                setStackSize(GTBlockList.Machine_Hull_LuV.copy(), 1),
                setStackSize(GTItemList.Electric_Motor_LuV.copy(), 1),
                setStackSize(GTItemList.Electric_Motor_LuV.copy(), 1),
                setStackSize(NewHorizonsCoreModList.Iridium_Alloy_Item_Casing.copy(), 4)
                )
            .fluidInputs(
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Draconium),
                GTUtility.copyAmount(144 * 24, MoltenList.Molten_Naquadah),
                GTUtility.copyAmount(144 * 4, MoltenList.Molten_Vanadium_Gallium)
            )
            .itemOutputs(
                getModItem(CompactKineticGenerators.ID, "BlockCkg", 1L, 2))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Extreme Kinetic Wind Generator
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 2),
                getModItem(CompactKineticGenerators.ID, "BlockCkg", 4L, 2),
                setStackSize(GTBlockList.Machine_Hull_ZPM.copy(), 1),
                setStackSize(GTItemList.Electric_Motor_ZPM.copy(), 1),
                setStackSize(GTItemList.Electric_Motor_ZPM.copy(), 1)
                )
            .fluidInputs(
                GTUtility.copyAmount(144 * 8, MoltenList.Molten_Duranium),
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Fluxed_Electrum),
                GTUtility.copyAmount(144 * 26, MoltenList.Molten_Neutronium)
            )
            .itemOutputs(
                getModItem(CompactKineticGenerators.ID, "BlockCkg", 1L, 3))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        //
        GTValues.RA.stdBuilder()
            .itemInputs()
            .fluidInputs(
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, )
            )
            .itemOutputs()
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        //
        GTValues.RA.stdBuilder()
            .itemInputs()
            .fluidInputs(
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, )
            )
            .itemOutputs()
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        //
        GTValues.RA.stdBuilder()
            .itemInputs()
            .fluidInputs(
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, )
            )
            .itemOutputs()
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        //
        GTValues.RA.stdBuilder()
            .itemInputs()
            .fluidInputs(
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, )
            )
            .itemOutputs()
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        //
        GTValues.RA.stdBuilder()
            .itemInputs()
            .fluidInputs(
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, )
            )
            .itemOutputs()
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        //
        GTValues.RA.stdBuilder()
            .itemInputs()
            .fluidInputs(
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, )
            )
            .itemOutputs()
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        //
        GTValues.RA.stdBuilder()
            .itemInputs()
            .fluidInputs(
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, )
            )
            .itemOutputs()
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        //
        GTValues.RA.stdBuilder()
            .itemInputs()
            .fluidInputs(
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, )
            )
            .itemOutputs()
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        //
        GTValues.RA.stdBuilder()
            .itemInputs()
            .fluidInputs(
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, )
            )
            .itemOutputs()
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        //
        GTValues.RA.stdBuilder()
            .itemInputs()
            .fluidInputs(
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, )
            )
            .itemOutputs()
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        //
        GTValues.RA.stdBuilder()
            .itemInputs()
            .fluidInputs(
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, )
            )
            .itemOutputs()
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        //
        GTValues.RA.stdBuilder()
            .itemInputs()
            .fluidInputs(
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, )
            )
            .itemOutputs()
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        //
        GTValues.RA.stdBuilder()
            .itemInputs()
            .fluidInputs(
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, )
            )
            .itemOutputs()
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        //
        GTValues.RA.stdBuilder()
            .itemInputs()
            .fluidInputs(
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, )
            )
            .itemOutputs()
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        //
        GTValues.RA.stdBuilder()
            .itemInputs()
            .fluidInputs(
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, )
            )
            .itemOutputs()
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        //
        GTValues.RA.stdBuilder()
            .itemInputs()
            .fluidInputs(
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, ),
                GTUtility.copyAmount(, )
            )
            .itemOutputs()
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);
    }
}
