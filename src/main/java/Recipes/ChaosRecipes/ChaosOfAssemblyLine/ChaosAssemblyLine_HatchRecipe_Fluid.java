package Recipes.ChaosRecipes.ChaosOfAssemblyLine;

import EnumList.EnumFluidList.FluidList;
import EnumList.EnumFluidList.MoltenList;
import EnumList.EnumItemList.EnumGTList.CircuitList;
import EnumList.EnumItemList.EnumGTList.GTBlockList;
import EnumList.EnumItemList.EnumGTList.GTItemList;
import EnumList.EnumItemList.EnumGTList.GTPPList;
import EnumList.EnumItemList.EnumGTList.HatchList;
import EnumList.EnumItemList.EnumGTList.MultiMachineCasingList;
import EnumList.EnumItemList.EnumGTList.WireList;
import EnumList.EnumItemList.EnumModList.AE2FluidCraftingList;
import EnumList.EnumItemList.EnumModList.AmunRaList;
import EnumList.EnumItemList.EnumModList.GTNHIntergalacticList;
import EnumList.EnumItemList.EnumModList.GTNHLanthanidesList;
import EnumList.EnumItemList.EnumModList.GoodGeneratorList;
import EnumList.EnumItemList.EnumModList.KekzTechList;
import EnumList.EnumItemList.EnumModList.TecTechList;
import EnumList.EnumItemList.EnumOreProductList.IngotList;
import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.util.GTUtility;
import util.ChaosAssemblyRecipeBuilder;

import static Recipes.ChaosRecipes.ChaosRecipeMap.AssemblyLineFluidRecipe;
import static Recipes.ChaosRecipes.ChaosRecipeMap.AssemblyLineFluidRecipe;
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

public class ChaosAssemblyLine_HatchRecipe_Fluid {
    public static void addChaosAssemblyLine_HatchRecipe_Fluid() {
// "Antimatter Hatch"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#1")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Antimatter_Hatch.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 2),
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 4))
            .fluidInputs(
                requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 64),
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 13)),
                requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 4)),
                requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 9)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 64),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 6)),
                requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 6)),
                requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 4)))
            .itemOutputs(setStackSize(HatchList.Antimatter_Hatch.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Auto-Taping Maintenance Hatch"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#2")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Auto_Taping_Maintenance_Hatch.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 5)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 64),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 64),
                requiredFluid(MoltenList.Molten_Naquadah, 144 * 64),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * 64),
                requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 2)),
                requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 16)
            )
            .itemOutputs(setStackSize(HatchList.Auto_Taping_Maintenance_Hatch.copy(), 1))
            .eut(RECIPE_UV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Beam Input Hatch"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#3")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Beam_Input_Hatch.copy(), 0))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 16),
                requiredFluid(MoltenList.Molten_Titanium, 144 * 16),
                requiredFluid(MoltenList.Molten_Tungstencarbide, 144 * 16)
            )
            .itemOutputs(setStackSize(HatchList.Beam_Input_Hatch.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Beam Output Hatch"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#4")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Beam_Output_Hatch.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 16),
                setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 16))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * 16),
                requiredFluid(MoltenList.Molten_Titanium, 144 * 32),
                requiredFluid(MoltenList.Molten_Tungstencarbide, 144 * 16),
                requiredFluid(MoltenList.Molten_Tungstensteel, 144 * 16),
                requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 16)
            )
            .itemOutputs(setStackSize(HatchList.Beam_Output_Hatch.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(240 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // Bose-Einstein Condensate
        {
            // "Bose-Einstein Condensate Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#5")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Bose_Einstein_Condensate_Hatch.copy(), 0))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 9)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 32),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 16),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 2)))
                .itemOutputs(setStackSize(HatchList.Bose_Einstein_Condensate_Hatch.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Nanite Tier Detector Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#6")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Nanite_Tier_Detector_Hatch.copy(), 0))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 9)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 16),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 64),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 48))
                .itemOutputs(setStackSize(HatchList.Nanite_Tier_Detector_Hatch.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Bose-Einstein Condensate Detector Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#7")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Bose_Einstein_Condensate_Detector_Hatch.copy(), 0))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 26)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 48),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 32),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Shijima, 144 * 16),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 2)))
                .itemOutputs(setStackSize(HatchList.Bose_Einstein_Condensate_Detector_Hatch.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Line-Of-Sight Connector Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#8")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Line_Of_Sight_Connector_Hatch.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 4))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 11)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 32),
                    requiredFluid(MoltenList.Molten_Enriched_Naquadah, 144 * 16),
                    requiredFluid(MoltenList.Molten_Hypogen, 144 * 16),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 + 16)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 22)),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 64))
                .itemOutputs(setStackSize(HatchList.Line_Of_Sight_Connector_Hatch.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Teleportation Node Controller Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#9")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Teleportation_Node_Controller_Hatch.copy(), 0))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 8)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 + 16)))
                .itemOutputs(setStackSize(HatchList.Teleportation_Node_Controller_Hatch.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // "Bulk Catalyst Housing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#10")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Bulk_Catalyst_Housing.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 32))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 4 + 32)),
                requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 48),
                requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 19 + 16)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 + 32)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 4 + 16)))
            .itemOutputs(setStackSize(HatchList.Bulk_Catalyst_Housing.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Cloud Computation Client Hatch"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#11")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Cloud_Computation_Client_Hatch.copy(), 0))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Shirabon, 144 * 16)
            )
            .itemOutputs(setStackSize(HatchList.Cloud_Computation_Client_Hatch.copy(), 1))
            .eut(RECIPE_UMV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Cloud Computation Server Hatch"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#12")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Cloud_Computation_Server_Hatch.copy(), 0))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Shirabon, 144 * 16)
            )
            .itemOutputs(setStackSize(HatchList.Cloud_Computation_Server_Hatch.copy(), 1))
            .eut(RECIPE_UMV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Data Orb Repository"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#13")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Data_Orb_Repository.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 + 48))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Cinobite_A243, 144 * 32),
                requiredFluid(MoltenList.Molten_Iridium, 144 * 16),
                requiredFluid(MoltenList.Molten_Pikyonium_64B, 144 * 64),
                requiredFluid(MoltenList.Molten_Platinum, 144 * (64 * 2)),
                requiredFluid(MoltenList.Molten_Titanium, 144 * 16),
                requiredFluid(MoltenList.Molten_Zeron_100, 144 * 16)
            )
            .itemOutputs(setStackSize(HatchList.Data_Orb_Repository.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Energized Wireless Dynamo Hatch"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#14")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Energized_Wireless_Dynamo_Hatch.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 3),
                setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 32),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 16))
            .fluidInputs(
                requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * 16),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 6)),
                requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 22 + 48)))
            .itemOutputs(setStackSize(HatchList.Energized_Wireless_Dynamo_Hatch.copy(), 1))
            .eut(RECIPE_UMV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // Energy hatch and dynamo hatch of LuV - UHV
        {
            // "LuV Dynamo Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#15")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Dynamo_Hatch_LuV.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 16)
                )
                .itemOutputs(setStackSize(HatchList.Dynamo_Hatch_LuV.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "ZPM Dynamo Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#16")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Dynamo_Hatch_ZPM.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Iridium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16)
                )
                .itemOutputs(setStackSize(HatchList.Dynamo_Hatch_ZPM.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UV Dynamo Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#17")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Dynamo_Hatch_UV.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Americium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * 16),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * 32)
                )
                .itemOutputs(setStackSize(HatchList.Dynamo_Hatch_UV.copy(), 1))
                .eut(RECIPE_UV)
                .duration(40 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UHV Dynamo Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#18")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Dynamo_Hatch_UHV.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * 48)
                )
                .itemOutputs(setStackSize(HatchList.Dynamo_Hatch_UHV.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UEV Dynamo Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#19")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Dynamo_Hatch_UEV.copy(), 0))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 64),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 64))
                .itemOutputs(setStackSize(HatchList.Dynamo_Hatch_UEV.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UIV Dynamo Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#20")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Dynamo_Hatch_UIV.copy(), 0))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 64),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 64))
                .itemOutputs(setStackSize(HatchList.Dynamo_Hatch_UIV.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UMV Dynamo Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#21")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Dynamo_Hatch_UMV.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * 64)
                )
                .itemOutputs(setStackSize(HatchList.Dynamo_Hatch_UMV.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UXV Dynamo Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#22")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Dynamo_Hatch_UXV.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Kevlar, 144 * 16),
                    requiredFluid(MoltenList.Molten_Magmatter, 144 * 48),
                    requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 + 16)),
                    requiredFluid(MoltenList.Molten_Universium, 144 * 64)
                )
                .itemOutputs(setStackSize(HatchList.Dynamo_Hatch_UXV.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "LuV Energy Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#23")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Energy_Hatch_LuV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 16)
                )
                .itemOutputs(setStackSize(HatchList.Energy_Hatch_LuV.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "ZPM Energy Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#24")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Energy_Hatch_ZPM.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Iridium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16)
                )
                .itemOutputs(setStackSize(HatchList.Energy_Hatch_ZPM.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UV Energy Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#25")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Energy_Hatch_UV.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Americium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * 16),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * 32)
                )
                .itemOutputs(setStackSize(HatchList.Energy_Hatch_UV.copy(), 1))
                .eut(RECIPE_UV)
                .duration(40 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UHV Energy Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#26")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Energy_Hatch_UHV.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * 32)
                )
                .itemOutputs(setStackSize(HatchList.Energy_Hatch_UHV.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UEV Energy Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#27")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Energy_Hatch_UEV.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 16))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 64),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 64))
                .itemOutputs(setStackSize(HatchList.Energy_Hatch_UEV.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UIV Energy Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#28")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Energy_Hatch_UIV.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 16))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 64),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 64))
                .itemOutputs(setStackSize(HatchList.Energy_Hatch_UIV.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UMV Energy Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#29")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Energy_Hatch_UMV.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * 64)
                )
                .itemOutputs(setStackSize(HatchList.Energy_Hatch_UMV.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UXV Energy Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#30")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Energy_Hatch_UXV.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Kevlar, 144 * 16),
                    requiredFluid(MoltenList.Molten_Magmatter, 144 * 32),
                    requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 + 16)),
                    requiredFluid(MoltenList.Molten_Universium, 144 * 64)
                )
                .itemOutputs(setStackSize(HatchList.Energy_Hatch_UXV.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // "Filtered Beam Output Hatch"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#31")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Filtered_Beam_Output_Hatch.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 6)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 32),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 2 + 16)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 8 + 16)),
                requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 3)),
                requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * 16),
                requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 16)
            )
            .itemOutputs(setStackSize(HatchList.Filtered_Beam_Output_Hatch.copy(), 1))
            .eut(RECIPE_UV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Nanite Containment Bus"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#32")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Nanite_Containment_Bus.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 2 + 48),
                setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 16),
                setStackSize(GTItemList.Carbon_Nanites.copy(), 16),
                setStackSize(GTItemList.Neutronium_Nanites.copy(), 16))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 4)),
                requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 8 + 32)),
                requiredFluid(MoltenList.Molten_Enriched_Naquadah_Alloy, 144 * (64 + 32)),
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 4)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 64),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 + 32)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 9)),
                requiredFluid(MoltenList.Molten_Trinium, 144 * (64 * 3)))
            .itemOutputs(setStackSize(HatchList.Nanite_Containment_Bus.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Quantum Uplink ME Connector Hatch"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#33")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Quantum_Uplink_ME_Connector_Hatch.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 32))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 2 + 16)),
                requiredFluid(MoltenList.Molten_Iridium, 144 * 16),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 32),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * 64),
                requiredFluid(MoltenList.Molten_Neutronium, 144 * 64)
            )
            .itemOutputs(setStackSize(HatchList.Quantum_Uplink_ME_Connector_Hatch.copy(), 1))
            .eut(RECIPE_UV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Wireless Assembly Line Reception Connector"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#34")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Wireless_Assembly_line_Reception_Connector.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16),
                setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 16))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * 48),
                requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 64),
                requiredFluid(MoltenList.Molten_Infinity_Catalyst, 144 * 64),
                requiredFluid(MoltenList.Molten_Infinity, 144 * 64))
            .itemOutputs(setStackSize(HatchList.Wireless_Assembly_line_Reception_Connector.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Wireless Data Bank Transmission Connector"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#35")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Wireless_Data_Bank_Transmission_Connector.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16),
                setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 16))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * 48),
                requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 64),
                requiredFluid(MoltenList.Molten_Infinity_Catalyst, 144 * 64),
                requiredFluid(MoltenList.Molten_Infinity, 144 * 64))
            .itemOutputs(setStackSize(HatchList.Wireless_Data_Bank_Transmission_Connector.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // Wireless Energy Hatch
        {
            // 1A Wireless Energy Hatch
            {
                // "ULV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#36")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_ULV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.ULV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Cast_Iron, 144 * 16)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_ULV.copy(), 1))
                    .eut(RECIPE_LV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "LV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#37")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_LV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.LV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Steel_GregTech, 144 * 16)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_LV.copy(), 1))
                    .eut(RECIPE_MV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "MV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#38")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_MV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.MV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Aluminium, 144 * 16)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_MV.copy(), 1))
                    .eut(RECIPE_HV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "HV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#39")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_HV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.HV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Stainless_Steel, 144 * 16)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_HV.copy(), 1))
                    .eut(RECIPE_EV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "EV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#40")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_EV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.EV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Titanium, 144 * 16)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_EV.copy(), 1))
                    .eut(RECIPE_IV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "IV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#41")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_IV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.IV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Tungstensteel, 144 * 16)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_IV.copy(), 1))
                    .eut(RECIPE_LuV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "LuV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#42")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_LuV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.LuV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 16)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_LuV.copy(), 1))
                    .eut(RECIPE_ZPM)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "ZPM Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#43")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_ZPM.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Europium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Iridium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_ZPM.copy(), 1))
                    .eut(RECIPE_UV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#44")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_UV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 16)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_UV.copy(), 1))
                    .eut(RECIPE_UHV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UHV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#45")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_UHV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16),
                        setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Bedrockium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 32)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_UHV.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UEV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#46")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_UEV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 16),
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * 64))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_UEV.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UIV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#47")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_UIV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 16),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 64)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_UIV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UMV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#48")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_UMV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UMV, 16),
                        setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 16))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_UMV.copy(), 1))
                    .eut(RECIPE_UXV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UXV Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#49")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UXV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 16),
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * 48),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_Universium, 144 * 64)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch_UXV.copy(), 1))
                    .eut(RECIPE_MAX)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // 4A Wireless Energy Hatch
            {
                // "EV 4A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#50")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4_EV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.EV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Titanium, 144 * 16)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4_EV.copy(), 1))
                    .eut(RECIPE_IV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "IV 4A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#51")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4_IV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.IV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Tungstensteel, 144 * 16)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4_IV.copy(), 1))
                    .eut(RECIPE_LuV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "LuV 4A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#52")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4_LuV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.LuV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 16)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4_LuV.copy(), 1))
                    .eut(RECIPE_ZPM)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "ZPM 4A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#53")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4_ZPM.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Europium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Iridium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4_ZPM.copy(), 1))
                    .eut(RECIPE_UV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UV 4A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#54")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4_UV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 16)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4_UV.copy(), 1))
                    .eut(RECIPE_UHV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UHV 4A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#55")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4_UHV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16),
                        setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 32))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 48)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4_UHV.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UEV 4A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#56")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4_UEV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 16),
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * 64))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4_UEV.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UIV 4A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#57")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4_UIV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 16),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 64)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4_UIV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UMV 4A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#58")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4_UMV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UMV, 16),
                        setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 16))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4_UMV.copy(), 1))
                    .eut(RECIPE_UXV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UXV 4A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#59")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UXV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 32),
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * 48),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_Universium, 144 * 64)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4_UXV.copy(), 1))
                    .eut(RECIPE_MAX)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // 16A Wireless Energy Hatch
            {
                // "EV 16A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#60")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16_EV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.EV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Titanium, 144 * 16)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16_EV.copy(), 1))
                    .eut(RECIPE_IV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "IV 16A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#61")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16_IV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.IV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Tungsten, 144 * 16),
                        requiredFluid(MoltenList.Molten_Tungstensteel, 144 * 32)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16_IV.copy(), 1))
                    .eut(RECIPE_LuV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "LuV 16A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#62")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16_LuV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.LuV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 32)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16_LuV.copy(), 1))
                    .eut(RECIPE_ZPM)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "ZPM 16A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#63")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16_ZPM.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Europium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Iridium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 32),
                        requiredFluid(MoltenList.Molten_Naquadah, 144 * 32)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16_ZPM.copy(), 1))
                    .eut(RECIPE_UV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UV 16A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#64")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16_UV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 32),
                        requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 16)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16_UV.copy(), 1))
                    .eut(RECIPE_UHV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UHV 16A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#65")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16_UHV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16),
                        setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 48),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 48)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16_UHV.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UEV 16A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#66")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16_UEV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 16),
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * 64))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16_UEV.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UIV 16A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#67")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16_UIV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 16),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 64)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16_UIV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UMV 16A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#68")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16_UMV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UMV, 16),
                        setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 16))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16_UMV.copy(), 1))
                    .eut(RECIPE_UXV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UXV 16A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#69")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UXV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 32),
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * 48),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 + 32)),
                        requiredFluid(MoltenList.Molten_Universium, 144 * 64)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16_UXV.copy(), 1))
                    .eut(RECIPE_MAX)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // 64A Wireless Energy Hatch
            {
                // "EV 64A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#70")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch64_EV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.EV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Titanium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Tungsten, 144 * 16)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch64_EV.copy(), 1))
                    .eut(RECIPE_IV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "IV 64A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#71")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch64_IV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.IV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Tungsten, 144 * 64),
                        requiredFluid(MoltenList.Molten_Tungstensteel, 144 * 32)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch64_IV.copy(), 1))
                    .eut(RECIPE_LuV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "LuV 64A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#72")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch64_LuV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.LuV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                        requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 32)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch64_LuV.copy(), 1))
                    .eut(RECIPE_ZPM)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "ZPM 64A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#73")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch64_ZPM.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Europium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Iridium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 32),
                        requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 + 16))
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch64_ZPM.copy(), 1))
                    .eut(RECIPE_UV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UV 64A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#74")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch64_UV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 16),
                        requiredFluid(MoltenList.Molten_Trinium, 144 * 32)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch64_UV.copy(), 1))
                    .eut(RECIPE_UHV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UHV 64A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#75")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch64_UHV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16),
                        setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 2))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Bedrockium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Fluxed_Electrum, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 48)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch64_UHV.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UEV 64A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#76")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch64_UEV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 16),
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * (64 + 32)))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch64_UEV.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UIV 64A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#77")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch64_UIV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 16),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 + 16))
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch64_UIV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UMV 64A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#78")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch64_UMV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UMV, 16),
                        setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 16))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch64_UMV.copy(), 1))
                    .eut(RECIPE_UXV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UXV 64A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#79")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch64_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UXV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 32),
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * 64),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 + 32)),
                        requiredFluid(MoltenList.Molten_Universium, 144 * 64)
                    )
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch64_UXV.copy(), 1))
                    .eut(RECIPE_MAX)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // UXV Wireless Energy Hatch
            {
                // "UXV 256A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#80")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch256_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 3 + 16),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 3),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * 32),
                        requiredFluid(MoltenList.Molten_Eternity, 144 * (64 * 4 + 32)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 20),
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * 64),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 5)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 9 + 32)),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 32),
                        requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 2)))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch256_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UXV 1,024A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#81")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch1024_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 3 + 32),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 2 + 16),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 48))
                    .fluidInputs(
                        requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * 32),
                        requiredFluid(MoltenList.Molten_Eternity, 144 * (64 * 4 + 32)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 36),
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 2 + 16)),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 7)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 11)),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 32),
                        requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 3 + 48)))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch1024_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UXV 4,096A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#82")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4096_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 4),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 2 + 32),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 + 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * 32),
                        requiredFluid(MoltenList.Molten_Eternity, 144 * (64 * 4 + 32)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 + 4)),
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 4 + 16)),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 11)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 14)),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 32),
                        requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 7 + 32)))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4096_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UXV 16,384A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#83")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch16384_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 5),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 3),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 * 2 + 32))
                    .fluidInputs(
                        requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * 32),
                        requiredFluid(MoltenList.Molten_Eternity, 144 * (64 * 4 + 32)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 2)),
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 8 + 32)),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 20)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 20)),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 32),
                        requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 15)))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch16384_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UXV 65,536A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#84")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch65536_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 7),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 * 5))
                    .fluidInputs(
                        requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * 32),
                        requiredFluid(MoltenList.Molten_Eternity, 144 * (64 * 4 + 32)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 4)),
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 17)),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 38)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 32)),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 32),
                        requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 30)))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch65536_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UXV 262,144A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#85")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch262144_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 11),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 6),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 * 10))
                    .fluidInputs(
                        requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * 32),
                        requiredFluid(MoltenList.Molten_Eternity, 144 * (64 * 4 + 32)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 8)),
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 34)),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 74)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 56)),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 32),
                        requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 60)))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch262144_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UXV 262,144A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#86")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch1048576_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 19),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 10),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 * 20))
                    .fluidInputs(
                        requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * 32),
                        requiredFluid(MoltenList.Molten_Eternity, 144 * (64 * 4 + 32)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 16 + 4)),
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 68 + 4)),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 146)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 104)),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 32),
                        requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 120)))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch1048576_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UXV 4,194,304A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#87")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch4194304_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 35),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 18),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 * 40))
                    .fluidInputs(
                        requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * 32),
                        requiredFluid(MoltenList.Molten_Eternity, 144 * (64 * 4 + 32)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 32)),
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 132)),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 290)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 200)),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 32),
                        requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 240)))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch4194304_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "UXV 16,777,216A Wireless Energy Hatch"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#88")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(HatchList.Wireless_Energy_Hatch1677216_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 67),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 34),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 * 80))
                    .fluidInputs(
                        requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * 32),
                        requiredFluid(MoltenList.Molten_Eternity, 144 * (64 * 4 + 32)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 64)),
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 264)),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 578)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 392)),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 32),
                        requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 480)))
                    .itemOutputs(setStackSize(HatchList.Wireless_Energy_Hatch1677216_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }
        }

        // Special Laser Hatch
        {
            // "UMV 4,194,304A/t Laser Source Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#89")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Laser_Source_Hatch4194304_UMV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 160))
                )
                .itemOutputs(setStackSize(HatchList.Laser_Source_Hatch4194304_UMV.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(100 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UXV 4,194,304A/t Laser Source Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#90")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Laser_Source_Hatch4194304_UXV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 16),
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 8))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 32)),
                    requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 136)),
                    requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 288)),
                    requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 248))
                )
                .itemOutputs(setStackSize(HatchList.Laser_Source_Hatch4194304_UXV.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(100 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UXV 16,777,216A/t Laser Source Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#91")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Laser_Source_Hatch1677216_UXV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 32),
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 64)),
                    requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 272)),
                    requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 576)),
                    requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 496))
                )
                .itemOutputs(setStackSize(HatchList.Laser_Source_Hatch1677216_UXV.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(110 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Legendary Laser Source Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#92")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Laser_Source_Hatch_Legendary.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 64),
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 128)),
                    requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 554)),
                    requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 1152)),
                    requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 960))
                )
                .itemOutputs(setStackSize(HatchList.Laser_Source_Hatch_Legendary.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UMV 4,194,304A/t Laser Target Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#93")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Laser_Target_Hatch4194304_UMV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 160))
                )
                .itemOutputs(setStackSize(HatchList.Laser_Target_Hatch4194304_UMV.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(100 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UXV 4,194,304A/t Laser Target Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#94")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Laser_Target_Hatch4194304_UXV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 16),
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 8))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 32)),
                    requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 136)),
                    requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 288)),
                    requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 240))
                )
                .itemOutputs(setStackSize(HatchList.Laser_Target_Hatch4194304_UXV.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(100 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UXV 16,777,216A/t Laser Target Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#95")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Laser_Target_Hatch1677216_UXV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 32),
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 64)),
                    requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 272)),
                    requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 576)),
                    requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 580))
                )
                .itemOutputs(setStackSize(HatchList.Laser_Target_Hatch1677216_UXV.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(110 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Legendary Laser Target Hatch"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#96")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Laser_Target_Hatch_Legendary.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 64),
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 128)),
                    requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 554)),
                    requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 1152)),
                    requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 960))
                )
                .itemOutputs(setStackSize(HatchList.Laser_Target_Hatch_Legendary.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // ME Bus/Hatch
        {
            // "Advanced Stocking Input Bus (ME)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#97")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Advanced_Stocking_Input_Bus_ME.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Platinum, 144 * 16),
                    requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Titanium, 144 * 16)
                )
                .itemOutputs(setStackSize(HatchList.Advanced_Stocking_Input_Bus_ME.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Crafting Input Bus (ME)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#98")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Crafting_Input_Bus_ME.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Platinum, 144 * 16),
                    requiredFluid(MoltenList.Molten_Titanium, 144 * (64 + 32))
                )
                .itemOutputs(setStackSize(HatchList.Crafting_Input_Bus_ME.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // Neutron Accelerator
        {
            // "Neutron Accelerator LuV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#99")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Neutron_Accelerator_LuV.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 16)
                )
                .itemOutputs(setStackSize(HatchList.Neutron_Accelerator_LuV.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Neutron Accelerator ZPM"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#100")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Neutron_Accelerator_ZPM.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16)
                )
                .itemOutputs(setStackSize(HatchList.Neutron_Accelerator_ZPM.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Neutron Accelerator UV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#101")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Neutron_Accelerator_UV.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Americium, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Europium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * 16),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Osmium, 144 * 16)
                )
                .itemOutputs(setStackSize(HatchList.Neutron_Accelerator_UV.copy(), 1))
                .eut(RECIPE_UV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Neutron Accelerator UHV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#102")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Neutron_Accelerator_UHV.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 48))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Fluxed_Electrum, 144 * 16),
                    requiredFluid(MoltenList.Molten_Kevlar, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * 32)
                )
                .itemOutputs(setStackSize(HatchList.Neutron_Accelerator_UHV.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Neutron Accelerator UEV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#103")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Neutron_Accelerator_UEV.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 32))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 48),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 32),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 64),
                    requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 2 + 16)))
                .itemOutputs(setStackSize(HatchList.Neutron_Accelerator_UEV.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Neutron Accelerator UIV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#104")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Neutron_Accelerator_UIV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 32),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 4 + 16))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 48),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 5 + 16)),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 48))
                .itemOutputs(setStackSize(HatchList.Neutron_Accelerator_UIV.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Neutron Accelerator UMV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#105")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(HatchList.Neutron_Accelerator_UMV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 16),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 2 + 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Mellion, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 5 + 16))
                )
                .itemOutputs(setStackSize(HatchList.Neutron_Accelerator_UMV.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // "Object Holder"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#106")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Object_Holder.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 48))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 5)),
                requiredFluid(MoltenList.Molten_Iridium, 144 * 48),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 2 + 16)),
                requiredFluid(MoltenList.Molten_Osmiridium, 144 * 32)
            )
            .itemOutputs(setStackSize(HatchList.Object_Holder.copy(), 1))
            .eut(RECIPE_UV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Turbine Housing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#107")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Turbine_Housing.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 16))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Advanced_Nitinol, 144 * 16),
                requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 9)),
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 4 + 32)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 32),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 4 + 16)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 2 + 32)),
                requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 2 + 48)),
                requiredFluid(MoltenList.Molten_Zeron_100, 144 * 64)
            )
            .itemOutputs(setStackSize(HatchList.Turbine_Housing.copy(), 1))
            .eut(RECIPE_UV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Uncertainty Resolution"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_HatchRecipe_Fluid#108")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(HatchList.Uncertainty_Resolution.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64))
            .fluidInputs(
                requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 3)),
                requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 64),
                requiredFluid(MoltenList.Molten_Infinity, 144 * 32),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 + 32)),
                requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 5)),
                requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 2)))
            .itemOutputs(setStackSize(HatchList.Uncertainty_Resolution.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(200 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);
    }
}
