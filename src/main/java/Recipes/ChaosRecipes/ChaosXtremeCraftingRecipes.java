package Recipes.ChaosRecipes;

import static Recipes.ChaosRecipes.ChaosRecipeMap.XtremeCraftingRecipes;
import static gregtech.api.enums.Mods.CompactKineticGenerators;
import static gregtech.api.enums.Mods.Gendustry;
import static gregtech.api.enums.Mods.IndustrialCraft2;
import static gregtech.api.enums.Mods.Railcraft;
import static gregtech.api.enums.Mods.SGCraft;
import static gregtech.api.enums.Mods.StevesCarts2;
import static gregtech.api.enums.Mods.Thaumcraft;
import static gregtech.api.enums.TierEU.RECIPE_LV;
import static gregtech.api.util.GTModHandler.getModItem;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;
import static util.Utils.getMaterialInput;
import static util.Utils.setStackSize;

import EnumList.EnumFluidList.MoltenList;
import EnumList.EnumItemList.EnumBiologyList.CombList;
import EnumList.EnumItemList.EnumGTList.BatteryList;
import EnumList.EnumItemList.EnumGTList.CircuitList;
import EnumList.EnumItemList.EnumGTList.GTBlockList;
import EnumList.EnumItemList.EnumGTList.GTItemList;
import EnumList.EnumItemList.EnumGTList.HatchList;
import EnumList.EnumItemList.EnumGTList.MachineList;
import EnumList.EnumItemList.EnumGTList.MultiMachineCasingList;
import EnumList.EnumItemList.EnumGTList.MultiMachineControllerList;
import EnumList.EnumItemList.EnumGTList.ToolList;
import EnumList.EnumItemList.EnumGTList.WireList;
import EnumList.EnumItemList.EnumMaterialList.BlockList;
import EnumList.EnumItemList.EnumMaterialList.CasingList;
import EnumList.EnumItemList.EnumMaterialList.DensePlateList;
import EnumList.EnumItemList.EnumMaterialList.MiscPlateList;
import EnumList.EnumItemList.EnumMaterialList.PlateList;
import EnumList.EnumItemList.EnumMaterialList.RotorList;
import EnumList.EnumItemList.EnumMaterialList.SuperdensePlateList;
import EnumList.EnumItemList.EnumMiscList.SingularityList;
import EnumList.EnumItemList.EnumModList.AE2FluidCraftingList;
import EnumList.EnumItemList.EnumModList.AmunRaList;
import EnumList.EnumItemList.EnumModList.Appliedenergistics2List;
import EnumList.EnumItemList.EnumModList.AvaritiaList;
import EnumList.EnumItemList.EnumModList.BloodMagicList;
import EnumList.EnumItemList.EnumModList.BotaniaList;
import EnumList.EnumItemList.EnumModList.BuildCraftList;
import EnumList.EnumItemList.EnumModList.DraconicEvolutionList;
import EnumList.EnumItemList.EnumModList.EnderIOList;
import EnumList.EnumItemList.EnumModList.EtFuturumRequiemList;
import EnumList.EnumItemList.EnumModList.ExtraBeesList;
import EnumList.EnumItemList.EnumModList.ForbiddenMagicList;
import EnumList.EnumItemList.EnumModList.ForestryList;
import EnumList.EnumItemList.EnumModList.GTNHIntergalacticList;
import EnumList.EnumItemList.EnumModList.GalacticraftList;
import EnumList.EnumItemList.EnumModList.HardcoreEnderExpansionList;
import EnumList.EnumItemList.EnumModList.MinecraftList;
import EnumList.EnumItemList.EnumModList.NewHorizonsCoreModList;
import EnumList.EnumItemList.EnumModList.OpenBlocksList;
import EnumList.EnumItemList.EnumModList.OpenComputersList;
import EnumList.EnumItemList.EnumModList.ProjectList;
import EnumList.EnumItemList.EnumModList.TaintedMagicList;
import EnumList.EnumItemList.EnumModList.TecTechList;
import EnumList.EnumItemList.EnumModList.ThaumcraftList;
import EnumList.EnumItemList.EnumModList.ThaumicBasesList;
import EnumList.EnumItemList.EnumModList.ThaumicEnergisticsList;
import EnumList.EnumItemList.EnumModList.ThaumicTinkererList;
import EnumList.EnumItemList.EnumOreProductList.GemList;
import EnumList.EnumItemList.EnumOreProductList.IngotList;
import gregtech.api.enums.GTValues;
import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.util.GTUtility;
import util.ItemUtils;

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
                setStackSize(GTItemList.Electric_Motor_EV.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Desh),
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Tungsten),
                GTUtility.copyAmount(144 * 26, MoltenList.Molten_Tungstensteel))
            .itemOutputs(getModItem(CompactKineticGenerators.ID, "BlockCkg", 1L))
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
                setStackSize(GTItemList.Electric_Motor_IV.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 4, MoltenList.Molten_HSS_G),
                GTUtility.copyAmount(144 * 26, MoltenList.Molten_Iridium),
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Oriharukon))
            .itemOutputs(getModItem(CompactKineticGenerators.ID, "BlockCkg", 1L, 1))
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
                setStackSize(NewHorizonsCoreModList.Iridium_Alloy_Item_Casing.copy(), 4))
            .fluidInputs(
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Draconium),
                GTUtility.copyAmount(144 * 24, MoltenList.Molten_Naquadah),
                GTUtility.copyAmount(144 * 4, MoltenList.Molten_Vanadium_Gallium))
            .itemOutputs(getModItem(CompactKineticGenerators.ID, "BlockCkg", 1L, 2))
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
                setStackSize(GTItemList.Electric_Motor_ZPM.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 8, MoltenList.Molten_Duranium),
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Fluxed_Electrum),
                GTUtility.copyAmount(144 * 26, MoltenList.Molten_Neutronium))
            .itemOutputs(getModItem(CompactKineticGenerators.ID, "BlockCkg", 1L, 3))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Low Kinetic Water Generator
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 2),
                getModItem(IndustrialCraft2.ID, "blockKineticGenerator", 4L, 4),
                setStackSize(GTBlockList.Machine_Hull_EV.copy(), 1),
                setStackSize(GTItemList.Electric_Pump_EV.copy(), 1),
                setStackSize(GTItemList.Electric_Pump_EV.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Desh),
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Tungsten),
                GTUtility.copyAmount(144 * 26, MoltenList.Molten_Tungstensteel))
            .itemOutputs(getModItem(CompactKineticGenerators.ID, "BlockCkg", 1L, 4))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Medium Kinetic Water Generator
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 2),
                getModItem(CompactKineticGenerators.ID, "BlockCkg", 4L, 4),
                setStackSize(GTBlockList.Machine_Hull_IV.copy(), 1),
                setStackSize(GTItemList.Electric_Pump_IV.copy(), 1),
                setStackSize(GTItemList.Electric_Pump_IV.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 4, MoltenList.Molten_HSS_G),
                GTUtility.copyAmount(144 * 26, MoltenList.Molten_Iridium),
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Oriharukon))
            .itemOutputs(getModItem(CompactKineticGenerators.ID, "BlockCkg", 1L, 5))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // High Kinetic Water Generator
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 2),
                getModItem(CompactKineticGenerators.ID, "BlockCkg", 4L, 5),
                setStackSize(GTBlockList.Machine_Hull_LuV.copy(), 1),
                setStackSize(GTItemList.Electric_Pump_LuV.copy(), 1),
                setStackSize(GTItemList.Electric_Pump_LuV.copy(), 1),
                setStackSize(NewHorizonsCoreModList.Iridium_Alloy_Item_Casing.copy(), 4))
            .fluidInputs(
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Draconium),
                GTUtility.copyAmount(144 * 24, MoltenList.Molten_Naquadah),
                GTUtility.copyAmount(144 * 4, MoltenList.Molten_Vanadium_Gallium))
            .itemOutputs(getModItem(CompactKineticGenerators.ID, "BlockCkg", 1L, 6))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Extreme Kinetic Water Generator
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 2),
                getModItem(CompactKineticGenerators.ID, "BlockCkg", 4L, 6),
                setStackSize(GTBlockList.Machine_Hull_ZPM.copy(), 1),
                setStackSize(GTItemList.Electric_Pump_ZPM.copy(), 1),
                setStackSize(GTItemList.Electric_Pump_ZPM.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 8, MoltenList.Molten_Duranium),
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Fluxed_Electrum),
                GTUtility.copyAmount(144 * 26, MoltenList.Molten_Neutronium))
            .itemOutputs(getModItem(CompactKineticGenerators.ID, "BlockCkg", 1L, 7))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Low Kinetic Generator
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 2),
                getModItem(IndustrialCraft2.ID, "blockGenerator", 1L, 9),
                setStackSize(BatteryList.Small_Sunnarium_Battery_Empty.copy(), 1),
                setStackSize(GTBlockList.Machine_Hull_EV.copy(), 1),
                setStackSize(GTItemList.Electric_Motor_EV.copy(), 1),
                setStackSize(GTItemList.Electric_Motor_EV.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Desh),
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Tungsten),
                GTUtility.copyAmount(144 * 62, MoltenList.Molten_Tungstensteel))
            .itemOutputs(getModItem(CompactKineticGenerators.ID, "BlockCkg", 1L, 8))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Medium Kinetic Generator
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 2),
                getModItem(CompactKineticGenerators.ID, "BlockCkg", 1L, 8),
                setStackSize(BatteryList.Medium_Sunnarium_Battery_Empty.copy(), 1),
                setStackSize(GTBlockList.Machine_Hull_IV.copy(), 1),
                setStackSize(GTItemList.Electric_Motor_IV.copy(), 1),
                setStackSize(GTItemList.Electric_Motor_IV.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 4, MoltenList.Molten_HSS_G),
                GTUtility.copyAmount(144 * 44, MoltenList.Molten_Iridium),
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Oriharukon),
                GTUtility.copyAmount(144 * 18, MoltenList.Molten_Tungstensteel))
            .itemOutputs(getModItem(CompactKineticGenerators.ID, "BlockCkg", 1L, 9))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // High Kinetic Generator
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 2),
                getModItem(CompactKineticGenerators.ID, "BlockCkg", 1L, 9),
                setStackSize(BatteryList.Large_Sunnarium_Battery_Empty.copy(), 1),
                setStackSize(GTBlockList.Machine_Hull_LuV.copy(), 1),
                setStackSize(GTItemList.Electric_Motor_LuV.copy(), 1),
                setStackSize(GTItemList.Electric_Motor_LuV.copy(), 1),
                setStackSize(RotorList.Osmium_Rotor.copy(), 4))
            .fluidInputs(
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Draconium),
                GTUtility.copyAmount(144 * 18, MoltenList.Molten_Iridium),
                GTUtility.copyAmount(144 * 24, MoltenList.Molten_Naquadah),
                GTUtility.copyAmount(144 * 4, MoltenList.Molten_Vanadium_Gallium))
            .itemOutputs(getModItem(CompactKineticGenerators.ID, "BlockCkg", 1L, 10))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Extreme Kinetic Generator
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 2),
                getModItem(CompactKineticGenerators.ID, "BlockCkg", 1L, 10),
                setStackSize(BatteryList.Medium_Naquadria_Battery_Empty.copy(), 1),
                setStackSize(GTBlockList.Machine_Hull_ZPM.copy(), 1),
                setStackSize(GTItemList.Electric_Motor_ZPM.copy(), 1),
                setStackSize(GTItemList.Electric_Motor_ZPM.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 8, MoltenList.Molten_Duranium),
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Fluxed_Electrum),
                GTUtility.copyAmount(144 * 18, MoltenList.Molten_Iridium),
                GTUtility.copyAmount(144 * 44, MoltenList.Molten_Neutronium))
            .itemOutputs(getModItem(CompactKineticGenerators.ID, "BlockCkg", 1L, 11))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Magical Memory (Creative)
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 6),
                setStackSize(AvaritiaList.Extremely_Primordial_Pearl.copy(), 1),
                setStackSize(CircuitList.Piko_Power_IC_Chip.copy(), 10),
                setStackSize(OpenComputersList.Accelerated_Processing_Unit_APU_Tier3.copy(), 2),
                setStackSize(OpenComputersList.Memory_Tier35.copy(), 24),
                setStackSize(ThaumcraftList.Salis_Mundus.copy(), 4))
            .fluidInputs(
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Infinity),
                GTUtility.copyAmount(144 * 25, MoltenList.Molten_Neutronium),
                GTUtility.copyAmount(144 * 14, MoltenList.Molten_Fluxed_Electrum))
            .itemOutputs(setStackSize(OpenComputersList.Magical_Memory_Creative.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Charm of Dislocation
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(CircuitList.Ultra_High_Power_IC_Chip.copy(), 4),
                setStackSize(DraconicEvolutionList.Draconic_Core.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * (64 * 2 + 61), MoltenList.Molten_Draconium),
                GTUtility.copyAmount(144 * 4, MoltenList.Molten_Europium),
                GTUtility.copyAmount(144 * (64 * 2 + 34), MoltenList.Molten_Naquadah_Alloy))
            .itemOutputs(setStackSize(DraconicEvolutionList.Charm_of_Dislocation.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Enhanced Charm of Dislocation
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Awakened_Core.copy(), 4),
                setStackSize(DraconicEvolutionList.Charm_of_Dislocation.copy(), 5),
                setStackSize(GTItemList.Emitter_UV.copy(), 4),
                setStackSize(GTItemList.Field_Generator_UV.copy(), 2),
                setStackSize(GTItemList.Sensor_UV.copy(), 2))
            .fluidInputs(
                GTUtility.copyAmount(144 * 18, MoltenList.Molten_Americium),
                GTUtility.copyAmount(144 * 54, MoltenList.Molten_Awakened_Draconium),
                GTUtility.copyAmount(144 * (64 * 4 + 32), MoltenList.Molten_Draconium),
                GTUtility.copyAmount(144 * 32, MoltenList.Molten_Infinity))
            .itemOutputs(setStackSize(DraconicEvolutionList.Enhanced_Charm_of_Dislocation.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Wyvern Flux Capacitor
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Energy_Core.copy(), 4),
                setStackSize(WireList.Superconductor_UHV_Wire_2x.copy(), 8))
            .fluidInputs(GTUtility.copyAmount(144 * 12, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Wyvern_Flux_Capacitor.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Sword of the Wyvern
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BloodMagicList.Bound_Blade.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Energy_Core.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 15, MoltenList.Molten_Draconium),
                GTUtility.copyAmount(144 * 4, MoltenList.Molten_Neutronium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Sword_of_the_Wyvern.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Pickaxe of the Wyvern
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BloodMagicList.Bound_Pickaxe.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Energy_Core.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 16, MoltenList.Molten_Draconium),
                GTUtility.copyAmount(144 * 7, MoltenList.Molten_Neutronium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Pickaxe_of_the_Wyvern.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Shovel of the Wyvern
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BloodMagicList.Bound_Shovel.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 2),
                setStackSize(DraconicEvolutionList.Wyvern_Energy_Core.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 7, MoltenList.Molten_Draconium),
                GTUtility.copyAmount(144 * 6, MoltenList.Molten_Neutronium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Shovel_of_the_Wyvern.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Bow of the Wyvern
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BloodMagicList.Bound_Bow.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 2),
                setStackSize(DraconicEvolutionList.Wyvern_Energy_Core.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 8, MoltenList.Molten_Draconium),
                GTUtility.copyAmount(144 * 6, MoltenList.Molten_Neutronium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Bow_of_the_Wyvern.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Wyvern Helm
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BloodMagicList.Sanguine_Helmet.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 2),
                setStackSize(DraconicEvolutionList.Wyvern_Energy_Core.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 16, MoltenList.Molten_Draconium),
                GTUtility.copyAmount(144 * 15, MoltenList.Molten_Neutronium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Wyvern_Helm.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Wyvern Chestplate
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BloodMagicList.Sanguine_Robes.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 2),
                setStackSize(DraconicEvolutionList.Wyvern_Energy_Core.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 21, MoltenList.Molten_Draconium),
                GTUtility.copyAmount(144 * 31, MoltenList.Molten_Neutronium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Wyvern_Chestplate.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Wyvern Leggings
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BloodMagicList.Sanguine_Leggings.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 2),
                setStackSize(DraconicEvolutionList.Wyvern_Energy_Core.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 16, MoltenList.Molten_Draconium),
                GTUtility.copyAmount(144 * 43, MoltenList.Molten_Neutronium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Wyvern_Leggings.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Wyvern Boots
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BloodMagicList.Sanguine_Boots.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 2),
                setStackSize(DraconicEvolutionList.Wyvern_Energy_Core.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 8, MoltenList.Molten_Draconium),
                GTUtility.copyAmount(144 * 30, MoltenList.Molten_Neutronium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Wyvern_Boots.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Draconic Flux Capacitor
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Awakened_Core.copy(), 1),
                setStackSize(DraconicEvolutionList.Draconic_Energy_Core.copy(), 3),
                setStackSize(DraconicEvolutionList.Wyvern_Flux_Capacitor.copy(), 1),
                setStackSize(NewHorizonsCoreModList.Enriched_Naquadria_Sunnarium_Alloy.copy(), 4),
                setStackSize(WireList.Superconductor_UHV_Wire_4x.copy(), 8))
            .fluidInputs(GTUtility.copyAmount(144 * 12, MoltenList.Molten_Awakened_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Draconic_Flux_Capacitor.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Draconic Sword
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Awakened_Core.copy(), 2),
                setStackSize(DraconicEvolutionList.Draconic_Energy_Core.copy(), 1),
                setStackSize(DraconicEvolutionList.Sword_of_the_Wyvern.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 15, MoltenList.Molten_Awakened_Draconium),
                GTUtility.copyAmount(144 * 4, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Draconic_Sword.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Draconic Pickaxe
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Awakened_Core.copy(), 2),
                setStackSize(DraconicEvolutionList.Draconic_Energy_Core.copy(), 1),
                setStackSize(DraconicEvolutionList.Pickaxe_of_the_Wyvern.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 16, MoltenList.Molten_Awakened_Draconium),
                GTUtility.copyAmount(144 * 7, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Draconic_Pickaxe.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Draconic Shovel
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Awakened_Core.copy(), 2),
                setStackSize(DraconicEvolutionList.Draconic_Energy_Core.copy(), 1),
                setStackSize(DraconicEvolutionList.Shovel_of_the_Wyvern.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 7, MoltenList.Molten_Awakened_Draconium),
                GTUtility.copyAmount(144 * 6, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Draconic_Shovel.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Draconic Bow
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Awakened_Core.copy(), 2),
                setStackSize(DraconicEvolutionList.Bow_of_the_Wyvern.copy(), 1),
                setStackSize(DraconicEvolutionList.Draconic_Energy_Core.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 8, MoltenList.Molten_Awakened_Draconium),
                GTUtility.copyAmount(144 * 6, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Draconic_Bow.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Draconic Helm
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Awakened_Core.copy(), 2),
                setStackSize(DraconicEvolutionList.Draconic_Energy_Core.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Helm.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 16, MoltenList.Molten_Awakened_Draconium),
                GTUtility.copyAmount(144 * 15, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Draconic_Helm.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Draconic Chestplate
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Awakened_Core.copy(), 2),
                setStackSize(DraconicEvolutionList.Draconic_Energy_Core.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Chestplate.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 21, MoltenList.Molten_Awakened_Draconium),
                GTUtility.copyAmount(144 * 31, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Draconic_Chestplate.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Draconic Leggings
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Awakened_Core.copy(), 2),
                setStackSize(DraconicEvolutionList.Draconic_Energy_Core.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Leggings.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 16, MoltenList.Molten_Awakened_Draconium),
                GTUtility.copyAmount(144 * 43, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Draconic_Leggings.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Draconic Boots
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Awakened_Core.copy(), 2),
                setStackSize(DraconicEvolutionList.Draconic_Energy_Core.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Boots.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 8, MoltenList.Molten_Awakened_Draconium),
                GTUtility.copyAmount(144 * 30, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Draconic_Boots.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Draconic Axe
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BloodMagicList.Bound_Axe.copy(), 1),
                setStackSize(DraconicEvolutionList.Awakened_Core.copy(), 2),
                setStackSize(DraconicEvolutionList.Draconic_Energy_Core.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 7, MoltenList.Molten_Awakened_Draconium),
                GTUtility.copyAmount(144 * 6, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Draconic_Axe.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Draconic Hoe
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BloodMagicList.Bound_Sickle.copy(), 1),
                setStackSize(DraconicEvolutionList.Awakened_Core.copy(), 2),
                setStackSize(DraconicEvolutionList.Draconic_Energy_Core.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 12, MoltenList.Molten_Awakened_Draconium),
                GTUtility.copyAmount(144 * 6, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Draconic_Hoe.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Draconic Staff of Power
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Awakened_Core.copy(), 2),
                setStackSize(DraconicEvolutionList.Draconic_Energy_Core.copy(), 1),
                setStackSize(DraconicEvolutionList.Draconic_Pickaxe.copy(), 1),
                setStackSize(DraconicEvolutionList.Draconic_Shovel.copy(), 1),
                setStackSize(DraconicEvolutionList.Draconic_Sword.copy(), 1))
            .fluidInputs(GTUtility.copyAmount(144 * 15, MoltenList.Molten_Awakened_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Draconic_Staff_of_Power.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Energy Infuser
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Draconium_Infused_Obsidian.copy(), 4),
                setStackSize(DraconicEvolutionList.Particle_Generator.copy(), 2),
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 4),
                setStackSize(DraconicEvolutionList.Wyvern_Flux_Capacitor.copy(), 1),
                setStackSize(ToolList.Single_Use_Screwdriver.copy(), 1))
            .fluidInputs(GTUtility.copyAmount(144 * 36, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Energy_Infuser.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Particle Generator
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BlockList.Obsidian.copy(), 8),
                setStackSize(EnderIOList.Vibrant_Crystal.copy(), 6),
                setStackSize(MinecraftList.Blaze_Rod.copy(), 16),
                setStackSize(MinecraftList.Redstone_Comparator.copy(), 1))
            .fluidInputs(setStackSize(DraconicEvolutionList.Particle_Generator.copy(), 1))
            .itemOutputs()
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Awakened Item Dislocator
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Item_Dislocator.copy(), 1),
                setStackSize(EnderIOList.Electromagnet.copy(), 1))
            .fluidInputs(GTUtility.copyAmount(144 * 13, MoltenList.Molten_Neodymium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Awakened_Item_Dislocator.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Reactor Stabilizer Inner Rotor
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 2),
                setStackSize(NewHorizonsCoreModList.Engraved_Energy_Chip.copy(), 15))
            .fluidInputs(GTUtility.copyAmount(144 * 4, MoltenList.Molten_Awakened_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Reactor_Stabilizer_Inner_Rotor.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Reactor Stabilizer Outer Rotor
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Draconic_Core.copy(), 2),
                setStackSize(NewHorizonsCoreModList.Engraved_Diamond_Crystal_Chip.copy(), 15))
            .fluidInputs(GTUtility.copyAmount(144 * 4, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Reactor_Stabilizer_Outer_Rotor.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Reactor Stabilizer Rotor Assembly
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Charged_Draconium_Block.copy(), 1),
                setStackSize(DraconicEvolutionList.Reactor_Stabilizer_Inner_Rotor.copy(), 10),
                setStackSize(DraconicEvolutionList.Reactor_Stabilizer_Outer_Rotor.copy(), 10),
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 1),
                setStackSize(MultiMachineCasingList.Fusion_Coil_Block.copy(), 4))
            .fluidInputs(GTUtility.copyAmount(144 * 7, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Reactor_Stabilizer_Rotor_Assembly.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Reactor Stabilizer Focus Ring
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Reactor_Stabilizer_Inner_Rotor.copy(), 4),
                setStackSize(DraconicEvolutionList.Reactor_Stabilizer_Outer_Rotor.copy(), 4),
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 4),
                setStackSize(GTItemList.Diamond_Lens.copy(), 1),
                setStackSize(GTItemList.Nether_Star_Lens.copy(), 4))
            .fluidInputs(GTUtility.copyAmount(144 * 10, MoltenList.Molten_Rose_Gold))
            .itemOutputs(setStackSize(DraconicEvolutionList.Reactor_Stabilizer_Focus_Ring.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Reactor Stabilizer Frame
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DraconicEvolutionList.Awakened_Core.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 8, MoltenList.Molten_Awakened_Draconium),
                GTUtility.copyAmount(144 * 52, MoltenList.Molten_Black_Plutonium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Reactor_Stabilizer_Frame.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Reactor Stabilizer
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Chaotic_Core.copy(), 2),
                setStackSize(DraconicEvolutionList.Draconic_Flux_Capacitor.copy(), 4),
                setStackSize(DraconicEvolutionList.Reactor_Stabilizer_Focus_Ring.copy(), 1),
                setStackSize(DraconicEvolutionList.Reactor_Stabilizer_Frame.copy(), 1),
                setStackSize(DraconicEvolutionList.Reactor_Stabilizer_Rotor_Assembly.copy(), 1),
                setStackSize(NewHorizonsCoreModList.Engraved_Manyullyn_Crystal_Chip.copy(), 4))
            .fluidInputs(
                GTUtility.copyAmount(144 * 17, MoltenList.Molten_Awakened_Draconium),
                GTUtility.copyAmount(144 * 4, MoltenList.Molten_Black_Plutonium),
                GTUtility.copyAmount(144, MoltenList.Molten_Cosmic_Neutronium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Reactor_Stabilizer.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Draconic Reactor Core
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Chaos_Shard.copy(), 1),
                setStackSize(DraconicEvolutionList.Charged_Draconium_Block.copy(), 8))
            .fluidInputs(
                GTUtility.copyAmount(144 * 52, MoltenList.Molten_Awakened_Draconium),
                GTUtility.copyAmount(144 * (64 + 8), MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Draconic_Reactor_Core.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Resurrection Stone
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Charged_Draconium_Block.copy(), 4),
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 5))
            .fluidInputs(GTUtility.copyAmount(144 * 44, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Resurrection_Stone.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Dislocator Pedestal
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Charm_of_Dislocation.copy(), 1),
                setStackSize(DraconicEvolutionList.Draconium_Infused_Obsidian.copy(), 4),
                setStackSize(MinecraftList.Blaze_Rod.copy(), 2),
                setStackSize(MinecraftList.Smooth_Stone_Slab.copy(), 10),
                setStackSize(MinecraftList.Stone.copy(), 2))
            .itemOutputs(setStackSize(DraconicEvolutionList.Dislocator_Pedestal.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Dislocator Receptacle
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Dislocator_Pedestal.copy(), 1),
                setStackSize(DraconicEvolutionList.Draconic_Core.copy(), 4),
                setStackSize(DraconicEvolutionList.Draconium_Infused_Obsidian.copy(), 4))
            .fluidInputs(
                GTUtility.copyAmount(144 * 12, MoltenList.Molten_Draconium),
                GTUtility.copyAmount(144 * 4, MoltenList.Molten_Silver_GregTech))
            .itemOutputs(setStackSize(DraconicEvolutionList.Dislocator_Receptacle.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Energy Core
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Charged_Draconium_Block.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 4),
                setStackSize(DraconicEvolutionList.Wyvern_Flux_Capacitor.copy(), 4))
            .fluidInputs(GTUtility.copyAmount(144 * 16, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Energy_Core.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Energy Pylon
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Draconic_Core.copy(), 4),
                setStackSize(MinecraftList.Eye_of_Ender.copy(), 4),
                setStackSize(PlateList.Diamond_Plate.copy(), 8),
                setStackSize(PlateList.Emerald_Plate.copy(), 8))
            .fluidInputs(GTUtility.copyAmount(144 * 9, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Energy_Pylon.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Energy Relay
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Draconic_Core.copy(), 1),
                setStackSize(GemList.Exquisite_Diamond.copy(), 4))
            .fluidInputs(GTUtility.copyAmount(144 * 8, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Energy_Relay.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Advanced Energy Relay
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Draconic_Core.copy(), 4),
                setStackSize(DraconicEvolutionList.Energy_Relay.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 2),
                setStackSize(GemList.Exquisite_Ruby.copy(), 4))
            .fluidInputs(GTUtility.copyAmount(144 * 2, MoltenList.Molten_Awakened_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Advanced_Energy_Relay.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Crystal Binder
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Draconic_Core.copy(), 1),
                setStackSize(MinecraftList.Blaze_Rod.copy(), 12),
                setStackSize(PlateList.Diamond_Plate.copy(), 3))
            .fluidInputs(GTUtility.copyAmount(144 * 10, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Crystal_Binder.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Generator
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BatteryList.Small_Battery_Hull.copy(), 2),
                setStackSize(BuildCraftList.Cobblestone_Covered_Kinesis_Pipe.copy(), 2),
                setStackSize(DraconicEvolutionList.Draconic_Core.copy(), 1),
                setStackSize(EtFuturumRequiemList.Blast_Furnace.copy(), 1),
                setStackSize(MinecraftList.Nether_Brick.copy(), 10))
            .fluidInputs(GTUtility.copyAmount(144 * 4, MoltenList.Molten_Steel_GregTech))
            .itemOutputs(setStackSize(DraconicEvolutionList.Generator.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Advanced Player Detector
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Player_Detector.copy(), 1),
                setStackSize(MinecraftList.Compass.copy(), 2),
                setStackSize(MinecraftList.Eye_of_Ender.copy(), 4),
                setStackSize(MinecraftList.Wither_Skeleton_Skull.copy(), 2))
            .fluidInputs(GTUtility.copyAmount(144 * 6, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Advanced_Player_Detector.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Weather Controller
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Draconic_Core.copy(), 2),
                setStackSize(DraconicEvolutionList.Rain_Sensor.copy(), 1),
                setStackSize(ForestryList.Rainmaker.copy(), 1),
                setStackSize(GemList.Exquisite_Emerald.copy(), 1),
                setStackSize(MinecraftList.Blaze_Rod.copy(), 2),
                setStackSize(MinecraftList.Daylight_Detector.copy(), 1),
                setStackSize(OpenBlocksList.Big_Button.copy(), 1))
            .fluidInputs(GTUtility.copyAmount(144 * 11, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Weather_Controller.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Sun Dial
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Awakened_Core.copy(), 2),
                setStackSize(DraconicEvolutionList.Chaos_Shard.copy(), 1),
                setStackSize(DraconicEvolutionList.Dragon_Heart.copy(), 1),
                setStackSize(DraconicEvolutionList.Weather_Controller.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 2),
                setStackSize(MinecraftList.Dragon_Egg.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 13, MoltenList.Molten_Awakened_Draconium),
                GTUtility.copyAmount(144 * 4, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Sun_Dial.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Mob Grinder
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(EnderIOList.Killer_Joe.copy(), 1),
                setStackSize(GTItemList.Electric_Motor_IV.copy(), 2),
                setStackSize(ThaumcraftList.Sword_of_the_Zephyr.copy(), 2))
            .fluidInputs(GTUtility.copyAmount(144 * 14, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Mob_Grinder.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Fluid Gate
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Draconic_Core.copy(), 2),
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 1),
                setStackSize(ProjectList.Comparator.copy(), 2))
            .fluidInputs(
                GTUtility.copyAmount(144 * 18, MoltenList.Molten_Draconium),
                GTUtility.copyAmount(144 * 24, MoltenList.Molten_Neutronium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Fluid_Gate.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Flux Gate
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Energy_Core.copy(), 2),
                setStackSize(EnderIOList.Ender_Energy_Conduit.copy(), 2),
                setStackSize(ProjectList.Comparator.copy(), 2))
            .fluidInputs(GTUtility.copyAmount(144 * 18, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Flux_Gate.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Reactor Energy Injector
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Reactor_Stabilizer_Inner_Rotor.copy(), 4),
                setStackSize(DraconicEvolutionList.Reactor_Stabilizer_Outer_Rotor.copy(), 4),
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Energy_Core.copy(), 2))
            .fluidInputs(
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Awakened_Draconium),
                GTUtility.copyAmount(144 * 10, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Reactor_Energy_Injector.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Upgrade Modifier
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(DraconicEvolutionList.Draconic_Core.copy(), 4),
                setStackSize(GTItemList.Electric_Motor_IV.copy(), 1))
            .fluidInputs(GTUtility.copyAmount(144 * 32, MoltenList.Molten_Draconium))
            .itemOutputs(setStackSize(DraconicEvolutionList.Upgrade_Modifier.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Staff of Teleportation
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(Appliedenergistics2List.Dense_Energy_Cell.copy(), 6),
                setStackSize(Appliedenergistics2List.Energy_Cell.copy(), 3),
                setStackSize(AvaritiaList.Endest_Pearl.copy(), 1),
                setStackSize(DensePlateList.Dense_Obsidian_Plate.copy(), 12),
                setStackSize(GTItemList.Field_Generator_ZPM.copy(), 2))
            .itemOutputs(setStackSize(EnderIOList.Staff_of_Teleportation.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Telepad Block
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 1),
                setStackSize(EnderIOList.End_Steel_Chassis.copy(), 32),
                setStackSize(EnderIOList.Stellar_Capacitor.copy(), 2),
                setStackSize(EnderIOList.Stellar_Energy_Conduit.copy(), 10),
                setStackSize(GTBlockList.Iridium_Reinforced_Borosilicate_Glass_Block.copy(), 12),
                setStackSize(GTItemList.Electric_Motor_ZPM.copy(), 4),
                setStackSize(GTItemList.Field_Generator_ZPM.copy(), 4))
            .fluidInputs(
                GTUtility.copyAmount(144 * (64 + 8), MoltenList.Molten_Enriched_Naquadah),
                GTUtility.copyAmount(144 * 36, MoltenList.Molten_Stellar_Alloy))
            .itemOutputs(setStackSize(EnderIOList.Telepad_Block.copy(), 9))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Infinite Oxygen Supply
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(GalacticraftList.Ultra_Heavy_Oxygen_Tank_Empty.copy(), 6),
                setStackSize(CircuitList.Extreme_Wetware_Lifesupport_Circuit_Board.copy(), 4),
                setStackSize(GTBlockList.Quantum_Tank_III.copy(), 1),
                setStackSize(GTItemList.Electric_Pump_ZPM.copy(), 2),
                setStackSize(MiscPlateList.Heavy_Duty_Plate_Tier_8.copy(), 16))
            .fluidInputs(
                GTUtility.copyAmount(144 * 10, MoltenList.Molten_Infinity),
                GTUtility.copyAmount(144 * 20, MoltenList.Molten_Neutronium))
            .itemOutputs(setStackSize(GalacticraftList.Infinite_Oxygen_Supply.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Mutagen Producer
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(ForestryList.Hardened_Casing.copy(), 1),
                getModItem(Gendustry.ID, "BeeReceptacle", 2L),
                getModItem(Gendustry.ID, "GeneticsProcessor", 2L),
                getModItem(Gendustry.ID, "MutagenTank", 4L),
                getModItem(Gendustry.ID, "PowerModule", 2L),
                setStackSize(GTItemList.Electric_Motor_ZPM.copy(), 2),
                setStackSize(GTItemList.Electric_Pump_ZPM.copy(), 4),
                setStackSize(GTItemList.Robot_Arm_ZPM.copy(), 2))
            .fluidInputs(
                GTUtility.copyAmount(144 * 4, MoltenList.Molten_Black_Plutonium),
                GTUtility.copyAmount(144 * 8, MoltenList.Molten_Osmium))
            .itemOutputs(getModItem(Gendustry.ID, "MutagenProducer", 1L))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Mutatron
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(CombList.Naquadah_Comb.copy(), 4),
                setStackSize(ExtraBeesList.Alveary_Transmission.copy(), 2),
                setStackSize(ExtraBeesList.Hatchery.copy(), 4),
                setStackSize(ForestryList.Centrifuge.copy(), 1),
                setStackSize(ForestryList.Hardened_Casing.copy(), 1),
                setStackSize(ForestryList.Squeezer.copy(), 1),
                getModItem(Gendustry.ID, "MutagenTank", 2L),
                setStackSize(GTItemList.Robot_Arm_LuV.copy(), 4),
                setStackSize(MultiMachineCasingList.Heat_Proof_Machine_Casing.copy(), 4))
            .fluidInputs(GTUtility.copyAmount(144 * 2, MoltenList.Molten_Ruthenium))
            .itemOutputs(getModItem(Gendustry.ID, "Mutatron", 1L))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Advanced Mutatron
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(CombList.Neutronium_Comb.copy(), 2),
                getModItem(Gendustry.ID, "Extractor", 1L),
                getModItem(Gendustry.ID, "GeneticsProcessor", 4L),
                getModItem(Gendustry.ID, "Imprinter", 1L),
                getModItem(Gendustry.ID, "Labware", 4L),
                getModItem(Gendustry.ID, "Liquifier", 1L),
                getModItem(Gendustry.ID, "Mutatron", 1L),
                getModItem(Gendustry.ID, "Replicator", 1L),
                getModItem(Gendustry.ID, "Sampler", 1L),
                getModItem(Gendustry.ID, "Transposer", 1L),
                setStackSize(GTItemList.Robot_Arm_ZPM.copy(), 2))
            .fluidInputs(
                GTUtility.copyAmount(144 * (64 + 56), MoltenList.Molten_Europium),
                GTUtility.copyAmount(144 * 30, MoltenList.Molten_Naquadria))
            .itemOutputs(getModItem(Gendustry.ID, "MutatronAdv", 1L))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Infinite Spray Can (Solvent)
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(Appliedenergistics2List.Dense_Energy_Cell.copy(), 1),
                setStackSize(Appliedenergistics2List.ME_Annihilation_Plane.copy(), 2),
                setStackSize(Appliedenergistics2List.ME_Covered_Cable_Fluix.copy(), 1),
                setStackSize(Appliedenergistics2List.ME_Formation_Plane.copy(), 1),
                setStackSize(Appliedenergistics2List.ME_Storage_Component_256k.copy(), 1),
                setStackSize(GTBlockList.Battery_Buffer9_IV.copy(), 1),
                setStackSize(MachineList.World_Accelerator_IV.copy(), 1),
                setStackSize(MinecraftList.Sand.copy(), 1),
                setStackSize(OpenBlocksList.Fan.copy(), 1),
                setStackSize(ThaumicBasesList.Rainbow_Cactus.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * (64 + 24), MoltenList.Molten_Iridium),
                GTUtility.copyAmount(144 * 40, MoltenList.Molten_Palladium),
                GTUtility.copyAmount(144 * 48, MoltenList.Molten_Tungsten))
            .itemOutputs(setStackSize(GTItemList.Infinite_Spray_Can_Solvent.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Compressible Singularity Computation Core
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(Appliedenergistics2List.Digital_Singularity_ME_Storage_Cell.copy(), 4),
                setStackSize(Appliedenergistics2List.Singularity.copy(), 12),
                setStackSize(Appliedenergistics2List.Singularity_Crafting_Storage.copy(), 1),
                setStackSize(MultiMachineCasingList.Singularity_Reinforced_Stellar_Shielding_Casing.copy(), 12),
                setStackSize(TecTechList.Astral_Array_Fabricator.copy(), 4),
                setStackSize(TecTechList.Gallifreyan_Spacetime_Compression_Field_Generator.copy(), 20),
                setStackSize(TecTechList.Gallifreyan_Stabilisation_Field_Generator.copy(), 8))
            .itemOutputs(setStackSize(NewHorizonsCoreModList.Compressible_Singularity_Computation_Core.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Chaos Locator
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BloodMagicList.Bound_Diamond.copy(), 4),
                setStackSize(DraconicEvolutionList.Charm_of_Dislocation.copy(), 1),
                setStackSize(DraconicEvolutionList.Wyvern_Core.copy(), 8),
                setStackSize(NewHorizonsCoreModList.Chaotic_Dust.copy(), 4))
            .fluidInputs(
                GTUtility.copyAmount(144 * 36, MoltenList.Molten_Awakened_Draconium),
                GTUtility.copyAmount(144 * (64 * 18), MoltenList.Molten_Black_Plutonium),
                GTUtility.copyAmount(144 * (64 * 9), MoltenList.Molten_Cosmic_Neutronium))
            .itemOutputs(setStackSize(GTItemList.Chaos_Locator.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Kinetic Water Generator
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.EV, 1),
                setStackSize(CasingList.Stainless_Steel_Casing.copy(), 4),
                getModItem(IndustrialCraft2.ID, "itemRecipePart", 4L, 12),
                setStackSize(GTItemList.Electric_Pump_HV.copy(), 2),
                setStackSize(MultiMachineCasingList.Steel_Gear_Box_Casing.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144, MoltenList.Molten_Platinum),
                GTUtility.copyAmount(144 * 16, MoltenList.Molten_Stainless_Steel),
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Titanium))
            .itemOutputs(getModItem(IndustrialCraft2.ID, "blockKineticGenerator", 1L, 4))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Kinetic Generator
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.EV, 2),
                setStackSize(BatteryList.Large_Lithium_Battery_Empty.copy(), 1),
                setStackSize(GTBlockList.Machine_Hull_HV.copy(), 1),
                setStackSize(GTItemList.Electric_Motor_HV.copy(), 2),
                setStackSize(MultiMachineCasingList.Motor_Machine_Casing.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144, MoltenList.Molten_Platinum),
                GTUtility.copyAmount(144 * 36, MoltenList.Molten_Stainless_Steel),
                GTUtility.copyAmount(144 * 18, MoltenList.Molten_Steel_GregTech),
                GTUtility.copyAmount(144 * 8, MoltenList.Molten_Titanium))
            .itemOutputs(getModItem(IndustrialCraft2.ID, "blockGenerator", 1L, 9))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Teleporter
        GTValues.RA.stdBuilder()
            .itemInputs(
                getModItem(IndustrialCraft2.ID, "blockElectric", 1L, 5),
                setStackSize(GTItemList.Electric_Motor_EV.copy(), 2),
                setStackSize(GTItemList.Field_Generator_HV.copy(), 1),
                setStackSize(GTItemList.Nether_Star_Lens.copy(), 2))
            .fluidInputs(
                GTUtility.copyAmount(144 * 4, MoltenList.Molten_Aluminium),
                GTUtility.copyAmount(144 * 5, MoltenList.Molten_Titanium))
            .itemOutputs(setStackSize(MachineList.Teleporter.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Kinetic Wind Generator
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.EV, 2),
                getModItem(IndustrialCraft2.ID, "itemRecipePart", 4L, 12),
                setStackSize(GTItemList.Electric_Motor_HV.copy(), 2),
                setStackSize(MultiMachineCasingList.Steel_Gear_Box_Casing.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144, MoltenList.Molten_Platinum),
                GTUtility.copyAmount(144 * 18, MoltenList.Molten_Stainless_Steel),
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Titanium))
            .itemOutputs(getModItem(IndustrialCraft2.ID, "blockKineticGenerator", 1L))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Server (Tier 4)
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 4),
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 16),
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 2),
                setStackSize(OpenComputersList.Accelerated_Processing_Unit_APU_Tier3.copy(), 2),
                setStackSize(OpenComputersList.Computer_Case_Tier3.copy(), 1))
            .itemOutputs(setStackSize(OpenComputersList.Server_Tier4.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Accelerated Processing Unit (APU) (Tier 3)
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 16),
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 4),
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 2),
                setStackSize(OpenComputersList.Accelerated_Processing_Unit_APU_Tier2.copy(), 1),
                setStackSize(OpenComputersList.Central_Processing_Unit_CPU_Tier3.copy(), 1),
                setStackSize(OpenComputersList.Graphics_Card_Tier3.copy(), 1))
            .itemOutputs(setStackSize(OpenComputersList.Accelerated_Processing_Unit_APU_Tier3.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Microcontroller Case (Tier 3)
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 2),
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 4),
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 2),
                setStackSize(DensePlateList.Dense_Obsidian_Plate.copy(), 12),
                getModItem(IndustrialCraft2.ID, "blockGenerator", 1L, 6),
                getModItem(IndustrialCraft2.ID, "itemRTGPellet", 2L))
            .fluidInputs(GTUtility.copyAmount(144 * 16, MoltenList.Molten_Electrum_GregTech))
            .itemOutputs(setStackSize(OpenComputersList.Microcontroller_Case_Tier3.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Tablet Case (Tier 3)
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 4),
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 4),
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 2),
                getModItem(IndustrialCraft2.ID, "blockGenerator", 1L, 6),
                getModItem(IndustrialCraft2.ID, "itemRTGPellet", 2L),
                setStackSize(OpenComputersList.Screen_Tier3.copy(), 1))
            .fluidInputs(GTUtility.copyAmount(144 * (64 + 35), MoltenList.Molten_Chrome))
            .itemOutputs(setStackSize(OpenComputersList.Tablet_Case_Tier3.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Drone Case (Tier 3)
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 4),
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 6),
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 2),
                setStackSize(GTItemList.Electric_Motor_LuV.copy(), 4),
                setStackSize(HardcoreEnderExpansionList.Biome_Compass.copy(), 2),
                setStackSize(OpenComputersList.Microcontroller_Case_Tier3.copy(), 1))
            .fluidInputs(GTUtility.copyAmount(144 * 36, MoltenList.Molten_Rhodium_Plated_Palladium))
            .itemOutputs(setStackSize(OpenComputersList.Drone_Case_Tier3.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Component Bus (Creative)
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 2),
                setStackSize(CircuitList.Extreme_Wetware_Lifesupport_Circuit_Board.copy(), 4),
                setStackSize(OpenComputersList.Component_Bus_Tier3.copy(), 60),
                setStackSize(OpenComputersList.Data_Card_Tier3.copy(), 2),
                setStackSize(OpenComputersList.Hard_Disk_Drive_Tier3_4MB.copy(), 1),
                setStackSize(OpenComputersList.Memory_Tier35.copy(), 8),
                setStackSize(OpenComputersList.Microchip_Tier3.copy(), 4))
            .itemOutputs(setStackSize(OpenComputersList.Component_Bus_Creative.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Creative Mode IC Chip
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 24),
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 16),
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 4),
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 4),
                setStackSize(OpenComputersList.Central_Processing_Unit_CPU_Tier3.copy(), 1))
            .fluidInputs(GTUtility.copyAmount(144 * 32, MoltenList.Molten_Neutronium))
            .itemOutputs(setStackSize(ProjectList.Creative_Mode_IC_Chip.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Stargate Ring Block
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(AmunRaList.Dark_Matter.copy(), 9),
                setStackSize(GTItemList.Field_Generator_UXV.copy(), 9),
                setStackSize(GTItemList.Perfected_Waveguide.copy(), 2),
                setStackSize(MiscPlateList.Stargate_Radiation_Containment_Plate.copy(), 11),
                setStackSize(MultiMachineCasingList.Field_Energy_Absorber_Casing.copy(), 10),
                setStackSize(MultiMachineCasingList.Precision_Field_Sync_Casing.copy(), 3),
                setStackSize(NewHorizonsCoreModList.Stargate_Chevron.copy(), 3),
                setStackSize(NewHorizonsCoreModList.Stargate_Frame_Part.copy(), 19))
            .fluidInputs(GTUtility.copyAmount(144 * 45, MoltenList.Molten_Magmatter))
            .itemOutputs(getModItem(SGCraft.ID, "stargateRing", 1L))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Stargate Chevron Upgrade
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(GTItemList.Electric_Piston_UXV.copy(), 3),
                setStackSize(GTItemList.Emitter_UXV.copy(), 1),
                setStackSize(GTItemList.Field_Generator_UXV.copy(), 2),
                setStackSize(GTItemList.Perfected_Waveguide.copy(), 2),
                setStackSize(GTItemList.Sensor_UXV.copy(), 1),
                setStackSize(NewHorizonsCoreModList.Stargate_Chevron.copy(), 4),
                setStackSize(NewHorizonsCoreModList.Stargate_Frame_Part.copy(), 15))
            .fluidInputs(GTUtility.copyAmount(144 * (64 * 22), MoltenList.Molten_Magmatter))
            .itemOutputs(getModItem(SGCraft.ID, "sgChevronUpgrade", 1L))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Stargate Chevron Block
        GTValues.RA.stdBuilder()
            .itemInputs(
                getModItem(SGCraft.ID, "sgChevronUpgrade", 4L),
                getModItem(SGCraft.ID, "stargateRing", 1L),
                setStackSize(AmunRaList.Dark_Matter.copy(), 8),
                setStackSize(GTItemList.Field_Generator_UXV.copy(), 4),
                setStackSize(GTItemList.Perfected_Waveguide.copy(), 4),
                setStackSize(MiscPlateList.Stargate_Radiation_Containment_Plate.copy(), 16),
                setStackSize(MultiMachineCasingList.Central_Graviton_Flow_Modulator.copy(), 4),
                setStackSize(MultiMachineCasingList.Field_Energy_Absorber_Casing.copy(), 8),
                setStackSize(MultiMachineCasingList.Precision_Field_Sync_Casing.copy(), 4))
            .fluidInputs(GTUtility.copyAmount(144 * 36, MoltenList.Molten_Magmatter))
            .itemOutputs(getModItem(SGCraft.ID, "stargateRing", 1L, 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Stargate Base
        GTValues.RA.stdBuilder()
            .itemInputs(
                getModItem(SGCraft.ID, "sgCoreCrystal", 1L),
                getModItem(SGCraft.ID, "stargateRing", 8L, 1),
                setStackSize(AE2FluidCraftingList.ME_Fluid_Artificial_Universe_Storage_Cell.copy(), 1),
                setStackSize(Appliedenergistics2List.Artificial_Universe_ME_Storage_Cell.copy(), 1),
                setStackSize(BatteryList.Mega_Ultimate_Battery_Empty.copy(), 4),
                setStackSize(GTItemList.Magmatter_Nanites.copy(), 4),
                setStackSize(GTItemList.Perfected_Electrogravitic_Valve.copy(), 4),
                setStackSize(GTItemList.Perfected_Energy_Conduit.copy(), 4),
                setStackSize(GTItemList.Transdimensional_Alignment_Matrix.copy(), 4),
                setStackSize(GTNHIntergalacticList.Mining_Drone_MKXIII_UXV.copy(), 2),
                setStackSize(MiscPlateList.Stargate_Radiation_Containment_Plate.copy(), 16),
                setStackSize(MultiMachineCasingList.Celestial_Magnetic_Chassis.copy(), 16),
                setStackSize(MultiMachineCasingList.Central_Graviton_Flow_Modulator.copy(), 4),
                setStackSize(MultiMachineCasingList.Universal_Collapser_Casing.copy(), 4),
                setStackSize(MultiMachineControllerList.Space_Assembler_Module_MKIII.copy(), 2),
                setStackSize(TecTechList.Astral_Array_Fabricator.copy(), 6))
            .itemOutputs(getModItem(SGCraft.ID, "stargateBase", 1L))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Ridiculously Large Capacitor
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(GTBlockList.Capacitor_UMV.copy(), 9),
                setStackSize(GTItemList.Field_Generator_UXV.copy(), 4),
                setStackSize(HatchList.Wireless_Energy_Hatch1677216_UXV.copy(), 1),
                setStackSize(MiscPlateList.Stargate_Radiation_Containment_Plate.copy(), 16),
                setStackSize(MultiMachineCasingList.Celestial_Magnetic_Chassis.copy(), 4),
                setStackSize(MultiMachineCasingList.Stellar_Energy_Siphon_Casing.copy(), 8),
                setStackSize(MultiMachineControllerList.Lapotronic_Supercapacitor.copy(), 1))
            .itemOutputs(getModItem(SGCraft.ID, "ic2Capacitor", 1L))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Stargate Iris Blade
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BatteryList.Mega_Ultimate_Battery_Empty.copy(), 1),
                setStackSize(GTItemList.Electric_Piston_UXV.copy(), 4),
                setStackSize(MultiMachineCasingList.Condensate_Transformative_Coil.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * (64 * 7), MoltenList.Molten_Black_Dwarf_Matter),
                GTUtility.copyAmount(144 * (64 * 12), MoltenList.Molten_Magmatter),
                GTUtility.copyAmount(144 * (64 * 26), MoltenList.Molten_White_Dwarf_Matter))
            .itemOutputs(getModItem(SGCraft.ID, "sgIrisBlade", 1L))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Stargate Iris Upgrade
        GTValues.RA.stdBuilder()
            .itemInputs(
                getModItem(SGCraft.ID, "sgIrisBlade", 24L),
                setStackSize(AmunRaList.Dark_Matter.copy(), 4),
                setStackSize(GTItemList.Magmatter_Nanites.copy(), 12),
                setStackSize(MultiMachineCasingList.Celestial_Magnetic_Chassis.copy(), 1),
                setStackSize(MultiMachineCasingList.Field_Energy_Absorber_Casing.copy(), 12))
            .itemOutputs(getModItem(SGCraft.ID, "sgIrisUpgrade", 1L))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // RF Stargate Power Unit
        GTValues.RA.stdBuilder()
            .itemInputs(
                getModItem(SGCraft.ID, "ic2Capacitor", 4L),
                getModItem(SGCraft.ID, "stargateRing", 1L),
                setStackSize(AmunRaList.Dark_Matter.copy(), 6),
                setStackSize(BatteryList.Mega_Ultimate_Battery_Empty.copy(), 1),
                setStackSize(GTItemList.Giga_Chad_Token.copy(), 2),
                setStackSize(GTItemList.Magmatter_Nanites.copy(), 6),
                setStackSize(GTItemList.Resplendent_Resonance_Chamber.copy(), 2),
                setStackSize(MultiMachineCasingList.Celestial_Magnetic_Chassis.copy(), 11),
                setStackSize(MultiMachineCasingList.Condensate_Transformative_Coil.copy(), 10),
                setStackSize(MultiMachineCasingList.Field_Energy_Absorber_Casing.copy(), 16),
                setStackSize(MultiMachineCasingList.Precision_Field_Sync_Casing.copy(), 3))
            .itemOutputs(getModItem(SGCraft.ID, "rfPowerUnit", 1L))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // OpenComputers Stargate Interface
        GTValues.RA.stdBuilder()
            .itemInputs(
                getModItem(SGCraft.ID, "stargateRing", 1L),
                setStackSize(AmunRaList.Dark_Matter.copy(), 6),
                setStackSize(Appliedenergistics2List.Singularity_Crafting_Storage.copy(), 4),
                setStackSize(GTItemList.Giga_Chad_Token.copy(), 2),
                setStackSize(GTItemList.Magmatter_Nanites.copy(), 6),
                setStackSize(GTItemList.Perfected_Energy_Conduit.copy(), 2),
                setStackSize(HatchList.Cloud_Computation_Client_Hatch.copy(), 1),
                setStackSize(MultiMachineCasingList.Celestial_Magnetic_Chassis.copy(), 11),
                setStackSize(MultiMachineCasingList.Condensate_Transformative_Coil.copy(), 10),
                setStackSize(MultiMachineCasingList.Field_Energy_Absorber_Casing.copy(), 16),
                setStackSize(MultiMachineCasingList.Precision_Field_Sync_Casing.copy(), 3))
            .itemOutputs(getModItem(SGCraft.ID, "ocInterface", 1L))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Stargate Controller
        GTValues.RA.stdBuilder()
            .itemInputs(
                getModItem(SGCraft.ID, "ocInterface", 1L),
                getModItem(SGCraft.ID, "sgControllerCrystal", 1L),
                setStackSize(AE2FluidCraftingList.ME_Fluid_Artificial_Universe_Storage_Cell.copy(), 1),
                setStackSize(AmunRaList.Dark_Matter.copy(), 4),
                setStackSize(BatteryList.Mega_Ultimate_Battery_Empty.copy(), 1),
                setStackSize(GTItemList.Field_Generator_UXV.copy(), 1),
                setStackSize(GTItemList.Resplendent_Field_Manipulator.copy(), 2),
                setStackSize(MiscPlateList.Stargate_Radiation_Containment_Plate.copy(), 6),
                setStackSize(MultiMachineCasingList.Field_Energy_Absorber_Casing.copy(), 6),
                setStackSize(MultiMachineCasingList.Precision_Field_Sync_Casing.copy(), 9),
                setStackSize(NewHorizonsCoreModList.Stargate_Frame_Part.copy(), 8),
                setStackSize(OpenComputersList.Keyboard.copy(), 8),
                setStackSize(SingularityList.Arithmetic_Singularity.copy(), 1))
            .itemOutputs(getModItem(SGCraft.ID, "stargateController", 1L))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Upgrade: Integrated Infinity Reactor
        GTValues.RA.stdBuilder()
            .itemInputs(
                getModItem(StevesCarts2.ID, "upgrade", 4L, 5),
                setStackSize(MachineList.Naquadah_Reactor_LuV.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 12, MoltenList.Molten_Enhanced_Galgadorian),
                GTUtility.copyAmount(144 * 4, MoltenList.Molten_Infinity),
                GTUtility.copyAmount(144 * 36, MoltenList.Molten_Naquadria))
            .itemOutputs(getModItem(StevesCarts2.ID, "upgrade", 1L, 14))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Infinity Engine
        GTValues.RA.stdBuilder()
            .itemInputs(
                getModItem(IndustrialCraft2.ID, "blockReactorChamber", 1L),
                getModItem(Railcraft.ID, "firestone.refined", 4L),
                getModItem(StevesCarts2.ID, "upgrade", 2L, 18),
                getModItem(StevesCarts2.ID, "upgrade", 2L, 19))
            .fluidInputs(
                GTUtility.copyAmount(144 * 12, MoltenList.Molten_Enhanced_Galgadorian),
                GTUtility.copyAmount(144 * 4, MoltenList.Molten_Infinity))
            .itemOutputs(getModItem(StevesCarts2.ID, "CartModule", 1L, 61))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // ME Essentia Quantum Storage Cell
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 4),
                setStackSize(ThaumicEnergisticsList.ME_Essentia_Storage_Component_16384k.copy(), 8),
                setStackSize(ThaumicEnergisticsList.ME_Essentia_Storage_Housing.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 36, MoltenList.Molten_Cosmic_Neutronium),
                GTUtility.copyAmount(144 * 8, MoltenList.Molten_Neutronium))
            .itemOutputs(setStackSize(ThaumicEnergisticsList.ME_Essentia_Quantum_Storage_Cell.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Nitronic Singularity
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(SingularityList.Copper_Singularity.copy(), 1),
                setStackSize(SingularityList.Golden_Singularity.copy(), 1),
                setStackSize(SingularityList.Iron_Singularity.copy(), 1),
                setStackSize(SingularityList.Lapis_Singularity.copy(), 1),
                setStackSize(SingularityList.Leaden_Singularity.copy(), 1),
                setStackSize(SingularityList.Nether_Quartz_Singularity.copy(), 1),
                setStackSize(SingularityList.Redstone_Singularity.copy(), 1),
                setStackSize(SingularityList.Silver_Singularity.copy(), 1),
                setStackSize(SingularityList.Tin_Singularity.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 36, MoltenList.Molten_Bedrockium),
                GTUtility.copyAmount(144 * (64 + 44), MoltenList.Molten_Black_Plutonium))
            .itemOutputs(setStackSize(SingularityList.Nitronic_Singularity.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Psychotic Singularity
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(SingularityList.Aluminum_Singularity.copy(), 1),
                setStackSize(SingularityList.Brass_Singularity.copy(), 1),
                setStackSize(SingularityList.Bronze_Singularity.copy(), 1),
                setStackSize(SingularityList.Charcoal_Singularity.copy(), 1),
                setStackSize(SingularityList.Coal_Singularity.copy(), 1),
                setStackSize(SingularityList.Diamond_Singularity.copy(), 1),
                setStackSize(SingularityList.Emerald_Singularity.copy(), 1),
                setStackSize(SingularityList.Enderium_Singularity.copy(), 1),
                setStackSize(SingularityList.Nickel_Singularity.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 36, MoltenList.Molten_Bedrockium),
                GTUtility.copyAmount(144 * (64 + 44), MoltenList.Molten_Black_Plutonium))
            .itemOutputs(setStackSize(SingularityList.Psychotic_Singularity.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Spaghettic Singularity
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(SingularityList.Electrum_Singularity.copy(), 1),
                setStackSize(SingularityList.Invar_Singularity.copy(), 1),
                setStackSize(SingularityList.Magnesium_Singularity.copy(), 1),
                setStackSize(SingularityList.Osmium_Singularity.copy(), 1),
                setStackSize(SingularityList.Peridot_Singularity.copy(), 1),
                setStackSize(SingularityList.Ruby_Singularity.copy(), 1),
                setStackSize(SingularityList.Sapphire_Singularity.copy(), 1),
                setStackSize(SingularityList.Steel_Singularity.copy(), 1),
                setStackSize(SingularityList.Titanium_Singularity.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 36, MoltenList.Molten_Bedrockium),
                GTUtility.copyAmount(144 * (64 + 44), MoltenList.Molten_Black_Plutonium))
            .itemOutputs(setStackSize(SingularityList.Spaghettic_Singularity.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Pneumatic Singularity
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(SingularityList.Black_Steel_Singularity.copy(), 1),
                setStackSize(SingularityList.Damascus_Steel_Singularity.copy(), 1),
                setStackSize(SingularityList.Fluxed_Electrum_Singularity.copy(), 1),
                setStackSize(SingularityList.Palladium_Singularity.copy(), 1),
                setStackSize(SingularityList.Quicksilver_Singularity.copy(), 1),
                setStackSize(SingularityList.Tricalcium_Phosphate_Singularity.copy(), 1),
                setStackSize(SingularityList.Tungsten_Singularity.copy(), 1),
                setStackSize(SingularityList.Uranium_Singularity.copy(), 1),
                setStackSize(SingularityList.Zinc_Singularity.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 36, MoltenList.Molten_Bedrockium),
                GTUtility.copyAmount(144 * (64 + 44), MoltenList.Molten_Black_Plutonium))
            .itemOutputs(setStackSize(SingularityList.Pneumatic_Singularity.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Cryptic Singularity
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(SingularityList.Desh_Singularity.copy(), 1),
                setStackSize(SingularityList.Europium_Singularity.copy(), 1),
                setStackSize(SingularityList.Iridium_Singularity.copy(), 1),
                setStackSize(SingularityList.Meteoric_Iron_Singularity.copy(), 1),
                setStackSize(SingularityList.Naquadria_Singularity.copy(), 1),
                setStackSize(SingularityList.Nether_Star_Singularity.copy(), 1),
                setStackSize(SingularityList.Platinum_Singularity.copy(), 1),
                setStackSize(SingularityList.Plutonium_Singularity.copy(), 1),
                setStackSize(SingularityList.Shadow_Steel_Singularity.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 36, MoltenList.Molten_Bedrockium),
                GTUtility.copyAmount(144 * (64 + 44), MoltenList.Molten_Black_Plutonium))
            .itemOutputs(setStackSize(SingularityList.Cryptic_Singularity.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Historic Singularity
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(SingularityList.Awakened_Draconium_Singularity.copy(), 1),
                setStackSize(SingularityList.Conductive_Iron_Singularity.copy(), 1),
                setStackSize(SingularityList.Dark_Steel_Singularity.copy(), 1),
                setStackSize(SingularityList.Draconium_Singularity.copy(), 1),
                setStackSize(SingularityList.Electrical_Steel_Singularity.copy(), 1),
                setStackSize(SingularityList.Energetic_Alloy_Singularity.copy(), 1),
                setStackSize(SingularityList.Pulsating_Iron_Singularity.copy(), 1),
                setStackSize(SingularityList.Redstone_Alloy_Singularity.copy(), 1),
                setStackSize(SingularityList.Soularium_Singularity.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 36, MoltenList.Molten_Bedrockium),
                GTUtility.copyAmount(144 * (64 + 44), MoltenList.Molten_Black_Plutonium))
            .itemOutputs(setStackSize(SingularityList.Historic_Singularity.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Meteoric Singularity
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(SingularityList.Ardite_Singularity.copy(), 1),
                setStackSize(SingularityList.Cobalt_Singularity.copy(), 1),
                setStackSize(SingularityList.Electrotine_Singularity.copy(), 1),
                setStackSize(SingularityList.Ender_Singularity.copy(), 1),
                setStackSize(SingularityList.Manyullyn_Singularity.copy(), 1),
                setStackSize(SingularityList.Obzinite_Singularity.copy(), 1),
                setStackSize(SingularityList.Rose_Gold_Singularity.copy(), 1),
                setStackSize(SingularityList.Unstable_Ingot_Singularity.copy(), 1),
                setStackSize(SingularityList.Vibrant_Alloy_Singularity.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 36, MoltenList.Molten_Bedrockium),
                GTUtility.copyAmount(144 * (64 + 44), MoltenList.Molten_Black_Plutonium))
            .itemOutputs(setStackSize(SingularityList.Meteoric_Singularity.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Eternal Singularity
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(SingularityList.Cryptic_Singularity.copy(), 1),
                setStackSize(SingularityList.Historic_Singularity.copy(), 1),
                setStackSize(SingularityList.Meteoric_Singularity.copy(), 1),
                setStackSize(SingularityList.Nitronic_Singularity.copy(), 1),
                setStackSize(SingularityList.Pneumatic_Singularity.copy(), 1),
                setStackSize(SingularityList.Psychotic_Singularity.copy(), 1),
                setStackSize(SingularityList.Spaghettic_Singularity.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * (64 + 44), MoltenList.Molten_Black_Plutonium),
                GTUtility.copyAmount(144 * (64 + 24), MoltenList.Molten_Cosmic_Neutronium))
            .itemOutputs(setStackSize(SingularityList.Eternal_Singularity.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Blood Orb of Armok
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BloodMagicList.Blood_Infused_Diamond_Block.copy(), 1),
                setStackSize(BloodMagicList.Sigil_of_Elemental_Affinity.copy(), 2),
                setStackSize(BotaniaList.Black_Hole_Talisman.copy(), 1),
                setStackSize(ForbiddenMagicList.Eldritch_Blood_Orb.copy(), 4),
                setStackSize(TaintedMagicList.Wand_Focus_Dark_Matter.copy(), 1),
                setStackSize(TaintedMagicList.Wand_Focus_Time.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 15, MoltenList.Molten_Cosmic_Neutronium),
                GTUtility.copyAmount(144 * 12, MoltenList.Molten_Infinity),
                GTUtility.copyAmount(144, MoltenList.Molten_Infinity_Catalyst),
                GTUtility.copyAmount(144 * 15, MoltenList.Molten_Neutronium))
            .itemOutputs(setStackSize(AvaritiaList.Blood_Orb_of_Armok.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Crystal Studded Cosmic Neutronium Wand
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BloodMagicList.Elemental_Inscription_Tool_Air.copy(), 1),
                setStackSize(BloodMagicList.Elemental_Inscription_Tool_Dawn.copy(), 1),
                setStackSize(BloodMagicList.Elemental_Inscription_Tool_Dusk.copy(), 1),
                setStackSize(BloodMagicList.Elemental_Inscription_Tool_Earth.copy(), 1),
                setStackSize(BloodMagicList.Elemental_Inscription_Tool_Fire.copy(), 1),
                setStackSize(BloodMagicList.Elemental_Inscription_Tool_Water.copy(), 1),
                setStackSize(ForbiddenMagicList.Elementium_Cap.copy(), 2),
                setStackSize(TaintedMagicList.Wand_Focus_Dark_Matter.copy(), 1),
                setStackSize(TaintedMagicList.Wand_Focus_Time.copy(), 1),
                setStackSize(ThaumicTinkererList.Worldshapers_Looking_Glass.copy(), 2))
            .fluidInputs(
                GTUtility.copyAmount(144 * 8, MoltenList.Molten_Cosmic_Neutronium),
                GTUtility.copyAmount(144 * 8, MoltenList.Molten_Infinity),
                GTUtility.copyAmount(144 * 2, MoltenList.Molten_Infinity_Catalyst))
            .itemOutputs(
                ItemUtils.getItemStack(
                    getModItem(Thaumcraft.ID, "WandCasting", 1L, 9000),
                    "{\"cap\":\"matrix\",\"rod\":\"infinity\"}",
                    null))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Neutron Collector
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 4),
                setStackSize(AvaritiaList.Crystal_Matrix.copy(), 4),
                setStackSize(GTItemList.Emitter_UV.copy(), 4),
                setStackSize(GTItemList.Electric_Motor_UV.copy(), 2),
                setStackSize(GTItemList.Emitter_UV.copy(), 4),
                setStackSize(GTItemList.Sensor_UV.copy(), 4))
            .fluidInputs(
                GTUtility.copyAmount(144 * (64 + 8), MoltenList.Molten_Cosmic_Neutronium),
                GTUtility.copyAmount(144 * 4, MoltenList.Molten_Infinity),
                GTUtility.copyAmount(144 * 36, MoltenList.Molten_Black_Plutonium),
                GTUtility.copyAmount(144 * 64, MoltenList.Molten_Neutronium))
            .itemOutputs(setStackSize(AvaritiaList.Neutron_Collector.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Elastic Singularity
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(SingularityList.Polyphenylene_Sulfide_Singularity.copy(), 1),
                setStackSize(SingularityList.Polyvinyl_Chloride_Singularity.copy(), 1),
                setStackSize(SingularityList.Rubber_Singularity.copy(), 1),
                setStackSize(SingularityList.Silicone_Rubber_Singularity.copy(), 1),
                setStackSize(SingularityList.Styrene_Butadiene_Rubber_Singularity.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * 3, MoltenList.Molten_Polyphenylene_Sulfide_PPS),
                GTUtility.copyAmount(144 * 3, MoltenList.Molten_Polyvinyl_Chloride_PVC),
                GTUtility.copyAmount(144 * 3, MoltenList.Molten_Silicone_Rubber),
                GTUtility.copyAmount(144 * 3, MoltenList.Molten_Styrene_Butadiene_Rubber_SBR))
            .itemOutputs(setStackSize(SingularityList.Elastic_Singularity.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Arithmetic Singularity
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(SingularityList.Blank_Computational_Singularity.copy(), 1),
                setStackSize(SingularityList.Extended_Mega_Ultimate_Computation_Singularity.copy(), 1),
                setStackSize(SingularityList.Extreme_Computation_Singularity.copy(), 1),
                setStackSize(SingularityList.Extremely_Ultimate_Computation_Singularity.copy(), 1),
                setStackSize(SingularityList.High_Computation_Singularity.copy(), 1),
                setStackSize(SingularityList.Highly_Ultimate_Computation_Singularity.copy(), 1),
                setStackSize(SingularityList.Insane_Computation_Singularity.copy(), 1),
                setStackSize(SingularityList.Insanely_Ultimate_Computation_Singularity.copy(), 1),
                setStackSize(SingularityList.Low_Computation_Singularity.copy(), 1),
                setStackSize(SingularityList.Ludicrous_Computation_Singularity.copy(), 1),
                setStackSize(SingularityList.Maximum_Computation_Singularity.copy(), 1),
                setStackSize(SingularityList.Medium_Computation_Singularity.copy(), 1),
                setStackSize(SingularityList.Mega_Ultimate_Computation_Singularity.copy(), 1),
                setStackSize(SingularityList.Ultimate_Computation_Singularity.copy(), 1),
                setStackSize(SingularityList.Ultra_Low_Computation_Singularity.copy(), 1),
                setStackSize(SingularityList.ZPM_Computation_Singularity.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * (64 * 4), MoltenList.Molten_Black_Dwarf_Matter),
                GTUtility.copyAmount(144 * (64 * 4), MoltenList.Molten_Universium),
                GTUtility.copyAmount(144 * (64 * 4), MoltenList.Molten_White_Dwarf_Matter))
            .itemOutputs(setStackSize(SingularityList.Arithmetic_Singularity.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);

        // Neutronium Compressor
        GTValues.RA.stdBuilder()
            .itemInputs(
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 4),
                setStackSize(AvaritiaList.Crystal_Matrix_Ingot.copy(), 20),
                setStackSize(GTItemList.Conveyor_Module_UV.copy(), 8),
                setStackSize(GTItemList.Electric_Motor_UV.copy(), 4),
                setStackSize(GTItemList.Electric_Piston_UV.copy(), 8),
                setStackSize(MachineList.Compressor_UV.copy(), 1))
            .fluidInputs(
                GTUtility.copyAmount(144 * (64 * 2), MoltenList.Molten_Bedrockium),
                GTUtility.copyAmount(144 * (64 * 2), MoltenList.Molten_Black_Plutonium),
                GTUtility.copyAmount(144 * (64 + 44), MoltenList.Molten_Cosmic_Neutronium),
                GTUtility.copyAmount(144 * 36, MoltenList.Molten_Neutronium))
            .itemOutputs(setStackSize(MultiMachineControllerList.Neutronium_Compressor.copy(), 1))
            .duration(SECONDS)
            .eut(RECIPE_LV)
            .addTo(XtremeCraftingRecipes);
    }
}
