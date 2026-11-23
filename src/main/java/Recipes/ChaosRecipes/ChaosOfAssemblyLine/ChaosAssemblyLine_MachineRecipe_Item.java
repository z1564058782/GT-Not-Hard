package Recipes.ChaosRecipes.ChaosOfAssemblyLine;

import EnumList.EnumFluidList.FluidList;
import EnumList.EnumFluidList.GasList;
import EnumList.EnumFluidList.MoltenList;
import EnumList.EnumFluidList.PlasmaList;
import EnumList.EnumItemList.EnumGTList.BatteryList;
import EnumList.EnumItemList.EnumGTList.CableList;
import EnumList.EnumItemList.EnumGTList.CircuitList;
import EnumList.EnumItemList.EnumGTList.GTBlockList;
import EnumList.EnumItemList.EnumGTList.GTItemList;
import EnumList.EnumItemList.EnumGTList.GTPPList;
import EnumList.EnumItemList.EnumGTList.HatchList;
import EnumList.EnumItemList.EnumGTList.MachineList;
import EnumList.EnumItemList.EnumGTList.MultiMachineCasingList;
import EnumList.EnumItemList.EnumGTList.MultiMachineControllerList;
import EnumList.EnumItemList.EnumGTList.PipeList;
import EnumList.EnumItemList.EnumGTList.WireList;
import EnumList.EnumItemList.EnumMaterialList.BlockList;
import EnumList.EnumItemList.EnumMaterialList.BoltList;
import EnumList.EnumItemList.EnumMaterialList.DensePlateList;
import EnumList.EnumItemList.EnumMaterialList.DoublePlateList;
import EnumList.EnumItemList.EnumMaterialList.FineWireList;
import EnumList.EnumItemList.EnumMaterialList.FoilList;
import EnumList.EnumItemList.EnumMaterialList.FrameBoxList;
import EnumList.EnumItemList.EnumMaterialList.GearList;
import EnumList.EnumItemList.EnumMaterialList.LongRodList;
import EnumList.EnumItemList.EnumMaterialList.MiscPlateList;
import EnumList.EnumItemList.EnumMaterialList.PlateList;
import EnumList.EnumItemList.EnumMaterialList.RingList;
import EnumList.EnumItemList.EnumMaterialList.RodList;
import EnumList.EnumItemList.EnumMaterialList.RotorList;
import EnumList.EnumItemList.EnumMaterialList.ScrewList;
import EnumList.EnumItemList.EnumMaterialList.SmallGearList;
import EnumList.EnumItemList.EnumMaterialList.SuperdensePlateList;
import EnumList.EnumItemList.EnumMiscList.SingularityList;
import EnumList.EnumItemList.EnumModList.AmunRaList;
import EnumList.EnumItemList.EnumModList.Appliedenergistics2List;
import EnumList.EnumItemList.EnumModList.BloodMagicList;
import EnumList.EnumItemList.EnumModList.GTNHIntergalacticList;
import EnumList.EnumItemList.EnumModList.GTNHLanthanidesList;
import EnumList.EnumItemList.EnumModList.GalaxySpaceList;
import EnumList.EnumItemList.EnumModList.GoodGeneratorList;
import EnumList.EnumItemList.EnumModList.KekzTechList;
import EnumList.EnumItemList.EnumModList.OpenBlocksList;
import EnumList.EnumItemList.EnumModList.OpenComputersList;
import EnumList.EnumItemList.EnumModList.TecTechList;
import EnumList.EnumItemList.EnumModList.ThaumcraftList;
import EnumList.EnumItemList.EnumOreProductList.GemList;
import EnumList.EnumItemList.EnumOreProductList.IngotList;
import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.util.GTUtility;
import util.ChaosAssemblyRecipeBuilder;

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

public class ChaosAssemblyLine_MachineRecipe_Item {
    public static void addChaosAssemblyLine_MachineRecipe_Item() {
        // "Advanced Assembly Line"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#1")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineControllerList.Advanced_Assembly_Line.copy(), 0),

                setStackSize(MultiMachineControllerList.Assembly_Line.copy(), 1),
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 2),
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 4),
                getMaterialInput(OrePrefixes.circuit, Materials.EV, 8),

                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 9),
                setStackSize(GTBlockList.Chest_Buffer_LuV.copy(), 1))
            .itemOutputs(setStackSize(MultiMachineControllerList.Advanced_Assembly_Line.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(180 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Beam Crafter"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#2")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Target_Chamber.copy(), 1),
                setStackSize(GTItemList.Field_Generator_ZPM.copy(), 4),
                setStackSize(GTNHLanthanidesList.Shielded_Accelerator_Casing.copy(), 32),
                setStackSize(MultiMachineControllerList.Large_Molecular_Assembler.copy(), 2))
            .itemOutputs(setStackSize(MultiMachineControllerList.Beam_Crafter, 1))
            .eut(RECIPE_UV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Beam Splitter"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#3")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Weighted_Network_Switch_With_QoS.copy(), 1),
                setStackSize(GTItemList.Samarium_Electromagnet.copy(), 1),
                setStackSize(GTNHLanthanidesList.Shielded_Accelerator_Casing.copy(), 4))
            .itemOutputs(setStackSize(MultiMachineControllerList.Beam_Splitter, 1))
            .eut(RECIPE_UV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // BEC
        {
            // "Bose-Einstein Condensate Containment Field"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#4")
                .itemInputsUnsafe(
                    setStackSize(GTBlockList.Machine_Hull_UIV.copy(), 1),
                    setStackSize(MultiMachineCasingList.Fine_Structure_Constant_Manipulator.copy(), 4),
                    setStackSize(KekzTechList.TFFT_Storage_Field_Block_TierIX.copy(), 8),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4),

                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 32),
                    setStackSize(IngotList.Tairitsu_Ingot.copy(), 64 * 2 + 16),
                    setStackSize(IngotList.Churitsu_Ingot.copy(), 64 * 2 + 16),
                    setStackSize(IngotList.Shijima_Ingot.copy(), 64 * 2 + 16),

                    setStackSize(IngotList.Chromatic_Glass_Ingot.copy(), 64 * 32),
                    setStackSize(GTItemList.Stable_Baryon_Containment_Unit.copy(), 8),
                    setStackSize(GTItemList.Stable_Lepton_Containment_Unit.copy(), 8),
                    setStackSize(GTItemList.Stable_Meson_Containment_Unit.copy(), 8),
                    setStackSize(GTItemList.Stable_Boson_Containment_Unit.copy(), 8),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 64))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64 * 16),
                    requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Exotic_Catalyst, 1000 * 2000))
                .itemOutputs(setStackSize(MultiMachineControllerList.Bose_Einstein_Condensate_Containment_Field, 1))
                .eut(RECIPE_UMV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Bose-Einstein Condensate Entanglement Apparatus"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#5")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineControllerList.Thermic_Heating_Device.copy(), 1),
                    setStackSize(MultiMachineCasingList.Electromagnetically_Isolated_Casing.copy(), 4),
                    setStackSize(MultiMachineCasingList.Hypogen_Coil_Block.copy(), 16),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4),

                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 16),
                    setStackSize(IngotList.Tairitsu_Ingot.copy(), 64 + 8),
                    setStackSize(IngotList.Churitsu_Ingot.copy(), 64 + 8),
                    setStackSize(IngotList.Shijima_Ingot.copy(), 64 + 8),
                    setStackSize(IngotList.Chromatic_Glass_Ingot.copy(), 64 * 16),

                    setStackSize(GTItemList.Emitter_UIV.copy(), 16),
                    setStackSize(GTItemList.Electric_Pump_UIV.copy(), 16),
                    setStackSize(GTPPList.Quantum_Anomaly.copy(), 16),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 32))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64 * 8),
                    requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Exotic_Catalyst, 1000 * 1000))
                .itemOutputs(
                    setStackSize(MultiMachineControllerList.Bose_Einstein_Condensate_Entanglement_Apparatus, 1))
                .eut(RECIPE_UMV)
                .duration(150 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Bose-Einstein Condensate Maxwell Gate"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#6")
                .itemInputsUnsafe(
                    setStackSize(Appliedenergistics2List.ME_Storage_Bus.copy(), 1),
                    setStackSize(MultiMachineCasingList.Electromagnetically_Isolated_Casing.copy(), 4),
                    setStackSize(GTItemList.Fluid_Regulator_UIV.copy(), 4),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4),

                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 8),
                    setStackSize(IngotList.Tairitsu_Ingot.copy(), 36),
                    setStackSize(IngotList.Churitsu_Ingot.copy(), 36),
                    setStackSize(IngotList.Shijima_Ingot.copy(), 36))
                .fluidInputs(
                    setStackSize(IngotList.Chromatic_Glass_Ingot.copy(), 64 * 8),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64 * 4),
                    requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Exotic_Catalyst, 1000 * 500),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 16))
                .itemOutputs(setStackSize(MultiMachineControllerList.Bose_Einstein_Condensate_Maxwell_Gate, 1))
                .eut(RECIPE_UMV)
                .duration(75 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Bose-Einstein Condensate Observation Array"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#7")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineControllerList.Advanced_Assembly_Line.copy(), 1),
                    setStackSize(MultiMachineCasingList.Coherence_Preserving_Plasma_Conduit.copy(), 4),
                    setStackSize(MultiMachineCasingList.Dimensional_Bridge.copy(), 16),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4),

                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 16),
                    setStackSize(IngotList.Tairitsu_Ingot.copy(), 64 + 8),
                    setStackSize(IngotList.Churitsu_Ingot.copy(), 64 + 8),
                    setStackSize(IngotList.Shijima_Ingot.copy(), 64 + 8),

                    setStackSize(GTItemList.Sensor_UIV.copy(), 16),
                    setStackSize(GTItemList.Robot_Arm_UIV.copy(), 16),
                    setStackSize(GTItemList.Chromatic_Lens.copy(), 64),
                    setStackSize(Appliedenergistics2List.Singularity.copy(), 8))
                .fluidInputs(
                    setStackSize(IngotList.Chromatic_Glass_Ingot.copy(), 64 * 16),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64 * 8),
                    requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Exotic_Catalyst, 1000 * 1000),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 32))
                .itemOutputs(setStackSize(MultiMachineControllerList.Bose_Einstein_Condensate_Observation_Array, 1))
                .eut(RECIPE_UMV)
                .duration(150 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Observation Array Teleportation Node"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#8")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineCasingList.Coherence_Preserving_Plasma_Conduit.copy(), 4),
                    setStackSize(MultiMachineCasingList.Dimensional_Bridge.copy(), 16),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4),
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 16),

                    setStackSize(IngotList.Tairitsu_Ingot.copy(), 64 + 8),
                    setStackSize(IngotList.Churitsu_Ingot.copy(), 64 + 8),
                    setStackSize(IngotList.Shijima_Ingot.copy(), 64 + 8),
                    setStackSize(GTItemList.Emitter_UIV.copy(), 8),

                    setStackSize(GTItemList.Conveyor_Module_UIV.copy(), 8),
                    setStackSize(SingularityList.Eternal_Singularity.copy(), 4),
                    setStackSize(Appliedenergistics2List.Singularity.copy(), 8))
                .fluidInputs(
                    setStackSize(IngotList.Chromatic_Glass_Ingot.copy(), 64 * 16),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64 * 8),
                    requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Exotic_Catalyst, 1000 * 1000),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 32))
                .itemOutputs(setStackSize(MultiMachineControllerList.Bose_Einstein_Condensate_Observation_Array, 1))
                .eut(RECIPE_UMV)
                .duration(150 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // "Bio Chamber"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#9")
            .itemInputsUnsafe(
                setStackSize(MultiMachineCasingList.Clean_Stainless_Steel_Machine_Casing.copy(), 4),
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 2),
                setStackSize(CircuitList.Stemcells.copy(), 64),
                setStackSize(GTItemList.Fluid_Regulator_ZPM.copy(), 1),

                setStackSize(GTItemList.Electric_Pump_ZPM.copy(), 1),
                setStackSize(GTItemList.Sensor_ZPM.copy(), 4),
                setStackSize(IngotList.Holmium_Ingot.copy(), 4))
            .fluidInputs(
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 32),
                requiredFluid(FluidList.Growth_Catalyst_Medium, 144 * 64 * 3))
            .itemOutputs(setStackSize(MultiMachineControllerList.Bio_Chamber, 1))
            .eut(RECIPE_UV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Circuit Assembly Line"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#10")
            .itemInputsUnsafe(
                setStackSize(MachineList.Circuit_Assembler_LuV.copy(), 1),
                setStackSize(GTItemList.Robot_Arm_LuV.copy(), 4),
                setStackSize(GTItemList.Electric_Motor_LuV.copy(), 4),
                setStackSize(GTItemList.Field_Generator_LuV.copy(), 1),

                setStackSize(GTItemList.Emitter_LuV.copy(), 1),
                setStackSize(GTItemList.Sensor_LuV.copy(), 1),
                setStackSize(IngotList.Rhodium_Plated_Palladium_Ingot.copy(), 8))
            .fluidInputs(setStackSize(IngotList.Indalloy_140_Ingot.copy(), 10))
            .itemOutputs(setStackSize(MultiMachineControllerList.Circuit_Assembly_Line, 1))
            .eut(RECIPE_ZPM)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Component Assembly Line"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#11")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Assembly_Line.copy(), 16),
                setStackSize(MultiMachineCasingList.Assembler_Machine_Casing.copy(), 16),
                setStackSize(MultiMachineCasingList.Assembly_Line_Casing.copy(), 32),
                setStackSize(GTItemList.Robot_Arm_UV.copy(), 16),

                setStackSize(GTItemList.Conveyor_Module_UV.copy(), 32),
                setStackSize(GTItemList.Electric_Motor_UV.copy(), 32),
                setStackSize(PipeList.PBI_Fluid_Pipe.copy(), 16),
                setStackSize(IngotList.Iridium_Ingot.copy(), 64 * 4),

                setStackSize(MachineList.Fluid_Solidifier_ZPM.copy(), 16),
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 16),
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 20),
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 24))
            .fluidInputs(
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 12),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 16),
                requiredFluid(FluidList.Lubricant, 1000 * 5))
            .itemOutputs(setStackSize(MultiMachineControllerList.Component_Assembly_Line, 1))
            .eut(RECIPE_UHV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Cooling Tower"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#12")
            .itemInputsUnsafe(
                setStackSize(MultiMachineCasingList.Reinforced_Photolithographic_Framework_Casing.copy(), 4),
                setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16),
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 2),
                setStackSize(IngotList.Damascus_Steel_Ingot.copy(), 4),

                setStackSize(GTItemList.Electric_Pump_UV.copy(), 1),
                setStackSize(GTItemList.Sensor_UV.copy(), 4),
                setStackSize(IngotList.Infinity_Ingot.copy(), 4))
            .fluidInputs(
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 32),
                requiredFluid(FluidList.Super_Coolant, 1000 * 8))
            .itemOutputs(setStackSize(MultiMachineControllerList.Cooling_Tower, 1))
            .eut(RECIPE_UV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Data Bank"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#13")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Static_Network_Switch_With_QoS.copy(), 1),
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 2),
                setStackSize(GTItemList.Data_Orb.copy(), 1),
                setStackSize(GTItemList.Computer_Monitor_Cover.copy(), 1))
            .fluidInputs(requiredFluid(FluidList.IC2_Coolant, 1000 * 2), requiredFluid(GasList.Hydrogen, 1000))
            .itemOutputs(setStackSize(MultiMachineControllerList.Data_Bank, 1))
            .eut(RECIPE_LuV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Dimensionally Transcendent Plasma Forge"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#14")
            .itemInputsUnsafe(
                setStackSize(MultiMachineCasingList.Dimensional_Bridge.copy(), 4),
                setStackSize(MultiMachineControllerList.Exothermic_Hearth.copy(), 16),
                setStackSize(HatchList.Energy_Hatch_UEV.copy(), 4),
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 96),

                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 20),
                setStackSize(GTItemList.Field_Generator_UEV.copy(), 4),
                setStackSize(SingularityList.Eternal_Singularity.copy(), 4),
                setStackSize(GTPPList.Quantum_Anomaly.copy(), 1),

                setStackSize(IngotList.Osmiridium_Ingot.copy(), 64 * 4),
                setStackSize(GTItemList.Electric_Pump_UEV.copy(), 4),
                setStackSize(BatteryList.Really_Ultimate_Battery_Empty.copy(), 1))
            .fluidInputs(
                requiredFluid(GasList.Oganesson, 1000 * 64 * 2),
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64 * 8),
                setStackSize(IngotList.Californium_Ingot.copy(), 64 * 4),
                setStackSize(IngotList.Enriched_Naquadah_Ingot.copy(), 64 * 4))
            .itemOutputs(setStackSize(MultiMachineControllerList.Dimensionally_Transcendent_Plasma_Forge, 1))
            .eut(RECIPE_UIV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Draconic Evolution Fusion Crafter"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#15")
            .itemInputsUnsafe(
                setStackSize(MachineList.Assembler_UHV.copy(), 1),
                setStackSize(MultiMachineCasingList.Bloody_Ichorium_Fusion_Casing.copy(), 1),
                setStackSize(IngotList.Gaia_Spirit_Ingot.copy(), 9),
                setStackSize(MultiMachineCasingList.Awakened_Draconium_Coil_Block.copy(), 8),

                setStackSize(GTItemList.Electric_Motor_UHV.copy(), 8),
                setStackSize(GTItemList.Robot_Arm_UHV.copy(), 4),
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 4),
                setStackSize(GTItemList.Gravi_Star.copy(), 4),

                setStackSize(ThaumcraftList.Primordial_Pearl.copy(), 1),
                setStackSize(BloodMagicList.Soul_Shard.copy(), 8),
                setStackSize(BloodMagicList.Life_Shard.copy(), 8),
                setStackSize(IngotList.Void_Metal_Ingot.copy(), 64))
            .fluidInputs(
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 20),
                setStackSize(IngotList.Void_Metal_Ingot.copy(), 20),
                setStackSize(IngotList.Awakened_Draconium_Ingot.copy(), 10))
            .itemOutputs(setStackSize(MultiMachineControllerList.Draconic_Evolution_Fusion_Crafter, 1))
            .eut(RECIPE_UEV)
            .duration(75 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Electric Implosion Compressor"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#16")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Implosion_Compressor.copy(), 1),
                setStackSize(IngotList.Neutronium_Ingot.copy(), 64),
                setStackSize(IngotList.Osmium_Ingot.copy(), 64 * 2),
                setStackSize(IngotList.Osmium_Ingot.copy(), 16),

                setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64),
                setStackSize(GTItemList.Electric_Piston_UV.copy(), 64))
            .fluidInputs(
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 10),
                setStackSize(IngotList.Osmium_Ingot.copy(), 10),
                setStackSize(IngotList.Neutronium_Ingot.copy(), 10))
            .itemOutputs(setStackSize(MultiMachineControllerList.Electric_Implosion_Compressor, 1))
            .eut(RECIPE_UV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Elemental Duplicator"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#17")
            .itemInputsUnsafe(
                setStackSize(GTBlockList.Machine_Hull_ZPM.copy(), 4),
                setStackSize(GTItemList.Field_Generator_IV.copy(), 16),
                setStackSize(GTItemList.Electric_Motor_ZPM.copy(), 16),
                setStackSize(GTItemList.Electric_Piston_ZPM.copy(), 4),

                setStackSize(GTPPList.Energy_Core_LuV.copy(), 2),
                setStackSize(IngotList.Pikyonium_64B_Ingot.copy(), 16),
                setStackSize(IngotList.Pikyonium_64B_Ingot.copy(), 4),
                setStackSize(IngotList.Trinium_Naquadah_Carbonite_Ingot.copy(), 4),

                setStackSize(IngotList.Zeron_100_Ingot.copy(), 8),
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 20),
                setStackSize(GTItemList.Data_Orb.copy(), 32),
                setStackSize(GTPPList.Quantum_Anomaly.copy(), 1))
            .fluidInputs(
                setStackSize(IngotList.Pikyonium_64B_Ingot.copy(), 32),
                setStackSize(IngotList.Lafium_Compound_Ingot.copy(), 16),
                setStackSize(IngotList.Trinium_Naquadah_Carbonite_Ingot.copy(), 16),
                setStackSize(IngotList.Babbit_Alloy_Ingot.copy(), 64 * 2))
            .itemOutputs(setStackSize(MultiMachineControllerList.Elemental_Duplicator, 1))
            .eut(RECIPE_UV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Endothermic Fridge"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#18")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Vacuum_Freezer.copy(), 64),
                setStackSize(MultiMachineControllerList.Cryogenic_Freezer.copy(), 8),
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 8),
                setStackSize(MultiMachineCasingList.Coolant_Duct.copy(), 4),

                setStackSize(IngotList.Callisto_Ice_Ingot.copy(), 16),
                setStackSize(GTItemList.Electric_Pump_ZPM.copy(), 8),
                setStackSize(GTItemList.Fluid_Regulator_ZPM.copy(), 8),
                setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 32),

                setStackSize(FoilList.Naquarite_Universal_Insulator_Foil.copy(), 16),
                setStackSize(IngotList.Ledox_Ingot.copy(), 64 * 8),
                setStackSize(IngotList.Aluminium_Ingot.copy(), 64 * 8))
            .fluidInputs(
                requiredFluid(FluidList.Gelid_Cryotheum, 1000 * 256),
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 10),
                requiredFluid(FluidList.Lubricant, 1000 * 16))
            .itemOutputs(setStackSize(MultiMachineControllerList.Endothermic_Fridge, 1))
            .eut(RECIPE_ZPM)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Energy Infuser"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#19")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Active_Transformer.copy(), 1),
                setStackSize(MultiMachineCasingList.Molecular_Coil.copy(), 8),
                setStackSize(MultiMachineCasingList.High_Power_Casing.copy(), 8),
                setStackSize(IngotList.Magnetic_Neodymium_Ingot.copy(), 2))
            .fluidInputs(
                setStackSize(IngotList.Electrum_GregTech_Ingot.copy(), 18),
                setStackSize(IngotList.Europium_Ingot.copy(), 13),
                requiredFluid(FluidList.IC2_Coolant, 1000 * 2))
            .itemOutputs(setStackSize(MultiMachineControllerList.Energy_Infuser, 1))
            .eut(RECIPE_UV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Eye of Harmony"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#20")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Space_Elevator.copy(), 16),
                setStackSize(MultiMachineControllerList.Forge_of_the_Gods.copy(), 4),
                setStackSize(MultiMachineControllerList.Dimensionally_Transcendent_Plasma_Forge.copy(), 4),
                setStackSize(TecTechList.Infinite_Spacetime_Energy_Boundary_Casing.copy(), 1),

                setStackSize(TecTechList.Crude_Time_Dilation_Field_Generator.copy(), 1),
                setStackSize(TecTechList.Crude_Spacetime_Compression_Field_Generator.copy(), 1),
                setStackSize(TecTechList.Crude_Stabilisation_Field_Generator.copy(), 1),
                setStackSize(MultiMachineControllerList.Quantum_Computer.copy(), 64),

                setStackSize(MachineList.World_Accelerator_UV.copy(), 64),
                setStackSize(GTBlockList.Quantum_Chest_V.copy(), 64),
                setStackSize(MultiMachineControllerList.Void_Miner_III.copy(), 64),
                setStackSize(MultiMachineControllerList.Infinite_Fluid_Drilling_Rig.copy(), 64),

                setStackSize(GTItemList.Field_Generator_UMV.copy(), 16),
                setStackSize(GTItemList.Robot_Arm_UMV.copy(), 16),
                setStackSize(BatteryList.Insanely_Ultimate_Battery_Empty.copy(), 4),
                setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 16))
            .fluidInputs(
                requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 1000),
                requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 1000),
                setStackSize(IngotList.Metastable_Oganesson_Ingot.copy(), 64 * 16),
                setStackSize(IngotList.Shirabon_Ingot.copy(), 64 * 16))
            .itemOutputs(setStackSize(MultiMachineControllerList.Eye_of_Harmony, 1))
            .eut(RECIPE_UMV)
            .duration(24_000 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // Exo-Foundry
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#21")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Mass_Solidifier.copy(), 64),
                setStackSize(MultiMachineCasingList.Primary_Exo_Foundry_Casing.copy(), 16),
                setStackSize(PipeList.Large_Infinity_Fluid_Pipe.copy(), 8),
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 2),

                setStackSize(GTItemList.Field_Generator_UEV.copy(), 4),
                setStackSize(GTItemList.Electric_Pump_UEV.copy(), 8),
                setStackSize(GTItemList.Fluid_Regulator_UEV.copy(), 8),
                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 2),

                setStackSize(IngotList.Netherite_Ingot.copy(), 64 * 4),
                setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 40),
                setStackSize(SingularityList.Eternal_Singularity.copy(), 1),
                setStackSize(GTPPList.Quantum_Anomaly.copy(), 1))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                setStackSize(IngotList.Precious_Metals_Alloy_Ingot.copy(), 32),
                setStackSize(IngotList.Metastable_Oganesson_Ingot.copy(), 20),
                setStackSize(IngotList.Dragonblood_Ingot.copy(), 10))
            .itemOutputs(setStackSize(MultiMachineControllerList.Exo_Foundry, 1))
            .eut(RECIPE_UIV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Exothermic Hearth"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#22")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Electric_Blast_Furnace.copy(), 64),
                setStackSize(MultiMachineControllerList.Volcanus.copy(), 8),
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 8),
                setStackSize(MultiMachineCasingList.Heating_Duct.copy(), 4),

                setStackSize(GemList.Raw_Firestone.copy(), 16),
                setStackSize(GTItemList.Electric_Pump_ZPM.copy(), 8),
                setStackSize(GTItemList.Fluid_Regulator_ZPM.copy(), 8),
                setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 32),

                setStackSize(FoilList.Naquarite_Universal_Insulator_Foil.copy(), 16),
                setStackSize(IngotList.Invar_Ingot.copy(), 64 * 8),
                setStackSize(IngotList.Cupronickel_Ingot.copy(), 64 * 8))
            .fluidInputs(
                requiredFluid(FluidList.Blazing_Pyrotheum, 1000 * 256),
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 10),
                requiredFluid(FluidList.Lubricant, 1000 * 16))
            .itemOutputs(setStackSize(MultiMachineControllerList.Exothermic_Hearth, 1))
            .eut(RECIPE_ZPM)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Flotation Cell Regulator"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#23")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Dangote_Distillus.copy(), 2),
                setStackSize(MultiMachineCasingList.Inconel_Reinforced_Casing.copy(), 4),
                setStackSize(MultiMachineCasingList.Flotation_Cell_Casings.copy(), 4),
                setStackSize(GTItemList.Electric_Pump_LuV.copy(), 4),

                setStackSize(IngotList.Stellite_Ingot.copy(), 32),
                setStackSize(IngotList.Stellite_Ingot.copy(), 32),
                setStackSize(IngotList.Hastelloy_N_Ingot.copy(), 32),
                setStackSize(IngotList.Hastelloy_N_Ingot.copy(), 8))
            .fluidInputs(
                setStackSize(IngotList.Inconel_625_Ingot.copy(), 16),
                setStackSize(IngotList.Inconel_792_Ingot.copy(), 32),
                setStackSize(IngotList.Hastelloy_N_Ingot.copy(), 32))
            .itemOutputs(setStackSize(MultiMachineControllerList.Flotation_Cell_Regulator, 1))
            .eut(RECIPE_LuV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // Forge of the Gods
        {
            // "Forge of the Gods"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#24")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineCasingList.Stellar_Energy_Siphon_Casing.copy(), 4),
                    setStackSize(BatteryList.Extremely_Ultimate_Battery_Empty.copy(), 2),
                    setStackSize(MultiMachineCasingList.Dimensional_Bridge.copy(), 64),
                    setStackSize(SingularityList.Eternal_Singularity.copy(), 32),

                    setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 2 + 16),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64 * 2 + 16),
                    setStackSize(IngotList.Creon_Ingot.copy(), 64 * 2 + 16),
                    setStackSize(IngotList.Metastable_Oganesson_Ingot.copy(), 64 * 2 + 16),

                    setStackSize(GTItemList.Stable_Boson_Containment_Unit.copy(), 8),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4),
                    setStackSize(GTItemList.Sensor_UIV.copy(), 32),
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64),

                    setStackSize(HatchList.Laser_Target_Hatch1048576_UIV.copy(), 1),
                    setStackSize(GTBlockList.Energy_Distributor_UIV.copy(), 1))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64 * 32),
                    requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Exotic_Catalyst, 1000 * 8192),
                    requiredFluid(PlasmaList.Thorium_Plasma, 144 * 64 * 4),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 32))
                .itemOutputs(setStackSize(MultiMachineControllerList.Forge_of_the_Gods, 1))
                .eut(RECIPE_UMV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Helioflare Power Forge"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#25")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineCasingList.Singularity_Reinforced_Stellar_Shielding_Casing.copy(), 4),
                    setStackSize(MultiMachineControllerList.Exothermic_Hearth.copy(), 64),
                    setStackSize(MultiMachineControllerList.Multi_Smelter.copy(), 64),
                    setStackSize(BatteryList.Extremely_Ultimate_Battery_Empty.copy(), 1),

                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4),
                    setStackSize(GTItemList.Robot_Arm_UIV.copy(), 16),
                    setStackSize(GTItemList.Conveyor_Module_UIV.copy(), 16),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64 * 2 + 16),

                    setStackSize(IngotList.Creon_Ingot.copy(), 64 + 8),
                    setStackSize(IngotList.Mellion_Ingot.copy(), 64 + 8),
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 32))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64 * 16),
                    requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Exotic_Catalyst, 1000 * 2048),
                    requiredFluid(PlasmaList.Lead_Plasma, 144 * 64 * 4),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 16))
                .itemOutputs(setStackSize(MultiMachineControllerList.Helioflare_Power_Forge, 1))
                .eut(RECIPE_UMV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Helioflux Melting Core"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#26")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineCasingList.Singularity_Reinforced_Stellar_Shielding_Casing.copy(), 4),
                    setStackSize(MultiMachineControllerList.Exothermic_Hearth.copy(), 64),
                    setStackSize(MultiMachineControllerList.Mega_Alloy_Blast_Smelter.copy(), 64),
                    setStackSize(BatteryList.Extremely_Ultimate_Battery_Empty.copy(), 1),

                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 8),
                    setStackSize(GTItemList.Robot_Arm_UIV.copy(), 16),
                    setStackSize(GTItemList.Conveyor_Module_UIV.copy(), 32),
                    setStackSize(GTItemList.Electric_Pump_UIV.copy(), 64),

                    setStackSize(GTItemList.Relativistic_Heat_Capacitor.copy(), 8),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64 * 2 + 16),
                    setStackSize(IngotList.Creon_Ingot.copy(), 64 + 8),
                    setStackSize(IngotList.Mellion_Ingot.copy(), 64 + 8),

                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 32))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64 * 16),
                    requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Exotic_Catalyst, 1000 * 2048),
                    requiredFluid(FluidList.Lossless_Phonon_Transfer_Medium, 1000 * 32),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 16))
                .itemOutputs(setStackSize(MultiMachineControllerList.Helioflux_Melting_Core, 1))
                .eut(RECIPE_UMV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Heliofusion Exoticizer"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#27")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineCasingList.Singularity_Reinforced_Stellar_Shielding_Casing.copy(), 4),
                    setStackSize(MultiMachineControllerList.Transcendent_Plasma_Mixer.copy(), 4),
                    setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MKV.copy(), 1),
                    setStackSize(BatteryList.Extremely_Ultimate_Battery_Empty.copy(), 4),

                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 16),
                    setStackSize(GTItemList.Robot_Arm_UIV.copy(), 16),
                    setStackSize(GTItemList.Conveyor_Module_UIV.copy(), 32),
                    setStackSize(GTItemList.Electric_Pump_UIV.copy(), 64),

                    setStackSize(TecTechList.Harmonic_Phonon_Transmission_Conduit.copy(), 8),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64 * 4),
                    setStackSize(IngotList.Creon_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Mellion_Ingot.copy(), 64 * 2),

                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64 * 16),
                    requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Exotic_Catalyst, 1000 * 2048),
                    requiredFluid(FluidList.Lossless_Phonon_Transfer_Medium, 1000 * 32),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 16))
                .itemOutputs(setStackSize(MultiMachineControllerList.Heliofusion_Exoticizer, 1))
                .eut(RECIPE_UMV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Heliothermal Plasma Fabricator"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#28")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineCasingList.Singularity_Reinforced_Stellar_Shielding_Casing.copy(), 4),
                    setStackSize(MachineList.Fluid_Heater_UIV.copy(), 64),
                    setStackSize(MultiMachineControllerList.FusionTech_MK_V.copy(), 8),
                    setStackSize(BatteryList.Extremely_Ultimate_Battery_Empty.copy(), 1),

                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 8),
                    setStackSize(GTItemList.Robot_Arm_UIV.copy(), 16),
                    setStackSize(GTItemList.Conveyor_Module_UIV.copy(), 32),
                    setStackSize(GTItemList.Electric_Pump_UIV.copy(), 64),

                    setStackSize(GTItemList.Relativistic_Heat_Capacitor.copy(), 8),
                    setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64 * 2),
                    setStackSize(IngotList.Creon_Ingot.copy(), 64),
                    setStackSize(IngotList.Mellion_Ingot.copy(), 64),

                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 32))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64 * 16),
                    requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Exotic_Catalyst, 1000 * 2048),
                    requiredFluid(FluidList.Lossless_Phonon_Transfer_Medium, 1000 * 32),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 16))
                .itemOutputs(setStackSize(MultiMachineControllerList.Heliothermal_Plasma_Fabricator, 1))
                .eut(RECIPE_UMV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // Fusion Control Computer
        {
            // "Fusion Control Computer Mark I"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#29")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineCasingList.Fusion_Coil_Block.copy(), 1),
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 4),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 36),
                    setStackSize(IngotList.Netherite_Ingot.copy(), 9),

                    setStackSize(GTItemList.Field_Generator_LuV.copy(), 2),
                    setStackSize(CircuitList.UHPIC_Wafer.copy(), 32),
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 32))
                .fluidInputs(
                    setStackSize(IngotList.Indalloy_140_Ingot.copy(), 20),
                    setStackSize(IngotList.Vanadium_Gallium_Ingot.copy(), 8))
                .itemOutputs(setStackSize(MultiMachineControllerList.Fusion_Control_Computer_Mark_I, 1))
                .eut(RECIPE_LuV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Fusion Control Computer Mark II"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#30")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineCasingList.Fusion_Coil_Block.copy(), 1),
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 4),
                    setStackSize(IngotList.Europium_Ingot.copy(), 64),
                    setStackSize(GTItemList.Field_Generator_ZPM.copy(), 2),

                    setStackSize(CircuitList.PPIC_Wafer.copy(), 48),
                    setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64))
                .fluidInputs(
                    setStackSize(IngotList.Indalloy_140_Ingot.copy(), 20),
                    setStackSize(IngotList.Niobium_Titanium_Ingot.copy(), 8))
                .itemOutputs(setStackSize(MultiMachineControllerList.Fusion_Control_Computer_Mark_II, 1))
                .eut(RECIPE_LuV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Fusion Control Computer Mark III"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#31")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineCasingList.Fusion_Coil_Block.copy(), 1),
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 4),
                    setStackSize(IngotList.Americium_Ingot.copy(), 64),
                    setStackSize(GTItemList.Field_Generator_UV.copy(), 2),

                    setStackSize(CircuitList.QPIC_Wafer.copy(), 64),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 2))
                .fluidInputs(
                    setStackSize(IngotList.Indalloy_140_Ingot.copy(), 20),
                    setStackSize(IngotList.Fluxed_Electrum_Ingot.copy(), 8))
                .itemOutputs(setStackSize(MultiMachineControllerList.Fusion_Control_Computer_Mark_III, 1))
                .eut(RECIPE_ZPM)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "FusionTech MK IV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#32")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineCasingList.Advanced_Fusion_Coil.copy(), 1),
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 4),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 64),
                    setStackSize(GTItemList.Field_Generator_UHV.copy(), 2),

                    setStackSize(CircuitList.FPIC_Wafer.copy(), 64),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 2))
                .fluidInputs(
                    requiredFluid(FluidList.UU_Matter, 1000 * 50),
                    setStackSize(IngotList.Cinobite_A243_Ingot.copy(), 64),
                    setStackSize(IngotList.Octiron_Ingot.copy(), 64),
                    setStackSize(IngotList.Astral_Titanium_Ingot.copy(), 64))
                .itemOutputs(setStackSize(MultiMachineControllerList.FusionTech_MK_IV, 1))
                .eut(RECIPE_UHV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "FusionTech MK V"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#33")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineCasingList.Advanced_Fusion_Coil_II.copy(), 1),
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 4),
                    setStackSize(IngotList.Metastable_Oganesson_Ingot.copy(), 36),
                    setStackSize(GTItemList.Field_Generator_UEV.copy(), 2),

                    setStackSize(CircuitList.APIC_Wafer.copy(), 64),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 2))
                .fluidInputs(
                    setStackSize(IngotList.Curium_Ingot.copy(), 64),
                    setStackSize(IngotList.Chromatic_Glass_Ingot.copy(), 64),
                    setStackSize(IngotList.Abyssal_Alloy_Ingot.copy(), 64),
                    setStackSize(IngotList.Dragonblood_Ingot.copy(), 64))
                .itemOutputs(setStackSize(MultiMachineControllerList.FusionTech_MK_V, 1))
                .eut(RECIPE_UEV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Compact Fusion Computer MK-II"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#34")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineControllerList.Fusion_Control_Computer_Mark_II.copy(), 48),
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 4),
                    setStackSize(CircuitList.UHPIC_Wafer.copy(), 32),
                    setStackSize(GTItemList.ZPM_Voltage_Coil.copy(), 16),

                    setStackSize(GTItemList.Iridium_Neutron_Reflector.copy(), 4),
                    setStackSize(GoodGeneratorList.Hi_Computation_Station_MKII.copy(), 8),
                    setStackSize(GTItemList.Field_Generator_ZPM.copy(), 8),
                    setStackSize(IngotList.Artherium_Sn_Ingot.copy(), 32))
                .fluidInputs(
                    setStackSize(IngotList.MAR_Ce_M200_Steel_Ingot.copy(), 16),
                    setStackSize(IngotList.High_Durability_Compound_Steel_Ingot.copy(), 8),
                    setStackSize(IngotList.Artherium_Sn_Ingot.copy(), 2))
                .itemOutputs(setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MKII, 1))
                .eut(RECIPE_ZPM)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Compact Fusion Computer MK-III"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#35")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineControllerList.Fusion_Control_Computer_Mark_III.copy(), 48),
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 4),
                    setStackSize(CircuitList.NPIC_Wafer.copy(), 64),
                    setStackSize(GTItemList.Ultimate_Voltage_Coil.copy(), 16),

                    setStackSize(MiscPlateList.Advanced_Radiation_Proof_Plate.copy(), 8),
                    setStackSize(GoodGeneratorList.Hi_Computation_Station_MKIII.copy(), 8),
                    setStackSize(GTItemList.Field_Generator_UV.copy(), 8),
                    setStackSize(IngotList.High_Durability_Compound_Steel_Ingot.copy(), 64))
                .fluidInputs(
                    setStackSize(IngotList.Tanmolyium_Beta_C_Ingot.copy(), 16),
                    setStackSize(IngotList.Dalisenite_Ingot.copy(), 8),
                    setStackSize(IngotList.Americium_Ingot.copy(), 2))
                .itemOutputs(setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MKIII, 1))
                .eut(RECIPE_ZPM)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Compact Fusion Computer Mk-IV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#36")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineControllerList.FusionTech_MK_IV.copy(), 48),
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 4),
                    setStackSize(CircuitList.PPIC_Wafer.copy(), 64),
                    setStackSize(GTItemList.Highly_Ultimate_Voltage_Coil.copy(), 16),

                    setStackSize(IngotList.Titansteel_Ingot.copy(), 64 + 8),
                    setStackSize(GoodGeneratorList.Hi_Computation_Station_MKIV_Prototype.copy(), 8),
                    setStackSize(GTItemList.Field_Generator_UHV.copy(), 8),
                    setStackSize(IngotList.Enriched_Naquadah_Alloy_Ingot.copy(), 64))
                .fluidInputs(
                    setStackSize(IngotList.Dalisenite_Ingot.copy(), 8),
                    setStackSize(IngotList.Botmium_Ingot.copy(), 2))
                .itemOutputs(setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MkIV, 1))
                .eut(RECIPE_UV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Compact Fusion Computer MK-V"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#37")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineControllerList.FusionTech_MK_V.copy(), 48),
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 4),
                    setStackSize(CircuitList.QPIC_Wafer.copy(), 64),
                    setStackSize(GTItemList.Extremely_Ultimate_Voltage_Coil.copy(), 16),

                    setStackSize(IngotList.Hypogen_Ingot.copy(), 64 + 8),
                    setStackSize(GoodGeneratorList.Hi_Computation_Station_MKV_Finaltype.copy(), 8),
                    setStackSize(GTItemList.Field_Generator_UEV.copy(), 8),
                    setStackSize(IngotList.Metastable_Oganesson_Ingot.copy(), 64))
                .fluidInputs(
                    setStackSize(IngotList.Tairitsu_Ingot.copy(), 16),
                    setStackSize(IngotList.Octiron_Ingot.copy(), 8),
                    setStackSize(IngotList.Rhugnor_Ingot.copy(), 2))
                .itemOutputs(setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MKV, 1))
                .eut(RECIPE_UHV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // "Hot Isostatic Pressurization Unit"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#38")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Large_Electric_Compressor.copy(), 4),
                setStackSize(MultiMachineCasingList.Heating_Duct.copy(), 4),
                setStackSize(MultiMachineCasingList.Coolant_Duct.copy(), 4),
                setStackSize(IngotList.Netherite_Ingot.copy(), 36),

                setStackSize(GTItemList.Electric_Piston_ZPM.copy(), 16),
                setStackSize(GTItemList.Robot_Arm_ZPM.copy(), 4),
                setStackSize(GTItemList.Electric_Pump_ZPM.copy(), 4),
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 4))
            .fluidInputs(
                setStackSize(IngotList.Incoloy_903_Ingot.copy(), 64 * 4),
                setStackSize(IngotList.Enriched_Naquadah_Ingot.copy(), 64),
                requiredFluid(FluidList.Liquid_Air, 1000 * 16),
                requiredFluid(FluidList.Lubricant, 1000 * 16))
            .itemOutputs(setStackSize(MultiMachineControllerList.Hot_Isostatic_Pressurization_Unit, 1))
            .eut(RECIPE_ZPM)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Industrial Apicultural Acclimatiser and Drone Domestication Station"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#39")
            .itemInputsUnsafe(
                setStackSize(MachineList.Industrial_Apiary.copy(), 64),
                setStackSize(GTItemList.Upgraded_Acceleration_Upgrade_x256.copy(), 64),
                setStackSize(GTItemList.Genetic_Stabilizer_Upgrade.copy(), 64),
                setStackSize(GTItemList.Electric_Pump_UHV.copy(), 16),

                setStackSize(GTItemList.Robot_Arm_UV.copy(), 16),
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 16))
            .fluidInputs(
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 200),
                requiredFluid(FluidList.Honey_Forestry, 1000 * 20))
            .itemOutputs(
                setStackSize(
                    MultiMachineControllerList.Industrial_Apicultural_Acclimatiser_and_Drone_Domestication_Station,
                    1))
            .eut(RECIPE_UHV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Infinite Fluid Drilling Rig"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#40")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Fluid_Drilling_Rig_IV.copy(), 1),
                setStackSize(IngotList.Neutronium_Ingot.copy(), 8),
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 4),
                setStackSize(GTItemList.Electric_Motor_UHV.copy(), 4),

                setStackSize(GTItemList.Electric_Pump_UHV.copy(), 4),
                setStackSize(IngotList.Neutronium_Ingot.copy(), 32),
                setStackSize(GTItemList.Sensor_UHV.copy(), 3),
                setStackSize(GTItemList.Field_Generator_UHV.copy(), 3),

                setStackSize(IngotList.Neutronium_Ingot.copy(), 1))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * 9),
                setStackSize(IngotList.Neutronium_Ingot.copy(), 4))
            .itemOutputs(setStackSize(MultiMachineControllerList.Infinite_Fluid_Drilling_Rig, 1))
            .eut(RECIPE_UHV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Integrated Ore Factory"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#41")
            .itemInputsUnsafe(
                setStackSize(GTBlockList.Machine_Hull_UHV.copy(), 1),
                setStackSize(GTItemList.Electric_Motor_UHV.copy(), 32),
                setStackSize(GTItemList.Electric_Piston_UHV.copy(), 8),
                setStackSize(GTItemList.Electric_Pump_UHV.copy(), 16),

                setStackSize(GTItemList.Conveyor_Module_UHV.copy(), 8),
                setStackSize(GTItemList.Robot_Arm_UHV.copy(), 8),
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 4),
                setStackSize(WireList.Naquadah_Alloy_Wire_1x.copy(), 64 * 2),

                setStackSize(PipeList.PBI_Fluid_Pipe.copy(), 64),
                setStackSize(GTItemList.Tungsten_Grinding_Head.copy(), 64),
                setStackSize(IngotList.Stainless_Steel_Ingot.copy(), 64),
                setStackSize(IngotList.Chrome_Ingot.copy(), 64 + 16))
            .fluidInputs(
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 20),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 10))
            .itemOutputs(setStackSize(MultiMachineControllerList.Integrated_Ore_Factory, 1))
            .eut(RECIPE_UV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "IsaMill Grinding Machine"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#42")
            .itemInputsUnsafe(
                setStackSize(MultiMachineCasingList.IsaMill_Exterior_Casing.copy(), 4),
                setStackSize(MultiMachineCasingList.IsaMill_Gearbox.copy(), 4),
                setStackSize(GTItemList.Tungsten_Grinding_Head.copy(), 16),
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 16),

                setStackSize(IngotList.Inconel_625_Ingot.copy(), 32),
                setStackSize(IngotList.Inconel_625_Ingot.copy(), 32),
                setStackSize(IngotList.Zeron_100_Ingot.copy(), 32),
                setStackSize(IngotList.Zeron_100_Ingot.copy(), 8))
            .fluidInputs(
                setStackSize(IngotList.Zeron_100_Ingot.copy(), 16),
                setStackSize(IngotList.Lafium_Compound_Ingot.copy(), 32),
                setStackSize(IngotList.Trinium_Naquadah_Carbonite_Ingot.copy(), 32))
            .itemOutputs(setStackSize(MultiMachineControllerList.IsaMill_Grinding_Machine, 1))
            .eut(RECIPE_LuV)
            .duration(600 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Large Hadron Collider"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#43")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Research_Station.copy(), 8),
                setStackSize(HatchList.Neutron_Accelerator_UV.copy(), 8),
                setStackSize(GoodGeneratorList.Compact_Fusion_Coil.copy(), 64),
                setStackSize(GoodGeneratorList.Advanced_Compact_Fusion_Coil.copy(), 32),

                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64),
                setStackSize(GTItemList.Field_Generator_UV.copy(), 64),
                setStackSize(GTItemList.Samarium_Electromagnet.copy(), 1),
                setStackSize(MultiMachineCasingList.Charged_Matter_Sensor_Casing.copy(), 8))
            .fluidInputs(
                setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 72),
                setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 72))
            .itemOutputs(setStackSize(MultiMachineControllerList.Large_Hadron_Collider, 1))
            .eut(RECIPE_UHV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Large Naquadah Reactor"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#44")
            .itemInputsUnsafe(
                setStackSize(IngotList.Adamantium_Ingot.copy(), 16),
                setStackSize(GoodGeneratorList.Radiation_Proof_Plate.copy(), 16),
                setStackSize(GTItemList.Field_Generator_ZPM.copy(), 2),
                setStackSize(GTItemList.Electric_Pump_ZPM.copy(), 8),

                getMaterialInput(OrePrefixes.circuit, Materials.UV, 4),
                setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64),
                setStackSize(PipeList.Huge_Naquadah_Fluid_Pipe.copy(), 4),
                setStackSize(IngotList.Prismatic_Naquadah_Ingot.copy(), 8),

                setStackSize(IngotList.Osmium_Ingot.copy(), 2))
            .fluidInputs(
                setStackSize(IngotList.Trinium_Ingot.copy(), 4),
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 32),
                requiredFluid(FluidList.Lubricant, 1000 * 8))
            .itemOutputs(setStackSize(MultiMachineControllerList.Large_Naquadah_Reactor, 1))
            .eut(RECIPE_LuV)
            .duration(600 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Matter Manipulator Quantum Uplink"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#45")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Data_Bank.copy(), 1),
                setStackSize(Appliedenergistics2List.ME_Controller.copy(), 4),
                setStackSize(Appliedenergistics2List.ME_Quantum_Ring.copy(), 8),
                setStackSize(Appliedenergistics2List.ME_Quantum_Link_Chamber.copy(), 1),

                setStackSize(Appliedenergistics2List.ME_IO_Port.copy(), 1),
                setStackSize(Appliedenergistics2List.Hyper_Acceleration_Card.copy(), 2),
                setStackSize(HatchList.Optical_Transmission_Connector.copy(), 1),
                setStackSize(GTBlockList.Optical_Fiber_Cable.copy(), 32),

                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 2))
            .fluidInputs(
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 64),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 32))
            .itemOutputs(setStackSize(MultiMachineControllerList.Matter_Manipulator_Quantum_Uplink, 1))
            .eut(RECIPE_UV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Mega Alloy Blast Smelter"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#46")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Alloy_Blast_Smelter.copy(), 64 * 4),
                setStackSize(GTItemList.Ultimate_Voltage_Coil.copy(), 16),
                setStackSize(GTItemList.Conveyor_Module_UV.copy(), 4),
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 8),
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 16),
                setStackSize(CircuitList.Piko_Power_IC_Chip.copy(), 16),

                setStackSize(IngotList.Pikyonium_64B_Ingot.copy(), 16),
                setStackSize(IngotList.Cinobite_A243_Ingot.copy(), 4))
            .fluidInputs(
                setStackSize(IngotList.Pikyonium_64B_Ingot.copy(), 8),
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 9),
                setStackSize(IngotList.Soldering_Alloy_Ingot.copy(), 10))
            .itemOutputs(setStackSize(MultiMachineControllerList.Mega_Alloy_Blast_Smelter, 1))
            .eut(RECIPE_UHV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Mega Chemical Reactor"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#47")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Large_Chemical_Reactor.copy(), 64),
                setStackSize(MultiMachineControllerList.ExxonMobil_Chemical_Plant.copy(), 4),
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 4),
                setStackSize(MultiMachineCasingList.Chemically_Inert_Machine_Casing.copy(), 8),

                setStackSize(GTItemList.Electric_Pump_LuV.copy(), 4),
                setStackSize(GTItemList.Fluid_Regulator_LuV.copy(), 4),
                setStackSize(MachineList.Chemical_Reactor_IV.copy(), 2),
                setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 32))
            .fluidInputs(
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 10),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 4),
                requiredFluid(FluidList.Lubricant, 1000 * 16))
            .itemOutputs(setStackSize(MultiMachineControllerList.Mega_Chemical_Reactor, 1))
            .eut(RECIPE_LuV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Mega Distillation Tower"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#48")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Distillation_Tower.copy(), 64),
                setStackSize(MultiMachineControllerList.Dangote_Distillus.copy(), 4),
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 4),
                setStackSize(MultiMachineCasingList.Naquadah_Reinforced_Distillation_Casing.copy(), 8),

                setStackSize(GTItemList.Electric_Pump_LuV.copy(), 4),
                setStackSize(GTItemList.Fluid_Regulator_LuV.copy(), 4),
                setStackSize(MachineList.Distillery_IV.copy(), 2),
                setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 32))
            .fluidInputs(
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 10),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 4),
                requiredFluid(FluidList.Lubricant, 1000 * 16))
            .itemOutputs(setStackSize(MultiMachineControllerList.Mega_Distillation_Tower, 1))
            .eut(RECIPE_LuV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Mega Oil Cracker"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#49")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Oil_Cracking_Unit.copy(), 64),
                setStackSize(MultiMachineControllerList.Large_Chemical_Reactor.copy(), 4),
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 4),
                setStackSize(MultiMachineCasingList.Naquadah_Reinforced_Distillation_Casing.copy(), 8),

                setStackSize(GTItemList.Steam_Valve_IV.copy(), 8),
                setStackSize(GTItemList.Steam_Regulator_IV.copy(), 8),
                setStackSize(MultiMachineCasingList.Naquadah_Coil_Block.copy(), 8),
                setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 32))
            .fluidInputs(
                requiredFluid(FluidList.Lubricant, 1000 * 16),
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 10),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 4))
            .itemOutputs(setStackSize(MultiMachineControllerList.Mega_Oil_Cracker, 1))
            .eut(RECIPE_LuV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Miniature Wormhole Generator"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#50")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Active_Transformer.copy(), 1),
                setStackSize(Appliedenergistics2List.Singularity.copy(), 4),
                setStackSize(GTItemList.Field_Generator_ZPM.copy(), 4),
                setStackSize(GTItemList.Emitter_ZPM.copy(), 4),

                setStackSize(MultiMachineCasingList.Fusion_Coil_Block.copy(), 4),
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 2),
                setStackSize(GTBlockList.Laser_Vacuum_Pipe.copy(), 64))
            .fluidInputs(
                setStackSize(IngotList.Neutronium_Ingot.copy(), 12),
                setStackSize(IngotList.Tritanium_Ingot.copy(), 12),
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 24),
                requiredFluid(FluidList.Super_Coolant, 1000 * 7))
            .itemOutputs(setStackSize(MultiMachineControllerList.Miniature_Wormhole_Generator, 1))
            .eut(RECIPE_ZPM)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Molecular Transformer"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#51")
            .itemInputsUnsafe(
                setStackSize(IngotList.HG_1223_Ingot.copy(), 32),
                setStackSize(GTItemList.Electric_Motor_IV.copy(), 16),
                setStackSize(BatteryList.Lapotronic_Energy_Orb_Empty.copy(), 16),
                setStackSize(CableList.Platinum_Cable_12x.copy(), 16),

                setStackSize(WireList.Nichrome_Wire_16x.copy(), 32),
                setStackSize(IngotList.Zeron_100_Ingot.copy(), 8),
                setStackSize(IngotList.Zirconium_Carbide_Ingot.copy(), 64),
                setStackSize(IngotList.Babbit_Alloy_Ingot.copy(), 64),

                setStackSize(IngotList.Grisium_Ingot.copy(), 32),
                getMaterialInput(OrePrefixes.circuit, Materials.EV, 64),
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 32),
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 16),

                setStackSize(GTItemList.Woods_Glass_Lens.copy(), 1))
            .fluidInputs(
                setStackSize(IngotList.Nitinol_60_Ingot.copy(), 18),
                setStackSize(IngotList.Incoloy_MA956_Ingot.copy(), 72),
                setStackSize(IngotList.Kanthal_Ingot.copy(), 4))
            .itemOutputs(setStackSize(MultiMachineControllerList.Molecular_Transformer, 1))
            .eut(RECIPE_LuV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Mothership Navigation Console"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#52")
            .itemInputsUnsafe(
                setStackSize(GTBlockList.Machine_Hull_UHV.copy(), 1),
                setStackSize(AmunRaList.Nanite_Control_Module.copy(), 32),
                setStackSize(MiscPlateList.Irradiant_Reinforced_Neutronium_Plate.copy(), 64),
                setStackSize(GalaxySpaceList.Rocket_Control_Computer_Tier_8.copy(), 4),

                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16),
                setStackSize(GTItemList.Sensor_UHV.copy(), 8),
                setStackSize(GTItemList.Emitter_UHV.copy(), 8))
            .fluidInputs(
                setStackSize(IngotList.Infinity_Ingot.copy(), 100),
                setStackSize(IngotList.Enriched_Naquadah_Alloy_Ingot.copy(), 64 * 4),
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64))
            .itemOutputs(setStackSize(MultiMachineControllerList.Mothership_Navigation_Console, 1))
            .eut(RECIPE_UEV)
            .duration(240 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Nano Forge"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#53")
            .itemInputsUnsafe(
                setStackSize(GTBlockList.Machine_Hull_UV.copy(), 16),
                setStackSize(GTItemList.Carbon_Nanites.copy(), 16),
                setStackSize(GTItemList.Field_Generator_ZPM.copy(), 16),
                setStackSize(GTItemList.Conveyor_Module_UV.copy(), 16),

                setStackSize(GTItemList.Electric_Motor_UV.copy(), 32),
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 16),
                setStackSize(WireList.Naquadah_Wire_1x.copy(), 64 * 4),
                setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 64 * 4))
            .fluidInputs(
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 32),
                setStackSize(IngotList.HSSS_Ingot.copy(), 32),
                setStackSize(IngotList.Osmiridium_Ingot.copy(), 16))
            .itemOutputs(setStackSize(MultiMachineControllerList.Nano_Forge, 1))
            .eut(RECIPE_ZPM)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Nanochip Assembly Complex"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#54")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Circuit_Assembly_Line.copy(), 64),
                setStackSize(MultiMachineControllerList.Quantum_Computer.copy(), 8),
                setStackSize(MultiMachineControllerList.Research_Station.copy(), 8),
                setStackSize(MultiMachineControllerList.Data_Bank.copy(), 8),

                setStackSize(MultiMachineCasingList.Nanochip_Mesh_Interface_Casing.copy(), 16),
                setStackSize(MultiMachineCasingList.Nanochip_Reinforcement_Casing.copy(), 16),
                setStackSize(MultiMachineCasingList.Nanochip_Computational_Matrix_Casing.copy(), 8),
                setStackSize(MultiMachineCasingList.Nanochip_Firewall_Projection_Casing.copy(), 4),

                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 8),
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16),
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 32),
                setStackSize(BatteryList.Ultimate_Battery_Empty.copy(), 1),

                setStackSize(GTItemList.Sensor_UEV.copy(), 4),
                setStackSize(GTItemList.Emitter_UEV.copy(), 4),
                setStackSize(OpenComputersList.Screen_Tier3.copy(), 1),
                setStackSize(OpenComputersList.Keyboard.copy(), 1))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64 * 4),
                requiredFluid(PlasmaList.Celestial_Tungsten_Plasma, 144 * 64),
                requiredFluid(PlasmaList.Americium_Plasma, 144 * 64),
                requiredFluid(PlasmaList.Astral_Titanium_Plasma, 144 * 64))
            .itemOutputs(setStackSize(MultiMachineControllerList.Nanochip_Assembly_Complex, 1))
            .eut(RECIPE_UIV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Naquadah Fuel Refinery"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#55")
            .itemInputsUnsafe(
                setStackSize(IngotList.Osmiridium_Ingot.copy(), 16),
                setStackSize(GoodGeneratorList.Advanced_Radiation_Proof_Plate.copy(), 64),
                setStackSize(GTItemList.Field_Generator_UV.copy(), 8),
                setStackSize(GTItemList.Electric_Pump_UHV.copy(), 2),

                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 4),
                setStackSize(PipeList.Huge_Mysterious_Crystal_Fluid_Pipe.copy(), 8),
                setStackSize(CircuitList.NPIC_Wafer.copy(), 16),
                setStackSize(GTItemList.Highly_Ultimate_Voltage_Coil.copy(), 64),

                setStackSize(GTItemList.Aer_Lens.copy(), 16),
                setStackSize(IngotList.Thulium_Ingot.copy(), 8))
            .fluidInputs(
                setStackSize(IngotList.Quantium_Ingot.copy(), 64),
                setStackSize(IngotList.Awakened_Draconium_Ingot.copy(), 32),
                setStackSize(IngotList.Extremely_Unstable_Naquadah_Ingot.copy(), 10),
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 100))
            .itemOutputs(setStackSize(MultiMachineControllerList.Naquadah_Fuel_Refinery, 1))
            .eut(RECIPE_UHV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "PCB Factory"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#56")
            .itemInputsUnsafe(
                setStackSize(IngotList.Neutronium_Ingot.copy(), 64),
                setStackSize(MachineList.Circuit_Assembler_ZPM.copy(), 4),
                getMaterialInput(OrePrefixes.circuit, Materials.LuV, 16),
                setStackSize(GTItemList.Robot_Arm_ZPM.copy(), 8))
            .fluidInputs(
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 36),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 18))
            .itemOutputs(setStackSize(MultiMachineControllerList.PCB_Factory, 1))
            .eut(RECIPE_UV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Pseudostable Black Hole Containment Field"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#57")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Hot_Isostatic_Pressurization_Unit.copy(), 1),
                setStackSize(MultiMachineControllerList.Neutronium_Compressor.copy(), 1),
                setStackSize(MultiMachineControllerList.Density2.copy(), 16),
                setStackSize(MachineList.Compressor_UIV.copy(), 8),

                setStackSize(MultiMachineControllerList.Electric_Implosion_Compressor.copy(), 4),
                setStackSize(GTItemList.Field_Generator_UEV.copy(), 4),
                setStackSize(BatteryList.Really_Ultimate_Battery_Empty.copy(), 2),
                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 4),

                setStackSize(GTPPList.Quantum_Anomaly.copy(), 64),
                setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 8),
                setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 + 16),
                setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 32),

                setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 16),
                setStackSize(IngotList.Naquadria_Ingot.copy(), 64 * 16),
                setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 64 * 8),
                setStackSize(IngotList.Kevlar_Ingot.copy(), 64 * 4))
            .fluidInputs(
                setStackSize(IngotList.SpaceTime_Ingot.copy(), 10),
                requiredFluid(GasList.Oganesson, 1000 * 64 * 4),
                setStackSize(IngotList.Superconductor_Base_UIV_Ingot.copy(), 300),
                setStackSize(IngotList.Infinity_Ingot.copy(), 100))
            .itemOutputs(setStackSize(MultiMachineControllerList.Pseudostable_Black_Hole_Containment_Field, 1))
            .eut(RECIPE_UIV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Quantum Computer"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#58")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Static_Network_Switch_With_QoS.copy(), 1),
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 2),
                setStackSize(GTItemList.Data_Orb.copy(), 1),
                setStackSize(GTItemList.Computer_Monitor_Cover.copy(), 1),

                setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 32),
                setStackSize(GTBlockList.Optical_Fiber_Cable.copy(), 8))
            .fluidInputs(
                requiredFluid(FluidList.UU_Matter, 1000),
                setStackSize(IngotList.Iridium_Ingot.copy(), 9),
                requiredFluid(FluidList.IC2_Coolant, 1000 * 2),
                requiredFluid(GasList.Hydrogen, 1000))
            .itemOutputs(setStackSize(MultiMachineControllerList.Quantum_Computer, 1))
            .eut(RECIPE_ZPM)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Quantum Force Transformer"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#59")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Molecular_Transformer.copy(), 1),
                setStackSize(SingularityList.Eternal_Singularity.copy(), 1),
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 8),
                setStackSize(GTItemList.Electric_Pump_UEV.copy(), 4),

                setStackSize(GTItemList.Field_Generator_UEV.copy(), 4),
                setStackSize(GTPPList.Quantum_Anomaly.copy(), 1))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * 10),
                setStackSize(IngotList.Pikyonium_64B_Ingot.copy(), 32))
            .itemOutputs(setStackSize(MultiMachineControllerList.Quantum_Force_Transformer, 1))
            .eut(RECIPE_UIV)
            .duration(180 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Research Station"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#60")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Static_Network_Switch_With_QoS.copy(), 1),
                setStackSize(GTItemList.Sensor_ZPM.copy(), 8),
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 4),
                setStackSize(GTItemList.Field_Generator_ZPM.copy(), 1),

                setStackSize(GTItemList.Electric_Motor_ZPM.copy(), 2),
                setStackSize(CableList.Naquadah_Cable_2x.copy(), 4),
                setStackSize(IngotList.Naquadah_Ingot.copy(), 8),
                setStackSize(GTBlockList.Optical_Fiber_Cable.copy(), 16))
            .fluidInputs(
                requiredFluid(FluidList.UU_Matter, 1000),
                setStackSize(IngotList.Iridium_Ingot.copy(), 9),
                requiredFluid(FluidList.IC2_Coolant, 1000 * 2),
                setStackSize(IngotList.Osmium_Ingot.copy(), 9))
            .itemOutputs(setStackSize(MultiMachineControllerList.Research_Station, 1))
            .eut(RECIPE_UV)
            .duration(180 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Semi-Stable Antimatter Stabilization Sequencer"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#61")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Compact_Fusion_Computer_MKV.copy(), 1),
                setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 32),
                setStackSize(MultiMachineCasingList.Cosmic_Fabric_Manipulator.copy(), 16),
                setStackSize(GoodGeneratorList.Ultimate_Field_Restriction_Coil.copy(), 16),

                setStackSize(IngotList.Hypogen_Ingot.copy(), 8),
                setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 8),
                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 16),
                setStackSize(GTItemList.Electric_Pump_UIV.copy(), 16),

                setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 4),
                setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64 * 9))
            .fluidInputs(
                requiredFluid(FluidList.Protomatter, 1000 * 10),
                setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64),
                setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64),
                requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 10))
            .itemOutputs(setStackSize(MultiMachineControllerList.Semi_Stable_Antimatter_Stabilization_Sequencer, 1))
            .eut(RECIPE_UMV)
            .duration(360 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Shielded Lagrangian Annihilation Matrix"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#62")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Miniature_Wormhole_Generator.copy(), 1),
                setStackSize(HatchList.Laser_Source_Hatch1048576_UIV.copy(), 4),
                setStackSize(GoodGeneratorList.Protomatter_Activation_Coil.copy(), 16),
                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 16),

                setStackSize(GTItemList.Emitter_UIV.copy(), 32),
                setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 * 4),
                setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64 + 16),
                setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 16),

                setStackSize(IngotList.Hypogen_Ingot.copy(), 48))
            .fluidInputs(
                requiredFluid(FluidList.Semi_Stable_Antimatter, 1000),
                setStackSize(IngotList.Six_Phased_Copper_Ingot.copy(), 64),
                setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 64),
                setStackSize(IngotList.Superconductor_Base_UIV_Ingot.copy(), 64))
            .itemOutputs(setStackSize(MultiMachineControllerList.Shielded_Lagrangian_Annihilation_Matrix, 1))
            .eut(RECIPE_UMV)
            .duration(360 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // Space Elevator
        {
            // "Space Elevator"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#63")
                .itemInputsUnsafe(
                    setStackSize(OpenBlocksList.Elevator.copy(), 1),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 64 * 2),
                    setStackSize(GTItemList.Field_Generator_UV.copy(), 16),
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16),

                    setStackSize(MiscPlateList.Heavy_Duty_Plate_Tier_7.copy(), 32),
                    setStackSize(CircuitList.Piko_Power_IC_Chip.copy(), 64),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 8),
                    setStackSize(GTItemList.Electric_Motor_UV.copy(), 32),

                    setStackSize(GTNHIntergalacticList.Space_Elevator_Base_Casing.copy(), 8))
                .fluidInputs(
                    setStackSize(IngotList.Indalloy_140_Ingot.copy(), 40),
                    requiredFluid(FluidList.UU_Matter, 1000 * 16),
                    requiredFluid(FluidList.Lubricant, 1000 * 32),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 10))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Elevator, 1))
                .eut(RECIPE_UHV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Assembler Module MK-I"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#64")
                .itemInputsUnsafe(
                    setStackSize(GTNHIntergalacticList.Space_Elevator_Base_Casing.copy(), 1),
                    setStackSize(MachineList.Assembler_UV.copy(), 4),
                    setStackSize(MachineList.Circuit_Assembler_UV.copy(), 4),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 32),

                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 16),
                    setStackSize(GTItemList.Robot_Arm_UHV.copy(), 8),
                    setStackSize(GTItemList.Conveyor_Module_UHV.copy(), 16),
                    setStackSize(GoodGeneratorList.Hi_Computation_Station_MKIII.copy(), 32),

                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 16),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 16),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 4))
                .fluidInputs(
                    setStackSize(IngotList.Indalloy_140_Ingot.copy(), 9),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 9),
                    requiredFluid(FluidList.Lubricant, 1000 * 16))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Assembler_Module_MKI, 1))
                .eut(RECIPE_UEV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Assembler Module MK-II"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#65")
                .itemInputsUnsafe(
                    setStackSize(GTNHIntergalacticList.Space_Elevator_Base_Casing.copy(), 1),
                    setStackSize(MachineList.Assembler_UEV.copy(), 4),
                    setStackSize(MachineList.Circuit_Assembler_UEV.copy(), 4),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 32),

                    setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 16),
                    setStackSize(GTItemList.Robot_Arm_UIV.copy(), 8),
                    setStackSize(GTItemList.Conveyor_Module_UIV.copy(), 16),
                    setStackSize(GoodGeneratorList.Hi_Computation_Station_MKIV_Prototype.copy(), 32),

                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 16),
                    setStackSize(IngotList.Hypogen_Ingot.copy(), 16),
                    setStackSize(IngotList.Hypogen_Ingot.copy(), 4))
                .fluidInputs(
                    setStackSize(IngotList.Indalloy_140_Ingot.copy(), 9),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 9),
                    requiredFluid(FluidList.UU_Matter, 1000 * 16))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Assembler_Module_MKII, 1))
                .eut(RECIPE_UIV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Assembler Module MK-III"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#66")
                .itemInputsUnsafe(
                    setStackSize(GTNHIntergalacticList.Space_Elevator_Base_Casing.copy(), 1),
                    setStackSize(MachineList.Assembler_UMV.copy(), 4),
                    setStackSize(MachineList.Circuit_Assembler_UMV.copy(), 4),
                    setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 32),

                    setStackSize(IngotList.Magmatter_Ingot.copy(), 32),
                    setStackSize(IngotList.Magnetohydrodynamically_Constrained_Star_Matter_Ingot.copy(), 16),
                    setStackSize(IngotList.Magmatter_Ingot.copy(), 16),
                    setStackSize(GTItemList.Robot_Arm_UXV.copy(), 8),

                    setStackSize(GTItemList.Conveyor_Module_UXV.copy(), 16),
                    setStackSize(GoodGeneratorList.Hi_Computation_Station_MKV_Finaltype.copy(), 32),
                    getMaterialInput(OrePrefixes.circuit, Materials.UXV, 16),
                    setStackSize(IngotList.Universium_Ingot.copy(), 16),

                    setStackSize(IngotList.Universium_Ingot.copy(), 4))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 36),
                    setStackSize(IngotList.Black_Dwarf_Matter_Ingot.copy(), 9),
                    setStackSize(IngotList.White_Dwarf_Matter_Ingot.copy(), 9),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 9))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Assembler_Module_MKIII, 1))
                .eut(RECIPE_UXV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Mining Module MK-I"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#67")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineControllerList.Ore_Drilling_Plant_IV.copy(), 1),
                    setStackSize(GTItemList.Robot_Arm_UV.copy(), 8),
                    setStackSize(GTItemList.Field_Generator_UV.copy(), 4),
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 16),

                    setStackSize(GTItemList.Sensor_UV.copy(), 16),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 2),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 32))
                .fluidInputs(
                    setStackSize(IngotList.Indalloy_140_Ingot.copy(), 20),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 10),
                    requiredFluid(FluidList.Lubricant, 1000 * 8))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Mining_Module_MKI, 1))
                .eut(RECIPE_UHV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Mining Module MK-II"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#68")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineControllerList.Space_Mining_Module_MKI.copy(), 1),
                    setStackSize(GTItemList.Robot_Arm_UHV.copy(), 8),
                    setStackSize(GTItemList.Field_Generator_UHV.copy(), 4),
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16),

                    setStackSize(GTItemList.Sensor_UHV.copy(), 16),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 2),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 32))
                .fluidInputs(
                    setStackSize(IngotList.Indalloy_140_Ingot.copy(), 20),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 20),
                    requiredFluid(FluidList.Lubricant, 1000 * 16))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Mining_Module_MKII, 1))
                .eut(RECIPE_UEV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Mining Module MK-III"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#69")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineControllerList.Space_Mining_Module_MKII.copy(), 1),
                    setStackSize(GTItemList.Robot_Arm_UEV.copy(), 8),
                    setStackSize(GTItemList.Field_Generator_UEV.copy(), 4),
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 16),

                    setStackSize(GTItemList.Sensor_UEV.copy(), 16),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 2),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 32))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 20),
                    setStackSize(IngotList.Transcendent_Metal_Ingot.copy(), 10),
                    requiredFluid(FluidList.UU_Matter, 1000 * 2))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Mining_Module_MKIII, 1))
                .eut(RECIPE_UIV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Pumping Module MK-I"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#70")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineControllerList.Infinite_Fluid_Drilling_Rig.copy(), 1),
                    setStackSize(MultiMachineControllerList.Planetary_Gas_Siphon.copy(), 1),
                    setStackSize(TecTechList.Ender_Fluid_Link_Cover.copy(), 2),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 8),

                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 4),
                    setStackSize(GTItemList.Electric_Pump_UEV.copy(), 2),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 16),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 4))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 9),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 4))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Pumping_Module_MKI, 1))
                .eut(RECIPE_UEV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Pumping Module MK-II"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#71")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineControllerList.Infinite_Fluid_Drilling_Rig.copy(), 4),
                    setStackSize(MultiMachineControllerList.Planetary_Gas_Siphon.copy(), 4),
                    setStackSize(TecTechList.Ender_Fluid_Link_Cover.copy(), 8),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 8),

                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 4),
                    setStackSize(GTItemList.Electric_Pump_UIV.copy(), 8),
                    setStackSize(IngotList.SpaceTime_Ingot.copy(), 16),
                    setStackSize(IngotList.Metastable_Oganesson_Ingot.copy(), 8))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 16))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Pumping_Module_MKII, 1))
                .eut(RECIPE_UIV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Space Pumping Module MK-III"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#72")
                .itemInputsUnsafe(
                    setStackSize(MultiMachineControllerList.Infinite_Fluid_Drilling_Rig.copy(), 16),
                    setStackSize(MultiMachineControllerList.Planetary_Gas_Siphon.copy(), 16),
                    setStackSize(TecTechList.Ender_Fluid_Link_Cover.copy(), 32),
                    setStackSize(IngotList.Black_Dwarf_Matter_Ingot.copy(), 8),

                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 16),
                    setStackSize(GTItemList.Electric_Pump_UMV.copy(), 8),
                    setStackSize(IngotList.Black_Dwarf_Matter_Ingot.copy(), 16),
                    setStackSize(IngotList.White_Dwarf_Matter_Ingot.copy(), 8))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                    setStackSize(IngotList.Eternity_Ingot.copy(), 16))
                .itemOutputs(setStackSize(MultiMachineControllerList.Space_Pumping_Module_MKIII, 1))
                .eut(RECIPE_UMV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }

        // "Sparge Tower Controller"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#73")
            .itemInputsUnsafe(
                setStackSize(MultiMachineCasingList.Sparge_Tower_Exterior_Casing.copy(), 4),
                setStackSize(MultiMachineCasingList.Integral_Encasement_V.copy(), 4),
                setStackSize(MachineList.Distillery_IV.copy(), 1),
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 8),

                setStackSize(IngotList.HS188_A_Ingot.copy(), 32),
                setStackSize(IngotList.HS188_A_Ingot.copy(), 32),
                setStackSize(IngotList.Hastelloy_N_Ingot.copy(), 32),
                setStackSize(IngotList.Hastelloy_N_Ingot.copy(), 8),

                setStackSize(IngotList.Yttrium_Barium_Cuprate_Ingot.copy(), 32),
                setStackSize(IngotList.Platinum_Ingot.copy(), 16))
            .fluidInputs(
                setStackSize(IngotList.Incoloy_DS_Ingot.copy(), 16),
                setStackSize(IngotList.Tantalum_Carbide_Ingot.copy(), 32),
                setStackSize(IngotList.Titanium_Ingot.copy(), 32))
            .itemOutputs(setStackSize(MultiMachineControllerList.Sparge_Tower_Controller, 1))
            .eut(RECIPE_LuV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // Spinmatron-2737
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#74")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Industrial_Centrifuge.copy(), 64),
                setStackSize(MultiMachineControllerList.Large_Supercritical_Steam_Turbine.copy(), 4),
                setStackSize(HatchList.Rotor_Assembly.copy(), 4),
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 4),

                setStackSize(IngotList.Pikyonium_64B_Ingot.copy(), 20),
                setStackSize(IngotList.HeLiCoPtEr_Ingot.copy(), 20),
                setStackSize(IngotList.Arceus_Alloy_2B_Ingot.copy(), 20),
                setStackSize(IngotList.Netherite_Ingot.copy(), 20),

                setStackSize(GTItemList.Electric_Motor_ZPM.copy(), 4),
                setStackSize(GTItemList.Electric_Pump_ZPM.copy(), 4),
                setStackSize(IngotList.Pikyonium_64B_Ingot.copy(), 2),
                setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64))
            .fluidInputs(
                setStackSize(IngotList.MAR_Ce_M200_Steel_Ingot.copy(), 16),
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 10),
                requiredFluid(FluidList.Lubricant, 1000 * 4))
            .itemOutputs(setStackSize(MultiMachineControllerList.Spinmatron_2737, 1))
            .eut(RECIPE_ZPM)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Transcendent Plasma Mixer"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#75")
            .itemInputsUnsafe(
                setStackSize(HatchList.Laser_Target_Hatch262144_UEV.copy(), 4),
                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 32),
                setStackSize(GTItemList.Electric_Pump_UEV.copy(), 16),
                setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64),

                setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64),
                setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 64),
                setStackSize(IngotList.Proto_Halkonite_Steel_Ingot.copy(), 8),
                setStackSize(GTItemList.Energised_Tesseract.copy(), 32))
            .fluidInputs(
                requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Crude_Catalyst, 1000 * 64 * 32),
                requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Prosaic_Catalyst, 1000 * 64 * 32),
                requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Resplendent_Catalyst, 1000 * 64 * 32),
                requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Exotic_Catalyst, 1000 * 64 * 32))
            .itemOutputs(setStackSize(MultiMachineControllerList.Transcendent_Plasma_Mixer, 1))
            .eut(RECIPE_UIV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Uncertainty Resolution"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#76")
            .itemInputsUnsafe(
                setStackSize(MultiMachineCasingList.Advanced_Computer_Casing.copy(), 1),
                setStackSize(HatchList.Auto_Taping_Maintenance_Hatch.copy(), 1),
                setStackSize(GTItemList.Field_Generator_UIV.copy(), 1),
                setStackSize(GTPPList.Quantum_Anomaly.copy(), 4),

                getMaterialInput(OrePrefixes.circuit, Materials.UMV, 2),
                setStackSize(GTBlockList.Optical_Fiber_Cable.copy(), 64 * 2),
                setStackSize(GTItemList.Computer_Monitor_Cover.copy(), 1))
            .fluidInputs(
                setStackSize(IngotList.Iridium_Ingot.copy(), 100),
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * 18),
                requiredFluid(PlasmaList.Neptunium_Plasma, 1000 * 20),
                requiredFluid(PlasmaList.Fermium_Plasma, 1000 * 20))
            .itemOutputs(setStackSize(HatchList.Uncertainty_Resolution, 1))
            .eut(RECIPE_UIV)
            .duration(200 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Void Miner I"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#77")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Ore_Drilling_Plant_IV.copy(), 1),
                setStackSize(IngotList.Netherite_Ingot.copy(), 8),
                setStackSize(IngotList.Europium_Ingot.copy(), 3),
                setStackSize(GTItemList.Electric_Motor_LuV.copy(), 9),

                setStackSize(GTItemList.Sensor_LuV.copy(), 9),
                setStackSize(GTItemList.Field_Generator_LuV.copy(), 9),
                setStackSize(IngotList.Europium_Ingot.copy(), 4))
            .fluidInputs(
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 10),
                requiredFluid(GasList.Neon, 1000 * 20))
            .itemOutputs(setStackSize(MultiMachineControllerList.Void_Miner_I, 1))
            .eut(RECIPE_LuV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Void Miner II"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#78")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Void_Miner_I.copy(), 1),
                setStackSize(IngotList.Black_Plutonium_Ingot.copy(), 18),
                setStackSize(IngotList.Black_Plutonium_Ingot.copy(), 3),
                setStackSize(GTItemList.Electric_Motor_ZPM.copy(), 9),

                setStackSize(GTItemList.Sensor_ZPM.copy(), 9),
                setStackSize(GTItemList.Field_Generator_ZPM.copy(), 9),
                setStackSize(IngotList.Black_Plutonium_Ingot.copy(), 4))
            .fluidInputs(
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 10),
                requiredFluid(GasList.Krypton, 1000 * 20))
            .itemOutputs(setStackSize(MultiMachineControllerList.Void_Miner_II, 1))
            .eut(RECIPE_ZPM)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // "Void Miner III"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#79")
            .itemInputsUnsafe(
                setStackSize(MultiMachineControllerList.Void_Miner_II.copy(), 1),
                setStackSize(IngotList.Neutronium_Ingot.copy(), 18),
                setStackSize(IngotList.Neutronium_Ingot.copy(), 3),
                setStackSize(GTItemList.Electric_Motor_UV.copy(), 9),

                setStackSize(GTItemList.Sensor_UV.copy(), 9),
                setStackSize(GTItemList.Field_Generator_UV.copy(), 9),
                setStackSize(IngotList.Neutronium_Ingot.copy(), 4))
            .fluidInputs(
                setStackSize(IngotList.Indalloy_140_Ingot.copy(), 10),
                requiredFluid(GasList.Oganesson, 1000 * 20))
            .itemOutputs(setStackSize(MultiMachineControllerList.Void_Miner_III, 1))
            .eut(RECIPE_UV)
            .duration(120 * SECONDS)
            .addTo(AssemblyLineItemRecipe);

        // Water Machine
        {
            // "Water Purification Plant"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#80")
                .itemInputsUnsafe(
                    setStackSize(IngotList.Tungsten_Ingot.copy(), 8),
                    setStackSize(MultiMachineCasingList.Sterile_Water_Plant_Casing.copy(), 8),
                    setStackSize(MultiMachineCasingList.Reinforced_Sterile_Water_Plant_Casing.copy(), 8),
                    setStackSize(GTItemList.Electric_Motor_LuV.copy(), 2),

                    setStackSize(GTItemList.Robot_Arm_LuV.copy(), 1),
                    setStackSize(GTItemList.Electric_Pump_LuV.copy(), 4),
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 4),
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 2),

                    setStackSize(CableList.Niobium_Titanium_Cable_8x.copy(), 8))
                .fluidInputs(
                    setStackSize(IngotList.Indalloy_140_Ingot.copy(), 8),
                    requiredFluid(FluidList.Lubricant, 1000 * 16))
                .itemOutputs(setStackSize(MultiMachineControllerList.Water_Purification_Plant, 1))
                .eut(RECIPE_LuV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Clarifier Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#81")
                .itemInputsUnsafe(
                    setStackSize(GTItemList.Activated_Carbon_Filter_Mesh.copy(), 16),
                    setStackSize(MultiMachineCasingList.Reinforced_Sterile_Water_Plant_Casing.copy(), 8),
                    setStackSize(MultiMachineCasingList.Filter_Machine_Casing.copy(), 8),
                    setStackSize(HatchList.Energy_Hatch64_LuV.copy(), 1),

                    setStackSize(GTItemList.Electric_Motor_LuV.copy(), 4),
                    setStackSize(GTItemList.Electric_Pump_LuV.copy(), 4),
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 4),
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 2),

                    setStackSize(PipeList.Tungstensteel_Fluid_Pipe.copy(), 16))
                .fluidInputs(
                    setStackSize(IngotList.Osmium_Ingot.copy(), 8),
                    setStackSize(IngotList.Indalloy_140_Ingot.copy(), 8),
                    requiredFluid(FluidList.Lubricant, 1000 * 16))
                .itemOutputs(setStackSize(MultiMachineControllerList.Clarifier_Purification_Unit, 1))
                .eut(RECIPE_LuV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Ozonation Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#82")
                .itemInputsUnsafe(
                    setStackSize(IngotList.Tungstensteel_Ingot.copy(), 16),
                    setStackSize(MultiMachineCasingList.Inert_Filtration_Casing.copy(), 8),
                    setStackSize(MultiMachineCasingList.Filter_Machine_Casing.copy(), 8),
                    setStackSize(HatchList.Energy_Hatch64_LuV.copy(), 1),

                    setStackSize(IngotList.Hastelloy_C276_Ingot.copy(), 8),
                    setStackSize(IngotList.Hastelloy_C276_Ingot.copy(), 20),
                    setStackSize(IngotList.Hastelloy_X_Ingot.copy(), 20),
                    setStackSize(IngotList.Hastelloy_X_Ingot.copy(), 8),

                    setStackSize(GTItemList.Electric_Motor_LuV.copy(), 4),
                    setStackSize(GTItemList.Electric_Pump_LuV.copy(), 4),
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 8),
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 4),

                    setStackSize(PipeList.Tungstensteel_Fluid_Pipe.copy(), 32))
                .fluidInputs(
                    setStackSize(IngotList.Hastelloy_C276_Ingot.copy(), 8),
                    setStackSize(IngotList.Hastelloy_X_Ingot.copy(), 8),
                    setStackSize(IngotList.Indalloy_140_Ingot.copy(), 8),
                    requiredFluid(FluidList.Lubricant, 1000 * 16))
                .itemOutputs(setStackSize(MultiMachineControllerList.Clarifier_Purification_Unit, 1))
                .eut(RECIPE_LuV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Flocculation Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#83")
                .itemInputsUnsafe(
                    setStackSize(IngotList.Adamantium_Ingot.copy(), 16),
                    setStackSize(MultiMachineCasingList.Slick_Sterile_Flocculation_Casing.copy(), 8),
                    setStackSize(MultiMachineCasingList.Filter_Machine_Casing.copy(), 8),
                    setStackSize(HatchList.Energy_Hatch64_LuV.copy(), 1),

                    setStackSize(IngotList.Trinium_Ingot.copy(), 8),
                    setStackSize(IngotList.Trinium_Ingot.copy(), 20),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 20),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 8),

                    setStackSize(GTItemList.Electric_Motor_ZPM.copy(), 4),
                    setStackSize(GTItemList.Electric_Pump_ZPM.copy(), 4),
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 4),
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 2),

                    setStackSize(PipeList.Large_Naquadah_Fluid_Pipe.copy(), 16))
                .fluidInputs(
                    setStackSize(IngotList.Iridium_Ingot.copy(), 16),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 16),
                    setStackSize(IngotList.Indalloy_140_Ingot.copy(), 16),
                    requiredFluid(FluidList.Lubricant, 1000 * 32))
                .itemOutputs(setStackSize(MultiMachineControllerList.Flocculation_Purification_Unit, 1))
                .eut(RECIPE_ZPM)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "pH Neutralization Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#84")
                .itemInputsUnsafe(
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 16),
                    setStackSize(MultiMachineCasingList.Stabilized_Naquadah_Water_Plant_Casing.copy(), 8),
                    setStackSize(MultiMachineCasingList.Inert_Neutralization_Water_Plant_Casing.copy(), 8),
                    setStackSize(HatchList.Energy_Hatch64_ZPM.copy(), 1),

                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 8),
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 20),
                    setStackSize(IngotList.Hastelloy_C276_Ingot.copy(), 20),
                    setStackSize(IngotList.Hastelloy_C276_Ingot.copy(), 8),

                    setStackSize(GTItemList.Electric_Motor_ZPM.copy(), 4),
                    setStackSize(GTItemList.Electric_Pump_ZPM.copy(), 4),
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 8),
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 4),

                    setStackSize(PipeList.Large_Naquadah_Fluid_Pipe.copy(), 32))
                .fluidInputs(
                    setStackSize(IngotList.Naquadah_Alloy_Ingot.copy(), 16),
                    setStackSize(IngotList.Hastelloy_C276_Ingot.copy(), 16),
                    setStackSize(IngotList.Indalloy_140_Ingot.copy(), 16),
                    requiredFluid(FluidList.Lubricant, 1000 * 32))
                .itemOutputs(setStackSize(MultiMachineControllerList.pH_Neutralization_Purification_Unit, 1))
                .eut(RECIPE_ZPM)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Extreme Temperature Fluctuation Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#85")
                .itemInputsUnsafe(
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 16),
                    setStackSize(MultiMachineCasingList.Heat_Resistant_Trinium_Plated_Casing.copy(), 8),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 8),
                    setStackSize(HatchList.Energy_Hatch64_UV.copy(), 1),

                    setStackSize(IngotList.Neutronium_Ingot.copy(), 8),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 20),
                    setStackSize(IngotList.Netherite_Ingot.copy(), 20),
                    setStackSize(IngotList.Netherite_Ingot.copy(), 8),

                    setStackSize(GTItemList.Electric_Motor_UV.copy(), 4),
                    setStackSize(GTItemList.Electric_Pump_UV.copy(), 4),
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 16),
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 8),

                    setStackSize(PipeList.Large_Neutronium_Fluid_Pipe.copy(), 32))
                .fluidInputs(
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 32),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 32),
                    setStackSize(IngotList.Indalloy_140_Ingot.copy(), 32),
                    requiredFluid(FluidList.Lubricant, 1000 * 64))
                .itemOutputs(
                    setStackSize(MultiMachineControllerList.Extreme_Temperature_Fluctuation_Purification_Unit, 1))
                .eut(RECIPE_UV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "High Energy Laser Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#86")
                .itemInputsUnsafe(
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 16),
                    setStackSize(MultiMachineCasingList.Naquadria_Reinforced_Water_Plant_Casing.copy(), 8),
                    setStackSize(MultiMachineCasingList.High_Energy_Ultraviolet_Emitter_Casing.copy(), 8),
                    setStackSize(HatchList.Energy_Hatch64_UV.copy(), 1),

                    setStackSize(IngotList.Neutronium_Ingot.copy(), 8),
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 20),
                    setStackSize(IngotList.Draconium_Ingot.copy(), 20),
                    setStackSize(IngotList.Draconium_Ingot.copy(), 8),

                    setStackSize(GTItemList.Electric_Motor_UV.copy(), 4),
                    setStackSize(GTItemList.Electric_Pump_UV.copy(), 4),
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 8),
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 4),

                    setStackSize(PipeList.Large_Neutronium_Fluid_Pipe.copy(), 64))
                .fluidInputs(
                    setStackSize(IngotList.Neutronium_Ingot.copy(), 32),
                    setStackSize(IngotList.Naquadria_Ingot.copy(), 32),
                    setStackSize(IngotList.Indalloy_140_Ingot.copy(), 32),
                    requiredFluid(FluidList.Lubricant, 1000 * 64))
                .itemOutputs(setStackSize(MultiMachineControllerList.High_Energy_Laser_Purification_Unit, 1))
                .eut(RECIPE_UV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Residual Decontaminant Degasser Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#87")
                .itemInputsUnsafe(
                    setStackSize(IngotList.Infinity_Ingot.copy(), 16),
                    setStackSize(MultiMachineCasingList.Heat_Resistant_Trinium_Plated_Casing.copy(), 8),
                    setStackSize(MultiMachineCasingList.Computer_Casing.copy(), 8),
                    setStackSize(HatchList.Energy_Hatch64_UEV.copy(), 1),

                    setStackSize(IngotList.Infinity_Ingot.copy(), 8),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 20),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 20),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 8),

                    setStackSize(GTItemList.Electric_Motor_UEV.copy(), 4),
                    setStackSize(GTItemList.Electric_Pump_UEV.copy(), 4),
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 8),
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 4),

                    setStackSize(PipeList.Infinity_Fluid_Pipe.copy(), 32))
                .fluidInputs(
                    setStackSize(IngotList.Quantium_Ingot.copy(), 64),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                    requiredFluid(FluidList.Lubricant, 1000 * 128))
                .itemOutputs(
                    setStackSize(MultiMachineControllerList.Residual_Decontaminant_Degasser_Purification_Unit, 1))
                .eut(RECIPE_UEV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);

            // "Absolute Baryonic Perfection Purification Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_MachineRecipe_Item#88")
                .itemInputsUnsafe(
                    setStackSize(IngotList.Infinity_Ingot.copy(), 32),
                    setStackSize(MultiMachineCasingList.Quark_Exclusion_Casing.copy(), 8),
                    setStackSize(MultiMachineCasingList.Femtometer_Calibrated_Particle_Beam_Casing.copy(), 8),
                    setStackSize(HatchList.Energy_Hatch64_UEV.copy(), 1),

                    setStackSize(IngotList.Infinity_Ingot.copy(), 16),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 40),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 40),
                    setStackSize(IngotList.Cosmic_Neutronium_Ingot.copy(), 16),

                    setStackSize(GTItemList.Electric_Motor_UEV.copy(), 4),
                    setStackSize(GTItemList.Electric_Pump_UEV.copy(), 4),
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16),
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 8),

                    setStackSize(PipeList.Infinity_Fluid_Pipe.copy(), 64))
                .fluidInputs(
                    setStackSize(IngotList.Superconductor_Base_UHV_Ingot.copy(), 64),
                    setStackSize(IngotList.Infinity_Ingot.copy(), 64),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                    requiredFluid(FluidList.Lubricant, 1000 * 128))
                .itemOutputs(setStackSize(MultiMachineControllerList.Absolute_Baryonic_Perfection_Purification_Unit, 1))
                .eut(RECIPE_UIV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineItemRecipe);
        }
    }
}
