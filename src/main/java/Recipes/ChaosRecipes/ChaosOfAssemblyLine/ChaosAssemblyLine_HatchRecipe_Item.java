package Recipes.ChaosRecipes.ChaosOfAssemblyLine;

import static Recipes.ChaosRecipes.ChaosRecipeMap.AssemblyLineItemRecipe;
import static gregtech.api.enums.TierEU.RECIPE_EV;
import static gregtech.api.enums.TierEU.RECIPE_HV;
import static gregtech.api.enums.TierEU.RECIPE_IV;
import static gregtech.api.enums.TierEU.RECIPE_LV;
import static gregtech.api.enums.TierEU.RECIPE_LuV;
import static gregtech.api.enums.TierEU.RECIPE_MAX;
import static gregtech.api.enums.TierEU.RECIPE_MV;
import static gregtech.api.enums.TierEU.RECIPE_UEV;
import static gregtech.api.enums.TierEU.RECIPE_UHV;
import static gregtech.api.enums.TierEU.RECIPE_UIV;
import static gregtech.api.enums.TierEU.RECIPE_UMV;
import static gregtech.api.enums.TierEU.RECIPE_UV;
import static gregtech.api.enums.TierEU.RECIPE_UXV;
import static gregtech.api.enums.TierEU.RECIPE_ZPM;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;
import static util.ChaosAssemblyRecipeBuilder.requiredFluid;
import static util.Utils.getMaterialInput;
import static util.Utils.setStackSize;

import EnumList.EnumFluidList.FluidList;
import EnumList.EnumItemList.EnumGTList.CircuitList;
import EnumList.EnumItemList.EnumGTList.GTItemList;
import EnumList.EnumItemList.EnumGTList.HatchList;
import EnumList.EnumItemList.EnumGTList.MultiMachineCasingList;
import EnumList.EnumItemList.EnumGTList.WireList;
import EnumList.EnumItemList.EnumOreProductList.IngotList;
import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.util.GTUtility;
import util.ChaosAssemblyRecipeBuilder;

public class ChaosAssemblyLine_HatchRecipe_Item {

    public static void addChaosAssemblyLine_HatchRecipe_Item() {
        // "Antimatter Hatch"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#1")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Antimatter_Hatch.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 2),
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 4),

                // Ingot List
                setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 4),
                setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 9),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 6),
                setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 6),
                setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 4))
            .fluidInputs(
                requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 64),
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 13)))
            .itemOutputs(setStackSize(HatchList.Antimatter_Hatch.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Auto-Taping Maintenance Hatch"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#2")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Auto_Taping_Maintenance_Hatch.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64),

                // Ingot List
                setStackSize(IngotList.Americium_Ingot.copy(), 64 * 5),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 64),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64),
                setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 2),
                setStackSize(IngotList.Platinum_Ingot.copy(), 8),
                setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 8),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 16))
            .itemOutputs(setStackSize(HatchList.Auto_Taping_Maintenance_Hatch.copy(), 1))
            .eut(RECIPE_UV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Beam Input Hatch"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#3")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Beam_Input_Hatch.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 8),

                // Ingot List
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 3),
                setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 6),
                setStackSize(IngotList.Osmiridium_Ingot.copy(), 2),
                setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 8),
                setStackSize(IngotList.Titanium_Ingot.copy(), 12),
                setStackSize(IngotList.Tungstencarbide_Ingot.copy(), 16),
                setStackSize(IngotList.Tungstensteel_Ingot.copy(), 8),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 6))
            .itemOutputs(setStackSize(HatchList.Beam_Input_Hatch.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Beam Output Hatch"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#4")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Beam_Output_Hatch.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 16),
                setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 16),

                // Ingot List
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 10),
                setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 12),
                setStackSize(IngotList.Osmiridium_Ingot.copy(), 2),
                setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 8),
                setStackSize(IngotList.Titanium_Ingot.copy(), 24),
                setStackSize(IngotList.Tungstencarbide_Ingot.copy(), 16),
                setStackSize(IngotList.Tungstensteel_Ingot.copy(), 16),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 16))
            .itemOutputs(setStackSize(HatchList.Beam_Output_Hatch.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(240 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // Bose-Einstein Condensate
        {
            // "Bose-Einstein Condensate Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#5")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Bose_Einstein_Condensate_Hatch.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 1),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 32),
                    setStackSize(IngotList.Hypogen_Ingot.copy(), 1),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 16),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 13),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Shijima_Ingot.copy(), 5),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 2))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 9)))
                .itemOutputs(setStackSize(HatchList.Bose_Einstein_Condensate_Hatch.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Nanite Tier Detector Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#6")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Nanite_Tier_Detector_Hatch.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 8),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 16),
                    setStackSize(IngotList.Hypogen_Ingot.copy(), 2),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 8),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64),
                    setStackSize(IngotList.Shijima_Ingot.copy(), 4),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 40))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 4),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 9)))
                .itemOutputs(setStackSize(HatchList.Nanite_Tier_Detector_Hatch.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Bose-Einstein Condensate Detector Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#7")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Bose_Einstein_Condensate_Detector_Hatch.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 8),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 48),
                    setStackSize(IngotList.Hypogen_Ingot.copy(), 3),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 24),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 13),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 3),
                    setStackSize(IngotList.Shijima_Ingot.copy(), 12),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 2))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 20),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 26)))
                .itemOutputs(setStackSize(HatchList.Bose_Einstein_Condensate_Detector_Hatch.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Line-Of-Sight Connector Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#8")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Line_Of_Sight_Connector_Hatch.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 56),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 6),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 4),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 32),
                    setStackSize(IngotList.Enriched_Naquadah_Ingot.copy(), 20),
                    setStackSize(IngotList.Hypogen_Ingot.copy(), 16),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 + 16),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 22),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Shijima_Ingot.copy(), 1),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 12),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 11)))
                .itemOutputs(setStackSize(HatchList.Line_Of_Sight_Connector_Hatch.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Teleportation Node Controller Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#9")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Teleportation_Node_Controller_Hatch.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 4),

                    // Ingot List
                    setStackSize(IngotList.Infinity_Ingot.copy(), 20),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 8),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 + 14),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 8))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64 * 8))
                .itemOutputs(setStackSize(HatchList.Teleportation_Node_Controller_Hatch.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // "Bulk Catalyst Housing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#10")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Bulk_Catalyst_Housing.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 32),

                // Ingot List
                setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 48),
                setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 19 + 16),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 8),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 + 24),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 4 + 17))
            .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 4 + 24)))
            .itemOutputs(setStackSize(HatchList.Bulk_Catalyst_Housing.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Cloud Computation Client Hatch"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#11")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Cloud_Computation_Client_Hatch.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 4),
                setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 4),

                // Ingot List
                setStackSize(IngotList.Shirabon_Ingot.copy(), 16))
            .itemOutputs(setStackSize(HatchList.Cloud_Computation_Client_Hatch.copy(), 1))
            .eut(RECIPE_UMV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Cloud Computation Server Hatch"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#12")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Cloud_Computation_Server_Hatch.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 4),
                setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 4),

                // Ingot List
                setStackSize(IngotList.Shirabon_Ingot.copy(), 16))
            .itemOutputs(setStackSize(HatchList.Cloud_Computation_Server_Hatch.copy(), 1))
            .eut(RECIPE_UMV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Crafting Input Bus (ME)"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#13")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Crafting_Input_Bus_ME.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 36),

                // Ingot List
                setStackSize(IngotList.Platinum_Ingot.copy(), 14),
                setStackSize(IngotList.Titanium_Ingot.copy(), 64 + 29))
            .itemOutputs(setStackSize(HatchList.Crafting_Input_Bus_ME.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Data Orb Repository"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#14")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Data_Orb_Repository.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 + 40),

                // Ingot List
                setStackSize(IngotList.Cinobite_A243_Ingot.copy(), 32),
                setStackSize(IngotList.Iridium_Ingot.copy(), 16),
                setStackSize(IngotList.Pikyonium_64B_Ingot.copy(), 56),
                setStackSize(IngotList.Platinum_Ingot.copy(), 64 * 2),
                setStackSize(IngotList.Titanium_Ingot.copy(), 11),
                setStackSize(IngotList.Trinium_Naquadah_Carbonite_Ingot.copy(), 2),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 8),
                setStackSize(IngotList.Zeron_100_Ingot.copy(), 18))
            .itemOutputs(setStackSize(HatchList.Data_Orb_Repository.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Energized Wireless Dynamo Hatch"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#15")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Energized_Wireless_Dynamo_Hatch.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 3),
                setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 36),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 16),

                // Ingot List
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 6 + 4),
                setStackSize(IngotList.Shirabon_Ingot.copy(), 20),
                setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 22 + 48))
            .fluidInputs(requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * 8))
            .itemOutputs(setStackSize(HatchList.Energized_Wireless_Dynamo_Hatch.copy(), 1))
            .eut(RECIPE_UMV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // Energy hatch and dynamo hatch of LuV - UHV
        {
            // "LuV Dynamo Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#16")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Dynamo_Hatch_LuV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 8),
                    setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 2),

                    // Ingot List
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 2),
                    setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 2),
                    setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 8),
                    setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 2))
                .itemOutputs(setStackSize(HatchList.Dynamo_Hatch_LuV.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "ZPM Dynamo Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#17")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Dynamo_Hatch_ZPM.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 4),
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 2),

                    // Ingot List
                    setStackSize(IngotList.Europium_Ingot.copy(), 28),
                    setStackSize(IngotList.Iridium_Ingot.copy(), 8),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 2),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 20),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 1))
                .itemOutputs(setStackSize(HatchList.Dynamo_Hatch_ZPM.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UV Dynamo Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#18")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Dynamo_Hatch_UV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 4),
                    setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 2),

                    // Ingot List
                    setStackSize(IngotList.Americium_Ingot.copy(), 48),
                    setStackSize(IngotList.Fluxed_Electrum_Ingot.copy(), 4),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 3),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 12),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 12),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 18),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 22),
                    setStackSize(IngotList.Osmium_Ingot.copy(), 8))
                .itemOutputs(setStackSize(HatchList.Dynamo_Hatch_UV.copy(), 1))
                .eut(RECIPE_UV)
                .duration(40 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UHV Dynamo Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#19")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Dynamo_Hatch_UHV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 4),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 10),

                    // Ingot List
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 8),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 36),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 5),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 39))
                .itemOutputs(setStackSize(HatchList.Dynamo_Hatch_UHV.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UEV Dynamo Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#20")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Dynamo_Hatch_UEV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 4),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 2),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 9),
                    setStackSize(IngotList.Celestial_Tungsten_Ingot.copy(), 4),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 58))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 56))
                .itemOutputs(setStackSize(HatchList.Dynamo_Hatch_UEV.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UIV Dynamo Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#21")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Dynamo_Hatch_UIV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 4),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 2),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 17),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 56))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 8),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 56))
                .itemOutputs(setStackSize(HatchList.Dynamo_Hatch_UIV.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UMV Dynamo Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#22")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Dynamo_Hatch_UMV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 4),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 2),

                    // Ingot List
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 56))
                .itemOutputs(setStackSize(HatchList.Dynamo_Hatch_UMV.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UXV Dynamo Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#23")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Dynamo_Hatch_UXV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 4),
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 4),

                    // Ingot List
                    setStackSize(IngotList.Kevlar_Ingot.copy(), 20),
                    setStackSize(IngotList.Magmatter_Ingot.copy(), 41),
                    setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 64 + 12),
                    setStackSize(IngotList.Universium_Ingot.copy(), 56))
                .itemOutputs(setStackSize(HatchList.Dynamo_Hatch_UXV.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "LuV Energy Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#24")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Energy_Hatch_LuV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 8),
                    setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 4),

                    // Ingot List
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 2),
                    setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 2),
                    setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 8),
                    setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 2))
                .itemOutputs(setStackSize(HatchList.Energy_Hatch_LuV.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "ZPM Energy Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#25")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Energy_Hatch_ZPM.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 4),
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 8),

                    // Ingot List
                    setStackSize(IngotList.Europium_Ingot.copy(), 28),
                    setStackSize(IngotList.Iridium_Ingot.copy(), 8),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 2),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 1),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 20))
                .itemOutputs(setStackSize(HatchList.Energy_Hatch_ZPM.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UV Energy Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#26")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Energy_Hatch_UV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 4),
                    setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 8),

                    // Ingot List
                    setStackSize(IngotList.Americium_Ingot.copy(), 48),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 3),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 12),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 12),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 18),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 22),
                    setStackSize(IngotList.Osmium_Ingot.copy(), 8))
                .itemOutputs(setStackSize(HatchList.Energy_Hatch_UV.copy(), 1))
                .eut(RECIPE_UV)
                .duration(40 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UHV Energy Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#27")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Energy_Hatch_UHV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 4),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 24),

                    // Ingot List
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 8),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 36),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 5),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 39))
                .itemOutputs(setStackSize(HatchList.Energy_Hatch_UHV.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UEV Energy Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#28")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Energy_Hatch_UEV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 4),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 16),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 9),
                    setStackSize(IngotList.Celestial_Tungsten_Ingot.copy(), 4),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 58))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 56))
                .itemOutputs(setStackSize(HatchList.Energy_Hatch_UEV.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UIV Energy Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#29")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Energy_Hatch_UIV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 4),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 16),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 17),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 56))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 8),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 56))
                .itemOutputs(setStackSize(HatchList.Energy_Hatch_UIV.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UMV Energy Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#30")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Energy_Hatch_UMV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 4),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 16),

                    // Ingot List
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 56))
                .itemOutputs(setStackSize(HatchList.Energy_Hatch_UMV.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UXV Energy Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#31")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Energy_Hatch_UXV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 4),
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 32),

                    // Ingot List
                    setStackSize(IngotList.Kevlar_Ingot.copy(), 20),
                    setStackSize(IngotList.Magmatter_Ingot.copy(), 41),
                    setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 64 + 16),
                    setStackSize(IngotList.Universium_Ingot.copy(), 56))
                .itemOutputs(setStackSize(HatchList.Energy_Hatch_UXV.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // "Filtered Beam Output Hatch"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#32")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Filtered_Beam_Output_Hatch.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 + 3),
                setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 4),

                // Ingot List
                setStackSize(IngotList.Americium_Ingot.copy(), 64 * 6),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 26),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 2 + 16),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 8 + 16),
                setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 3 + 8),
                setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 12),
                setStackSize(IngotList.Osmiridium_Ingot.copy(), 2),
                setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 8),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 16))
            .itemOutputs(setStackSize(HatchList.Filtered_Beam_Output_Hatch.copy(), 1))
            .eut(RECIPE_UV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Nanite Containment Bus"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#33")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Nanite_Containment_Bus.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 2 + 42),
                setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 16),
                setStackSize(GTItemList.Carbon_Nanites.copy(), 16),
                setStackSize(GTItemList.Neutronium_Nanites.copy(), 16),

                // Ingot List
                setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 * 4),
                setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 8 + 28),
                setStackSize(IngotList.Enriched_Naquadah_Alloy_Ingot.copy(), 64 + 36),
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 4 + 6),
                setStackSize(IngotList.Infinity_Ingot.copy(), 4),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 + 8),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 + 24),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 9 + 6),
                setStackSize(IngotList.Trinium_Ingot.copy(), 64 * 3))
            .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32))
            .itemOutputs(setStackSize(HatchList.Nanite_Containment_Bus.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Quantum Uplink ME Connector Hatch"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#34")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Quantum_Uplink_ME_Connector_Hatch.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 38),

                // Ingot List
                setStackSize(IngotList.Americium_Ingot.copy(), 64 * 2 + 16),
                setStackSize(IngotList.Chromatic_Glass_Ingot.copy(), 1),
                setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 1),
                setStackSize(IngotList.Iridium_Ingot.copy(), 23),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 6),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 32),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 61),
                setStackSize(IngotList.Neutronium_Ingot.copy(), 57),
                setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 4),
                setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 8))
            .itemOutputs(setStackSize(HatchList.Quantum_Uplink_ME_Connector_Hatch.copy(), 1))
            .eut(RECIPE_UV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Wireless Assembly Line Reception Connector"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#35")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Wireless_Assembly_line_Reception_Connector.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 18),
                setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 16),

                // Ingot List
                setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 8),
                setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 + 1),
                setStackSize(IngotList.Infinity_Catalyst_Ingot.copy(), 64),
                setStackSize(IngotList.Infinity_Ingot.copy(), 50),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 8))
            .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 44))
            .itemOutputs(setStackSize(HatchList.Wireless_Assembly_line_Reception_Connector.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Wireless Data Bank Transmission Connector"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#36")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Wireless_Data_Bank_Transmission_Connector.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 18),
                setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 16),

                // Ingot List
                setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 8),
                setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 + 1),
                setStackSize(IngotList.Infinity_Catalyst_Ingot.copy(), 64),
                setStackSize(IngotList.Infinity_Ingot.copy(), 50),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 8))
            .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 44))
            .itemOutputs(setStackSize(HatchList.Wireless_Data_Bank_Transmission_Connector.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // Wireless Energy Hatch
        {
            // 1A Wireless Energy Hatch
            {
                // "ULV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#37")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_ULV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.ULV, 9),

                        // Ingot List
                        setStackSize(IngotList.Cast_Iron_Ingot.copy(), 8),
                        setStackSize(IngotList.Iron_Ingot.copy(), 1),
                        setStackSize(IngotList.Lead_Ingot.copy(), 11))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_ULV.copy(), 1))
                    .eut(RECIPE_LV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "LV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#38")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_LV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.LV, 9),

                        // Ingot List
                        setStackSize(IngotList.Iron_Ingot.copy(), 1),
                        setStackSize(IngotList.Steel_Ingot.copy(), 12),
                        setStackSize(IngotList.Tin_Ingot.copy(), 2))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_LV.copy(), 1))
                    .eut(RECIPE_MV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "MV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#39")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_MV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.MV, 9),

                        // Ingot List
                        setStackSize(IngotList.Aluminium_Ingot.copy(), 12),
                        setStackSize(IngotList.Steel_Ingot.copy(), 1))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_MV.copy(), 1))
                    .eut(RECIPE_HV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "HV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#40")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_HV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.HV, 9),

                        // Ingot List
                        setStackSize(IngotList.Stainless_Steel_Ingot.copy(), 8),
                        setStackSize(IngotList.Steel_Ingot.copy(), 1))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_HV.copy(), 1))
                    .eut(RECIPE_EV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "EV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#41")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_EV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.EV, 9),

                        // Ingot List
                        setStackSize(IngotList.Titanium_Ingot.copy(), 8),
                        setStackSize(IngotList.Tungstensteel_Ingot.copy(), 4))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_EV.copy(), 1))
                    .eut(RECIPE_IV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "IV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#42")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_IV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.IV, 9),
                        setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 1),

                        // Ingot List
                        setStackSize(IngotList.Iridium_Ingot.copy(), 4),
                        setStackSize(IngotList.Tungsten_Ingot.copy(), 1),
                        setStackSize(IngotList.Tungstensteel_Ingot.copy(), 8))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_IV.copy(), 1))
                    .eut(RECIPE_LuV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "LuV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#43")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_LuV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.LuV, 10),
                        setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 4),

                        // Ingot List
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 2),
                        setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 2),
                        setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 8),
                        setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 2))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_LuV.copy(), 1))
                    .eut(RECIPE_ZPM)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "ZPM Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#44")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_ZPM.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 10),
                        setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 4),

                        // Ingot List
                        setStackSize(IngotList.Europium_Ingot.copy(), 28),
                        setStackSize(IngotList.Iridium_Ingot.copy(), 8),
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 2),
                        setStackSize(IngotList.Naquadah_Ingot.copy(), 1),
                        setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 20))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_ZPM.copy(), 1))
                    .eut(RECIPE_UV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#45")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_UV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UV, 10),
                        setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 4),

                        // Ingot List
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 3),
                        setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 12),
                        setStackSize(IngotList.Naquadah_Ingot.copy(), 12),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 18))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_UV.copy(), 1))
                    .eut(RECIPE_UHV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UHV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#46")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_UHV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UHV, 10),
                        setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 12),

                        // Ingot List
                        setStackSize(IngotList.Bedrockium_Ingot.copy(), 8),
                        setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 36),
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 5),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 39))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_UHV.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UEV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#47")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_UEV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 10),
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 8),

                        // Ingot List
                        setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 9),
                        setStackSize(IngotList.Infinity_Ingot.copy(), 58))
                    .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 56))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_UEV.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UIV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#48")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_UIV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 10),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 8),

                        // Ingot List
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 56))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_UIV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UMV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#49")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_UMV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UMV, 10),
                        setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 8))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_UMV.copy(), 1))
                    .eut(RECIPE_UXV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UXV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#50")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UXV, 8),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 20),
                        setStackSize(IngotList.Magmatter_Ingot.copy(), 41),
                        setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 64 + 16),
                        setStackSize(IngotList.Universium_Ingot.copy(), 56))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_UXV.copy(), 1))
                    .eut(RECIPE_MAX)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);
            }

            // 4A Wireless Energy Hatch
            {
                // "EV 4A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#51")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4_EV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.EV, 8),

                        // Ingot List
                        setStackSize(IngotList.Titanium_Ingot.copy(), 10),
                        setStackSize(IngotList.Tungstensteel_Ingot.copy(), 4))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4_EV.copy(), 1))
                    .eut(RECIPE_IV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "IV 4A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#52")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4_IV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.IV, 8),
                        setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 1),

                        // Ingot List
                        setStackSize(IngotList.Iridium_Ingot.copy(), 4),
                        setStackSize(IngotList.Tungsten_Ingot.copy(), 5),
                        setStackSize(IngotList.Tungstensteel_Ingot.copy(), 10))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4_IV.copy(), 1))
                    .eut(RECIPE_LuV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "LuV 4A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#53")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4_LuV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.LuV, 10),
                        setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 2),

                        // Ingot List
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 2),
                        setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 2),
                        setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 10),
                        setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 2))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4_LuV.copy(), 1))
                    .eut(RECIPE_ZPM)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "ZPM 4A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#54")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4_ZPM.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 10),
                        setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 4),

                        // Ingot List
                        setStackSize(IngotList.Europium_Ingot.copy(), 28),
                        setStackSize(IngotList.Iridium_Ingot.copy(), 10),
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 2),
                        setStackSize(IngotList.Naquadah_Ingot.copy(), 6),
                        setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 20))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4_ZPM.copy(), 1))
                    .eut(RECIPE_UV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UV 4A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#55")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4_UV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UV, 10),
                        setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 4),

                        // Ingot List
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 3),
                        setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 16),
                        setStackSize(IngotList.Naquadah_Ingot.copy(), 12),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 18),
                        setStackSize(IngotList.Trinium_Ingot.copy(), 1))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4_UV.copy(), 1))
                    .eut(RECIPE_UHV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UHV 4A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#56")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4_UHV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UHV, 10),
                        setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 24),

                        // Ingot List
                        setStackSize(IngotList.Bedrockium_Ingot.copy(), 8),
                        setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 36),
                        setStackSize(IngotList.Fluxed_Electrum_Ingot.copy(), 1),
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 5),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 39),
                        setStackSize(IngotList.Samarium_Ingot.copy(), 1))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4_UHV.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UEV 4A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#57")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4_UEV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 10),
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 8),

                        // Ingot List
                        setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 10),
                        setStackSize(IngotList.Infinity_Ingot.copy(), 64 + 4))
                    .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 56))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4_UEV.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UIV 4A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#58")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4_UIV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 10),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 8),

                        // Ingot List
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 58))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4_UIV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UMV 4A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#59")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4_UMV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UMV, 10),
                        setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 8))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4_UMV.copy(), 1))
                    .eut(RECIPE_UXV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UXV 4A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#60")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UXV, 10),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 20),
                        setStackSize(IngotList.Magmatter_Ingot.copy(), 42),
                        setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 64 + 17),
                        setStackSize(IngotList.Universium_Ingot.copy(), 56))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4_UXV.copy(), 1))
                    .eut(RECIPE_MAX)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);
            }

            // 16A Wireless Energy Hatch
            {
                // "EV 16A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#61")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16_EV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.EV, 8),

                        // Ingot List
                        setStackSize(IngotList.Titanium_Ingot.copy(), 22),
                        setStackSize(IngotList.Tungstensteel_Ingot.copy(), 4))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16_EV.copy(), 1))
                    .eut(RECIPE_IV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "IV 16A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#61")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16_IV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.IV, 8),
                        setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 1),

                        // Ingot List
                        setStackSize(IngotList.Iridium_Ingot.copy(), 4),
                        setStackSize(IngotList.Tungsten_Ingot.copy(), 16),
                        setStackSize(IngotList.Tungstensteel_Ingot.copy(), 22))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16_IV.copy(), 1))
                    .eut(RECIPE_LuV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "LuV 16A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#62")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16_LuV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.LuV, 12),
                        setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 4),

                        // Ingot List
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 2),
                        setStackSize(IngotList.Naquadah_Ingot.copy(), 1),
                        setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 2),
                        setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 22),
                        setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 2))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16_LuV.copy(), 1))
                    .eut(RECIPE_ZPM)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "ZPM 16A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#63")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16_ZPM.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 10),
                        setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 4),

                        // Ingot List
                        setStackSize(IngotList.Europium_Ingot.copy(), 28),
                        setStackSize(IngotList.Iridium_Ingot.copy(), 22),
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 2),
                        setStackSize(IngotList.Naquadah_Ingot.copy(), 21),
                        setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 21))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16_ZPM.copy(), 1))
                    .eut(RECIPE_UV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UV 16A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#64")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16_UV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UV, 10),
                        setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 4),

                        // Ingot List
                        setStackSize(IngotList.Bedrockium_Ingot.copy(), 1),
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 3),
                        setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 30),
                        setStackSize(IngotList.Naquadah_Ingot.copy(), 12),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 18),
                        setStackSize(IngotList.Trinium_Ingot.copy(), 5))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16_UV.copy(), 1))
                    .eut(RECIPE_UHV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UHV 16A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#65")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16_UHV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UHV, 10),
                        setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 56),

                        // Ingot List
                        setStackSize(IngotList.Bedrockium_Ingot.copy(), 8),
                        setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 36),
                        setStackSize(IngotList.Fluxed_Electrum_Ingot.copy(), 5),
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 5),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 39))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16_UHV.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UEV 16A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#66")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16_UEV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 10),
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 8),

                        // Ingot List
                        setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 9),
                        setStackSize(IngotList.Infinity_Ingot.copy(), 64 + 8))
                    .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 56))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16_UEV.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UIV 16A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#67")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16_UIV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 10),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 8),

                        // Ingot List
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 + 6))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16_UIV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UMV 16A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#68")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16_UMV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UMV, 10),
                        setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 8))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16_UMV.copy(), 1))
                    .eut(RECIPE_UXV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UXV 16A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#69")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UXV, 10),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 24),
                        setStackSize(IngotList.Magmatter_Ingot.copy(), 48),
                        setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 64 + 23),
                        setStackSize(IngotList.Universium_Ingot.copy(), 56))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16_UXV.copy(), 1))
                    .eut(RECIPE_MAX)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);
            }

            // 64A Wireless Energy Hatch
            {
                // "EV 64A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#70")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch64_EV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.EV, 8),

                        // Ingot List
                        setStackSize(IngotList.Titanium_Ingot.copy(), 36),
                        setStackSize(IngotList.Tungsten_Ingot.copy(), 8),
                        setStackSize(IngotList.Tungstensteel_Ingot.copy(), 4))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch64_EV.copy(), 1))
                    .eut(RECIPE_IV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "IV 64A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#71")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch64_IV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.IV, 8),
                        setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 1),

                        // Ingot List
                        setStackSize(IngotList.Iridium_Ingot.copy(), 4),
                        setStackSize(IngotList.Tungsten_Ingot.copy(), 56),
                        setStackSize(IngotList.Tungstensteel_Ingot.copy(), 36))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch64_IV.copy(), 1))
                    .eut(RECIPE_LuV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "LuV 64A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#72")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch64_LuV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.LuV, 12),
                        setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 2),

                        // Ingot List
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 2),
                        setStackSize(IngotList.Naquadah_Ingot.copy(), 8),
                        setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 2),
                        setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 36),
                        setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 2))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch64_LuV.copy(), 1))
                    .eut(RECIPE_ZPM)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "ZPM 64A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#73")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch64_ZPM.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 10),
                        setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 4),

                        // Ingot List
                        setStackSize(IngotList.Europium_Ingot.copy(), 28),
                        setStackSize(IngotList.Iridium_Ingot.copy(), 36),
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 2),
                        setStackSize(IngotList.Naquadah_Ingot.copy(), 64 + 13),
                        setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 28))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch64_ZPM.copy(), 1))
                    .eut(RECIPE_UV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UV 64A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#74")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch64_UV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UV, 10),
                        setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 4),

                        // Ingot List
                        setStackSize(IngotList.Bedrockium_Ingot.copy(), 7),
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 3),
                        setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 + 9),
                        setStackSize(IngotList.Naquadah_Ingot.copy(), 12),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 18),
                        setStackSize(IngotList.Trinium_Ingot.copy(), 21))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch64_UV.copy(), 1))
                    .eut(RECIPE_UHV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UHV 64A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#75")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch64_UHV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UHV, 10),
                        setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 2 + 4),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 2),

                        // Ingot List
                        setStackSize(IngotList.Bedrockium_Ingot.copy(), 16),
                        setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 36),
                        setStackSize(IngotList.Fluxed_Electrum_Ingot.copy(), 21),
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 5),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 39))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch64_UHV.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UEV 64A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#76")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch64_UEV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 10),
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 8),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 2),

                        // Ingot List
                        setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 9),
                        setStackSize(IngotList.Infinity_Ingot.copy(), 64 + 22))
                    .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 56))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch64_UEV.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UIV 64A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#77")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch64_UIV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 10),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 8),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 3),

                        // Ingot List
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 + 20))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch64_UIV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UMV 64A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#78")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch64_UMV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UMV, 10),
                        setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 8),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 3))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch64_UMV.copy(), 1))
                    .eut(RECIPE_UXV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UXV 64A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#79")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch64_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UXV, 10),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 28),
                        setStackSize(IngotList.Magmatter_Ingot.copy(), 55),
                        setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 64 + 30),
                        setStackSize(IngotList.Universium_Ingot.copy(), 57))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch64_UXV.copy(), 1))
                    .eut(RECIPE_MAX)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);
            }

            // UXV Wireless Energy Hatch
            {
                // "UXV 256A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#80")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch256_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 3 + 16),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 3),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 9),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 20),

                        // Ingot List
                        setStackSize(IngotList.Eternity_Ingot.copy(), 64 * 4 + 32),
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 20),
                        setStackSize(IngotList.Magmatter_Ingot.copy(), 64 + 8),
                        setStackSize(
                            IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(),
                            64 * 4 + 36),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 9 + 32),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 32),
                        setStackSize(IngotList.Universium_Ingot.copy(), 64 + 56))
                    .fluidInputs(
                        requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * 32))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch256_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UXV 1,024A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#81")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch1024_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 3 + 32),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 2 + 16),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 9),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 40),

                        // Ingot List
                        setStackSize(IngotList.Eternity_Ingot.copy(), 64 * 4 + 32),
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 36),
                        setStackSize(IngotList.Magmatter_Ingot.copy(), 64 * 2 + 12),
                        setStackSize(
                            IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(),
                            64 * 6 + 52),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 11),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 32),
                        setStackSize(IngotList.Universium_Ingot.copy(), 64 * 3 + 48))
                    .fluidInputs(
                        requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * 32))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch1024_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UXV 4,096A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#82")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4096_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 4),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 2 + 32),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 9),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 + 16),

                        // Ingot List
                        setStackSize(IngotList.Eternity_Ingot.copy(), 64 * 4 + 32),
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 64 + 4),
                        setStackSize(IngotList.Magmatter_Ingot.copy(), 64 * 4 + 20),
                        setStackSize(
                            IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(),
                            64 * 11 + 20),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 14),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 32),
                        setStackSize(IngotList.Universium_Ingot.copy(), 64 * 7 + 32))
                    .fluidInputs(
                        requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * 32))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4096_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UXV 16,384A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#83")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16384_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 5),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 3),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 9),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 * 2 + 32),

                        // Ingot List
                        setStackSize(IngotList.Eternity_Ingot.copy(), 64 * 4 + 32),
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 64 * 2 + 4),
                        setStackSize(IngotList.Magmatter_Ingot.copy(), 64 * 8 + 36),
                        setStackSize(
                            IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(),
                            64 * 20 + 20),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 20),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 32),
                        setStackSize(IngotList.Universium_Ingot.copy(), 64 * 15))
                    .fluidInputs(
                        requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * 32))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16384_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UXV 65,536A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#84")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch65536_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 7),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 9),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 * 5),

                        // Ingot List
                        setStackSize(IngotList.Eternity_Ingot.copy(), 64 * 4 + 32),
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 64 * 4 + 4),
                        setStackSize(IngotList.Magmatter_Ingot.copy(), 64 * 17 + 4),
                        setStackSize(
                            IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(),
                            64 * 38 + 20),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 32),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 32),
                        setStackSize(IngotList.Universium_Ingot.copy(), 64 * 30))
                    .fluidInputs(
                        requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * 32))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch65536_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UXV 262,144A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#85")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch262144_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 11),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 6),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 9),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 * 10),

                        // Ingot List
                        setStackSize(IngotList.Eternity_Ingot.copy(), 64 * 4 + 32),
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 64 * 8 + 4),
                        setStackSize(IngotList.Magmatter_Ingot.copy(), 64 * 34 + 4),
                        setStackSize(
                            IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(),
                            64 * 74 + 20),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 56),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 32),
                        setStackSize(IngotList.Universium_Ingot.copy(), 64 * 60))
                    .fluidInputs(
                        requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * 32))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch262144_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UXV 262,144A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#86")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch1048576_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 19),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 10),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 9),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 * 20),

                        // Ingot List
                        setStackSize(IngotList.Eternity_Ingot.copy(), 64 * 4 + 32),
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 64 * 16 + 4),
                        setStackSize(IngotList.Magmatter_Ingot.copy(), 64 * 68 + 4),
                        setStackSize(
                            IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(),
                            64 * 146 + 20),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 104),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 32),
                        setStackSize(IngotList.Universium_Ingot.copy(), 64 * 120))
                    .fluidInputs(
                        requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * 32))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch1048576_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UXV 4,194,304A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#87")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4194304_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 35),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 18),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 9),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 * 40),

                        // Ingot List
                        setStackSize(IngotList.Eternity_Ingot.copy(), 64 * 4 + 32),
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 64 * 32 + 4),
                        setStackSize(IngotList.Magmatter_Ingot.copy(), 64 * 132 + 4),
                        setStackSize(
                            IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(),
                            64 * 290 + 20),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 200),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 32),
                        setStackSize(IngotList.Universium_Ingot.copy(), 64 * 240))
                    .fluidInputs(
                        requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * 32))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4194304_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "UXV 16,777,216A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#88")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch1677216_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 67),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 34),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 9),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 * 80),

                        // Ingot List
                        setStackSize(IngotList.Eternity_Ingot.copy(), 64 * 4 + 32),
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 64 * 64 + 4),
                        setStackSize(IngotList.Magmatter_Ingot.copy(), 64 * 264 + 4),
                        setStackSize(
                            IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(),
                            64 * 578 + 20),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 392),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 32),
                        setStackSize(IngotList.Universium_Ingot.copy(), 64 * 480))
                    .fluidInputs(
                        requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * 32))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch1677216_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);
            }
        }

        // Special Laser Hatch
        {
            // "UMV 4,194,304A/t Laser Source Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#89")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Laser_Source_Hatch4194304_UMV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 16),

                    // Ingot List
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 160 + 8))
                .itemOutputs(setStackSize(HatchList.Laser_Source_Hatch4194304_UMV.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(100 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UXV 4,194,304A/t Laser Source Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#90")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Laser_Source_Hatch4194304_UXV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 16),
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 8),

                    // Ingot List
                    setStackSize(IngotList.Kevlar_Ingot.copy(), 64 * 32),
                    setStackSize(IngotList.Magmatter_Ingot.copy(), 64 * 136),
                    setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 64 * 288),
                    setStackSize(IngotList.Universium_Ingot.copy(), 64 * 248))
                .itemOutputs(setStackSize(HatchList.Laser_Source_Hatch4194304_UXV.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(100 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UXV 16,777,216A/t Laser Source Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#91")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Laser_Source_Hatch1677216_UXV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 32),
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 16),

                    // Ingot List
                    setStackSize(IngotList.Kevlar_Ingot.copy(), 64 * 64),
                    setStackSize(IngotList.Magmatter_Ingot.copy(), 64 * 272),
                    setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 64 * 576),
                    setStackSize(IngotList.Universium_Ingot.copy(), 64 * 496))
                .itemOutputs(setStackSize(HatchList.Laser_Source_Hatch1677216_UXV.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(110 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Legendary Laser Source Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#92")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Laser_Source_Hatch_Legendary.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 64),
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 32),

                    // Ingot List
                    setStackSize(IngotList.Kevlar_Ingot.copy(), 64 * 128),
                    setStackSize(IngotList.Magmatter_Ingot.copy(), 64 * 554),
                    setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 64 * 1152),
                    setStackSize(IngotList.Universium_Ingot.copy(), 64 * 960))
                .itemOutputs(setStackSize(HatchList.Laser_Source_Hatch_Legendary.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UMV 4,194,304A/t Laser Target Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#93")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Laser_Target_Hatch4194304_UMV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 16),

                    // Ingot List
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 160))
                .itemOutputs(setStackSize(HatchList.Laser_Target_Hatch4194304_UMV.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(100 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UXV 4,194,304A/t Laser Target Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#94")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Laser_Target_Hatch4194304_UXV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 16),
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 8),

                    // Ingot List
                    setStackSize(IngotList.Kevlar_Ingot.copy(), 64 * 32),
                    setStackSize(IngotList.Magmatter_Ingot.copy(), 64 * 136),
                    setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 64 * 288),
                    setStackSize(IngotList.Universium_Ingot.copy(), 64 * 240))
                .itemOutputs(setStackSize(HatchList.Laser_Target_Hatch4194304_UXV.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(100 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UXV 16,777,216A/t Laser Target Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#95")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Laser_Target_Hatch1677216_UXV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 32),
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 16),

                    // Ingot List
                    setStackSize(IngotList.Kevlar_Ingot.copy(), 64 * 64),
                    setStackSize(IngotList.Magmatter_Ingot.copy(), 64 * 272),
                    setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 64 * 576),
                    setStackSize(IngotList.Universium_Ingot.copy(), 64 * 580))
                .itemOutputs(setStackSize(HatchList.Laser_Target_Hatch1677216_UXV.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(110 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Legendary Laser Target Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#96")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Laser_Target_Hatch_Legendary.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 64),
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 32),

                    // Ingot List
                    setStackSize(IngotList.Kevlar_Ingot.copy(), 64 * 128),
                    setStackSize(IngotList.Magmatter_Ingot.copy(), 64 * 554),
                    setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 64 * 1152),
                    setStackSize(IngotList.Universium_Ingot.copy(), 64 * 960))
                .itemOutputs(setStackSize(HatchList.Laser_Target_Hatch_Legendary.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // ME Bus/Hatch
        {
            // "Advanced Stocking Input Bus (ME)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#97")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Advanced_Stocking_Input_Bus_ME.copy(), 0),

                    // Ingot List
                    setStackSize(IngotList.Platinum_Ingot.copy(), 8),
                    setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 8),
                    setStackSize(IngotList.Titanium_Ingot.copy(), 24))
                .itemOutputs(setStackSize(HatchList.Advanced_Stocking_Input_Bus_ME.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Crafting Input Bus (ME)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#98")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Crafting_Input_Bus_ME.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 43),

                    // Ingot List
                    setStackSize(IngotList.Platinum_Ingot.copy(), 14),
                    setStackSize(IngotList.Titanium_Ingot.copy(), 64 + 29))
                .itemOutputs(setStackSize(HatchList.Crafting_Input_Bus_ME.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // Neutron Accelerator
        {
            // "Neutron Accelerator LuV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#99")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Neutron_Accelerator_LuV.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 32),

                    // Ingot List
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 2),
                    setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 8),
                    setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 2))
                .itemOutputs(setStackSize(HatchList.Neutron_Accelerator_LuV.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Neutron Accelerator ZPM"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#100")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Neutron_Accelerator_ZPM.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 32),

                    // Ingot List
                    setStackSize(IngotList.Europium_Ingot.copy(), 48),
                    setStackSize(IngotList.Iridium_Ingot.copy(), 8),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 10),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 14),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 1))
                .itemOutputs(setStackSize(HatchList.Neutron_Accelerator_ZPM.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Neutron Accelerator UV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#101")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Neutron_Accelerator_UV.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 32),

                    // Ingot List
                    setStackSize(IngotList.Americium_Ingot.copy(), 64 + 32),
                    setStackSize(IngotList.Europium_Ingot.copy(), 16),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 4),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 16),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 18),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 18),
                    setStackSize(IngotList.Osmium_Ingot.copy(), 16),
                    setStackSize(IngotList.Samarium_Ingot.copy(), 4))
                .itemOutputs(setStackSize(HatchList.Neutron_Accelerator_UV.copy(), 1))
                .eut(RECIPE_UV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Neutron Accelerator UHV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#102")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Neutron_Accelerator_UHV.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 40),

                    // Ingot List
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 8),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 22),
                    setStackSize(IngotList.Fluxed_Electrum_Ingot.copy(), 16),
                    setStackSize(IngotList.Kevlar_Ingot.copy(), 24),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 8),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 36),
                    setStackSize(IngotList.Samarium_Ingot.copy(), 4))
                .itemOutputs(setStackSize(HatchList.Neutron_Accelerator_UHV.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Neutron Accelerator UEV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#103")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Neutron_Accelerator_UEV.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 32),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 32),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 56),
                    setStackSize(IngotList.Kevlar_Ingot.copy(), 64 * 2 + 16),
                    setStackSize(IngotList.Metastable_Oganesson_Ingot.copy(), 3),
                    setStackSize(IngotList.Samarium_Ingot.copy(), 4))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 36))
                .itemOutputs(setStackSize(HatchList.Neutron_Accelerator_UEV.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Neutron Accelerator UIV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#104")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Neutron_Accelerator_UIV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 24),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 4 + 16),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 44),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 16),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 5 + 20),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 52))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 12),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 36))
                .itemOutputs(setStackSize(HatchList.Neutron_Accelerator_UIV.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Neutron Accelerator UMV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#105")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Neutron_Accelerator_UMV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 12),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 2 + 32),

                    // Ingot List
                    setStackSize(IngotList.Mellion_Ingot.copy(), 16),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 5 + 20),
                    setStackSize(IngotList.Shirabon_Ingot.copy(), 3))
                .itemOutputs(setStackSize(HatchList.Neutron_Accelerator_UMV.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // "Object Holder"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#106")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Object_Holder.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 42),
                setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 4),

                // Ingot List
                setStackSize(IngotList.Chromatic_Glass_Ingot.copy(), 1),
                setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 1),
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 4 + 56),
                setStackSize(IngotList.Iridium_Ingot.copy(), 39),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 13),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 2 + 9),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 5),
                setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 4),
                setStackSize(IngotList.Osmiridium_Ingot.copy(), 32))
            .itemOutputs(setStackSize(HatchList.Object_Holder.copy(), 1))
            .eut(RECIPE_UV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Turbine Housing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#107")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Turbine_Housing.copy(), 0),

                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 52),

                // Ingot List
                setStackSize(IngotList.Advanced_Nitinol_Ingot.copy(), 56),
                setStackSize(IngotList.Americium_Ingot.copy(), 64 * 36),
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 18),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 2 + 16),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 16 + 16),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 10 + 8),
                setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 9 + 24),
                setStackSize(IngotList.Osmium_Ingot.copy(), 32),
                setStackSize(IngotList.Platinum_Ingot.copy(), 32),
                setStackSize(IngotList.Titansteel_Ingot.copy(), 6),
                setStackSize(IngotList.Trinium_Naquadah_Carbonite_Ingot.copy(), 12),
                setStackSize(IngotList.Zeron_100_Ingot.copy(), 64 * 4 + 12))
            .itemOutputs(setStackSize(HatchList.Turbine_Housing.copy(), 4))
            .eut(RECIPE_UV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Uncertainty Resolution"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Item#108")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Uncertainty_Resolution.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64),

                // Ingot List
                setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64),
                setStackSize(IngotList.Infinity_Ingot.copy(), 36),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 18),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 + 26),
                setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 5),
                setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 2 + 8))
            .fluidInputs(
                requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 2 + 52)))
            .itemOutputs(setStackSize(HatchList.Uncertainty_Resolution.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(200 * SECONDS)
            .addTo(AssemblyLineItemRecipe);
    }
}
