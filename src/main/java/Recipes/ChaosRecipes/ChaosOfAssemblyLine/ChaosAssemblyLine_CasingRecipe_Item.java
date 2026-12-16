package Recipes.ChaosRecipes.ChaosOfAssemblyLine;

import static Recipes.ChaosRecipes.ChaosRecipeMap.AssemblyLineItemRecipe;
import static gregtech.api.enums.TierEU.RECIPE_IV;
import static gregtech.api.enums.TierEU.RECIPE_LuV;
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
import EnumList.EnumFluidList.MoltenList;
import EnumList.EnumItemList.EnumGTList.CircuitList;
import EnumList.EnumItemList.EnumGTList.GTBlockList;
import EnumList.EnumItemList.EnumGTList.GTItemList;
import EnumList.EnumItemList.EnumGTList.GTPPList;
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

public class ChaosAssemblyLine_CasingRecipe_Item {

    public static void addChaosAssemblyLine_CasingRecipe_Item() {
        // Antenna Casing
        {
            // "Antenna Casing (T1)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#1")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHLanthanidesList.Antenna_Casing_T1.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 64),
                    setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 32),

                    // Ingot List
                    setStackSize(IngotList.Gallium_Ingot.copy(), 64 * 4 + 32),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 6),
                    setStackSize(IngotList.Tungstensteel_Ingot.copy(), 2),
                    setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 30))
                .itemOutputs(setStackSize(GTNHLanthanidesList.Antenna_Casing_T1.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Antenna Casing (T2)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#2")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHLanthanidesList.Antenna_Casing_T2.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64),
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 32),

                    // Ingot List
                    setStackSize(IngotList.Europium_Ingot.copy(), 64 * 2 + 12),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 6),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 54),
                    setStackSize(IngotList.Osmiridium_Ingot.copy(), 24),
                    setStackSize(IngotList.Trinium_Ingot.copy(), 64 * 4 + 32),
                    setStackSize(IngotList.Tungstencarbide_Ingot.copy(), 2))
                .itemOutputs(setStackSize(GTNHLanthanidesList.Antenna_Casing_T2.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // "Antimatter Annihilation Matrix"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#3")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(GoodGeneratorList.Antimatter_Annihilation_Matrix.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 18),
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 + 32),

                // Ingot List
                setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 34),
                setStackSize(IngotList.Hypogen_Ingot.copy(), 6),
                setStackSize(IngotList.Infinity_Ingot.copy(), 64 + 30),
                setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 + 16),
                setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 44))
            .fluidInputs(
                requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 9),
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 54)))
            .itemOutputs(setStackSize(GoodGeneratorList.Antimatter_Annihilation_Matrix.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Antimatter Containment Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#36")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(GoodGeneratorList.Antimatter_Containment_Casing.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 8),
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 32),

                // Ingot List
                setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 16),
                setStackSize(IngotList.Infinity_Ingot.copy(), 8),
                setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 + 1),
                setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 39))
            .fluidInputs(
                requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 4),
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * 36))
            .itemOutputs(setStackSize(GoodGeneratorList.Antimatter_Containment_Casing.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // Bose-Einstein Condensate
        {
            // "Coherence-Preserving Plasma Conduit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#4")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Coherence_Preserving_Plasma_Conduit.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 38),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 6 + 14),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 22),
                    setStackSize(IngotList.Hypogen_Ingot.copy(), 1),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 + 34),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 + 8),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 8 + 6),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 32),
                    setStackSize(IngotList.Shijima_Ingot.copy(), 4),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 1),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 44))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 4),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 39))
                .itemOutputs(setStackSize(MultiMachineCasingList.Coherence_Preserving_Plasma_Conduit.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Electromagnetically-Isolated Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#5")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Electromagnetically_Isolated_Casing.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 4),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 4),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 4),
                    setStackSize(IngotList.Enriched_Holmium_Ingot.copy(), 5),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 26),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 16),
                    setStackSize(IngotList.Shijima_Ingot.copy(), 4))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 19))
                .itemOutputs(setStackSize(MultiMachineCasingList.Electromagnetically_Isolated_Casing.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Fine-Structure Constant Manipulator"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#6")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Fine_Structure_Constant_Manipulator.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 5),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 1),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 10),
                    setStackSize(IngotList.Enriched_Holmium_Ingot.copy(), 2),
                    setStackSize(IngotList.Hypogen_Ingot.copy(), 1),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 20),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 6),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 32),
                    setStackSize(IngotList.Shijima_Ingot.copy(), 5),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 1),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 16))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 2),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 27))
                .itemOutputs(setStackSize(MultiMachineCasingList.Fine_Structure_Constant_Manipulator.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Electromagnetic Waveguide"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#7")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTBlockList.Electromagnetic_Waveguide.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 12),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 24),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 20),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 46),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 50),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 29))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 3),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 4)))
                .itemOutputs(setStackSize(GTBlockList.Electromagnetic_Waveguide.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Condensate Transformative Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#8")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Condensate_Transformative_Coil.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 + 26),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 2 + 24),

                    // Ingot List
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 2 + 40),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 3),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 29 + 52),
                    setStackSize(IngotList.Shijima_Ingot.copy(), 14))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 24))
                .itemOutputs(setStackSize(MultiMachineCasingList.Condensate_Transformative_Coil, 1))
                .eut(RECIPE_UIV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Condensate Guidance Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#9")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Condensate_Guidance_Coil.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 + 4),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 6),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),

                    // Ingot List
                    setStackSize(IngotList.Hypogen_Ingot.copy(), 2),
                    setStackSize(IngotList.Infinity_Ingot, 24),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 48),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 24),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 7 + 20),
                    setStackSize(IngotList.Netherite_Ingot.copy(), 1),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 2),
                    setStackSize(IngotList.Shijima_Ingot.copy(), 6),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 2))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 24))
                .itemOutputs(setStackSize(MultiMachineCasingList.Condensate_Guidance_Coil, 1))
                .eut(RECIPE_UIV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // Coil Block
        {
            // "Infinity Coil Block"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#10")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Infinity_Coil_Block.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 1),

                    // Ingot List
                    setStackSize(IngotList.Awakened_Draconium_Ingot.copy(), 4),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 9),
                    setStackSize(IngotList.Netherite_Ingot.copy(), 3))
                .itemOutputs(setStackSize(MultiMachineCasingList.Infinity_Coil_Block.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Hypogen Coil Block"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#11")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Hypogen_Coil_Block.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 1),

                    // Ingot List
                    setStackSize(IngotList.Hypogen_Ingot.copy(), 9),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 4),
                    setStackSize(IngotList.Netherite_Ingot.copy(), 4))
                .itemOutputs(setStackSize(MultiMachineCasingList.Hypogen_Coil_Block.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Eternal Coil Block"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#12")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Eternal_Coil_Block.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 1),

                    // Ingot List
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 9))
                .itemOutputs(setStackSize(MultiMachineCasingList.Eternal_Coil_Block.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // Component Assembly Line Casing
        {
            // "Component Assembly Line Casing (LuV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#13")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_LuV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.EV, 64 * 4),

                    // Ingot List
                    setStackSize(IngotList.Artherium_Sn_Ingot.copy(), 6),
                    setStackSize(IngotList.Europium_Ingot.copy(), 2),
                    setStackSize(IngotList.HSSS_Ingot.copy(), 46 * 8 + 18),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 50),
                    setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 64 + 22),
                    setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 64 + 46),
                    setStackSize(IngotList.Zeron_100_Ingot.copy(), 12))
                .itemOutputs(setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_LuV.copy(), 1))
                .eut(RECIPE_IV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Component Assembly Line Casing (ZPM)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#14")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_ZPM.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 * 4),

                    // Ingot List
                    setStackSize(IngotList.Dalisenite_Ingot.copy(), 7),
                    setStackSize(IngotList.Europium_Ingot.copy(), 64 * 18 + 48),
                    setStackSize(IngotList.Iridium_Ingot.copy(), 64 + 34),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 50),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 12 + 12),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 16),
                    setStackSize(IngotList.Pikyonium_64B_Ingot.copy(), 14))
                .itemOutputs(setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_ZPM.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Component Assembly Line Casing (UV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#15")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 4),

                    // Ingot List
                    setStackSize(IngotList.Advanced_Nitinol_Ingot.copy(), 16),
                    setStackSize(IngotList.Americium_Ingot.copy(), 64 * 28 + 32),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 + 36),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 7 + 8),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 10 + 52),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 13 + 48),
                    setStackSize(IngotList.Osmium_Ingot.copy(), 64 + 34),
                    setStackSize(IngotList.Tairitsu_Ingot.copy(), 8))
                .itemOutputs(setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UV.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Component Assembly Line Casing (UHV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#16")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UHV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 * 4),

                    // Ingot List
                    setStackSize(IngotList.Abyssal_Alloy_Ingot.copy(), 18),
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 * 6),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 22 + 56),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 3 + 8),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 21 + 54),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 50),
                    setStackSize(IngotList.Precious_Metals_Alloy_Ingot.copy(), 9))
                .itemOutputs(setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UHV.copy(), 1))
                .eut(RECIPE_UV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Component Assembly Line Casing (UEV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#17")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UEV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 4),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 6 + 16),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 50),
                    setStackSize(IngotList.Enriched_Naquadah_Alloy_Ingot.copy(), 10),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 31 + 50),
                    setStackSize(IngotList.Quantum_Ingot.copy(), 20))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 22)))
                .itemOutputs(setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UEV.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Component Assembly Line Casing (UIV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#18")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UIV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 4),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 12 + 32),
                    setStackSize(IngotList.Celestial_Tungsten_Ingot.copy(), 64 * 4 + 48),
                    setStackSize(IngotList.Hypogen_Ingot.copy(), 22),
                    setStackSize(IngotList.Metastable_Oganesson_Ingot.copy(), 12),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 50 + 18),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 29 + 40))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 * 4 + 57)),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 22 + 4)))
                .itemOutputs(setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UIV.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Component Assembly Line Casing (UMV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#19")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UMV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 4),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 25),
                    setStackSize(IngotList.Hypogen_Ingot.copy(), 64 * 55 + 8),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 30 + 30))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 * 4 + 58)),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 15 + 24)))
                .itemOutputs(setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UMV.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Component Assembly Line Casing (UXV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#20")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UXV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 4),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 3 + 8),
                    setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 * 5 + 16),

                    // Ingot List
                    setStackSize(IngotList.Black_Dwarf_Matter_Ingot.copy(), 26),
                    setStackSize(IngotList.Eternity_Ingot.copy(), 15),
                    setStackSize(IngotList.Magmatter_Ingot.copy(), 64 * 18 + 19),
                    setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 64 * 46 + 57),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 18 + 32),
                    setStackSize(IngotList.Universium_Ingot.copy(), 64 * 33 + 56))
                .itemOutputs(setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UXV, 1))
                .eut(RECIPE_UMV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // "Containment Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#21")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineCasingList.Containment_Casing.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 * 13),

                // Ingot List
                setStackSize(IngotList.Gadolinium_Ingot.copy(), 32),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 64),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64),
                setStackSize(IngotList.Platinum_Ingot.copy(), 64 * 13),
                setStackSize(IngotList.Samarium_Ingot.copy(), 16),
                setStackSize(IngotList.Titanium_Ingot.copy(), 64),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 64 * 3))
            .itemOutputs(setStackSize(MultiMachineCasingList.Containment_Casing.copy(), 32))
            .eut(RECIPE_LuV)
            .duration(1200 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Coolant Delivery Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#22")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(GTNHLanthanidesList.Coolant_Delivery_Casing.copy(), 0),

                // Ingot List
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 6),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 12),
                setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 12),
                setStackSize(IngotList.Titanium_Ingot.copy(), 18),
                setStackSize(IngotList.Tungsten_Ingot.copy(), 1),
                setStackSize(IngotList.Tungstensteel_Ingot.copy(), 12),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 12))
            .itemOutputs(setStackSize(GTNHLanthanidesList.Coolant_Delivery_Casing.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(50 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Dimensional Bridge"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#23")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineCasingList.Dimensional_Bridge.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 28),
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 3),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 2),

                // Ingot List
                setStackSize(IngotList.Enriched_Naquadah_Ingot.copy(), 10),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 40),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 10 + 59))
            .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 2)))
            .itemOutputs(setStackSize(MultiMachineCasingList.Dimensional_Bridge.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(240 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Dimensional Injection Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#24")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineCasingList.Dimensional_Injection_Casing.copy(), 0),

                // Item List
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 1),

                // Ingot List
                setStackSize(IngotList.Enriched_Naquadah_Ingot.copy(), 2))
            .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 4))
            .itemOutputs(setStackSize(MultiMachineCasingList.Dimensional_Injection_Casing.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(20 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Dimensionally Transcendent Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#25")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineCasingList.Dimensionally_Transcendent_Casing.copy(), 0),

                // Item List
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 1),

                // Ingot List
                setStackSize(IngotList.Enriched_Naquadah_Ingot.copy(), 1))
            .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 2))
            .itemOutputs(setStackSize(MultiMachineCasingList.Dimensionally_Transcendent_Casing.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(20 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // Dyson Swarm Ground Unit
        {
            // "Dyson Swarm Control Center Base Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#26")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Dyson_Swarm_Control_Center_Base_Casing.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 8),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 17),

                    // Ingot List
                    setStackSize(IngotList.Indalloy_140_Ingot.copy(), 8),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 4),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 4))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 10))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Dyson_Swarm_Control_Center_Base_Casing.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(80 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Dyson Swarm Control Center Primary Windings"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#27")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Dyson_Swarm_Control_Center_Primary_Windings.copy(), 0),

                    // Ingot List
                    setStackSize(IngotList.Europium_Ingot.copy(), 10),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 4),
                    setStackSize(IngotList.Trinium_Ingot.copy(), 5))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 20))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Dyson_Swarm_Control_Center_Primary_Windings.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(40 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Dyson Swarm Control Center Secondary Windings"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#28")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Dyson_Swarm_Control_Center_Secondary_Windings.copy(), 0),

                    // Ingot List
                    setStackSize(IngotList.Awakened_Draconium_Ingot.copy(), 8),
                    setStackSize(IngotList.Fluxed_Electrum_Ingot.copy(), 1),
                    setStackSize(IngotList.Netherite_Ingot.copy(), 3))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 20))
                .itemOutputs(
                    setStackSize(GTNHIntergalacticList.Dyson_Swarm_Control_Center_Secondary_Windings.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(40 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Dyson Swarm Control Center Toroid Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#29")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Dyson_Swarm_Control_Center_Toroid_Casing.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 16),

                    // Ingot List
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 1))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 16)))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Dyson_Swarm_Control_Center_Toroid_Casing, 1))
                .eut(RECIPE_UEV)
                .duration(10 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Dyson Swarm Energy Receiver Base Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#30")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Dyson_Swarm_Energy_Receiver_Base_Casing.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 36),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 8),
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 32),
                    setStackSize(IngotList.Celestial_Tungsten_Ingot.copy(), 32))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 20))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Dyson_Swarm_Energy_Receiver_Base_Casing.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(40 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Dyson Swarm Energy Receiver Dish Block"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#31")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Dyson_Swarm_Energy_Receiver_Dish_Block.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 42),

                    // Ingot List
                    setStackSize(IngotList.Awakened_Draconium_Ingot.copy(), 22),
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 + 16),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 2 + 19),
                    setStackSize(IngotList.Fluxed_Electrum_Ingot.copy(), 64 + 33),
                    setStackSize(IngotList.Indalloy_140_Ingot.copy(), 64 * 2 + 42),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 32),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 21),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 6 + 42),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 3 + 20),
                    setStackSize(IngotList.Trinium_Ingot.copy(), 64 + 21))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 16)))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Dyson_Swarm_Energy_Receiver_Dish_Block.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Dyson Swarm Module Deployment Unit Base Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#32")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Dyson_Swarm_Module_Deployment_Unit_Base_Casing.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 36),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 6 + 8),
                    setStackSize(IngotList.Awakened_Draconium_Ingot.copy(), 64 + 32),
                    setStackSize(IngotList.Celestial_Tungsten_Ingot.copy(), 64 * 2 + 32),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 36),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 9),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 + 28),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 6),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 4 + 26),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 24),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 13 + 8))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 * 2 + 44)),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 12)))
                .itemOutputs(
                    setStackSize(GTNHIntergalacticList.Dyson_Swarm_Module_Deployment_Unit_Base_Casing.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(40 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Dyson Swarm Module Deployment Unit Core"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#33")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Dyson_Swarm_Module_Deployment_Unit_Core.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 12),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 48),
                    setStackSize(IngotList.Celestial_Tungsten_Ingot.copy(), 64 * 20),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 192),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 113 + 32))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 * 20 + 50)),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 91 + 16)))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Dyson_Swarm_Module_Deployment_Unit_Core, 1))
                .eut(RECIPE_UEV)
                .duration(10 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Dyson Swarm Module Deployment Unit Superconducting Magnet"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#34")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(
                        GTNHIntergalacticList.Dyson_Swarm_Module_Deployment_Unit_Superconducting_Magnet.copy(),
                        0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 2),

                    // Ingot List
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 8))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 16)))
                .itemOutputs(
                    setStackSize(
                        GTNHIntergalacticList.Dyson_Swarm_Module_Deployment_Unit_Superconducting_Magnet.copy(),
                        1))
                .eut(RECIPE_UEV)
                .duration(40 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // "Eye of Harmony"
        {
            // "Reinforced Spatial Structure Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#35")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Reinforced_Spatial_Structure_Casing.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 4),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 28),
                    setStackSize(GTItemList.Neutronium_Nanites.copy(), 12),

                    // Ingot List
                    setStackSize(IngotList.Kevlar_Ingot.copy(), 2),
                    setStackSize(IngotList.Mellion_Ingot.copy(), 40),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 + 41),
                    setStackSize(IngotList.Shirabon_Ingot.copy(), 2),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 16),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 4))
                .fluidInputs(requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 2))
                .itemOutputs(setStackSize(TecTechList.Reinforced_Spatial_Structure_Casing.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(500 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Reinforced Temporal Structure Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#36")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Reinforced_Temporal_Structure_Casing.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 4),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 18),
                    setStackSize(GTItemList.Neutronium_Nanites.copy(), 12),

                    // Ingot List
                    setStackSize(IngotList.Kevlar_Ingot.copy(), 2),
                    setStackSize(IngotList.Mellion_Ingot.copy(), 40),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 3 + 19),
                    setStackSize(IngotList.Shirabon_Ingot.copy(), 2),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 16),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 4))
                .fluidInputs(requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 2))
                .itemOutputs(setStackSize(TecTechList.Reinforced_Temporal_Structure_Casing.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(500 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Infinite Spacetime Energy Boundary Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#37")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Infinite_Spacetime_Energy_Boundary_Casing.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 4 + 50),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 10 + 26),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 64),

                    // Ingot List
                    setStackSize(IngotList.Kevlar_Ingot.copy(), 8),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 81 + 45),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 37 + 36))
                .itemOutputs(setStackSize(TecTechList.Infinite_Spacetime_Energy_Boundary_Casing.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(500 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // Spacetime Compression Field Generator
            {
                // "Crude Spacetime Compression Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#38")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Crude_Spacetime_Compression_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 5 + 36),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 3 + 48),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 48),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 8),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 2 + 32),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 136 + 2),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 9),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 12),
                        setStackSize(IngotList.Thulium_Ingot.copy(), 12),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 16))
                    .fluidInputs(requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 20))
                    .itemOutputs(setStackSize(TecTechList.Crude_Spacetime_Compression_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(4_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Primitive Spacetime Compression Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#39")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Primitive_Spacetime_Compression_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 8 + 56),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4 + 48),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 48),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 8),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 2 + 32),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 265 + 10),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 8),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 14),
                        setStackSize(IngotList.Thulium_Ingot.copy(), 24),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 16),
                        setStackSize(IngotList.White_Dwarf_Matter_Ingot.copy(), 1))
                    .fluidInputs(requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 30))
                    .itemOutputs(setStackSize(TecTechList.Primitive_Spacetime_Compression_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(8_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Stable Spacetime Compression Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#40")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Stable_Spacetime_Compression_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 16 + 46),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 5 + 48),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 48),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 8),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 2 + 32),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 394 + 28),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 8),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 16),
                        setStackSize(IngotList.Thulium_Ingot.copy(), 36),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 16),
                        setStackSize(IngotList.White_Dwarf_Matter_Ingot.copy(), 1))
                    .fluidInputs(requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 40))
                    .itemOutputs(setStackSize(TecTechList.Stable_Spacetime_Compression_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(12_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Advanced Spacetime Compression Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#41")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Advanced_Spacetime_Compression_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 16 + 17),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4 + 48),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 48),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 8),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 2 + 32),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 481 + 18),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 8),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 18),
                        setStackSize(IngotList.Thulium_Ingot.copy(), 15),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 18),
                        setStackSize(IngotList.White_Dwarf_Matter_Ingot.copy(), 2))
                    .fluidInputs(requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 50))
                    .itemOutputs(setStackSize(TecTechList.Advanced_Spacetime_Compression_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(16_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Superb Spacetime Compression Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#42")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Superb_Spacetime_Compression_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 25 + 8),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 6 + 48),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 48),

                        // Ingot List
                        setStackSize(IngotList.Black_Dwarf_Matter_Ingot.copy(), 1),
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 8),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 2 + 32),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 623 + 16),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 8),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 20),
                        setStackSize(IngotList.Thulium_Ingot.copy(), 30),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 20))
                    .fluidInputs(requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 60))
                    .itemOutputs(setStackSize(TecTechList.Superb_Spacetime_Compression_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Exotic Spacetime Compression Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#43")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Exotic_Spacetime_Compression_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 32 + 26),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 8 + 48),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 48),

                        // Ingot List
                        setStackSize(IngotList.Black_Dwarf_Matter_Ingot.copy(), 1),
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 8),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 2 + 32),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 765 + 14),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 8),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 22),
                        setStackSize(IngotList.Thulium_Ingot.copy(), 45),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 22))
                    .fluidInputs(requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 + 6)))
                    .itemOutputs(setStackSize(TecTechList.Exotic_Spacetime_Compression_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(24_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Perfect Spacetime Compression Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#44")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Perfect_Spacetime_Compression_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 22 + 6),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 9 + 32),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 48),

                        // Ingot List
                        setStackSize(IngotList.Black_Dwarf_Matter_Ingot.copy(), 2),
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 8),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 2 + 32),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 892 + 28),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 8),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 2 + 24),
                        setStackSize(IngotList.Thulium_Ingot.copy(), 20),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 22 + 20))
                    .fluidInputs(requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 + 16)))
                    .itemOutputs(setStackSize(TecTechList.Perfect_Spacetime_Compression_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(28_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Tipler Spacetime Compression Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#45")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Tipler_Spacetime_Compression_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 27 + 4),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 11 + 48),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 48),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 8),
                        setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 1),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 2 + 32),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 1112 + 54),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 8),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 4 + 26),
                        setStackSize(IngotList.Thulium_Ingot.copy(), 40),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 28 + 40))
                    .fluidInputs(requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 + 26)))
                    .itemOutputs(setStackSize(TecTechList.Tipler_Spacetime_Compression_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(32_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Gallifreyan Spacetime Compression Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#46")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Gallifreyan_Spacetime_Compression_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 29 + 5),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 12 + 48),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 48),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 8),
                        setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 1),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 2 + 32),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 1333 + 16),
                        setStackSize(IngotList.Netherite_Ingot.copy(), 64 + 32),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 8),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 6 + 28),
                        setStackSize(IngotList.Thulium_Ingot.copy(), 60),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 34 + 60))
                    .fluidInputs(requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 + 46)))
                    .itemOutputs(setStackSize(TecTechList.Gallifreyan_Spacetime_Compression_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(36_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);
            }

            // Time Dilation Field Generator
            {
                // "Crude Time Dilation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#47")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Crude_Time_Dilation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 + 24),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 3 + 56),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 2),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 48),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 4),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 16),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 2 + 32),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 66),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 9),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 10),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 68 + 32))
                    .fluidInputs(requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 20))
                    .itemOutputs(setStackSize(TecTechList.Crude_Time_Dilation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(4_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Primitive Time Dilation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#48")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Primitive_Time_Dilation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 2 + 22),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 2 + 62),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 4),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 12),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 8),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 18),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 40),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 93 + 21),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 2),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 16),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 10),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 109),
                        setStackSize(IngotList.White_Dwarf_Matter_Ingot.copy(), 1))
                    .fluidInputs(requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 22))
                    .itemOutputs(setStackSize(TecTechList.Primitive_Time_Dilation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(8_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Stable Time Dilation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#49")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Stable_Time_Dilation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 3 + 30),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4 + 20),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 6),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 12),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 12),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 26),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 40),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 138 + 22),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 2),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 16),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 10),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 161 + 32),
                        setStackSize(IngotList.White_Dwarf_Matter_Ingot.copy(), 1))
                    .fluidInputs(requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 32))
                    .itemOutputs(setStackSize(TecTechList.Stable_Time_Dilation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(12_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Advanced Time Dilation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#50")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Advanced_Time_Dilation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 4 + 30),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 5 + 42),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 8),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 12),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 4),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 34),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 40),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 191 + 57),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 2),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 16),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 10),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 214),
                        setStackSize(IngotList.White_Dwarf_Matter_Ingot.copy(), 2))
                    .fluidInputs(requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 42))
                    .itemOutputs(setStackSize(TecTechList.Advanced_Time_Dilation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(16_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Superb Time Dilation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#51")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Superb_Time_Dilation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 5 + 27),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 7 + 18),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 10),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 12),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 8),

                        // Ingot List
                        setStackSize(IngotList.Black_Dwarf_Matter_Ingot.copy(), 1),
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 42),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 40),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 245 + 28),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 2),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 16),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 10),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 266 + 32))
                    .fluidInputs(requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 52))
                    .itemOutputs(setStackSize(TecTechList.Superb_Time_Dilation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Exotic Time Dilation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#52")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Exotic_Time_Dilation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 6 + 54),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 18 + 30),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 12),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 12),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 12),

                        // Ingot List
                        setStackSize(IngotList.Black_Dwarf_Matter_Ingot.copy(), 1),
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 50),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 40),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 299),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 2),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 16),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 10),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 319))
                    .fluidInputs(requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 62))
                    .itemOutputs(setStackSize(TecTechList.Exotic_Time_Dilation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(24_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Perfect Time Dilation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#53")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Perfect_Time_Dilation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 8 + 25),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 9 + 48),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 126),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 12),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 7),

                        // Ingot List
                        setStackSize(IngotList.Black_Dwarf_Matter_Ingot.copy(), 2),
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 58),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 40),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 338),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 2),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 16),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 10),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 371 + 32))
                    .fluidInputs(requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * (64 + 8)))
                    .itemOutputs(setStackSize(TecTechList.Perfect_Time_Dilation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(28_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Tipler Time Dilation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#54")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Tipler_Time_Dilation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 9 + 49),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 11 + 34),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 144),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 12),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 8),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 64 + 2),
                        setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 1),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 40),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 393 + 19),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 2),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 16),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 10),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 424))
                    .fluidInputs(requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * (64 + 18)))
                    .itemOutputs(setStackSize(TecTechList.Tipler_Time_Dilation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(32_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Gallifreyan Time Dilation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#55")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Gallifreyan_Time_Dilation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 11 + 26),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 13 + 20),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 210),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 12),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 12),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 64 + 10),
                        setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 1),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 40),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 434 + 56),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 2),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 16),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 10),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 476 + 32))
                    .fluidInputs(requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * (64 + 38)))
                    .itemOutputs(setStackSize(TecTechList.Gallifreyan_Time_Dilation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(36_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);
            }

            // Stabilisation Field Generator
            {
                // "Crude Stabilisation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#56")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Crude_Stabilisation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 12),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 22),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 67),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 + 32),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 32),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 5),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 283 + 47),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 19),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64 * 2),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 38 + 9),
                        setStackSize(IngotList.Thulium_Ingot.copy(), 12),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 84 + 36))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 30),
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 30))
                    .itemOutputs(setStackSize(TecTechList.Crude_Stabilisation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(4_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Primitive Stabilisation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#57")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Primitive_Stabilisation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 16 + 36),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 22 + 20),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 24),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 70),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 60),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 34),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 3 + 8),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 440 + 12),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 10),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64 + 16),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 38 + 16),
                        setStackSize(IngotList.Thulium_Ingot.copy(), 24),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 125 + 8),
                        setStackSize(IngotList.White_Dwarf_Matter_Ingot.copy(), 3))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 50),
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 42))
                    .itemOutputs(setStackSize(TecTechList.Primitive_Stabilisation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(8_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Stable Stabilisation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#58")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Stable_Stabilisation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 25 + 42),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 24 + 56),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 28),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 73),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 60),

                        // Ingot List
                        setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 3 + 8),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 614 + 31),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 10),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64 + 16),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 38 + 23),
                        setStackSize(IngotList.Thulium_Ingot.copy(), 36),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 177 + 44),
                        setStackSize(IngotList.White_Dwarf_Matter_Ingot.copy(), 3))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 + 16)),
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * (64 + 8)))
                    .itemOutputs(setStackSize(TecTechList.Stable_Stabilisation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(12_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Advanced Stabilisation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#59")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Advanced_Stabilisation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 26 + 17),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 25 + 44),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 20),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 76),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 60),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 50),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 3 + 8),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 754 + 56),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 10),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64 + 16),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 38 + 30),
                        setStackSize(IngotList.Thulium_Ingot.copy(), 15),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 232 + 16),
                        setStackSize(IngotList.White_Dwarf_Matter_Ingot.copy(), 6))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 + 26)),
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * (64 + 18)))
                    .itemOutputs(setStackSize(TecTechList.Advanced_Stabilisation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(16_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Superb Stabilisation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#60")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Superb_Stabilisation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 36 + 13),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 29 + 50),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 24),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 79),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 60),

                        // Ingot List
                        setStackSize(IngotList.Black_Dwarf_Matter_Ingot.copy(), 3),
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 58),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 3 + 8),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 950 + 25),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 10),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64 + 16),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 38 + 37),
                        setStackSize(IngotList.Thulium_Ingot.copy(), 30),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 286 + 52))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 + 46)),
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * (64 + 38)))
                    .itemOutputs(setStackSize(TecTechList.Superb_Stabilisation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Exotic Stabilisation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#61")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Exotic_Stabilisation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 44 + 58),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 43 + 28),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 28),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 82),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 60),

                        // Ingot List
                        setStackSize(IngotList.Black_Dwarf_Matter_Ingot.copy(), 3),
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 64 + 2),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 3 + 8),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 1145 + 59),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 10),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64 + 16),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 38 + 44),
                        setStackSize(IngotList.Thulium_Ingot.copy(), 45),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 341 + 24))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 * 2 + 2)),
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 64 + 58))
                    .itemOutputs(setStackSize(TecTechList.Exotic_Stabilisation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(24_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Perfect Stabilisation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#62")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Perfect_Stabilisation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 36 + 13),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 35 + 60),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 23),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 197),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 60),

                        // Ingot List
                        setStackSize(IngotList.Black_Dwarf_Matter_Ingot.copy(), 6),
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 64 + 10),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 3 + 8),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 1320 + 9),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 10),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64 + 16),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 40 + 51),
                        setStackSize(IngotList.Thulium_Ingot.copy(), 20),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 394 + 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 * 2 + 22)),
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * (64 * 2 + 14)))
                    .itemOutputs(setStackSize(TecTechList.Perfect_Stabilisation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(28_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Tipler Stabilisation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#63")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Tipler_Stabilisation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 42 + 39),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 40 + 28),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 24),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 216),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 60),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 64 + 18),
                        setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 3),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 3 + 8),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 1587 + 54),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 10),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64 + 16),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 42 + 58),
                        setStackSize(IngotList.Thulium_Ingot.copy(), 40),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 453 + 8))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 * 2 + 42)),
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * (64 + 34)))
                    .itemOutputs(setStackSize(TecTechList.Tipler_Stabilisation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(32_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Gallifreyan Stabilisation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#64")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Gallifreyan_Stabilisation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 46 + 21),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 43 + 44),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 28),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 283),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 60),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 64 + 26),
                        setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 3),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 3 + 8),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 1849 + 53),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 10),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64 + 16),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 45 + 1),
                        setStackSize(IngotList.Thulium_Ingot.copy(), 60),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 512))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 * 3 + 8)),
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * (64 * 3)))
                    .itemOutputs(setStackSize(TecTechList.Gallifreyan_Stabilisation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(36_000 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);
            }
        }

        // Exo-Foundry
        {
            // S.O.C
            {
                // "Sentient Overclocker Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#65")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Sentient_Overclocker_Casing.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 2 + 51),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 17 + 56),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 9),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),
                        setStackSize(GTItemList.Transcendent_Metal_Nanites.copy(), 2),

                        // Ingot List
                        setStackSize(IngotList.Mellion_Ingot.copy(), 8),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 + 21),
                        setStackSize(IngotList.Shirabon_Ingot.copy(), 40),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 5 + 8),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 + 6))
                    .itemOutputs(setStackSize(MultiMachineCasingList.Sentient_Overclocker_Casing.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(45 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Magnetic Flux Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#66")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GoodGeneratorList.Magnetic_Flux_Casing.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 10),
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 + 32),

                        // Ingot List
                        setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 10),
                        setStackSize(IngotList.Infinity_Ingot.copy(), 4),
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 12),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 + 21),
                        setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 36),
                        setStackSize(IngotList.Purified_Tengam_Ingot.copy(), 16),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 22))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 2),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 18))
                    .itemOutputs(setStackSize(GoodGeneratorList.Magnetic_Flux_Casing.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(60 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Gravity Stabilization Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#67")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GoodGeneratorList.Gravity_Stabilization_Casing.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 6),
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 2 + 16),

                        // Ingot List
                        setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 8),
                        setStackSize(IngotList.Infinity_Ingot.copy(), 4),
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 1),
                        setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 34),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 4),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 18))
                    .itemOutputs(setStackSize(GoodGeneratorList.Gravity_Stabilization_Casing.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(60 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Antimatter Containment Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#68")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GoodGeneratorList.Antimatter_Containment_Casing.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 4),
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 32),

                        // Ingot List
                        setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 8),
                        setStackSize(IngotList.Infinity_Ingot.copy(), 5),
                        setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 33),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 24))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 4),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 9))
                    .itemOutputs(setStackSize(GoodGeneratorList.Antimatter_Containment_Casing.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(60 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Infinite Magnetic Chassis"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#69")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Infinite_Magnetic_Chassis.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UHV, 6),
                        setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 4),

                        // Ingot List
                        setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 1),
                        setStackSize(IngotList.Bedrockium_Ingot.copy(), 18),
                        setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 19),
                        setStackSize(IngotList.Infinity_Ingot.copy(), 8),
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 4),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 39),
                        setStackSize(IngotList.Rhugnor_Ingot, 1))
                    .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 4))
                    .itemOutputs(setStackSize(MultiMachineCasingList.Infinite_Magnetic_Chassis.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Eternal Magnetic Chassis"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#70")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Eternal_Magnetic_Chassis.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 3 + 39),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 9),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),
                        setStackSize(GTItemList.Transcendent_Metal_Nanites.copy(), 2),

                        // Ingot List
                        setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64),
                        setStackSize(IngotList.Creon_Ingot.copy(), 8),
                        setStackSize(IngotList.Ichorium_Ingot.copy(), 8),
                        setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 3 + 32),
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 6),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 8),
                        setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 48),
                        setStackSize(IngotList.Naquadah_Ingot.copy(), 64 * 12),
                        setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 32))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 24),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 3 + 60)),
                        requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 20))
                    .itemOutputs(setStackSize(MultiMachineCasingList.Eternal_Magnetic_Chassis.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(45 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Celestial Magnetic Chassis"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Normal#71")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Celestial_Magnetic_Chassis.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 7 + 35),
                        setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 19 + 48),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 64),

                        // Ingot List
                        setStackSize(IngotList.Magmatter_Ingot.copy(), 64 * 17 + 40),
                        setStackSize(IngotList.Metastable_Oganesson_Ingot, 7),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 8))
                    .itemOutputs(setStackSize(MultiMachineCasingList.Celestial_Magnetic_Chassis.copy(), 1))
                    .eut(RECIPE_UXV)
                    .duration(60 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);
            }

            // S.L.C
            {
                // "Streamlined Casting Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#72")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Streamlined_Casting_Casing.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UHV, 56),
                        setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 4),

                        // Ingot List
                        setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 1),
                        setStackSize(IngotList.Bedrockium_Ingot.copy(), 26),
                        setStackSize(IngotList.Celestial_Tungsten_Ingot.copy(), 20),
                        setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 55),
                        setStackSize(IngotList.Enriched_Naquadah_Alloy_Ingot.copy(), 10),
                        setStackSize(IngotList.Infinity_Ingot.copy(), 8),
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 2 + 24),
                        setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 14 + 16),
                        setStackSize(IngotList.Naquadah_Ingot.copy(), 64 + 32),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 32 + 34),
                        setStackSize(IngotList.Rhugnor_Ingot, 1))
                    .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 24))
                    .itemOutputs(setStackSize(MultiMachineCasingList.Streamlined_Casting_Casing.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Elemental Confinement Shell"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#73")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Elemental_Confinement_Shell.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.LuV, 35),

                        // Ingot List
                        setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 64),
                        setStackSize(IngotList.Pikyonium_64B_Ingot.copy(), 5),
                        setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 40),
                        setStackSize(IngotList.Trinium_Naquadah_Carbonite_Ingot.copy(), 1))
                    .itemOutputs(setStackSize(MultiMachineCasingList.Elemental_Confinement_Shell.copy(), 1))
                    .eut(RECIPE_ZPM)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);
            }

            // P.V.S
            {
                // "Proto-Volt Stabilizer Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#74")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Proto_Volt_Stabilizer_Casing.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UHV, 60),
                        setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 4 + 8),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 4),

                        // Ingot List
                        setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 7),
                        setStackSize(IngotList.Awakened_Draconium_Ingot.copy(), 1),
                        setStackSize(IngotList.Bedrockium_Ingot.copy(), 18),
                        setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 19),
                        setStackSize(IngotList.Europium_Ingot.copy(), 64 * 4 + 32),
                        setStackSize(IngotList.Fluxed_Electrum_Ingot.copy(), 64 * 2),
                        setStackSize(IngotList.Infinity_Ingot.copy(), 28),
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 8),
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 52),
                        setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 4 + 24),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 10 + 17),
                        setStackSize(IngotList.Purified_Tengam_Ingot.copy(), 64),
                        setStackSize(IngotList.Rhugnor_Ingot, 1),
                        setStackSize(IngotList.Samarium_Ingot.copy(), 64 * 2))
                    .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 24))
                    .itemOutputs(setStackSize(MultiMachineCasingList.Proto_Volt_Stabilizer_Casing.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);
            }

            // H.C
            {
                // "Hypercooler Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#75")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Hypercooler_Casing.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 45),
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 2),

                        // Ingot List
                        setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 2),
                        setStackSize(IngotList.Infinity_Ingot.copy(), 8),
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 3 + 20),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 24 + 15),
                        setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 8),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64 * 16),
                        setStackSize(IngotList.SpaceTime_Ingot, 1),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 6))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 * 2 + 26)),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 20 + 36)),
                        requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 8))
                    .itemOutputs(setStackSize(MultiMachineCasingList.Hypercooler_Casing.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(45 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);
            }

            // S.C.B
            {
                // "Superdense Casting Basin Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#76")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Superdense_Casting_Basin_Casing.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UHV, 8),
                        setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 12),

                        // Ingot List
                        setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 2),
                        setStackSize(IngotList.Bedrockium_Ingot.copy(), 18),
                        setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 2 + 19),
                        setStackSize(IngotList.Infinity_Catalyst_Ingot.copy(), 64 * 2),
                        setStackSize(IngotList.Infinity_Ingot.copy(), 8),
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 4),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 6 + 54),
                        setStackSize(IngotList.Precious_Metals_Alloy_Ingot.copy(), 20),
                        setStackSize(IngotList.Rhugnor_Ingot, 1))
                    .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 24))
                    .itemOutputs(setStackSize(MultiMachineCasingList.Superdense_Casting_Basin_Casing.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Primary Exo-Foundry Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#77")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Primary_Exo_Foundry_Casing.copy(), 0),

                        // Item List
                        setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 4),

                        // Ingot List
                        setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 2),
                        setStackSize(IngotList.Infinity_Ingot.copy(), 1),
                        setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 2 + 32),
                        setStackSize(IngotList.Netherite_Ingot.copy(), 2))
                    .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 4))
                    .itemOutputs(setStackSize(MultiMachineCasingList.Primary_Exo_Foundry_Casing.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(15 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);
            }

            // H.R
            {
                // "Heliocast Reinforcement Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#78")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Heliocast_Reinforcement_Casing.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 30 + 9),
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 24),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 9),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96),
                        setStackSize(GTItemList.Transcendent_Metal_Nanites.copy(), 2),

                        // Ingot List
                        setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 36),
                        setStackSize(IngotList.Creon_Ingot.copy(), 64 + 24),
                        setStackSize(IngotList.Enriched_Naquadah_Alloy_Ingot.copy(), 16),
                        setStackSize(IngotList.Hypogen_Ingot.copy(), 64 * 18 + 6),
                        setStackSize(IngotList.Ichorium_Ingot.copy(), 8),
                        setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 25),
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 24),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 60),
                        setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 48),
                        setStackSize(IngotList.Naquadah_Ingot.copy(), 64 * 12),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 614 + 16),
                        setStackSize(IngotList.Netherite_Ingot.copy(), 8),
                        setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 137),
                        setStackSize(IngotList.SpaceTime_Ingot.copy(), 4),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 84 + 62))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 * 12 + 56)),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 86)),
                        requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 20))
                    .itemOutputs(setStackSize(MultiMachineCasingList.Heliocast_Reinforcement_Casing.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(45 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Transcendentally Amplified Magnetic Confinement Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#79")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Transcendentally_Amplified_Magnetic_Confinement_Casing.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 5),
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 32),

                        // Ingot List
                        setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 41),
                        setStackSize(IngotList.Creon_Ingot.copy(), 2),
                        setStackSize(IngotList.Infinity_Ingot.copy(), 2),
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 6),
                        setStackSize(IngotList.Naquadria_Ingot.copy(), 42),
                        setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 16),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 10))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 8),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 24)))
                    .itemOutputs(
                        setStackSize(TecTechList.Transcendentally_Amplified_Magnetic_Confinement_Casing.copy(), 8))
                    .eut(RECIPE_UIV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);

                // "Spatially Transcendent Gravitational Lens Block"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#80")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Spatially_Transcendent_Gravitational_Lens_Block.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 29),

                        // Ingot List
                        setStackSize(IngotList.Creon_Ingot.copy(), 22),
                        setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 32),
                        setStackSize(IngotList.Mellion_Ingot.copy(), 6),
                        setStackSize(IngotList.Netherite_Ingot.copy(), 32),
                        setStackSize(IngotList.Osmium_Ingot.copy(), 64 + 8),
                        setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 6),
                        setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64))
                    .itemOutputs(setStackSize(TecTechList.Spatially_Transcendent_Gravitational_Lens_Block.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(10 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);
            }

            // U.C
            {
                // "Universal Collapser Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#81")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Universal_Collapser_Casing.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 1009 + 53),
                        setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 1039 + 49),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 64 * 14),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 10720),
                        setStackSize(GTItemList.Universium_Nanites.copy(), 22),

                        // Ingot List
                        setStackSize(IngotList.Kevlar_Ingot.copy(), 64 * 62 + 4),
                        setStackSize(IngotList.Magmatter_Ingot.copy(), 64 * 174 + 36),
                        setStackSize(
                            IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(),
                            64 * 224 + 36),
                        setStackSize(IngotList.Metastable_Oganesson_Ingot, 28),
                        setStackSize(IngotList.Thulium_Ingot.copy(), 64 * 30 + 24),
                        setStackSize(IngotList.Universium_Ingot.copy(), 64 * 196))
                    .fluidInputs(
                        requiredFluid(
                            FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst,
                            1000 * (64 * 34 + 24)))
                    .itemOutputs(setStackSize(MultiMachineCasingList.Universal_Collapser_Casing.copy(), 1))
                    .eut(RECIPE_UXV)
                    .duration(60 * SECONDS)
                    .addTo(AssemblyLineItemRecipe);
            }
        }

        // "Femtometer-Calibrated Particle Beam Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#82")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineCasingList.Femtometer_Calibrated_Particle_Beam_Casing.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 5),

                // Ingot List
                setStackSize(IngotList.Infinity_Ingot.copy(), 32),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 4),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 40))
            .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 8))
            .itemOutputs(setStackSize(MultiMachineCasingList.Femtometer_Calibrated_Particle_Beam_Casing.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // Fluid Cell Block
        {
            // "Fluid Cell Block T3"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#83")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Cell_Block_T3.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 + 32),

                    // Ingot List
                    setStackSize(IngotList.Adamantium_Alloy_Ingot.copy(), 32),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 2),
                    setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 24),
                    setStackSize(IngotList.Osmium_Ingot.copy(), 64 * 11 + 16),
                    setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 64 + 16),
                    setStackSize(IngotList.Tungstensteel_Ingot.copy(), 64 + 16))
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Cell_Block_T3.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Fluid Cell Block T4"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#84")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Cell_Block_T4.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 2 + 48),

                    // Ingot List
                    setStackSize(IngotList.Europium_Ingot.copy(), 64 * 11 + 16),
                    setStackSize(IngotList.Fluxed_Electrum_Ingot.copy(), 32),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 8),
                    setStackSize(IngotList.Mysterious_Crystal_Ingot.copy(), 24),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 2),
                    setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 16),
                    setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 64 * 5),
                    setStackSize(IngotList.Titanium_Ingot.copy(), 64 * 5 + 48),
                    setStackSize(IngotList.Tungstensteel_Ingot.copy(), 64 * 65),
                    setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 16))
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Cell_Block_T4.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Fluid Cell Block T5"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#85")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Cell_Block_T5.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 * 25 + 16),

                    // Ingot List
                    setStackSize(IngotList.Awakened_Draconium_Ingot.copy(), 24),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 2),
                    setStackSize(IngotList.Europium_Ingot.copy(), 64 * 3),
                    setStackSize(IngotList.Gallium_Ingot.copy(), 64 * 240),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 6 + 24),
                    setStackSize(IngotList.Mysterious_Crystal_Ingot.copy(), 64 * 5 + 48),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 2 + 32),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 12 + 16),
                    setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 64 * 2 + 32),
                    setStackSize(IngotList.Osmium_Ingot.copy(), 64 * 10),
                    setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 64 * 32 + 32))
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Cell_Block_T5.copy(), 1))
                .eut(RECIPE_UV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Fluid Cell Block T6"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#86")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Cell_Block_T6.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 6 + 32),

                    // Ingot List
                    setStackSize(IngotList.Awakened_Draconium_Ingot.copy(), 64 * 4 + 42),
                    setStackSize(IngotList.Europium_Ingot.copy(), 64 * 77),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 6 + 42),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 3),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 33),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 64 * 3 + 32),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 2 + 16))
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Cell_Block_T6.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Fluid Cell Block T7"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#87")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Cell_Block_T7.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 10 + 26),

                    // Ingot List
                    setStackSize(IngotList.Awakened_Draconium_Ingot.copy(), 64 * 6 + 4),
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 * 5),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 9 + 24),
                    setStackSize(IngotList.Europium_Ingot.copy(), 64 * 160),
                    setStackSize(IngotList.Infinity_Catalyst_Ingot.copy(), 64 + 32),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 2 + 50),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 7 + 40),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 74 + 24),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 64 * 6),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 18 + 24))
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Cell_Block_T7.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Fluid Cell Block T8"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#88")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Cell_Block_T8.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 10 + 26),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 13 + 18),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 14 + 16),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 31 + 4))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 4 + 32)))
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Cell_Block_T8.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Fluid Cell Block T9"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#89")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Cell_Block_T9.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 + 36),

                    // Ingot List
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 109 + 32),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 6 + 20))
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Cell_Block_T9.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Fluid Cell Block T10"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#90")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Cell_Block_T10.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 + 50))
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Cell_Block_T10.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // "Focus Manipulator"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#91")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(GTNHLanthanidesList.Focus_Manipulator.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 52),

                // Ingot List
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 16),
                setStackSize(IngotList.Tungsten_Ingot.copy(), 1),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 38))
            .itemOutputs(setStackSize(GTNHLanthanidesList.Focus_Manipulator.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // Forge of the Gods
        {
            // "Singularity Reinforced Stellar Shielding Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#92")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Singularity_Reinforced_Stellar_Shielding_Casing.copy(), 0),

                    // Ingot List
                    setStackSize(IngotList.Creon_Ingot.copy(), 5),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 32),
                    setStackSize(IngotList.Mellion_Ingot.copy(), 5),
                    setStackSize(IngotList.Netherite_Ingot.copy(), 32),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 4),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 2),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 32))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32))
                .itemOutputs(setStackSize(TecTechList.Singularity_Reinforced_Stellar_Shielding_Casing.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Remote Graviton Flow Modulator"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#93")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Remote_Graviton_Flow_Modulator.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 58),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 10),
                    setStackSize(GTItemList.Silver_Nanites.copy(), 1),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 2 + 9),
                    setStackSize(IngotList.Creon_Ingot.copy(), 10),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 6 + 19),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 6),
                    setStackSize(IngotList.Mellion_Ingot.copy(), 4),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 42),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 2 + 16),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 + 46))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 41),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 6 + 22)))
                .itemOutputs(setStackSize(TecTechList.Remote_Graviton_Flow_Modulator.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(10 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Celestial Matter Guidance Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#94")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Celestial_Matter_Guidance_Casing.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 4 + 30),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 4),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 8),
                    setStackSize(GTItemList.Carbon_Nanites.copy(), 8),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 3 + 16),
                    setStackSize(IngotList.Creon_Ingot.copy(), 44),
                    setStackSize(IngotList.Enriched_Naquadah_Alloy_Ingot.copy(), 16),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 11 + 32),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 2 + 24),
                    setStackSize(IngotList.Mellion_Ingot.copy(), 40),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 22 + 16),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 76 + 34),
                    setStackSize(IngotList.Netherite_Ingot.copy(), 8),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 3),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 32),
                    setStackSize(IngotList.Thulium_Ingot.copy(), 12),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 + 48))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 12),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 14 + 36)))
                .itemOutputs(setStackSize(TecTechList.Celestial_Matter_Guidance_Casing.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(10 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Boundless Gravitationally Severed Structure Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#95")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Boundless_Gravitationally_Severed_Structure_Casing.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 2 + 34),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 + 32),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64),
                    setStackSize(IngotList.Creon_Ingot.copy(), 6),
                    setStackSize(IngotList.Enriched_Naquadah_Alloy_Ingot.copy(), 16),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 4 + 32),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Mellion_Ingot.copy(), 32),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 22 + 16),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 68),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 32),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 16))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 5 + 20)))
                .itemOutputs(setStackSize(TecTechList.Boundless_Gravitationally_Severed_Structure_Casing.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(10 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Stellar Energy Siphon Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#96")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Stellar_Energy_Siphon_Casing.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 25 + 18),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 24),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 33),
                    setStackSize(IngotList.Creon_Ingot.copy(), 60),
                    setStackSize(IngotList.Enriched_Naquadah_Alloy_Ingot.copy(), 16),
                    setStackSize(IngotList.Hypogen_Ingot.copy(), 64 * 18 + 6),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 20 + 32),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 18),
                    setStackSize(IngotList.Mellion_Ingot.copy(), 32),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 614 + 16),
                    setStackSize(IngotList.Netherite_Ingot.copy(), 8),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 128),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 32),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 80 + 24))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 * 12)),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 77 + 36)))
                .itemOutputs(setStackSize(TecTechList.Stellar_Energy_Siphon_Casing.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(10 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Medial Graviton Flow Modulator"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#97")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Medial_Graviton_Flow_Modulator.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 2),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 22),
                    setStackSize(GTItemList.Gold_Nanites.copy(), 2),

                    // Ingot List
                    setStackSize(IngotList.Mellion_Ingot.copy(), 16),
                    setStackSize(IngotList.Metastable_Oganesson_Ingot, 7),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 5 + 20),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 1),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 4 + 58),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 11 + 32))
                .itemOutputs(setStackSize(TecTechList.Medial_Graviton_Flow_Modulator.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(10 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Central Graviton Flow Modulator"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#98")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Medial_Graviton_Flow_Modulator.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 5 + 35),
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 51 + 8),
                    setStackSize(GTItemList.Six_Phased_Copper_Nanites.copy(), 8),
                    setStackSize(GTItemList.Universium_Nanites.copy(), 8),

                    // Ingot List
                    setStackSize(IngotList.Magmatter_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 64 * 4 + 32),
                    setStackSize(IngotList.Metastable_Oganesson_Ingot, 28),
                    setStackSize(IngotList.Thulium_Ingot.copy(), 64 * 2 + 32),
                    setStackSize(IngotList.Universium_Ingot.copy(), 64 * 4 + 16))
                .itemOutputs(setStackSize(TecTechList.Medial_Graviton_Flow_Modulator.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(10 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Harmonic Phonon Transmission Conduit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#99")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Harmonic_Phonon_Transmission_Conduit.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 8 + 13),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 8),
                    setStackSize(GTItemList.Energised_Tesseract.copy(), 9),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 9 + 32),
                    setStackSize(IngotList.Creon_Ingot.copy(), 12),
                    setStackSize(IngotList.Hypogen_Ingot.copy(), 30),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 28),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 6 + 32),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 72 + 12),
                    setStackSize(IngotList.Netherite_Ingot.copy(), 64 * 7),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 14 + 54),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 63),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 12 + 32))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 + 48)),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 39 + 16)))
                .itemOutputs(setStackSize(TecTechList.Harmonic_Phonon_Transmission_Conduit.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(10 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // Fusion Computer
        {
            // "Advanced Fusion Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#100")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Advanced_Fusion_Coil.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 45),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 1),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 16),

                    // Ingot List
                    setStackSize(IngotList.Astral_Titanium_Ingot.copy(), 16),
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 36),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 38),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 8),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 4),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 + 14),
                    setStackSize(IngotList.Octiron_Ingot.copy(), 16))
                .itemOutputs(setStackSize(MultiMachineCasingList.Advanced_Fusion_Coil.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Advanced Fusion Coil II"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#101")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Advanced_Fusion_Coil_II.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 2 + 17),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 3),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 32),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 16),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Europium_Ingot.copy(), 64 * 4),
                    setStackSize(IngotList.Infinity_Catalyst_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 + 8),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 16),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 64 * 4))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 8)))
                .itemOutputs(setStackSize(MultiMachineCasingList.Advanced_Fusion_Coil_II.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Fusion Machine Casing MK III"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#102")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Fusion_Machine_Casing_MK_III.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 2),

                    // Ingot List
                    setStackSize(IngotList.Astral_Titanium_Ingot.copy(), 4),
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 16),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 + 1),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 12),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 2),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 + 11),
                    setStackSize(IngotList.Netherite_Ingot.copy(), 23),
                    setStackSize(IngotList.Octiron_Ingot.copy(), 4))
                .itemOutputs(setStackSize(MultiMachineCasingList.Fusion_Machine_Casing_MK_III.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Fusion Machine Casing MK IV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#103")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Fusion_Machine_Casing_MK_IV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 3),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 24),
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 16),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 4 + 1),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 + 40),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 12),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 2),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 + 11),
                    setStackSize(IngotList.Netherite_Ingot.copy(), 64 + 31))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 8)))
                .itemOutputs(setStackSize(MultiMachineCasingList.Fusion_Machine_Casing_MK_IV.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // "Hollow Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#104")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(TecTechList.Hollow_Casing.copy(), 0),

                // Ingot List
                setStackSize(IngotList.Europium_Ingot.copy(), 9),
                setStackSize(IngotList.Iridium_Ingot.copy(), 7),
                setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 1),
                setStackSize(IngotList.Osmiridium_Ingot.copy(), 27),
                setStackSize(IngotList.Osmium_Ingot.copy(), 9))
            .itemOutputs(setStackSize(TecTechList.Hollow_Casing.copy(), 1))
            .eut(RECIPE_UV)
            .duration(10 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Ion Thruster Base"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#105")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(AmunRaList.Ion_Thruster_Base.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64),
                setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 2 + 8),

                // Ingot List
                setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 * 3 + 56),
                setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 3 + 28),
                setStackSize(IngotList.Infinity_Ingot.copy(), 50),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 48),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 5),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 7 + 32))
            .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64))
            .itemOutputs(setStackSize(AmunRaList.Ion_Thruster_Base.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Ion Thruster Jet"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#106")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(AmunRaList.Ion_Thruster_Jet.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 10 + 16),
                setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 18),

                // Ingot List
                setStackSize(IngotList.Awakened_Draconium_Ingot.copy(), 64 * 8),
                setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 * 45 + 32),
                setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 69),
                setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 9 + 50),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 11),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 20),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 109 + 32))
            .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64))
            .itemOutputs(setStackSize(AmunRaList.Ion_Thruster_Jet.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(360 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // Lapotronic Capacitor
        {
            // "Lapotronic Capacitor (LuV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#107")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.Lapotronic_Capacitor_LuV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 4),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 + 8),

                    // Ingot List
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 32),
                    setStackSize(IngotList.Osmiridium_Ingot.copy(), 11),
                    setStackSize(IngotList.Platinum_Ingot.copy(), 8))
                .itemOutputs(setStackSize(KekzTechList.Lapotronic_Capacitor_LuV.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Lapotronic Capacitor (ZPM)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#108")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.Lapotronic_Capacitor_ZPM.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 + 24),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 8),

                    // Ingot List
                    setStackSize(IngotList.Europium_Ingot.copy(), 16),
                    setStackSize(IngotList.Gallium_Ingot.copy(), 64 * 6),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 8),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 2 + 11),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 16),
                    setStackSize(IngotList.Platinum_Ingot.copy(), 64),
                    setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 48))
                .itemOutputs(setStackSize(KekzTechList.Lapotronic_Capacitor_ZPM.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(100 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Lapotronic Capacitor (UV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#109")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.Lapotronic_Capacitor_UV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 * 4 + 24),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 16),

                    // Ingot List
                    setStackSize(IngotList.Americium_Ingot.copy(), 16),
                    setStackSize(IngotList.Europium_Ingot.copy(), 64 * 6),
                    setStackSize(IngotList.Gallium_Ingot.copy(), 64 * 48),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 + 8),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 + 40),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 11),
                    setStackSize(IngotList.Osmiridium_Ingot.copy(), 32),
                    setStackSize(IngotList.Trinium_Ingot.copy(), 64 * 6),
                    setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 64 * 6))
                .itemOutputs(setStackSize(KekzTechList.Lapotronic_Capacitor_UV.copy(), 1))
                .eut(RECIPE_UV)
                .duration(100 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Ultimate Capacitor (UHV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#110")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.Ultimate_Capacitor_UHV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 10 + 16),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 12),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 64),

                    // Ingot List
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 * 5 + 32),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 4 + 59),
                    setStackSize(IngotList.Europium_Ingot.copy(), 64 * 8),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 3),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 22),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 79 + 24))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32))
                .itemOutputs(setStackSize(KekzTechList.Ultimate_Capacitor_UHV.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(200 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Extremely Ultimate Capacitor (UEV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#111")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.Extremely_Ultimate_Capacitor_UEV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 10 + 16),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 24),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 128),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 * 22),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 35),
                    setStackSize(IngotList.Infinity_Catalyst_Ingot.copy(), 64 * 18),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 9 + 11),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 4),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 50 + 32))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 15 + 8)))
                .itemOutputs(setStackSize(KekzTechList.Extremely_Ultimate_Capacitor_UEV.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(250 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Insanely Ultimate Capacitor (UIV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#112")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.Insanely_Ultimate_Capacitor_UIV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 10 + 16),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 48),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 256),

                    // Ingot List
                    setStackSize(IngotList.Hypogen_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 38 + 16),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 16),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 20),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 8 + 43))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 64),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 60 + 40)))
                .itemOutputs(setStackSize(KekzTechList.Insanely_Ultimate_Capacitor_UIV.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Mega Ultimate Capacitor (UMV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#113")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.Mega_Ultimate_Capacitor_UMV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 10 + 16),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 96),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 512),

                    // Ingot List
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 8 + 43),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 34))
                .itemOutputs(setStackSize(KekzTechList.Mega_Ultimate_Capacitor_UMV.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(360 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // "Laser Vacuum Mirror"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#114")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(GTBlockList.Laser_Vacuum_Mirror.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 2),

                // Ingot List
                setStackSize(IngotList.Awakened_Draconium_Ingot.copy(), 1),
                setStackSize(IngotList.Black_Plutonium_Ingot.copy(), 1),
                setStackSize(IngotList.Chromatic_Glass_Ingot.copy(), 10),
                setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 1))
            .itemOutputs(setStackSize(GTBlockList.Laser_Vacuum_Mirror.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(10 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Magnetic Anchor Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#115")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineCasingList.Magnetic_Anchor_Casing.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 + 42),
                setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 13 + 32),

                // Ingot List
                setStackSize(IngotList.Magmatter_Ingot.copy(), 16),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 23 + 58),
                setStackSize(IngotList.Shirabon_Ingot.copy(), 64 * 2 + 16),
                setStackSize(IngotList.SpaceTime_Ingot.copy(), 34),
                setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 6 + 8))
            .fluidInputs(requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 16))
            .itemOutputs(setStackSize(MultiMachineCasingList.Magnetic_Anchor_Casing.copy(), 1))
            .eut(RECIPE_UMV)
            .duration(20 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Molecular Coil"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#116")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(TecTechList.Molecular_Coil.copy(), 0),

                // Ingot List
                setStackSize(IngotList.Europium_Ingot.copy(), 8),
                setStackSize(IngotList.Iridium_Ingot.copy(), 2),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 4),
                setStackSize(IngotList.Osmiridium_Ingot.copy(), 7),
                setStackSize(IngotList.Osmium_Ingot.copy(), 2))
            .itemOutputs(setStackSize(TecTechList.Molecular_Coil.copy(), 1))
            .eut(RECIPE_UV)
            .duration(25 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // Nanochip Assembly Complex
        {
            // "Nanochip Computational Matrix Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#117")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Nanochip_Computational_Matrix_Casing.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 9),

                    // Ingot List
                    setStackSize(IngotList.Black_Plutonium_Ingot.copy(), 4),
                    setStackSize(IngotList.Chromatic_Glass_Ingot.copy(), 2),
                    setStackSize(IngotList.Kevlar_Ingot.copy(), 2),
                    setStackSize(IngotList.Purified_Tengam_Ingot.copy(), 4))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 6),
                    requiredFluid(FluidList.Xenoxene, 144 * 4))
                .itemOutputs(setStackSize(MultiMachineCasingList.Nanochip_Computational_Matrix_Casing.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Nanochip Firewall Projection Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#118")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Nanochip_Firewall_Projection_Casing.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 + 22),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 2 + 32),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 8 + 32),
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 + 26),
                    setStackSize(IngotList.Celestial_Tungsten_Ingot.copy(), 2),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 5 + 12),
                    setStackSize(IngotList.Infinity_Catalyst_Ingot.copy(), 64 * 4),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 2 + 12),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 40),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 3 + 40),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 32),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 14 + 58))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 4 + 12)))
                .itemOutputs(setStackSize(MultiMachineCasingList.Nanochip_Firewall_Projection_Casing.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // "Naquadah Fuel Refinery"
        {
            // "Advanced Field Restriction Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#119")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Advanced_Field_Restriction_Coil.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 * 2 + 36),
                    setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64 * 8),

                    // Ingot List
                    setStackSize(IngotList.Awakened_Draconium_Ingot.copy(), 64),
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 * 3 + 48),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 6 + 58),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 + 8),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 9 + 60),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 22 + 32))
                .itemOutputs(setStackSize(GoodGeneratorList.Advanced_Field_Restriction_Coil.copy(), 1))
                .eut(RECIPE_UV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Field Restriction Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#120")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Field_Restriction_Coil.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 + 40),
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64 * 4),

                    // Ingot List
                    setStackSize(IngotList.Americium_Ingot.copy(), 64 * 10 + 56),
                    setStackSize(IngotList.Black_Plutonium_Ingot.copy(), 48),
                    setStackSize(IngotList.Fluxed_Electrum_Ingot.copy(), 64),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 24),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 2 + 24),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 64 + 32),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 6 + 33),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 4 + 24),
                    setStackSize(IngotList.Osmium_Ingot.copy(), 2))
                .itemOutputs(setStackSize(GoodGeneratorList.Field_Restriction_Coil, 1))
                .eut(RECIPE_ZPM)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Naquadah Fuel Refinery Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#121")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Naquadah_Fuel_Refinery_Casing.copy(), 0),

                    // Ingot List
                    setStackSize(IngotList.Fluxed_Electrum_Ingot.copy(), 24),
                    setStackSize(IngotList.Iridium_Ingot.copy(), 64 * 13 + 32),
                    setStackSize(IngotList.Manyullyn_Ingot.copy(), 8),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 8),
                    setStackSize(IngotList.Osmiridium_Ingot.copy(), 24),
                    setStackSize(IngotList.Thulium_Ingot.copy(), 2),
                    setStackSize(IngotList.Trinium_Ingot.copy(), 24),
                    setStackSize(IngotList.Tungstencarbide_Ingot.copy(), 6),
                    setStackSize(IngotList.Tungstensteel_Ingot.copy(), 8))
                .itemOutputs(setStackSize(GoodGeneratorList.Naquadah_Fuel_Refinery_Casing.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(25 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Temporal Field Restriction Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#122")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Temporal_Field_Restriction_Coil.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 3 + 16),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 16),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 4),
                    setStackSize(IngotList.Awakened_Draconium_Ingot.copy(), 64 + 32),
                    setStackSize(IngotList.Celestial_Tungsten_Ingot.copy(), 64 * 2 + 8),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 + 8),
                    setStackSize(IngotList.Metastable_Oganesson_Ingot, 7),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 + 58),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 10 + 16))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 * 2 + 32)),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 9 + 36)))
                .itemOutputs(setStackSize(GoodGeneratorList.Temporal_Field_Restriction_Coil.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Ultimate Field Restriction Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#123")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Ultimate_Field_Restriction_Coil.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 3 + 8),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 16),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 16),
                    setStackSize(IngotList.Infinity_Catalyst_Ingot.copy(), 64 * 8),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 11 + 34),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 + 8))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 64),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 9 + 36)))
                .itemOutputs(setStackSize(GoodGeneratorList.Ultimate_Field_Restriction_Coil.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // "Particle Beam Guidance Pipe Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#124")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineCasingList.Particle_Beam_Guidance_Pipe_Casing.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 2),
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 2),

                // Ingot List
                setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 2),
                setStackSize(IngotList.Infinity_Ingot.copy(), 64 + 8),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 8))
            .itemOutputs(setStackSize(MultiMachineCasingList.Particle_Beam_Guidance_Pipe_Casing.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Precision Field Sync Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#125")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineCasingList.Precision_Field_Sync_Casing.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 + 56),
                setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 6 + 2),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 8 + 24),
                setStackSize(GTItemList.Neutronium_Nanites.copy(), 12),

                // Ingot List
                setStackSize(IngotList.Eternity_Ingot.copy(), 8),
                setStackSize(IngotList.Kevlar_Ingot.copy(), 4),
                setStackSize(IngotList.Magmatter_Ingot.copy(), 1),
                setStackSize(IngotList.Mellion_Ingot.copy(), 40),
                setStackSize(IngotList.Metastable_Oganesson_Ingot, 3),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 35 + 30),
                setStackSize(IngotList.Shirabon_Ingot.copy(), 3),
                setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 16),
                setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 5 + 32),
                setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 13 + 40))
            .fluidInputs(
                requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 4),
                requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 4))
            .itemOutputs(setStackSize(MultiMachineCasingList.Precision_Field_Sync_Casing.copy(), 1))
            .eut(RECIPE_UMV)
            .duration(10 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Protomatter Activation Coil"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#126")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(GoodGeneratorList.Protomatter_Activation_Coil.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 37),
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 2),

                // Ingot List
                setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 + 8),
                setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 5 + 24),
                setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 37),
                setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 46))
            .fluidInputs(requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 20))
            .itemOutputs(setStackSize(GoodGeneratorList.Protomatter_Activation_Coil.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Primary Exo-Foundry Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#127")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineCasingList.Primary_Exo_Foundry_Casing.copy(), 0),

                // Item List
                setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 16),

                // Ingot List
                setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 2),
                setStackSize(IngotList.Infinity_Ingot.copy(), 1),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 2 + 32),
                setStackSize(IngotList.Netherite_Ingot.copy(), 2))
            .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 4))
            .itemOutputs(setStackSize(MultiMachineCasingList.Primary_Exo_Foundry_Casing.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(15 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Quantum Force Transformer"
        {
            // "Neutron Pulse Manipulator"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#128")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Neutron_Pulse_Manipulator.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 14),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 2),
                    setStackSize(GTItemList.Carbon_Nanites.copy(), 4),

                    // Ingot List
                    setStackSize(IngotList.Celestial_Tungsten_Ingot.copy(), 4),
                    setStackSize(IngotList.Europium_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 12),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 2 + 28),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 4 + 8),
                    setStackSize(IngotList.Netherite_Ingot.copy(), 4),
                    setStackSize(IngotList.Quantum_Ingot.copy(), 6),
                    setStackSize(IngotList.Thulium_Ingot.copy(), 10))
                .itemOutputs(setStackSize(GTPPList.Neutron_Pulse_Manipulator.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Neutron Shielding Core"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#129")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Neutron_Shielding_Core.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 12),

                    // Ingot List
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 8),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 + 24),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 4 + 17),
                    setStackSize(IngotList.Netherite_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Precious_Metals_Alloy_Ingot.copy(), 36),
                    setStackSize(IngotList.Quantum_Ingot.copy(), 2))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 10))
                .itemOutputs(setStackSize(GTPPList.Neutron_Shielding_Core.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Cosmic Fabric Manipulator"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#130")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Cosmic_Fabric_Manipulator.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 28),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 2),
                    setStackSize(GTItemList.Carbon_Nanites.copy(), 8),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 32),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 2 + 8),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 8),
                    setStackSize(IngotList.Netherite_Ingot.copy(), 8),
                    setStackSize(IngotList.Thulium_Ingot.copy(), 12))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 2 + 16)))
                .itemOutputs(setStackSize(GTPPList.Cosmic_Fabric_Manipulator.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(75 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Cosmic Fabric Shielding Core"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#131")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Cosmic_Fabric_Shielding_Core.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 24),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 32),
                    setStackSize(IngotList.Enriched_Naquadah_Alloy_Ingot.copy(), 36),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 4 + 16))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 2 + 54)))
                .itemOutputs(setStackSize(GTPPList.Cosmic_Fabric_Shielding_Core.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(75 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Infinity Infused Manipulator"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#132")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Infinity_Infused_Manipulator.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 40),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 2),

                    // Ingot List
                    setStackSize(IngotList.Infinity_Ingot.copy(), 32),
                    setStackSize(IngotList.Thulium_Ingot.copy(), 15),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 2))
                .itemOutputs(setStackSize(GTPPList.Infinity_Infused_Manipulator.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(90 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Infinity Infused Shielding Core"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#133")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Infinity_Infused_Shielding_Core.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 24),

                    // Ingot List
                    setStackSize(IngotList.Infinity_Ingot.copy(), 36),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 2 + 8))
                .itemOutputs(setStackSize(GTPPList.Infinity_Infused_Shielding_Core.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(90 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "SpaceTime Continuum Ripper"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#134")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.SpaceTime_Continuum_Ripper.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64),
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 2),

                    // Ingot List
                    setStackSize(IngotList.Thulium_Ingot.copy(), 20))
                .itemOutputs(setStackSize(GTPPList.SpaceTime_Continuum_Ripper.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "SpaceTime Bending Core"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#135")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.SpaceTime_Bending_Core.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 24))
                .itemOutputs(setStackSize(GTPPList.SpaceTime_Bending_Core.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // "Quark Exclusion Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#136")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineCasingList.Quark_Exclusion_Casing.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 3),
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 10),

                // Ingot List
                setStackSize(IngotList.Enriched_Holmium_Ingot.copy(), 12),
                setStackSize(IngotList.Infinity_Ingot.copy(), 12),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 2),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 20))
            .itemOutputs(setStackSize(MultiMachineCasingList.Quark_Exclusion_Casing.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Rocket Engine Base"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#137")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(AmunRaList.Rocket_Engine_Base.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 36),
                setStackSize(AmunRaList.Nanite_Cluster.copy(), 1),

                // Ingot List
                setStackSize(IngotList.Bedrockium_Ingot.copy(), 32),
                setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 2 + 16),
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 4 + 52),
                setStackSize(IngotList.Infinity_Ingot.copy(), 50),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 26),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 2),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 12),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 2 + 28))
            .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64))
            .itemOutputs(setStackSize(AmunRaList.Rocket_Engine_Base.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(50 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Rocket Engine Jet"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#138")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(AmunRaList.Rocket_Engine_Jet.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 16),
                setStackSize(AmunRaList.Nanite_Cluster.copy(), 4),

                // Ingot List
                setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 * 2),
                setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 9),
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 23),
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 64 * 32 + 16),
                setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 2 + 18),
                setStackSize(IngotList.Ledox_Ingot.copy(), 64 * 261),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64),
                setStackSize(IngotList.Mysterious_Crystal_Ingot.copy(), 64 * 180),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 9 + 48))
            .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64))
            .itemOutputs(setStackSize(AmunRaList.Rocket_Engine_Jet.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // Solenoid Superconductor Coil
        {
            // "LuV Solenoid Superconductor Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#139")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.LuV_Solenoid_Superconductor_Coil.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 32),

                    // Ingot List
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 1),
                    setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 5),
                    setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 2))
                .itemOutputs(setStackSize(MultiMachineCasingList.LuV_Solenoid_Superconductor_Coil.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "ZPM Solenoid Superconductor Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#140")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.ZPM_Solenoid_Superconductor_Coil.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 32),

                    // Ingot List
                    setStackSize(IngotList.Europium_Ingot.copy(), 24),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 1),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 24),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 4))
                .itemOutputs(setStackSize(MultiMachineCasingList.ZPM_Solenoid_Superconductor_Coil.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UV Solenoid Superconductor Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#141")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.UV_Solenoid_Superconductor_Coil.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64),

                    // Ingot List
                    setStackSize(IngotList.Americium_Ingot.copy(), 48),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 2),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 8),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 15),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 26),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 26))
                .itemOutputs(setStackSize(MultiMachineCasingList.UV_Solenoid_Superconductor_Coil.copy(), 1))
                .eut(RECIPE_UV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UHV Solenoid Superconductor Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#142")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.UHV_Solenoid_Superconductor_Coil.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64),

                    // Ingot List
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 12),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 40),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 4),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 47))
                .itemOutputs(setStackSize(MultiMachineCasingList.UHV_Solenoid_Superconductor_Coil.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UEV Solenoid Superconductor Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#143")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.UEV_Solenoid_Superconductor_Coil.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 8),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 54),
                    setStackSize(IngotList.Metastable_Oganesson_Ingot.copy(), 8))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 44))
                .itemOutputs(setStackSize(MultiMachineCasingList.UEV_Solenoid_Superconductor_Coil.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UIV Solenoid Superconductor Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#144")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.UIV_Solenoid_Superconductor_Coil.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 16),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 + 20))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 8),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 4)))
                .itemOutputs(setStackSize(MultiMachineCasingList.UIV_Solenoid_Superconductor_Coil.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "UMV Solenoid Superconductor Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#145")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.UMV_Solenoid_Superconductor_Coil.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64),

                    // Ingot List
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 + 4))
                .itemOutputs(setStackSize(MultiMachineCasingList.UMV_Solenoid_Superconductor_Coil.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // Space Elevator
        {
            // "Space Elevator Base Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#146")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Space_Elevator_Base_Casing.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 2),

                    // Ingot List
                    setStackSize(IngotList.Americium_Ingot.copy(), 12),
                    setStackSize(IngotList.Iridium_Ingot.copy(), 1),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 3),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 4),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 8),
                    setStackSize(IngotList.Osmiridium_Ingot.copy(), 8))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Space_Elevator_Base_Casing.copy(), 1))
                .eut(RECIPE_UV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Elevator Support Structure"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#147")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Space_Elevator_Support_Structure.copy(), 0),

                    // Ingot List
                    setStackSize(IngotList.Iridium_Ingot.copy(), 1),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 3),
                    setStackSize(IngotList.Osmiridium_Ingot.copy(), 2))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Space_Elevator_Support_Structure.copy(), 1))
                .eut(RECIPE_UV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Elevator Internal Structure"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#148")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Space_Elevator_Internal_Structure.copy(), 0),

                    // Ingot List
                    setStackSize(IngotList.Iridium_Ingot.copy(), 14),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 2),
                    setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 1))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Space_Elevator_Internal_Structure.copy(), 1))
                .eut(RECIPE_UV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Elevator Motor MK-I"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#149")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Space_Elevator_Motor_MKI.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 2),

                    // Ingot List
                    setStackSize(IngotList.Americium_Ingot.copy(), 64 * 3 + 12),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 2),
                    setStackSize(IngotList.Iridium_Ingot.copy(), 1),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 8),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 19),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 50),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 48),
                    setStackSize(IngotList.Osmiridium_Ingot.copy(), 24))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Space_Elevator_Motor_MKI.copy(), 1))
                .eut(RECIPE_UV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Elevator Motor MK-II"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#150")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Space_Elevator_Motor_MKII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 2),

                    // Ingot List
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 16),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 48),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 2),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 16),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 3),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 + 22))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Space_Elevator_Motor_MKII.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Elevator Motor MK-III"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#151")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Space_Elevator_Motor_MKIII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 2),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 32),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 4),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 + 36),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 3),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 14),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 2))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 24),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 28)))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Space_Elevator_Motor_MKIII.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Elevator Motor MK-IV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#152")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Space_Elevator_Motor_MKIV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 2),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 14),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 4),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 2),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 + 28))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 40),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 28)))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Space_Elevator_Motor_MKIV.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Elevator Motor MK-V"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#153")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Space_Elevator_Motor_MKV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 2),

                    // Ingot List
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 14),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 + 28),
                    setStackSize(IngotList.Universium_Ingot.copy(), 2))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Space_Elevator_Motor_MKV.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // "Super Stock Replenisher"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#154")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(AE2FluidCraftingList.Super_Stock_Replenisher.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 24),

                // Ingot List
                setStackSize(IngotList.Americium_Ingot.copy(), 61),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 + 3),
                setStackSize(IngotList.Mysterious_Crystal_Ingot.copy(), 64 + 29),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 24),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 12),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 26),
                setStackSize(IngotList.Neutronium_Ingot.copy(), 22),
                setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 10),
                setStackSize(IngotList.Osmium_Ingot.copy(), 32),
                setStackSize(IngotList.Platinum_Ingot.copy(), 18),
                setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 40),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 64 * 2 + 17))
            .itemOutputs(setStackSize(AE2FluidCraftingList.Super_Stock_Replenisher.copy(), 1))
            .eut(RECIPE_UV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Target Receptacle"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#155")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(GTNHLanthanidesList.Target_Receptacle.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 52),

                // Ingot List
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 12),
                setStackSize(IngotList.Tungsten_Ingot.copy(), 1),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 32))
            .itemOutputs(setStackSize(GTNHLanthanidesList.Target_Receptacle.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // TFFT Storage Field Block
        {
            // "TFFT Storage Field Block (Tier VI)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#156")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.TFFT_Storage_Field_Block_TierVI.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 4),

                    // Ingot List
                    setStackSize(IngotList.Iridium_Ingot.copy(), 32),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 1),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 27),
                    setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 26),
                    setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 2))
                .itemOutputs(setStackSize(KekzTechList.TFFT_Storage_Field_Block_TierVI.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "TFFT Storage Field Block (Tier VII)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#157")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.TFFT_Storage_Field_Block_TierVII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 52),

                    // Ingot List
                    setStackSize(IngotList.Americium_Ingot.copy(), 48),
                    setStackSize(IngotList.Gallium_Ingot.copy(), 64 * 12),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 18),
                    setStackSize(IngotList.Mysterious_Crystal_Ingot.copy(), 64 + 62),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 8),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 12),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 18),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 22),
                    setStackSize(IngotList.Osmium_Ingot.copy(), 2),
                    setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 64 + 32))
                .itemOutputs(setStackSize(KekzTechList.TFFT_Storage_Field_Block_TierVII.copy(), 1))
                .eut(RECIPE_UV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "TFFT Storage Field Block (Tier VIII)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#158")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.TFFT_Storage_Field_Block_TierVIII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 2 + 41),

                    // Ingot List
                    setStackSize(IngotList.Awakened_Draconium_Ingot.copy(), 27),
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 2 + 12),
                    setStackSize(IngotList.Europium_Ingot.copy(), 64 * 32),
                    setStackSize(IngotList.Infinity_Catalyst_Ingot.copy(), 30),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 8),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 2 + 38),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 21 + 44),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 12),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 28 + 23))
                .itemOutputs(setStackSize(KekzTechList.TFFT_Storage_Field_Block_TierVIII.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "TFFT Storage Field Block (Tier IX)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#159")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.TFFT_Storage_Field_Block_TierIX.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 2 + 38),

                    // Ingot List
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 72 + 12),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 54))
                .itemOutputs(setStackSize(KekzTechList.TFFT_Storage_Field_Block_TierIX.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "TFFT Storage Field Block (Tier X)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Item#160")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.TFFT_Storage_Field_Block_TierX.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 2 + 58))
                .itemOutputs(setStackSize(KekzTechList.TFFT_Storage_Field_Block_TierX.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }
    }
}
