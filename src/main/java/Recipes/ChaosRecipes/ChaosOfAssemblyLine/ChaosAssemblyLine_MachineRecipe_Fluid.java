package Recipes.ChaosRecipes.ChaosOfAssemblyLine;

import EnumList.EnumFluidList.FluidList;
import EnumList.EnumFluidList.MoltenList;
import EnumList.EnumItemList.EnumGTList.BatteryList;
import EnumList.EnumItemList.EnumGTList.CircuitList;
import EnumList.EnumItemList.EnumGTList.GTBlockList;
import EnumList.EnumItemList.EnumGTList.GTItemList;
import EnumList.EnumItemList.EnumGTList.GTPPList;
import EnumList.EnumItemList.EnumGTList.HatchList;
import EnumList.EnumItemList.EnumGTList.MultiMachineCasingList;
import EnumList.EnumItemList.EnumGTList.MultiMachineControllerList;
import EnumList.EnumItemList.EnumGTList.WireList;
import EnumList.EnumItemList.EnumMaterialList.BlockList;
import EnumList.EnumItemList.EnumModList.AE2FluidCraftingList;
import EnumList.EnumItemList.EnumModList.AmunRaList;
import EnumList.EnumItemList.EnumModList.GTNHIntergalacticList;
import EnumList.EnumItemList.EnumModList.GTNHLanthanidesList;
import EnumList.EnumItemList.EnumModList.GoodGeneratorList;
import EnumList.EnumItemList.EnumModList.KekzTechList;
import EnumList.EnumItemList.EnumModList.KubaTechList;
import EnumList.EnumItemList.EnumModList.MatterManipulatorList;
import EnumList.EnumItemList.EnumModList.NewHorizonsCoreModList;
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

public class ChaosAssemblyLine_MachineRecipe_Fluid {
    public static void addChaosAssemblyLine_MachineRecipe_Fluid() {
        // "Advanced Assembly Line"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#1")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Advanced_Assembly_Line.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 * 2))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Indalloy_140, 144 * 16),
                requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 16),
                requiredFluid(MoltenList.Molten_Ruridit, 144 * 32),
                requiredFluid(MoltenList.Molten_Tungstensteel, 144 * 16)
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Advanced_Assembly_Line.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(180 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Beam Crafter"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#2")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Beam_Crafter.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 + 48))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 8)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 2 + 48)),
                requiredFluid(MoltenList.Molten_Osmiridium, 144 * 64),
                requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 16)
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Beam_Crafter.copy(), 1))
            .eut(RECIPE_UV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Beam Splitter"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#3")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Beam_Splitter.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 + 32),
                setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64 * 9))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 7 + 32)),
                requiredFluid(MoltenList.Molten_Iridium, 144 * 16),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 48),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 2 + 48)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 8 + 32)),
                requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 4 + 16)),
                requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 16)
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Beam_Splitter.copy(), 1))
            .eut(RECIPE_UV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // BEC
        {
            // "Bose-Einstein Condensate Containment Field"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#4")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Bose_Einstein_Condensate_Containment_Field.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 21 + 48),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4 + 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 579 + 32)),
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * 64),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 9))
                )
                .itemOutputs(
                    setStackSize(MultiMachineControllerList.Bose_Einstein_Condensate_Containment_Field.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Bose-Einstein Condensate Entanglement Apparatus"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#5")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Bose_Einstein_Condensate_Entanglement_Apparatus.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 + 48),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4 + 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * 32),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 20))
                )
                .itemOutputs(
                    setStackSize(MultiMachineControllerList.Bose_Einstein_Condensate_Entanglement_Apparatus.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(150 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Bose-Einstein Condensate Maxwell Gate"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#6")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Bose_Einstein_Condensate_Maxwell_Gate.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 48),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * 16),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 3))
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Bose_Einstein_Condensate_Maxwell_Gate.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(75 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Bose-Einstein Condensate Observation Array"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#7")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Bose_Einstein_Condensate_Observation_Array.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 7 + 16),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 17 + 32),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 207)),
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * 32),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 40 + 16))
                )
                .itemOutputs(
                    setStackSize(MultiMachineControllerList.Bose_Einstein_Condensate_Observation_Array.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(150 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Observation Array Teleportation Node"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#8")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Observation_Array_Teleportation_Node.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 5 + 16),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 17 + 32),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 207)),
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * 32),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 13 + 48))
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Observation_Array_Teleportation_Node.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(150 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // "Bio Chamber"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#9")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Bio_Chamber.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 16),
                setStackSize(CircuitList.Stemcells.copy(), 64))
            .fluidInputs(
                requiredFluid(FluidList.Growth_Catalyst_Medium, 144 * (64 * 3)),
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 2 + 16)),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 + 16)),
                requiredFluid(MoltenList.Molten_Osmiridium, 144 * 32))
            .itemOutputs(setStackSize(MultiMachineControllerList.Bio_Chamber.copy(), 1))
            .eut(RECIPE_UV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Circuit Assembly Line"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#10")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Circuit_Assembly_Line.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Gallium, 144 * (64 * 5 + 16)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 32),
                requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 16),
                requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * (64 + 32))
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Circuit_Assembly_Line.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Component Assembly Line"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#11")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Component_Assembly_Line.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 6 + 32))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 12)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 5)),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 26)),
                requiredFluid(MoltenList.Molten_Naquadah, 144 * 32),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 29 + 32))
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Component_Assembly_Line.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Cooling Tower"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#12")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Cooling_Tower.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 32),
                setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 3 + 48)),
                requiredFluid(MoltenList.Molten_Enriched_Holmium, 144 * 32),
                requiredFluid(MoltenList.Molten_Infinity, 144 * 16),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 + 16)),
                requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 4 + 32)),
                requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 2))
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Cooling_Tower.copy(), 1))
            .eut(RECIPE_UV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Data Bank"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#13")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Data_Bank.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 16),
                setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 64 * 4 + 32))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Iridium, 144 * 16),
                requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 16)
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Data_Bank.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Dimensionally Transcendent Plasma Forge"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#14")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Dimensionally_Transcendent_Plasma_Forge.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 6),
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 5),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 24))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 28 + 32)),
                requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 3)),
                requiredFluid(MoltenList.Molten_Enriched_Naquadah, 144 * (64 * 4 + 48)),
                requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 15 + 48)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 9)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 49 + 48)),
                requiredFluid(MoltenList.Molten_Trinium_Naquadah_Carbonite, 144 * (64 * 6)))
            .itemOutputs(setStackSize(MultiMachineControllerList.Dimensionally_Transcendent_Plasma_Forge.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Draconic Evolution Fusion Crafter"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#15")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Draconic_Evolution_Fusion_Crafter.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 48))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Awakened_Draconium, 144 * (64 + 16)),
                requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 3 + 32)),
                requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 10 + 32)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 2)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 12 + 32))
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Draconic_Evolution_Fusion_Crafter.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(75 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Dyson Swarm Ground Unit"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Normal#16")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Dyson_Swarm_Ground_Unit.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 16)),
                requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 32))
            .itemOutputs(setStackSize(MultiMachineControllerList.Dyson_Swarm_Ground_Unit.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Electric Implosion Compressor"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#17")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Electric_Implosion_Compressor.copy(), 0),

                // Item List
                setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64 * 4))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 48)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 2)),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 12)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 18)),
                requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 29 + 16)),
                requiredFluid(MoltenList.Molten_Osmium, 144 * (64 * 2 + 32))
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Electric_Implosion_Compressor.copy(), 1))
            .eut(RECIPE_UV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Elemental Duplicator"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#18")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Elemental_Duplicator.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 + 32))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 7 + 32)),
                requiredFluid(MoltenList.Molten_Iridium, 144 * 32),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 32),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 3 + 32)),
                requiredFluid(MoltenList.Molten_Platinum, 144 * (64 * 2)),
                requiredFluid(MoltenList.Molten_Trinium_Naquadah_Carbonite, 144 * 32)
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Elemental_Duplicator.copy(), 1))
            .eut(RECIPE_UV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Endothermic Fridge"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#19")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Endothermic_Fridge.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 2 + 32),
                setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 6)),
                requiredFluid(MoltenList.Molten_Ledox, 144 * (64 * 8)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 32),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 5)),
                requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * 16),
                requiredFluid(MoltenList.Molten_Trinium_Naquadah_Carbonite, 144 * 32),
                requiredFluid(MoltenList.Molten_Tungstensteel, 144 * (64 * 2 + 32)),
                requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 16)
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Endothermic_Fridge.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Energy Infuser"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#20")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Energy_Infuser.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 16),
                setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Europium, 144 * 48),
                requiredFluid(MoltenList.Molten_Iridium, 144 * (64 * 3)),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16),
                requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * 16),
                requiredFluid(MoltenList.Molten_Osmiridium, 144 * 32),
                requiredFluid(MoltenList.Molten_Osmium, 144 * 16),
                requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 16)
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Energy_Infuser.copy(), 1))
            .eut(RECIPE_UV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Eye of Harmony"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#21")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Eye_of_Harmony.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 426 + 48),
                setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 354 + 32),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 1280),
                setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 * 3))
            .fluidInputs(
                requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 * 16)),
                requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * (64 * 16)),
                requiredFluid(MoltenList.Molten_Kevlar, 144 * 64),
                requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 27)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 18805)),
                requiredFluid(MoltenList.Molten_Shirabon, 144 * (64 * 16)),
                requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * (64 * 21)),
                requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 441)),
                requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 1536)))
            .itemOutputs(setStackSize(MultiMachineControllerList.Eye_of_Harmony.copy(), 1))
            .eut(RECIPE_UMV)
            .duration(24_000 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // Exo-Foundry
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#22")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Exo_Foundry.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 32),
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 2 + 32),

                // Ingot List
                setStackSize(IngotList.Netherite_Ingot.copy(), 64 * 4 + 32))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 21)),
                requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 4)),
                requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 21 + 48)))
            .itemOutputs(setStackSize(MultiMachineControllerList.Exo_Foundry.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Exothermic Hearth"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#23")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Exothermic_Hearth.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 + 48),
                setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 6)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 32),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 5)),
                requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * 16),
                requiredFluid(MoltenList.Molten_Trinium_Naquadah_Carbonite, 144 * 32),
                requiredFluid(MoltenList.Molten_Tungstensteel, 144 * 64),
                requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 16)
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Exothermic_Hearth.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Flotation Cell Regulator"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#24")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Flotation_Cell_Regulator.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 + 48))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Tungstensteel, 144 * (64 * 4))
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Flotation_Cell_Regulator.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // Forge of the Gods
        {
            // "Forge of the Gods"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#25")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Forge_of_the_Gods.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 73 + 48),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 58),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 192))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 4 + 16)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 3160)),
                    requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * (64 * 4 + 16)),
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * 16),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 449))
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Forge_of_the_Gods.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Helioflare Power Forge"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#26")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Helioflare_Power_Forge.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 6),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 8),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Mellion, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * (64 * 2 + 32)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 61 + 32))
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Helioflare_Power_Forge.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Helioflux Melting Core"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#27")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Helioflux_Melting_Core.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 26),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 17),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Mellion, 144 * (64 + 28)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 110)),
                    requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * (64 * 4 + 16)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 135 + 32))
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Helioflux_Melting_Core.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Heliofusion Exoticizer"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#28")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Helioflux_Melting_Core.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 109 + 32),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 104),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 1664),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 64 * 2 + 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 2 + 16)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 585 + 32)),
                    requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * (64 * 12)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 223 + 32))
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Heliofusion_Exoticizer.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Heliothermal Plasma Fabricator"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#29")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Heliothermal_Plasma_Fabricator.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 13),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 23),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 288),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Mellion, 144 * (64 + 16)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * (64 * 4)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 246 + 32))
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Heliothermal_Plasma_Fabricator.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // Fusion Control Computer
        {
            // "Fusion Control Computer Mk-I"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#30")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Fusion_Control_Computer_Mark_I.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 * 2),
                    setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 64),

                    // Ingot List
                    setStackSize(IngotList.Netherite_Ingot.copy(), 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Gallium, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Iridium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 32),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 48)
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Fusion_Control_Computer_Mark_I.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Fusion Control Computer Mk-II"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#31")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Fusion_Control_Computer_Mark_II.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 * 3 + 48),
                    setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 64 * 4))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 5)),
                    requiredFluid(MoltenList.Molten_Iridium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Osmiridium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Trinium, 144 * (64 * 6))
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Fusion_Control_Computer_Mark_II.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Fusion Control Computer Mk-III"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#32")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Fusion_Control_Computer_Mark_III.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 3 + 32),
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64 * 8))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 8 + 32)),
                    requiredFluid(MoltenList.Molten_Iridium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 2 + 48)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 8 + 32)),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 3 + 16))
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Fusion_Control_Computer_Mark_III.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "FusionTech Mk-IV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#33")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.FusionTech_MK_IV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 2 + 32),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 4),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Astral_Titanium, 144 * (64 + 16)),
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 3 + 16)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 4)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 6 + 16)),
                    requiredFluid(MoltenList.Molten_Octiron, 144 * (64 + 16))
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.FusionTech_MK_IV.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "FusionTech Mk-V"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#34")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.FusionTech_MK_V.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 4),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 4),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 32))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 6 + 16)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 + 16)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 10)),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 4)),
                    requiredFluid(MoltenList.Molten_Infinity_Catalyst, 144 * (64 * 10)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 5 + 48)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Metastable_Oganesson, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 * 4)))
                .itemOutputs(setStackSize(MultiMachineControllerList.FusionTech_MK_V.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Compact Fusion Computer Mk-II"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#35")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MKII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 97),
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64 * 96),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 48))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Artherium_Sn, 144 * 32),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 256)),
                    requiredFluid(MoltenList.Molten_Iridium, 144 * (64 * 25)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 6 + 32)),
                    requiredFluid(MoltenList.Molten_MAR_Ce_M200_Steel, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 71 + 32)),
                    requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Osmiridium, 144 * (64 * 26)),
                    requiredFluid(MoltenList.Molten_Trinium, 144 * (64 * 312))
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MKII.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Compact Fusion Computer MK-III"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#36")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MKIII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 183 + 16),
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64 * 384),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 48))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 438)),
                    requiredFluid(MoltenList.Molten_Fluxed_Electrum, 144 * (64 * 6 + 32)),
                    requiredFluid(MoltenList.Molten_Iridium, 144 * (64 * 42)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 13)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 145 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 443 + 48)),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 169)),
                    requiredFluid(MoltenList.Molten_Osmiridium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Trinium, 144 * 32)
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MKIII.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Compact Fusion Computer Mk-IV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#37")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MkIV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 * 247 + 48),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 768),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 48),
                    setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64 * 384))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Astral_Titanium, 144 * (64 * 60)),
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 170)),
                    requiredFluid(MoltenList.Molten_Botmium, 144 * 2),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 153 + 32)),
                    requiredFluid(MoltenList.Molten_Enriched_Naquadah_Alloy, 144 * 64),
                    requiredFluid(MoltenList.Molten_Iridium, 144 * (64 * 24)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 32)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 192)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 321 + 48)),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 811)),
                    requiredFluid(MoltenList.Molten_Octiron, 144 * (64 * 60)),
                    requiredFluid(MoltenList.Molten_Platinum, 144 * (64 * 96))
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MkIV.copy(), 1))
                .eut(RECIPE_UV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Compact Fusion Computer MK-V"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#38")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MKV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 396 + 16),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 384),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 1536),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 64 * 2 + 16))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 26)),
                    requiredFluid(MoltenList.Molten_Abyssal_Alloy, 144 * (64 * 60)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 64)),
                    requiredFluid(MoltenList.Molten_Chromatic_Glass, 144 * (64 * 60)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 512)),
                    requiredFluid(MoltenList.Molten_Dragonblood, 144 * (64 * 60)),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 192)),
                    requiredFluid(MoltenList.Molten_Hypogen, 144 * 64),
                    requiredFluid(MoltenList.Molten_Infinity_Catalyst, 144 * (64 * 512)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 288)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 96)),
                    requiredFluid(MoltenList.Molten_Metastable_Oganesson, 144 * (64 * 28)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 12)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 * 192)),
                    requiredFluid(MoltenList.Molten_Neptunium, 144 * (64 * 12)),
                    requiredFluid(MoltenList.Molten_Tairitsu, 144 * 16))
                .itemOutputs(setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MKV.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // "Hot Isostatic Pressurization Unit"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#39")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Hot_Isostatic_Pressurization_Unit.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64),

                // Ingot List
                setStackSize(IngotList.Netherite_Ingot.copy(), 32))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Enriched_Naquadah, 144 * 64),
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 12)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 48),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 11)),
                requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * 32),
                requiredFluid(MoltenList.Molten_Titanium, 144 * 32),
                requiredFluid(MoltenList.Molten_Trinium_Naquadah_Carbonite, 144 * 48),
                requiredFluid(MoltenList.Molten_Tungstensteel, 144 * (64 + 32)),
                requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 32)
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Hot_Isostatic_Pressurization_Unit.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Industrial Apicultural Acclimatiser and Drone Domestication Station"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#40")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(
                    MultiMachineControllerList.Industrial_Apicultural_Acclimatiser_and_Drone_Domestication_Station
                        .copy(),
                    0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 22 + 48))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 2)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 33)),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 136)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 213))
            )
            .itemOutputs(
                setStackSize(
                    MultiMachineControllerList.Industrial_Apicultural_Acclimatiser_and_Drone_Domestication_Station
                        .copy(),
                    1))
            .eut(RECIPE_UHV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Infinite Fluid Drilling Rig"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#41")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Infinite_Fluid_Drilling_Rig.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 2 + 48))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 5 + 48)),
                requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 7 + 32)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * (64 + 32)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 13)))
            .itemOutputs(setStackSize(MultiMachineControllerList.Infinite_Fluid_Drilling_Rig.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Integrated Ore Factory"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#42")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Integrated_Ore_Factory.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 * 3 + 32),
                setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 16))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 10)),
                requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 34 + 16)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 6)),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 64),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 42)),
                requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 100))
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Integrated_Ore_Factory.copy(), 1))
            .eut(RECIPE_UV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "IsaMill Grinding Machine"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#43")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.IsaMill_Grinding_Machine.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 32))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Lafium_Compound, 144 * 32),
                requiredFluid(MoltenList.Molten_Palladium, 144 * 32),
                requiredFluid(MoltenList.Molten_Titanium, 144 * (64 + 32)),
                requiredFluid(MoltenList.Molten_Trinium_Naquadah_Carbonite, 144 * 32),
                requiredFluid(MoltenList.Molten_Zeron_100, 144 * (64 + 16))
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.IsaMill_Grinding_Machine.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(600 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Large Hadron Collider"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#44")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Large_Hadron_Collider.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 37),
                setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 12 + 48),

                setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 64 * 4 + 32))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 72)),
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 62)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 11 + 48)),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 153 + 48)),
                requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 * 4 + 32)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 288))
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Large_Hadron_Collider.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Large Naquadah Reactor"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#45")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Large_Naquadah_Reactor.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 * 3 + 32),
                setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 64 * 2))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Adamantium, 144 * 16),
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 7)),
                requiredFluid(MoltenList.Molten_Fluxed_Electrum, 144 * 64),
                requiredFluid(MoltenList.Molten_Iridium, 144 * (64 * 36)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 9)),
                requiredFluid(MoltenList.Molten_Naquadah, 144 * 48),
                requiredFluid(MoltenList.Molten_Osmiridium, 144 * (64 + 32)),
                requiredFluid(MoltenList.Molten_Trinium, 144 * (64 * 7)),
                requiredFluid(MoltenList.Molten_Tungstencarbide, 144 * 16)
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Large_Naquadah_Reactor.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(600 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Matter Manipulator Quantum Uplink"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Normal#46")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Matter_Manipulator_Quantum_Uplink.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 16),
                setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Indalloy_140, 144 * 64),
                requiredFluid(MoltenList.Molten_Iridium, 144 * 16),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                requiredFluid(MoltenList.Molten_Mysterious_Crystal, 144 * 16),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * 32),
                requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 16),
                requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 32)
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Matter_Manipulator_Quantum_Uplink.copy(), 1))
            .eut(RECIPE_UV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Mega Alloy Blast Smelter"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#47")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Mega_Alloy_Blast_Smelter.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 2 + 16))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Samarium, 144 * 32),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 48),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 + 48)),
                requiredFluid(MoltenList.Molten_Zirconium_Carbide, 144 * (64 * 16))
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Mega_Alloy_Blast_Smelter.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Mega Chemical Reactor"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#48")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Mega_Chemical_Reactor.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 + 48),
                setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 64))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * 16),
                requiredFluid(MoltenList.Molten_Tungstensteel, 144 * 32),
                requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 16)
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Mega_Chemical_Reactor.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Mega Distillation Tower"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#49")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Mega_Distillation_Tower.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 * 8 + 48),
                setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 64))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * 16),
                requiredFluid(MoltenList.Molten_Tungstensteel, 144 * (64 * 8 + 32)),
                requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 16)
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Mega_Distillation_Tower.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Mega Oil Cracker"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#50")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Mega_Oil_Cracker.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 64),
                setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 64))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Naquadah, 144 * 64),
                requiredFluid(MoltenList.Molten_Tungstensteel, 144 * (64 * 2))
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Mega_Oil_Cracker.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Miniature Wormhole Generator"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#51")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Miniature_Wormhole_Generator.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 4),
                setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64 * 2 + 16))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 9 + 32)),
                requiredFluid(MoltenList.Molten_Iridium, 144 * (64 * 2)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 3 + 16)),
                requiredFluid(MoltenList.Molten_Neutronium, 144 * 16),
                requiredFluid(MoltenList.Molten_Osmiridium, 144 * (64 + 48)),
                requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 16),
                requiredFluid(MoltenList.Molten_Trinium, 144 * (64 * 15))
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Miniature_Wormhole_Generator.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Molecular Transformer"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#52")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Molecular_Transformer.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 + 32),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 6))
            .fluidInputs(
                requiredFluid(FluidList.HG_1223, 144 * 32),
                requiredFluid(MoltenList.Molten_Platinum, 144 * (64 * 4)),
                requiredFluid(MoltenList.Molten_Zirconium_Carbide, 144 * 64)
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Molecular_Transformer.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Mothership Navigation Console"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#53")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Mothership_Navigation_Console.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 6 + 32))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 3)),
                requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 22 + 32)),
                requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 23 + 48)),
                requiredFluid(MoltenList.Molten_Enriched_Naquadah_Alloy, 144 * (64 * 12)),
                requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 3 + 32)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 5 + 16)),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 2 + 16)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 66)))
            .itemOutputs(setStackSize(MultiMachineControllerList.Mothership_Navigation_Console.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(240 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Nano Forge"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#54")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Nano_Forge.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 12 + 16),
                setStackSize(GTItemList.Carbon_Nanites.copy(), 16))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 48)),
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 32)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 3)),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 21)),
                requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 * 2)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 11 + 16)),
                requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 10 + 48)),
                requiredFluid(MoltenList.Molten_Osmiridium, 144 * (64 * 4 + 16)),
                requiredFluid(MoltenList.Molten_Osmium, 144 * (64 * 2)),
                requiredFluid(MoltenList.Molten_Trinium, 144 * (64 * 48))
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Nano_Forge.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Nanochip Assembly Complex"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#55")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Nanochip_Assembly_Complex.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 9),
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 9 + 48),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 8))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 13 + 48)),
                requiredFluid(FluidList.Xenoxene, 144 * 32),
                requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 35)),
                requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 13)),
                requiredFluid(MoltenList.Molten_Kevlar, 144 * 32),
                requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 34 + 32)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 68 + 16)),
                requiredFluid(MoltenList.Molten_Purified_Tengam, 144 * 32))
            .itemOutputs(setStackSize(MultiMachineControllerList.Nanochip_Assembly_Complex.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Naquadah Fuel Refinery"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#56")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Naquadah_Fuel_Refinery.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 3))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Awakened_Draconium, 144 * 32),
                requiredFluid(MoltenList.Molten_Bedrockium, 144 * 16),
                requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 64),
                requiredFluid(MoltenList.Molten_Extremely_Unstable_Naquadah, 144 * 16),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 64 + 144 * 32),
                requiredFluid(MoltenList.Molten_Samarium, 144 * (64 + 32)),
                requiredFluid(MoltenList.Molten_Mysterious_Crystal, 144 * (64 + 32)),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 31)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 35 + 16))
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Naquadah_Fuel_Refinery.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "PCB Factory"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#57")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.PCB_Factory.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 + 48))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 21)),
                requiredFluid(MoltenList.Molten_Iridium, 144 * 32),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 64),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 12 + 48)),
                requiredFluid(MoltenList.Molten_Naquadah, 144 * 32),
                requiredFluid(MoltenList.Molten_Neutronium, 144 * 64),
                requiredFluid(MoltenList.Molten_Osmiridium, 144 * 16)
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.PCB_Factory.copy(), 1))
            .eut(RECIPE_UV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Pseudostable Black Hole Containment Field"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#58")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Pseudostable_Black_Hole_Containment_Field.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 3 + 32),
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 13 + 32),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 32),

                // Ingot List
                setStackSize(IngotList.Netherite_Ingot.copy(), 32))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 11)),
                requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 2)),
                requiredFluid(MoltenList.Molten_Enriched_Naquadah, 144 * 64),
                requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 12)),
                requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 4)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 10 + 48)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 107)),
                requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 2)),
                requiredFluid(MoltenList.Molten_SpaceTime, 144 * 16),
                requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 64),
                requiredFluid(MoltenList.Molten_Trinium_Naquadah_Carbonite, 144 * 48))
            .itemOutputs(setStackSize(MultiMachineControllerList.Pseudostable_Black_Hole_Containment_Field.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Quantum Computer"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#59")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Quantum_Computer.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 16),
                setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64 * 4 + 16))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Iridium, 144 * 16),
                requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 16)
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Quantum_Computer.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Quantum Force Transformer"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#60")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Quantum_Force_Transformer.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 + 48),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 6))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 12 + 48)),
                requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 2 + 32)),
                requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 12)),
                requiredFluid(MoltenList.Molten_Zirconium_Carbide, 144 * 64))
            .itemOutputs(setStackSize(MultiMachineControllerList.Quantum_Force_Transformer.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(180 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Research Station"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#61")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Research_Station.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64),
                setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 5 + 48)),
                requiredFluid(MoltenList.Molten_Iridium, 144 * 16),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 2)),
                requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                requiredFluid(MoltenList.Molten_Osmiridium, 144 * (64 + 16)),
                requiredFluid(MoltenList.Molten_Osmium, 144 * 16),
                requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 16)
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Research_Station.copy(), 1))
            .eut(RECIPE_UV)
            .duration(180 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Semi-Stable Antimatter Stabilization Sequencer"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#62")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Semi_Stable_Antimatter_Stabilization_Sequencer.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 58 + 48),
                setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 96),
                setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 64 * 2 + 16),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 1536))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 64),
                requiredFluid(MoltenList.Molten_Thulium, 144 * (64 * 3)),
                requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 40))
            )
            .itemOutputs(
                setStackSize(MultiMachineControllerList.Semi_Stable_Antimatter_Stabilization_Sequencer.copy(), 1))
            .eut(RECIPE_UMV)
            .duration(360 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Shielded Lagrangian Annihilation Matrix"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#63")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Shielded_Lagrangian_Annihilation_Matrix.copy(), 0),

                // Item
                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 23),
                setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 33))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 64),
                requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 349))
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Shielded_Lagrangian_Annihilation_Matrix.copy(), 1))
            .eut(RECIPE_UMV)
            .duration(360 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // Space Elevator
        {
            // "Space Elevator"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#64")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Space_Elevator.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 6 + 48))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Europium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Ledox, 144 * (64 * 9)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Mysterious_Crystal, 144 * (64 * 18)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 24 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 73 + 16))
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Elevator.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Space Assembler Module MK-I"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#65")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Space_Assembler_Module_MKI.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 + 48))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 6 + 32)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 18 + 48)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 5 + 48)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 11)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 43 + 17))
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Assembler_Module_MKI.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Space Assembler Module MK-II"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#66")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Space_Assembler_Module_MKII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 3 + 48))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 * 5 + 32)),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 56 + 32)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 23)),
                    requiredFluid(MoltenList.Molten_Hypogen, 144 * 16),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 41)),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 56 + 16)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 29 + 16)))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Assembler_Module_MKII.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Space Assembler Module MK-III"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#67")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Space_Assembler_Module_MKIII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 3 + 48),
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 + 48))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 20)),
                    requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 18)),
                    requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 49 + 16)),
                    requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 39 + 32))
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Assembler_Module_MKIII.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Space Mining Module MK-I"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#68")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Space_Mining_Module_MKI.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 3 + 32),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 2))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 2 + 16)),
                    requiredFluid(MoltenList.Molten_Mysterious_Crystal, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 17)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 39 + 16))
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Mining_Module_MKI.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Space Mining Module MK-II"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#69")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Space_Mining_Module_MKII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 5 + 16),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 3))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 13 + 32)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 21 + 32)),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 5 + 48)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 17)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 60 + 48))
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Mining_Module_MKII.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Space Mining Module MK-III"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#70")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Space_Mining_Module_MKIII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 6),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 3 + 32))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 20 + 48)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 7)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 33 + 48)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 5 + 48)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 60 + 48)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 16))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Mining_Module_MKIII.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Space Pumping Module MK-I"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#71")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Space_Pumping_Module_MKI.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 + 32)

                )
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 5 + 48)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 9 + 32)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 13)))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Pumping_Module_MKI.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Space Pumping Module MK-II"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#72")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Space_Pumping_Module_MKII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 3))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 64),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 5 + 32)),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 16 + 144 * 64),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (16 + 64)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 52)),
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * 32),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 6)))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Pumping_Module_MKII.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Space Pumping Module MK-III"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#73")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Space_Pumping_Module_MKIII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 11 + 48))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Black_Dwarf_Matter, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 208)),
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 6))
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Pumping_Module_MKIII.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // "Sparge Tower Controller"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#74")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Sparge_Tower_Controller.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 16))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Platinum, 144 * 16),
                requiredFluid(MoltenList.Molten_Titanium, 144 * (64 + 16)),
                requiredFluid(MoltenList.Molten_Tungstensteel, 144 * 64),
                requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 32)
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Sparge_Tower_Controller.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // Spinmatron-2737
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#75")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Spinmatron_2737.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 2),
                setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64 * 2),

                // Ingot List
                setStackSize(IngotList.Netherite_Ingot.copy(), 16))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Arceus_Alloy_2B, 144 * 16),
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 3)),
                requiredFluid(MoltenList.Molten_HeLiCoPtEr, 144 * 16),
                requiredFluid(MoltenList.Molten_MAR_Ce_M200_Steel, 144 * 48),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 + 48)),
                requiredFluid(MoltenList.Molten_Pikyonium_64B, 144 * 16),
                requiredFluid(MoltenList.Molten_Titanium, 144 * (64 * 16)),
                requiredFluid(MoltenList.Molten_Tungstensteel, 144 * 32)
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Spinmatron_2737.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Transcendent Plasma Mixer"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#76")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Transcendent_Plasma_Mixer.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 9),
                setStackSize(GTItemList.Energised_Tesseract.copy(), 32))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 153)),
                requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 34)),
                requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 181)),
                requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 3)))
            .itemOutputs(setStackSize(MultiMachineControllerList.Transcendent_Plasma_Mixer.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Void Miner I"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#77")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Void_Miner_I.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 * 8 + 16))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 6 + 32)),
                requiredFluid(MoltenList.Molten_Gallium, 144 * (64 * 33 + 48)),
                requiredFluid(MoltenList.Molten_Iridium, 144 * 16),
                requiredFluid(MoltenList.Molten_Samarium, 144 * (64 + 16)),
                requiredFluid(MoltenList.Molten_Mysterious_Crystal, 144 * 16),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 3)),
                requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 16),
                requiredFluid(MoltenList.Molten_Titanium, 144 * 16),
                requiredFluid(MoltenList.Molten_Tungsten, 144 * 16),
                requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * (64 * 4 + 32))
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Void_Miner_I.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Void Miner II"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#78")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Void_Miner_II.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 11))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Black_Plutonium, 144 * 32),
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 31 + 16)),
                requiredFluid(MoltenList.Molten_Gallium, 144 * (64 * 33 + 48)),
                requiredFluid(MoltenList.Molten_Iridium, 144 * 16),
                requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 2 + 16)),
                requiredFluid(MoltenList.Molten_Mysterious_Crystal, 144 * 16),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 11 + 32)),
                requiredFluid(MoltenList.Molten_Osmiridium, 144 * (64 * 3 + 32)),
                requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 16),
                requiredFluid(MoltenList.Molten_Titanium, 144 * 16),
                requiredFluid(MoltenList.Molten_Trinium, 144 * (64 * 33 + 48)),
                requiredFluid(MoltenList.Molten_Tungsten, 144 * 16),
                requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * (64 * 4 + 32))
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Void_Miner_II.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Void Miner III"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#79")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Void_Miner_III.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 * 14))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 47 + 16)),
                requiredFluid(MoltenList.Molten_Black_Plutonium, 144 * 32),
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 31 + 16)),
                requiredFluid(MoltenList.Molten_Gallium, 144 * (64 * 33 + 48)),
                requiredFluid(MoltenList.Molten_Iridium, 144 * 16),
                requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 4)),
                requiredFluid(MoltenList.Molten_Mysterious_Crystal, 144 * 16),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 27)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 58)),
                requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 20)),
                requiredFluid(MoltenList.Molten_Osmiridium, 144 * (64 * 3 + 32)),
                requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 16),
                requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * (64 * 4 + 32))
            )
            .itemOutputs(setStackSize(MultiMachineControllerList.Void_Miner_III.copy(), 1))
            .eut(RECIPE_UV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // Water Machine
        {
            // "Water Purification Plant"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#80")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Water_Purification_Plant.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Ledox, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Tungstensteel, 144 * 16),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 16)
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Water_Purification_Plant.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Clarifier Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#81")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Clarifier_Purification_Unit.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Ledox, 144 * 64),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Tungstensteel, 144 * 64),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 16)
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Clarifier_Purification_Unit.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Ozonation Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#82")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Ozonation_Purification_Unit.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 48))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Tungstensteel, 144 * (64 + 48)),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 16)
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Ozonation_Purification_Unit.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Flocculation Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#83")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Flocculation_Purification_Unit.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Adamantium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Iridium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 2 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 + 48)),
                    requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Trinium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Tungstensteel, 144 * (64 + 32))
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.Flocculation_Purification_Unit.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "pH Neutralization Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#84")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.pH_Neutralization_Purification_Unit.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 3 + 32)),
                    requiredFluid(MoltenList.Molten_Iridium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 2 + 16)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 * 5)),
                    requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 16)
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.pH_Neutralization_Purification_Unit.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Extreme Temperature Fluctuation Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#85")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(
                        MultiMachineControllerList.Extreme_Temperature_Fluctuation_Purification_Unit.copy(),
                        0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 32),
                    setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64 * 2),

                    // Ingot List
                    setStackSize(IngotList.Netherite_Ingot.copy(), 64 * 3 + 48))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 6 + 48)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * 64),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 2 + 32)),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 3 + 48)),
                    requiredFluid(MoltenList.Molten_Osmiridium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Osmium, 144 * 32)
                )
                .itemOutputs(
                    setStackSize(
                        MultiMachineControllerList.Extreme_Temperature_Fluctuation_Purification_Unit.copy(),
                        1))
                .eut(RECIPE_UV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "High Energy Laser Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#86")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.High_Energy_Laser_Purification_Unit.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 + 32),
                    setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64 * 2))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 12 + 48)),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 7)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 + 48)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 12)),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 16 + 16)),
                    requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Osmium, 144 * 32)
                )
                .itemOutputs(setStackSize(MultiMachineControllerList.High_Energy_Laser_Purification_Unit.copy(), 1))
                .eut(RECIPE_UV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Residual Decontaminant Degasser Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#87")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(
                        MultiMachineControllerList.Residual_Decontaminant_Degasser_Purification_Unit.copy(),
                        0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 32),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 16),

                    // Ingot List
                    setStackSize(IngotList.Netherite_Ingot.copy(), 16))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 4 + 32)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 + 16)),
                    requiredFluid(MoltenList.Molten_Awakened_Draconium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 9 + 32)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 9 + 16)))
                .itemOutputs(
                    setStackSize(
                        MultiMachineControllerList.Residual_Decontaminant_Degasser_Purification_Unit.copy(),
                        1))
                .eut(RECIPE_UEV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Absolute Baryonic Perfection Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Fluid#88")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineControllerList.Absolute_Baryonic_Perfection_Purification_Unit.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 + 16),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 2))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 5 + 32)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 + 16)),
                    requiredFluid(MoltenList.Molten_Enriched_Holmium, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 16 + 48)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 7 + 32)))
                .itemOutputs(
                    setStackSize(MultiMachineControllerList.Absolute_Baryonic_Perfection_Purification_Unit.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }
    }
}
