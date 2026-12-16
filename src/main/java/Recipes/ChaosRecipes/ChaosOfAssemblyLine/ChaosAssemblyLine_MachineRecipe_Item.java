package Recipes.ChaosRecipes.ChaosOfAssemblyLine;

import static Recipes.ChaosRecipes.ChaosRecipeMap.AssemblyLineItemRecipe;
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
import EnumList.EnumItemList.EnumGTList.GTItemList;
import EnumList.EnumItemList.EnumGTList.MultiMachineCasingList;
import EnumList.EnumItemList.EnumGTList.MultiMachineControllerList;
import EnumList.EnumItemList.EnumGTList.WireList;
import EnumList.EnumItemList.EnumOreProductList.IngotList;
import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.util.GTUtility;
import util.ChaosAssemblyRecipeBuilder;

public class ChaosAssemblyLine_MachineRecipe_Item {

    public static void addChaosAssemblyLine_MachineRecipe_Item() {
        // "Advanced Assembly Line"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#1")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Advanced_Assembly_Line.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 + 56),

                // Ingot List
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 12),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 2),
                setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 9),
                setStackSize(IngotList.Ruridit_Ingot.copy(), 32),
                setStackSize(IngotList.Tungsten_Ingot.copy(), 1),
                setStackSize(IngotList.Tungstensteel_Ingot.copy(), 17),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 3))
            .itemOutputs(setStackSize(MultiMachineControllerList.Advanced_Assembly_Line.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(180 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Beam Crafter"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#2")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Beam_Crafter.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 + 40),

                // Ingot List
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 8),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 16),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 2 + 48),
                setStackSize(IngotList.Osmiridium_Ingot.copy(), 64 + 2),
                setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 9))
            .itemOutputs(setStackSize(MultiMachineControllerList.Beam_Crafter, 1))
            .eut(RECIPE_UV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Beam Splitter"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#3")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Beam_Splitter.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 + 36),
                setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64 * 9 + 8),

                // Ingot List
                setStackSize(IngotList.Americium_Ingot.copy(), 64 * 7 + 32),
                setStackSize(IngotList.Iridium_Ingot.copy(), 9),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 40),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 2 + 48),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 8),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 8 + 34),
                setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 4 + 16),
                setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 9))
            .itemOutputs(setStackSize(MultiMachineControllerList.Beam_Splitter.copy(), 1))
            .eut(RECIPE_UV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // BEC
        {
            // "Bose-Einstein Condensate Containment Field"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#4")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Bose_Einstein_Condensate_Containment_Field.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 21 + 41),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4 + 15),

                    // Ingot List
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 579 + 36),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 7),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 64),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 8 + 56))
                .itemOutputs(
                    setStackSize(MultiMachineControllerList.Bose_Einstein_Condensate_Containment_Field.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Bose-Einstein Condensate Entanglement Apparatus"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#5")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Bose_Einstein_Condensate_Entanglement_Apparatus.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 + 46),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4 + 30),

                    // Ingot List
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 3),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 8),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 32),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 20))
                .itemOutputs(
                    setStackSize(MultiMachineControllerList.Bose_Einstein_Condensate_Entanglement_Apparatus.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(150 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Bose-Einstein Condensate Maxwell Gate"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#6")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Bose_Einstein_Condensate_Maxwell_Gate.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 40),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4),

                    // Ingot List
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 + 56),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 8),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 16),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 3))
                .itemOutputs(setStackSize(MultiMachineControllerList.Bose_Einstein_Condensate_Maxwell_Gate.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(75 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Bose-Einstein Condensate Observation Array"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#7")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Bose_Einstein_Condensate_Observation_Array.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 7 + 16),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 17 + 32),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 32),

                    // Ingot List
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 207 + 8),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 5),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 32),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 40 + 14))
                .itemOutputs(
                    setStackSize(MultiMachineControllerList.Bose_Einstein_Condensate_Observation_Array.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(150 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Observation Array Teleportation Node"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#8")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Observation_Array_Teleportation_Node.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 5 + 16),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 17 + 32),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 32),

                    // Ingot List
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 207 + 8),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 5),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 34),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 13 + 46))
                .itemOutputs(setStackSize(MultiMachineControllerList.Observation_Array_Teleportation_Node.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(150 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // "Bio Chamber"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#9")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Bio_Chamber.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 22),
                setStackSize(CircuitList.Stemcells.copy(), 64),

                // Ingot List
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 2 + 16),
                setStackSize(IngotList.Holmium_Ingot.copy(), 4),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 6),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 + 12),
                setStackSize(IngotList.Osmiridium_Ingot.copy(), 32))
            .fluidInputs(requiredFluid(FluidList.Growth_Catalyst_Medium, 144 * 64 * 3))
            .itemOutputs(setStackSize(MultiMachineControllerList.Bio_Chamber.copy(), 1))
            .eut(RECIPE_UV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Circuit Assembly Line"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#10")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Circuit_Assembly_Line.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64),

                // Ingot List
                setStackSize(IngotList.Gallium_Ingot.copy(), 64 * 5 + 16),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 30),
                setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 1),
                setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 16),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 64 + 25))
            .itemOutputs(setStackSize(MultiMachineControllerList.Circuit_Assembly_Line.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Component Assembly Line"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#11")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Component_Assembly_Line.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 6 + 24),

                // Ingot List
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 12),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 5),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 26),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 32),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 29 + 32))
            .fluidInputs()
            .itemOutputs(setStackSize(MultiMachineControllerList.Component_Assembly_Line.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Cooling Tower"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#12")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Cooling_Tower.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 36),
                setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16),

                // Ingot List
                setStackSize(IngotList.Americium_Ingot.copy(), 64 * 3 + 48),
                setStackSize(IngotList.Enriched_Holmium_Ingot.copy(), 24),
                setStackSize(IngotList.Infinity_Ingot.copy(), 12),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 10),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 + 16),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 12),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 4 + 26),
                setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 2))
            .itemOutputs(setStackSize(MultiMachineControllerList.Cooling_Tower.copy(), 1))
            .eut(RECIPE_UV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Data Bank"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#13")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Data_Bank.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 16),
                setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 64 * 4 + 32),

                // Ingot List
                setStackSize(IngotList.Iridium_Ingot.copy(), 9),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 8),
                setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 9),
                setStackSize(IngotList.Tungstensteel_Ingot.copy(), 4))
            .itemOutputs(setStackSize(MultiMachineControllerList.Data_Bank.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Dimensionally Transcendent Plasma Forge"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#14")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Dimensionally_Transcendent_Plasma_Forge.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 6),
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 5),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 24),

                // Ingot List
                setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 3),
                setStackSize(IngotList.Enriched_Naquadah_Ingot.copy(), 64 * 4 + 40),
                setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 15 + 48),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 9),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 49 + 48),
                setStackSize(IngotList.SpaceTime_Ingot.copy(), 2),
                setStackSize(IngotList.Trinium_Naquadah_Carbonite_Ingot.copy(), 64 * 6))
            .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 28 + 32)))
            .itemOutputs(setStackSize(MultiMachineControllerList.Dimensionally_Transcendent_Plasma_Forge.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Draconic Evolution Fusion Crafter"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#15")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Draconic_Evolution_Fusion_Crafter.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 42),
                setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 4),

                // Ingot List
                setStackSize(IngotList.Awakened_Draconium_Ingot.copy(), 64 + 10),
                setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 * 3 + 33),
                setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 10 + 26),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 + 56),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 12 + 24))
            .itemOutputs(setStackSize(MultiMachineControllerList.Draconic_Evolution_Fusion_Crafter.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(75 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Electric Implosion Compressor"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#16")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Electric_Implosion_Compressor.copy(), 0),

                // Item List
                setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64 * 4),

                // Ingot List
                setStackSize(IngotList.Americium_Ingot.copy(), 64 * 48),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 2),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 12),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 18),
                setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 29 + 10),
                setStackSize(IngotList.Osmium_Ingot.copy(), 64 * 2 + 26))
            .itemOutputs(setStackSize(MultiMachineControllerList.Electric_Implosion_Compressor.copy(), 1))
            .eut(RECIPE_UV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Elemental Duplicator"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#17")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Elemental_Duplicator.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 + 32),

                // Ingot List
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 7 + 32),
                setStackSize(IngotList.Iridium_Ingot.copy(), 32),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 20),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 3 + 24),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 4),
                setStackSize(IngotList.Platinum_Ingot.copy(), 64 * 2 + 8),
                setStackSize(IngotList.Trinium_Naquadah_Carbonite_Ingot.copy(), 23))
            .itemOutputs(setStackSize(MultiMachineControllerList.Elemental_Duplicator.copy(), 1))
            .eut(RECIPE_UV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Endothermic Fridge"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#18")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Endothermic_Fridge.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 2 + 24),
                setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64),

                // Ingot List
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 6),
                setStackSize(IngotList.Ledox_Ingot.copy(), 64 * 8),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 24),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 5),
                setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 16),
                setStackSize(IngotList.Trinium_Naquadah_Carbonite_Ingot.copy(), 24),
                setStackSize(IngotList.Tungsten_Ingot.copy(), 8),
                setStackSize(IngotList.Tungstensteel_Ingot.copy(), 64 * 2 + 32),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 16))
            .itemOutputs(setStackSize(MultiMachineControllerList.Endothermic_Fridge.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Energy Infuser"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#19")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Energy_Infuser.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 10),
                setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64 + 8),
                setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 2),

                // Ingot List
                setStackSize(IngotList.Europium_Ingot.copy(), 46),
                setStackSize(IngotList.Iridium_Ingot.copy(), 64 * 2 + 55),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 16),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 10),
                setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 17),
                setStackSize(IngotList.Osmiridium_Ingot.copy(), 27),
                setStackSize(IngotList.Osmium_Ingot.copy(), 9),
                setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 9))
            .fluidInputs()
            .itemOutputs(setStackSize(MultiMachineControllerList.Energy_Infuser.copy(), 1))
            .eut(RECIPE_UV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Eye of Harmony"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#20")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Eye_of_Harmony.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 426 + 50),
                setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 354 + 34),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 1280),
                setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 * 3),

                // Ingot List
                setStackSize(IngotList.Kevlar_Ingot.copy(), 64),
                setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 27),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 18805 + 30),
                setStackSize(IngotList.Shirabon_Ingot.copy(), 64 * 16 + 37),
                setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64 * 21),
                setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 441 + 11),
                setStackSize(IngotList.Thulium_Ingot.copy(), 24),
                setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 1536 + 20))
            .fluidInputs(
                requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 * 16 + 26)),
                requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * (64 * 16 + 26)))
            .itemOutputs(setStackSize(MultiMachineControllerList.Eye_of_Harmony.copy(), 1))
            .eut(RECIPE_UMV)
            .duration(24_000 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // Exo-Foundry
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#21")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Exo_Foundry.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 28),
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 2 + 32),

                // Ingot List
                setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 4),
                setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 21 + 48),
                setStackSize(IngotList.Netherite_Ingot.copy(), 64 * 4 + 32),
                setStackSize(IngotList.SpaceTime_Ingot.copy(), 1))
            .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 21 + 8)))
            .itemOutputs(setStackSize(MultiMachineControllerList.Exo_Foundry.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Exothermic Hearth"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#22")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Exothermic_Hearth.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 + 46),
                setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64),

                // Ingot List
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 6),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 24),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 5),
                setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 16),
                setStackSize(IngotList.Trinium_Naquadah_Carbonite_Ingot.copy(), 24),
                setStackSize(IngotList.Tungsten_Ingot.copy(), 8),
                setStackSize(IngotList.Tungstensteel_Ingot.copy(), 64),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 16))
            .itemOutputs(setStackSize(MultiMachineControllerList.Exothermic_Hearth.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Flotation Cell Regulator"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#23")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Flotation_Cell_Regulator.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 + 40),

                // Ingot List
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 4),
                setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 8),
                setStackSize(IngotList.Tungstensteel_Ingot.copy(), 64 * 4),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 8))
            .itemOutputs(setStackSize(MultiMachineControllerList.Flotation_Cell_Regulator.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // Forge of the Gods
        {
            // "Forge of the Gods"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#24")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Forge_of_the_Gods.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 73 + 44),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 58),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 192),

                    // Ingot List
                    setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 4 + 16),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 3160),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64 * 4 + 16),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 16),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 449 + 52))
                .itemOutputs(setStackSize(MultiMachineControllerList.Forge_of_the_Gods.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Helioflare Power Forge"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#25")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Helioflare_Power_Forge.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 6),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 8),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 32),

                    // Ingot List
                    setStackSize(IngotList.Mellion_Ingot.copy(), 64 + 28),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64 * 2 + 24),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 61 + 32))
                .itemOutputs(setStackSize(MultiMachineControllerList.Helioflare_Power_Forge.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Helioflux Melting Core"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#26")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Helioflux_Melting_Core.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 26),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 17),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 32),

                    // Ingot List
                    setStackSize(IngotList.Mellion_Ingot.copy(), 64 + 28),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 110),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64 * 4 + 16),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 135 + 32))
                .itemOutputs(setStackSize(MultiMachineControllerList.Helioflux_Melting_Core.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Heliofusion Exoticizer"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#27")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Helioflux_Melting_Core.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 109 + 38),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 104),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 1664),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 64 * 2 + 16),

                    // Ingot List
                    setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 2 + 20),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 585 + 32),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64 * 12),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 223 + 32))
                .itemOutputs(setStackSize(MultiMachineControllerList.Heliofusion_Exoticizer.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Heliothermal Plasma Fabricator"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#28")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Heliothermal_Plasma_Fabricator.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 13),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 23),

                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 288),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 24),

                    // Ingot List
                    setStackSize(IngotList.Mellion_Ingot.copy(), 64 + 20),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64 * 4),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 246 + 32))
                .itemOutputs(setStackSize(MultiMachineControllerList.Heliothermal_Plasma_Fabricator.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // Fusion Control Computer
        {
            // "Fusion Control Computer Mk-I"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#29")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Fusion_Control_Computer_Mark_I.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 + 56),
                    setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 64),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 1),

                    // Ingot List
                    setStackSize(IngotList.Gallium_Ingot.copy(), 64 * 6),
                    setStackSize(IngotList.Iridium_Ingot.copy(), 32),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 8),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 36),
                    setStackSize(IngotList.Netherite_Ingot.copy(), 9),
                    setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 48))
                .itemOutputs(setStackSize(MultiMachineControllerList.Fusion_Control_Computer_Mark_I.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Fusion Control Computer Mk-II"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#30")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Fusion_Control_Computer_Mark_II.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 * 3 + 40),
                    setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 64 * 4),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 1),

                    // Ingot List
                    setStackSize(IngotList.Europium_Ingot.copy(), 64 * 5),
                    setStackSize(IngotList.Iridium_Ingot.copy(), 32),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 8),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 + 24),
                    setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 8),
                    setStackSize(IngotList.Osmiridium_Ingot.copy(), 32),
                    setStackSize(IngotList.Trinium_Ingot.copy(), 64 * 6))
                .itemOutputs(setStackSize(MultiMachineControllerList.Fusion_Control_Computer_Mark_II.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Fusion Control Computer Mk-III"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#31")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Fusion_Control_Computer_Mark_III.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 3 + 36),
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64 * 8),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 1),

                    // Ingot List
                    setStackSize(IngotList.Americium_Ingot.copy(), 64 * 8 + 32),
                    setStackSize(IngotList.Fluxed_Electrum_Ingot.copy(), 8),
                    setStackSize(IngotList.Iridium_Ingot.copy(), 32),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 16),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 2 + 48),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 8 + 34),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 3 + 16))
                .itemOutputs(setStackSize(MultiMachineControllerList.Fusion_Control_Computer_Mark_III, 1))
                .eut(RECIPE_ZPM)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "FusionTech Mk-IV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#32")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.FusionTech_MK_IV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 2 + 29),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 4),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 16),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 1),

                    // Ingot List
                    setStackSize(IngotList.Astral_Titanium_Ingot.copy(), 64 + 16),
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 * 3 + 20),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 3),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 40),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 4),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 6 + 18),
                    setStackSize(IngotList.Octiron_Ingot.copy(), 64 + 16))
                .itemOutputs(setStackSize(MultiMachineControllerList.FusionTech_MK_IV.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "FusionTech Mk-V"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#33")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.FusionTech_MK_V.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 4),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 4),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 32),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 3),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 + 16),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 10),
                    setStackSize(IngotList.Europium_Ingot.copy(), 64 * 4),
                    setStackSize(IngotList.Infinity_Catalyst_Ingot.copy(), 64 * 10),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 5 + 40),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Metastable_Oganesson_Ingot.copy(), 36),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 16),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 64 * 4))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 6 + 12)))
                .itemOutputs(setStackSize(MultiMachineControllerList.FusionTech_MK_V.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Compact Fusion Computer Mk-II"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#34")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MKII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 97 + 8),
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64 * 96),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 48),

                    // Ingot List
                    setStackSize(IngotList.Artherium_Sn_Ingot.copy(), 34),
                    setStackSize(IngotList.Europium_Ingot.copy(), 64 * 256),
                    setStackSize(IngotList.Iridium_Ingot.copy(), 64 * 25),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 6 + 32),
                    setStackSize(IngotList.MAR_Ce_M200_Steel_Ingot.copy(), 16),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 71 + 32),
                    setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 64 * 6),
                    setStackSize(IngotList.Osmiridium_Ingot.copy(), 64 * 26),
                    setStackSize(IngotList.Trinium_Ingot.copy(), 64 * 312))
                .itemOutputs(setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MKII.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Compact Fusion Computer MK-III"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#35")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MKIII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 183 + 16),
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64 * 384),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 48),

                    // Ingot List
                    setStackSize(IngotList.Americium_Ingot.copy(), 64 * 438),
                    setStackSize(IngotList.Dalisenite_Ingot.copy(), 8),
                    setStackSize(IngotList.Fluxed_Electrum_Ingot.copy(), 64 * 6 + 32),
                    setStackSize(IngotList.Iridium_Ingot.copy(), 64 * 42),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 13),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 145 + 32),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 443 + 40),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 169),
                    setStackSize(IngotList.Osmiridium_Ingot.copy(), 32),
                    setStackSize(IngotList.Trinium_Ingot.copy(), 32),
                    setStackSize(IngotList.Tungstencarbide_Ingot.copy(), 8))
                .itemOutputs(setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MKIII.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Compact Fusion Computer Mk-IV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#36")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MkIV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 * 247 + 48),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 768),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 48),
                    setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64 * 384),

                    // Ingot List
                    setStackSize(IngotList.Astral_Titanium_Ingot.copy(), 64 * 60),
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 * 170),
                    setStackSize(IngotList.Botmium_Ingot.copy(), 2),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 153 + 32),
                    setStackSize(IngotList.Dalisenite_Ingot.copy(), 8),
                    setStackSize(IngotList.Enriched_Naquadah_Alloy_Ingot.copy(), 64),
                    setStackSize(IngotList.Iridium_Ingot.copy(), 64 * 24),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 32),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 192),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 321 + 48),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 811),
                    setStackSize(IngotList.Octiron_Ingot.copy(), 64 * 60),
                    setStackSize(IngotList.Platinum_Ingot.copy(), 64 * 96))
                .itemOutputs(setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MkIV.copy(), 1))
                .eut(RECIPE_UV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Compact Fusion Computer MK-V"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#37")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MKV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 396 + 16),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 384),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 1536),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 64 * 2 + 16),

                    // Ingot List
                    setStackSize(IngotList.Abyssal_Alloy_Ingot.copy(), 64 * 60),
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 64),
                    setStackSize(IngotList.Chromatic_Glass_Ingot.copy(), 64 * 60),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 512),
                    setStackSize(IngotList.Dragonblood_Ingot.copy(), 64 * 60),
                    setStackSize(IngotList.Europium_Ingot.copy(), 64 * 192),
                    setStackSize(IngotList.Hypogen_Ingot.copy(), 64 + 8),
                    setStackSize(IngotList.Infinity_Catalyst_Ingot.copy(), 64 * 512),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 288),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 96),
                    setStackSize(IngotList.Metastable_Oganesson_Ingot.copy(), 64 * 28),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 12),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 64 * 192),
                    setStackSize(IngotList.Neptunium_Ingot.copy(), 64 * 12),
                    setStackSize(IngotList.Octiron_Ingot.copy(), 8),
                    setStackSize(IngotList.Tairitsu_Ingot.copy(), 16))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 26 + 28)))
                .itemOutputs(setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MKV.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // "Hot Isostatic Pressurization Unit"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#38")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Hot_Isostatic_Pressurization_Unit.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 + 6),

                // Ingot List
                setStackSize(IngotList.Enriched_Naquadah_Ingot.copy(), 64),
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 12),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 50),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 11),
                setStackSize(IngotList.Netherite_Ingot.copy(), 36),
                setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 32),
                setStackSize(IngotList.Titanium_Ingot.copy(), 32),
                setStackSize(IngotList.Trinium_Naquadah_Carbonite_Ingot.copy(), 48),
                setStackSize(IngotList.Tungstensteel_Ingot.copy(), 64 + 32),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 32))
            .itemOutputs(setStackSize(MultiMachineControllerList.Hot_Isostatic_Pressurization_Unit.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Industrial Apicultural Acclimatiser and Drone Domestication Station"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#39")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(
                    MultiMachineControllerList.Industrial_Apicultural_Acclimatiser_and_Drone_Domestication_Station
                        .copy(),
                    0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 22 + 48),

                // Ingot List
                setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 * 2),
                setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 9),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 33),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 136),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 213))
            .itemOutputs(
                setStackSize(
                    MultiMachineControllerList.Industrial_Apicultural_Acclimatiser_and_Drone_Domestication_Station
                        .copy(),
                    1))
            .eut(RECIPE_UHV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Infinite Fluid Drilling Rig"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#40")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Infinite_Fluid_Drilling_Rig.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 2 + 48),

                // Ingot List
                setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 * 5 + 46),
                setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 7 + 31),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 + 28),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 13))
            .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 9))
            .itemOutputs(setStackSize(MultiMachineControllerList.Infinite_Fluid_Drilling_Rig.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Integrated Ore Factory"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#41")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Integrated_Ore_Factory.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 * 3 + 32),
                setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 16),

                // Ingot List
                setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 * 10),
                setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 34 + 16),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 6),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 42),
                setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 100))
            .itemOutputs(setStackSize(MultiMachineControllerList.Integrated_Ore_Factory.copy(), 1))
            .eut(RECIPE_UV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "IsaMill Grinding Machine"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#42")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.IsaMill_Grinding_Machine.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 32),

                // Ingot List
                setStackSize(IngotList.Lafium_Compound_Ingot.copy(), 32),
                setStackSize(IngotList.Palladium_Ingot.copy(), 24),
                setStackSize(IngotList.Platinum_Ingot.copy(), 4),
                setStackSize(IngotList.Titanium_Ingot.copy(), 64 + 32),
                setStackSize(IngotList.Trinium_Naquadah_Carbonite_Ingot.copy(), 32),
                setStackSize(IngotList.Zeron_100_Ingot.copy(), 64 + 20))
            .itemOutputs(setStackSize(MultiMachineControllerList.IsaMill_Grinding_Machine.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(600 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Large Hadron Collider"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#43")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Large_Hadron_Collider.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 37),
                setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 12 + 48),

                setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 64 * 4 + 32),

                // Ingot List
                setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 72),
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 62),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 11 + 40),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 153 + 48),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 64 * 4 + 24),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 288))
            .itemOutputs(setStackSize(MultiMachineControllerList.Large_Hadron_Collider.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Large Naquadah Reactor"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#44")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Large_Naquadah_Reactor.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 * 3 + 32),
                setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 64 * 2),

                // Ingot List
                setStackSize(IngotList.Adamantium_Ingot.copy(), 16),
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 7),
                setStackSize(IngotList.Fluxed_Electrum_Ingot.copy(), 64),
                setStackSize(IngotList.Iridium_Ingot.copy(), 64 * 36),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 16),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 8 + 56),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 48),
                setStackSize(IngotList.Osmiridium_Ingot.copy(), 64 + 32),
                setStackSize(IngotList.Osmium_Ingot.copy(), 2),
                setStackSize(IngotList.Prismatic_Naquadah_Ingot.copy(), 8),
                setStackSize(IngotList.Trinium_Ingot.copy(), 64 * 7),
                setStackSize(IngotList.Tungstencarbide_Ingot.copy(), 16))
            .itemOutputs(setStackSize(MultiMachineControllerList.Large_Naquadah_Reactor.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(600 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Mega Alloy Blast Smelter"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#46")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Mega_Alloy_Blast_Smelter.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 2 + 16),

                // Ingot List
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 24),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 48),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 + 44),
                setStackSize(IngotList.Zirconium_Carbide_Ingot.copy(), 64 * 16))
            .itemOutputs(setStackSize(MultiMachineControllerList.Mega_Alloy_Blast_Smelter.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Mega Chemical Reactor"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#47")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Mega_Chemical_Reactor.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 + 40),
                setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 64),

                // Ingot List
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 8),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 4),
                setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 16),
                setStackSize(IngotList.Platinum_Ingot.copy(), 2),
                setStackSize(IngotList.Tungstensteel_Ingot.copy(), 26),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 16))
            .itemOutputs(setStackSize(MultiMachineControllerList.Mega_Chemical_Reactor.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Mega Distillation Tower"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#48")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Mega_Distillation_Tower.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 * 8 + 46),
                setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 64),

                // Ingot List
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 8),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 8),
                setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 16),
                setStackSize(IngotList.Platinum_Ingot.copy(), 2),
                setStackSize(IngotList.Tungsten_Ingot.copy(), 2),
                setStackSize(IngotList.Tungstensteel_Ingot.copy(), 64 * 8 + 26),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 16))
            .itemOutputs(setStackSize(MultiMachineControllerList.Mega_Distillation_Tower.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Mega Oil Cracker"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#49")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Mega_Oil_Cracker.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 64),
                setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 64),

                // Ingot List
                setStackSize(IngotList.Naquadah_Ingot.copy(), 64 + 8),
                setStackSize(IngotList.Tungstensteel_Ingot.copy(), 64 * 2 + 4))
            .itemOutputs(setStackSize(MultiMachineControllerList.Mega_Oil_Cracker.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Miniature Wormhole Generator"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#50")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Miniature_Wormhole_Generator.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 4),
                setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64 * 2 + 16),

                setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 4),

                // Ingot List
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 9 + 32),
                setStackSize(IngotList.Iridium_Ingot.copy(), 64 * 2),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 20),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 3 + 20),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 8),
                setStackSize(IngotList.Neutronium_Ingot.copy(), 12),
                setStackSize(IngotList.Osmiridium_Ingot.copy(), 64 + 48),
                setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 9),
                setStackSize(IngotList.Trinium_Ingot.copy(), 64 * 15),
                setStackSize(IngotList.Tungstensteel_Ingot.copy(), 4))
            .itemOutputs(setStackSize(MultiMachineControllerList.Miniature_Wormhole_Generator.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Molecular Transformer"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#51")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Molecular_Transformer.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 + 32),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 6),

                // Ingot List
                setStackSize(IngotList.HG_1223_Ingot.copy(), 32),
                setStackSize(IngotList.Platinum_Ingot.copy(), 64 * 4),
                setStackSize(IngotList.Zeron_100_Ingot.copy(), 8),
                setStackSize(IngotList.Zirconium_Carbide_Ingot.copy(), 64))
            .itemOutputs(setStackSize(MultiMachineControllerList.Molecular_Transformer.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Mothership Navigation Console"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#52")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Mothership_Navigation_Console.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 6 + 32),
                setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 8),

                // Ingot List
                setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 * 22 + 32),
                setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 23 + 48),
                setStackSize(IngotList.Enriched_Naquadah_Alloy_Ingot.copy(), 64 * 12),
                setStackSize(IngotList.Europium_Ingot.copy(), 4),
                setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 3 + 36),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 5 + 16),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 2 + 16),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 66))
            .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 3)))
            .itemOutputs(setStackSize(MultiMachineControllerList.Mothership_Navigation_Console.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(240 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Nano Forge"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#53")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Nano_Forge.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 12 + 16),
                setStackSize(GTItemList.Carbon_Nanites.copy(), 16),

                // Ingot List
                setStackSize(IngotList.Americium_Ingot.copy(), 64 * 48),
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 32),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 3),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 21),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 64 * 2),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 11 + 16),
                setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 10 + 48),
                setStackSize(IngotList.Osmiridium_Ingot.copy(), 64 * 4 + 16),
                setStackSize(IngotList.Osmium_Ingot.copy(), 64 * 2),
                setStackSize(IngotList.Trinium_Ingot.copy(), 64 * 48))
            .fluidInputs()
            .itemOutputs(setStackSize(MultiMachineControllerList.Nano_Forge.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Nanochip Assembly Complex"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#54")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Nanochip_Assembly_Complex.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 9 + 5),
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 9 + 41),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 8),

                // Ingot List
                setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 35),
                setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 13),
                setStackSize(IngotList.Kevlar_Ingot.copy(), 32),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 34 + 32),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 68 + 10),
                setStackSize(IngotList.Purified_Tengam_Ingot.copy(), 32))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 13 + 44)),
                requiredFluid(FluidList.Xenoxene, 144 * 32))
            .itemOutputs(setStackSize(MultiMachineControllerList.Nanochip_Assembly_Complex.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Naquadah Fuel Refinery"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#55")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Naquadah_Fuel_Refinery.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 3 + 8),

                // Ingot List
                setStackSize(IngotList.Awakened_Draconium_Ingot.copy(), 32),
                setStackSize(IngotList.Bedrockium_Ingot.copy(), 16),
                setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 + 8),
                setStackSize(IngotList.Extremely_Unstable_Naquadah_Ingot.copy(), 10),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 + 8),
                setStackSize(IngotList.Mysterious_Crystal_Ingot.copy(), 64 + 32),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 31),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 35 + 22),
                setStackSize(IngotList.Samarium_Ingot.copy(), 32),
                setStackSize(IngotList.Thulium_Ingot.copy(), 8))
            .itemOutputs(setStackSize(MultiMachineControllerList.Naquadah_Fuel_Refinery.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "PCB Factory"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#56")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.PCB_Factory.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 + 48),

                // Ingot List
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 21),
                setStackSize(IngotList.Iridium_Ingot.copy(), 32),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 56),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 12 + 48),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 26),
                setStackSize(IngotList.Neutronium_Ingot.copy(), 64),
                setStackSize(IngotList.Osmiridium_Ingot.copy(), 16))
            .itemOutputs(setStackSize(MultiMachineControllerList.PCB_Factory.copy(), 1))
            .eut(RECIPE_UV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Pseudostable Black Hole Containment Field"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#57")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Pseudostable_Black_Hole_Containment_Field.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 3 + 24),
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 13 + 24),

                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 32),

                // Ingot List
                setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 2),
                setStackSize(IngotList.Enriched_Naquadah_Ingot.copy(), 64),
                setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 12 + 8),
                setStackSize(IngotList.Kevlar_Ingot.copy(), 64 * 4),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 10 + 46),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 106 + 56),
                setStackSize(IngotList.Netherite_Ingot.copy(), 36),
                setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 + 56),
                setStackSize(IngotList.SpaceTime_Ingot.copy(), 20),
                setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64),
                setStackSize(IngotList.Trinium_Naquadah_Carbonite_Ingot.copy(), 48))
            .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 11 + 8)))
            .itemOutputs(setStackSize(MultiMachineControllerList.Pseudostable_Black_Hole_Containment_Field.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Quantum Computer"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#58")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Quantum_Computer.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 16),
                setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64 * 4 + 16),

                // Ingot List
                setStackSize(IngotList.Iridium_Ingot.copy(), 18),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 8),
                setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 9),
                setStackSize(IngotList.Tungstensteel_Ingot.copy(), 4))
            .itemOutputs(setStackSize(MultiMachineControllerList.Quantum_Computer.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Quantum Force Transformer"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#59")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Quantum_Force_Transformer.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 + 42),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 6),

                // Ingot List
                setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 2 + 32),
                setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 12 + 8),
                setStackSize(IngotList.SpaceTime_Ingot.copy(), 1),
                setStackSize(IngotList.Zirconium_Carbide_Ingot.copy(), 64))
            .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 12 + 42)))
            .itemOutputs(setStackSize(MultiMachineControllerList.Quantum_Force_Transformer.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(180 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Research Station"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#60")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Research_Station.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 + 4),
                setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64 + 8),

                // Ingot List
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 5 + 48),
                setStackSize(IngotList.Iridium_Ingot.copy(), 18),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 14),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 2),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 20),
                setStackSize(IngotList.Osmiridium_Ingot.copy(), 64 + 16),
                setStackSize(IngotList.Osmium_Ingot.copy(), 9),
                setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 9))
            .itemOutputs(setStackSize(MultiMachineControllerList.Research_Station.copy(), 1))
            .eut(RECIPE_UV)
            .duration(180 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Semi-Stable Antimatter Stabilization Sequencer"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#61")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Semi_Stable_Antimatter_Stabilization_Sequencer.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 58 + 46),
                setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 96),
                setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 64 * 2 + 16),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 1536),

                // Ingot List
                setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64),
                setStackSize(IngotList.Thulium_Ingot.copy(), 64 * 3),
                setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 40))
            .itemOutputs(
                setStackSize(MultiMachineControllerList.Semi_Stable_Antimatter_Stabilization_Sequencer.copy(), 1))
            .eut(RECIPE_UMV)
            .duration(360 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Shielded Lagrangian Annihilation Matrix"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#62")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Shielded_Lagrangian_Annihilation_Matrix.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 23),
                setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 33 + 4),
                setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 4),

                // Ingot List
                setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64),
                setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 349))
            .itemOutputs(setStackSize(MultiMachineControllerList.Shielded_Lagrangian_Annihilation_Matrix.copy(), 1))
            .eut(RECIPE_UMV)
            .duration(360 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // Space Elevator
        {
            // "Space Elevator"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#63")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Space_Elevator.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 6 + 40),

                    // Ingot List
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 10),
                    setStackSize(IngotList.Europium_Ingot.copy(), 32),
                    setStackSize(IngotList.Ledox_Ingot.copy(), 64 * 9),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 3 + 4),
                    setStackSize(IngotList.Mysterious_Crystal_Ingot.copy(), 64 * 18),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 24 + 24),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 73 + 20))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Elevator.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Assembler Module MK-I"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#64")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Space_Assembler_Module_MKI.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 + 48),

                    // Ingot List
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 * 6 + 32),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 18 + 40),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 5 + 48),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 11),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 43 + 17))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Assembler_Module_MKI.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Assembler Module MK-II"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#65")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Space_Assembler_Module_MKII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 3 + 40),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 23),
                    setStackSize(IngotList.Hypogen_Ingot.copy(), 20),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 40 + 57),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 4),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 56 + 16),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 29 + 16))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 * 5 + 32)),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 56 + 24)))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Assembler_Module_MKII.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Assembler Module MK-III"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#66")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Space_Assembler_Module_MKIII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 3 + 48),
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 + 40),

                    // Ingot List
                    setStackSize(IngotList.Infinity_Ingot.copy(), 32),
                    setStackSize(IngotList.Kevlar_Ingot.copy(), 64 * 20),
                    setStackSize(IngotList.Magmatter_Ingot.copy(), 64 * 17 + 56),
                    setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 64 * 49 + 16),
                    setStackSize(IngotList.Universium_Ingot.copy(), 64 * 39 + 36))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Assembler_Module_MKIII.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Mining Module MK-I"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#67")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Space_Mining_Module_MKI.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 3 + 32),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 2),

                    // Ingot List
                    setStackSize(IngotList.Europium_Ingot.copy(), 64 * 6 + 8),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 2 + 16),
                    setStackSize(IngotList.Mysterious_Crystal_Ingot.copy(), 16),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 17),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 39 + 22))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Mining_Module_MKI.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Mining Module MK-II"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#68")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Space_Mining_Module_MKII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 5 + 16),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 3),

                    // Ingot List
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 * 13 + 32),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 21 + 24),
                    setStackSize(IngotList.Europium_Ingot.copy(), 64 * 6 + 8),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 5 + 48),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 17),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 60 + 50))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Mining_Module_MKII.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Mining Module MK-III"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#69")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Space_Mining_Module_MKIII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 6 + 8),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 3 + 32),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 7),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 33 + 48),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 5 + 48),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 60 + 50),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 10))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 20 + 44)))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Mining_Module_MKIII.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Pumping Module MK-I"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#70")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Space_Pumping_Module_MKI.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 + 34),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 16),
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 64 * 5 + 46),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 9 + 35),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 + 34),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 13)

                )
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 26)))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Pumping_Module_MKI.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Pumping Module MK-II"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#71")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Space_Pumping_Module_MKII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 3),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 6 + 8),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 52),
                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 8),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 24),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 6))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 64),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 5 + 36)),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 16))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Pumping_Module_MKII.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Pumping Module MK-III"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#72")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Space_Pumping_Module_MKIII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 11 + 48),

                    // Ingot List
                    setStackSize(IngotList.Black_Dwarf_Matter_Ingot.copy(), 24),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 208),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 64 * 6),
                    setStackSize(IngotList.White_Dwarf_Matter_Ingot.copy(), 8))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Pumping_Module_MKIII.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // "Sparge Tower Controller"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#73")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Sparge_Tower_Controller.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 16),

                // Ingot List
                setStackSize(IngotList.Platinum_Ingot.copy(), 17),
                setStackSize(IngotList.Titanium_Ingot.copy(), 64 + 16),
                setStackSize(IngotList.Tungsten_Ingot.copy(), 1),
                setStackSize(IngotList.Tungstensteel_Ingot.copy(), 59),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 32))
            .itemOutputs(setStackSize(MultiMachineControllerList.Sparge_Tower_Controller.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // Spinmatron-2737
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#74")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Spinmatron_2737.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 2),
                setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64 * 2),

                // Ingot List
                setStackSize(IngotList.Arceus_Alloy_2B_Ingot.copy(), 20),
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 3),
                setStackSize(IngotList.HeLiCoPtEr_Ingot.copy(), 20),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 8),
                setStackSize(IngotList.MAR_Ce_M200_Steel_Ingot.copy(), 48),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 + 44),
                setStackSize(IngotList.Netherite_Ingot.copy(), 20),
                setStackSize(IngotList.Pikyonium_64B_Ingot.copy(), 22),
                setStackSize(IngotList.Titanium_Ingot.copy(), 64 * 16),
                setStackSize(IngotList.Tungsten_Ingot.copy(), 4),
                setStackSize(IngotList.Tungstensteel_Ingot.copy(), 32))
            .itemOutputs(setStackSize(MultiMachineControllerList.Spinmatron_2737.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Transcendent Plasma Mixer"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#75")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Transcendent_Plasma_Mixer.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 9),
                setStackSize(GTItemList.Energised_Tesseract.copy(), 32),

                // Ingot List
                setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 * 34),
                setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 181),
                setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 3 + 8))
            .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 153)))
            .itemOutputs(setStackSize(MultiMachineControllerList.Transcendent_Plasma_Mixer.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Void Miner I"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#77")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Void_Miner_I.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 * 8 + 22),

                // Ingot List
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 6 + 25),
                setStackSize(IngotList.Gallium_Ingot.copy(), 64 * 33 + 48),
                setStackSize(IngotList.Iridium_Ingot.copy(), 16),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 + 22),
                setStackSize(IngotList.Mysterious_Crystal_Ingot.copy(), 16),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 3),
                setStackSize(IngotList.Netherite_Ingot.copy(), 8),
                setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 8),
                setStackSize(IngotList.Osmiridium_Ingot.copy(), 8),
                setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 16),
                setStackSize(IngotList.Titanium_Ingot.copy(), 16),
                setStackSize(IngotList.Tungsten_Ingot.copy(), 16),
                setStackSize(IngotList.Tungstensteel_Ingot.copy(), 8),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 64 * 4 + 38))
            .itemOutputs(setStackSize(MultiMachineControllerList.Void_Miner_I.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Void Miner II"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#78")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Void_Miner_II.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 11),

                // Ingot List
                setStackSize(IngotList.Black_Plutonium_Ingot.copy(), 25),
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 31 + 9),
                setStackSize(IngotList.Gallium_Ingot.copy(), 64 * 33 + 48),
                setStackSize(IngotList.Iridium_Ingot.copy(), 16),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 2 + 12),
                setStackSize(IngotList.Mysterious_Crystal_Ingot.copy(), 16),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 11 + 36),
                setStackSize(IngotList.Netherite_Ingot.copy(), 8),
                setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 8),
                setStackSize(IngotList.Osmiridium_Ingot.copy(), 64 * 3 + 32),
                setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 16),
                setStackSize(IngotList.Titanium_Ingot.copy(), 16),
                setStackSize(IngotList.Trinium_Ingot.copy(), 64 * 33 + 48),
                setStackSize(IngotList.Tungsten_Ingot.copy(), 16),
                setStackSize(IngotList.Tungstensteel_Ingot.copy(), 8),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 64 * 4 + 38))
            .itemOutputs(setStackSize(MultiMachineControllerList.Void_Miner_II.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Void Miner III"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#79")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Void_Miner_III.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 * 14),

                // Ingot List
                setStackSize(IngotList.Americium_Ingot.copy(), 64 * 47 + 16),
                setStackSize(IngotList.Black_Plutonium_Ingot.copy(), 25),
                setStackSize(IngotList.Europium_Ingot.copy(), 64 * 31 + 9),
                setStackSize(IngotList.Gallium_Ingot.copy(), 64 * 33 + 48),
                setStackSize(IngotList.Iridium_Ingot.copy(), 16),
                setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 64 * 3 + 56),
                setStackSize(IngotList.Mysterious_Crystal_Ingot.copy(), 16),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 27),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 58),
                setStackSize(IngotList.Netherite_Ingot.copy(), 8),
                setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 20 + 5),
                setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 8),
                setStackSize(IngotList.Osmiridium_Ingot.copy(), 64 * 3 + 32),
                setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 16),
                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 64 * 4 + 38))
            .itemOutputs(setStackSize(MultiMachineControllerList.Void_Miner_III.copy(), 1))
            .eut(RECIPE_UV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // Water Machine
        {
            // "Water Purification Plant"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#80")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Water_Purification_Plant.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 28),

                    // Ingot List
                    setStackSize(IngotList.Ledox_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 9),
                    setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 40),
                    setStackSize(IngotList.Tungsten_Ingot.copy(), 8),
                    setStackSize(IngotList.Tungstensteel_Ingot.copy(), 16),
                    setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 18))
                .itemOutputs(setStackSize(MultiMachineControllerList.Water_Purification_Plant.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Clarifier Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#81")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Clarifier_Purification_Unit.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 24),
                    setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 4),

                    // Ingot List
                    setStackSize(IngotList.Ledox_Ingot.copy(), 64),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 10),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 8),
                    setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 10),
                    setStackSize(IngotList.Osmium_Ingot.copy(), 8),
                    setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 36),
                    setStackSize(IngotList.Tungstensteel_Ingot.copy(), 56),
                    setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 14))
                .itemOutputs(setStackSize(MultiMachineControllerList.Clarifier_Purification_Unit.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Ozonation Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#82")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Ozonation_Purification_Unit.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 40),
                    setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 4),

                    // Ingot List
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 10),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 8),
                    setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 6),
                    setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 36),
                    setStackSize(IngotList.Tungstensteel_Ingot.copy(), 64 + 48),
                    setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 14))
                .itemOutputs(setStackSize(MultiMachineControllerList.Ozonation_Purification_Unit.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Flocculation Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#83")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Flocculation_Purification_Unit.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 20),
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 2),

                    // Ingot List
                    setStackSize(IngotList.Adamantium_Ingot.copy(), 16),
                    setStackSize(IngotList.Europium_Ingot.copy(), 64 * 3),
                    setStackSize(IngotList.Iridium_Ingot.copy(), 16),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 10),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 2 + 24),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 64 + 40),
                    setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 2),
                    setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 36),
                    setStackSize(IngotList.Trinium_Ingot.copy(), 28),
                    setStackSize(IngotList.Tungstensteel_Ingot.copy(), 64 + 36),
                    setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 2))
                .itemOutputs(setStackSize(MultiMachineControllerList.Flocculation_Purification_Unit.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "pH Neutralization Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#84")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.pH_Neutralization_Purification_Unit.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 26),
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 8),

                    // Ingot List
                    setStackSize(IngotList.Europium_Ingot.copy(), 64 * 3 + 28),
                    setStackSize(IngotList.Iridium_Ingot.copy(), 36),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 18),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 2 + 20),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 64 * 5),
                    setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 48),
                    setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 16))
                .itemOutputs(setStackSize(MultiMachineControllerList.pH_Neutralization_Purification_Unit.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Extreme Temperature Fluctuation Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#85")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(
                        MultiMachineControllerList.Extreme_Temperature_Fluctuation_Purification_Unit.copy(),
                        0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 36),
                    setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64 * 2),

                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 8),

                    // Ingot List
                    setStackSize(IngotList.Americium_Ingot.copy(), 64 * 6 + 48),
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 7),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 27),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 + 57),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 60),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 2 + 30),
                    setStackSize(IngotList.Netherite_Ingot.copy(), 64 * 3 + 44),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 3 + 47),
                    setStackSize(IngotList.Osmiridium_Ingot.copy(), 32),
                    setStackSize(IngotList.Osmium_Ingot.copy(), 36))
                .itemOutputs(
                    setStackSize(
                        MultiMachineControllerList.Extreme_Temperature_Fluctuation_Purification_Unit.copy(),
                        1))
                .eut(RECIPE_UV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "High Energy Laser Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#86")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.High_Energy_Laser_Purification_Unit.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 + 36),
                    setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64 * 2),

                    // Ingot List
                    setStackSize(IngotList.Americium_Ingot.copy(), 64 * 12 + 48),
                    setStackSize(IngotList.Bedrockium_Ingot.copy(), 7),
                    setStackSize(IngotList.Europium_Ingot.copy(), 64 * 3),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 43),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 6 + 57),
                    setStackSize(IngotList.Naquadah_Ingot.copy(), 64 + 44),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 12),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 16 + 23),
                    setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 32),
                    setStackSize(IngotList.Osmium_Ingot.copy(), 36))
                .itemOutputs(setStackSize(MultiMachineControllerList.High_Energy_Laser_Purification_Unit.copy(), 1))
                .eut(RECIPE_UV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Residual Decontaminant Degasser Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#87")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(
                        MultiMachineControllerList.Residual_Decontaminant_Degasser_Purification_Unit.copy(),
                        0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 24),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 16),

                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 2),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 + 9),
                    setStackSize(IngotList.Awakened_Draconium_Ingot.copy(), 21),
                    setStackSize(IngotList.Celestial_Tungsten_Ingot.copy(), 4),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 9 + 28),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 9 + 10),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 8),
                    setStackSize(IngotList.Netherite_Ingot.copy(), 16))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 4 + 24)))
                .itemOutputs(
                    setStackSize(
                        MultiMachineControllerList.Residual_Decontaminant_Degasser_Purification_Unit.copy(),
                        1))
                .eut(RECIPE_UEV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Absolute Baryonic Perfection Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#88")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Absolute_Baryonic_Perfection_Purification_Unit.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 + 16),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 + 56),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 2),

                    // Ingot List
                    setStackSize(IngotList.Attuned_Tengam_Ingot.copy(), 64 + 9),
                    setStackSize(IngotList.Enriched_Holmium_Ingot.copy(), 64 + 32),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64 * 16 + 52),
                    setStackSize(IngotList.Magnetic_Samarium_Ingot.copy(), 48),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 7 + 38))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 5 + 24)))
                .itemOutputs(
                    setStackSize(MultiMachineControllerList.Absolute_Baryonic_Perfection_Purification_Unit.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }
    }
}
