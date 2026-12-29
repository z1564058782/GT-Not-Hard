package Recipes.ChaosRecipes;

import static Recipes.ChaosRecipes.ChaosRecipeMap.CircuitAssemblerLineRecipes;
import static gregtech.api.enums.Mods.IndustrialCraft2;
import static gregtech.api.enums.TierEU.RECIPE_EV;
import static gregtech.api.enums.TierEU.RECIPE_HV;
import static gregtech.api.enums.TierEU.RECIPE_IV;
import static gregtech.api.enums.TierEU.RECIPE_LV;
import static gregtech.api.enums.TierEU.RECIPE_LuV;
import static gregtech.api.enums.TierEU.RECIPE_MV;
import static gregtech.api.enums.TierEU.RECIPE_UEV;
import static gregtech.api.enums.TierEU.RECIPE_UHV;
import static gregtech.api.enums.TierEU.RECIPE_UV;
import static gregtech.api.enums.TierEU.RECIPE_ZPM;
import static gregtech.api.util.GTModHandler.getModItem;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;
import static util.Utils.getMaterialInput;
import static util.Utils.setStackSize;

import EnumList.EnumFluidList.FluidList;
import EnumList.EnumFluidList.MoltenList;
import EnumList.EnumItemList.EnumGTList.CircuitList;
import EnumList.EnumItemList.EnumGTList.GTBlockList;
import EnumList.EnumItemList.EnumGTList.WireList;
import EnumList.EnumItemList.EnumMaterialList.BoltList;
import EnumList.EnumItemList.EnumMaterialList.FrameBoxList;
import EnumList.EnumItemList.EnumModList.BartWorksList;
import EnumList.EnumItemList.EnumModList.NewHorizonsCoreModList;
import gregtech.api.enums.GTValues;
import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.util.GTUtility;

public class ChaosCircuitAssemblerRecipes {

    public static void addChaosCircuitAssemblerRecipes() {
        // Integrated Logic Circuit - 集成逻辑电路
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Integrated_Logic_Circuit.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_SMD_Resistor.copy(), 2),
                setStackSize(BartWorksList.Wrap_of_SMD_Diode.copy(), 2),
                setStackSize(WireList.Copper_Wire_4x.copy(), 2),
                setStackSize(BoltList.Tin_Bolt.copy(), 32))
            .fluidInputs(GTUtility.copyAmount(72, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Integrated_Logic_Circuit.copy(), 16))
            .duration(120 * SECONDS)
            .eut(RECIPE_LV)
            .addTo(CircuitAssemblerLineRecipes);

        // Good Integrated Circuit - 不错的集成电路
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Good_Circuit_Board.copy(), 1),
                setStackSize(CircuitList.Integrated_Logic_Circuit.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Resistor.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Diode.copy(), 1),
                setStackSize(WireList.Gold_Wire_4x.copy(), 4),
                setStackSize(BoltList.Silver_Bolt.copy(), 64))
            .fluidInputs(GTUtility.copyAmount(72, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Good_Integrated_Circuit.copy(), 16))
            .duration(120 * SECONDS)
            .eut(RECIPE_LV)
            .addTo(CircuitAssemblerLineRecipes);

        // Good Integrated Circuit - 不错的集成电路
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Good_Circuit_Board.copy(), 1),
                setStackSize(CircuitList.Integrated_Logic_Circuit.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_SMD_Resistor.copy(), 4),
                setStackSize(BartWorksList.Wrap_of_SMD_Diode.copy(), 4),
                setStackSize(WireList.Gold_Wire_4x.copy(), 4),
                setStackSize(BoltList.Silver_Bolt.copy(), 64))
            .fluidInputs(GTUtility.copyAmount(72, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Good_Integrated_Circuit.copy(), 16))
            .duration(240 * SECONDS)
            .eut(RECIPE_LV)
            .addTo(CircuitAssemblerLineRecipes);

        // Good Electronic Circuit - 优质电子电路板
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Good_Circuit_Board.copy(), 1),
                getModItem(IndustrialCraft2.ID, "itemPartCircuit", 32L, 0),
                setStackSize(BartWorksList.Wrap_of_SMD_Diode.copy(), 2),
                setStackSize(WireList.Copper_Wire_16x.copy(), 2))
            .fluidInputs(GTUtility.copyAmount(72, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Good_Electronic_Circuit.copy(), 16))
            .duration(180 * SECONDS)
            .eut(RECIPE_LV)
            .addTo(CircuitAssemblerLineRecipes);

        // Integrated Processor - 集成处理器
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Better_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Central_Processing_Unit.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Resistor.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Capacitor.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Transistor.copy(), 1),
                setStackSize(WireList.Red_Alloy_Wire_4x.copy(), 4))
            .fluidInputs(GTUtility.copyAmount(72, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Integrated_Processor.copy(), 16))
            .duration(60 * SECONDS)
            .eut(RECIPE_MV)
            .addTo(CircuitAssemblerLineRecipes);

        // Microprocessor - 微型处理器
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Better_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Central_Processing_Unit.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_SMD_Resistor.copy(), 2),
                setStackSize(BartWorksList.Wrap_of_SMD_Capacitor.copy(), 2),
                setStackSize(BartWorksList.Wrap_of_SMD_Transistor.copy(), 2),
                setStackSize(WireList.Copper_Wire_4x.copy(), 2))
            .fluidInputs(GTUtility.copyAmount(72, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Microprocessor.copy(), 32))
            .duration(120 * SECONDS)
            .eut(RECIPE_MV)
            .addTo(CircuitAssemblerLineRecipes);

        // Integrated Processor - 集成处理器
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Better_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Central_Processing_Unit.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_SMD_Resistor.copy(), 4),
                setStackSize(BartWorksList.Wrap_of_SMD_Capacitor.copy(), 4),
                setStackSize(BartWorksList.Wrap_of_SMD_Transistor.copy(), 4),
                setStackSize(WireList.Red_Alloy_Wire_4x.copy(), 4))
            .fluidInputs(GTUtility.copyAmount(72, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Integrated_Processor.copy(), 16))
            .duration(120 * SECONDS)
            .eut(RECIPE_MV)
            .addTo(CircuitAssemblerLineRecipes);

        // Processor Assembly - 处理器集群
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Better_Circuit_Board.copy(), 1),
                setStackSize(CircuitList.Integrated_Processor.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Inductor.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Capacitor.copy(), 2),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 4),
                setStackSize(WireList.Red_Alloy_Wire_4x.copy(), 8))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Processor_Assembly.copy(), 16))
            .duration(120 * SECONDS)
            .eut(RECIPE_MV)
            .addTo(CircuitAssemblerLineRecipes);

        // NAND Chip Array - NAND芯片阵列
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Good_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Simple_SoC.copy(), 1),
                setStackSize(BoltList.Red_Alloy_Bolt.copy(), 16),
                setStackSize(WireList.Annealed_Copper_Wire_4x.copy(), 1))
            .fluidInputs(GTUtility.copyAmount(18, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.NAND_Chip_Array.copy(), 16))
            .duration(90 * SECONDS)
            .eut(RECIPE_MV)
            .addTo(CircuitAssemblerLineRecipes);

        // Workstation - 工作站
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Better_Circuit_Board.copy(), 1),
                setStackSize(CircuitList.Processor_Assembly.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Diode.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 8),
                setStackSize(WireList.Electrum_Wire_4x.copy(), 16),
                setStackSize(BoltList.Blue_Alloy_Bolt.copy(), 64))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Workstation.copy(), 16))
            .duration(120 * SECONDS)
            .eut(RECIPE_MV)
            .addTo(CircuitAssemblerLineRecipes);

        // NAND Chip Array - NAND芯片阵列
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Good_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Simple_SoC.copy(), 1),
                setStackSize(BoltList.Red_Alloy_Bolt.copy(), 16),
                setStackSize(WireList.Copper_Wire_4x.copy(), 1))
            .fluidInputs(GTUtility.copyAmount(18, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.NAND_Chip_Array.copy(), 16))
            .duration(180 * SECONDS)
            .eut(RECIPE_MV)
            .addTo(CircuitAssemblerLineRecipes);

        // Processor Assembly - 处理器集群
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Better_Circuit_Board.copy(), 1),
                setStackSize(CircuitList.Integrated_Processor.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_SMD_Inductor.copy(), 4),
                setStackSize(BartWorksList.Wrap_of_SMD_Capacitor.copy(), 8),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 4),
                setStackSize(WireList.Red_Alloy_Wire_4x.copy(), 8))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Processor_Assembly.copy(), 16))
            .duration(240 * SECONDS)
            .eut(RECIPE_MV)
            .addTo(CircuitAssemblerLineRecipes);

        // Workstation - 工作站
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Better_Circuit_Board.copy(), 1),
                setStackSize(CircuitList.Processor_Assembly.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_SMD_Diode.copy(), 4),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 8),
                setStackSize(WireList.Electrum_Wire_4x.copy(), 16),
                setStackSize(BoltList.Blue_Alloy_Bolt.copy(), 64))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Workstation.copy(), 16))
            .duration(240 * SECONDS)
            .eut(RECIPE_MV)
            .addTo(CircuitAssemblerLineRecipes);

        // NAND Chip Array - NAND芯片阵列
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Better_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Simple_SoC.copy(), 2),
                setStackSize(BoltList.Red_Alloy_Bolt.copy(), 16),
                setStackSize(WireList.Annealed_Copper_Wire_4x.copy(), 1))
            .fluidInputs(GTUtility.copyAmount(18, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.NAND_Chip_Array.copy(), 32))
            .duration(90 * SECONDS)
            .eut(RECIPE_HV)
            .addTo(CircuitAssemblerLineRecipes);

        // NAND Chip Array - NAND芯片阵列
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Better_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Simple_SoC.copy(), 2),
                setStackSize(BoltList.Red_Alloy_Bolt.copy(), 16),
                setStackSize(WireList.Copper_Wire_4x.copy(), 1))
            .fluidInputs(GTUtility.copyAmount(18, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.NAND_Chip_Array.copy(), 32))
            .duration(180 * SECONDS)
            .eut(RECIPE_HV)
            .addTo(CircuitAssemblerLineRecipes);

        // Mainframe - 处理器主机
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(FrameBoxList.Aluminium_Frame_Box.copy(), 32),
                setStackSize(CircuitList.Workstation.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Inductor.copy(), 3),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Capacitor.copy(), 4),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 16),
                setStackSize(WireList.Annealed_Copper_Wire_16x.copy(), 16))
            .fluidInputs(GTUtility.copyAmount(144 * 2, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Mainframe.copy(), 16))
            .duration(480 * SECONDS)
            .eut(RECIPE_HV)
            .addTo(CircuitAssemblerLineRecipes);

        // Mainframe - 处理器主机
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(FrameBoxList.Aluminium_Frame_Box.copy(), 32),
                setStackSize(CircuitList.Workstation.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_SMD_Inductor.copy(), 12),
                setStackSize(BartWorksList.Wrap_of_SMD_Capacitor.copy(), 24),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 16),
                setStackSize(WireList.Annealed_Copper_Wire_16x.copy(), 24))
            .fluidInputs(GTUtility.copyAmount(144 * 2, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Mainframe.copy(), 16))
            .duration(960 * SECONDS)
            .eut(RECIPE_HV)
            .addTo(CircuitAssemblerLineRecipes);

        // Microprocessor - 微型处理器
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Better_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_SoC.copy(), 1),
                setStackSize(WireList.Copper_Wire_4x.copy(), 2),
                setStackSize(BoltList.Copper_Bolt.copy(), 32))
            .fluidInputs(GTUtility.copyAmount(72, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Microprocessor.copy(), 32))
            .duration(30 * SECONDS)
            .eut(RECIPE_EV)
            .addTo(CircuitAssemblerLineRecipes);

        // Nano Processor
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Advanced_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Nanocomponent_Central_Processing_Unit.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Resistor.copy(), 2),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Capacitor.copy(), 2),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Transistor.copy(), 2),
                setStackSize(WireList.Electrum_Wire_4x.copy(), 8))
            .fluidInputs(GTUtility.copyAmount(72, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Nano_Processor.copy(), 16))
            .duration(60 * SECONDS)
            .eut(RECIPE_EV)
            .addTo(CircuitAssemblerLineRecipes);

        // Nano Processor
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Advanced_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Nanocomponent_Central_Processing_Unit.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_SMD_Resistor.copy(), 8),
                setStackSize(BartWorksList.Wrap_of_SMD_Capacitor.copy(), 8),
                setStackSize(BartWorksList.Wrap_of_SMD_Transistor.copy(), 8),
                setStackSize(WireList.Electrum_Wire_4x.copy(), 8))
            .fluidInputs(GTUtility.copyAmount(72, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Nano_Processor.copy(), 16))
            .duration(120 * SECONDS)
            .eut(RECIPE_EV)
            .addTo(CircuitAssemblerLineRecipes);

        // Nano Assembly
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Advanced_Circuit_Board.copy(), 1),
                setStackSize(CircuitList.Nano_Processor.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Inductor.copy(), 2),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Capacitor.copy(), 2),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 8),
                setStackSize(WireList.Electrum_Wire_4x.copy(), 16))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Nano_Assembly.copy(), 16))
            .duration(120 * SECONDS)
            .eut(RECIPE_EV)
            .addTo(CircuitAssemblerLineRecipes);

        // Nano Supercomputer
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Advanced_Circuit_Board.copy(), 1),
                setStackSize(CircuitList.Nano_Assembly.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Diode.copy(), 2),
                setStackSize(BartWorksList.Wrap_of_NOR_Memory_Chip.copy(), 4),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 16),
                setStackSize(WireList.Electrum_Wire_4x.copy(), 16))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Nano_Supercomputer.copy(), 16))
            .duration(120 * SECONDS)
            .eut(RECIPE_EV)
            .addTo(CircuitAssemblerLineRecipes);

        // Nano Assembly
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Advanced_Circuit_Board.copy(), 1),
                setStackSize(CircuitList.Nano_Processor.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_SMD_Inductor.copy(), 8),
                setStackSize(BartWorksList.Wrap_of_SMD_Capacitor.copy(), 8),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 8),
                setStackSize(WireList.Electrum_Wire_4x.copy(), 16))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Nano_Assembly.copy(), 16))
            .duration(240 * SECONDS)
            .eut(RECIPE_EV)
            .addTo(CircuitAssemblerLineRecipes);

        // Nano Supercomputer
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Advanced_Circuit_Board.copy(), 1),
                setStackSize(CircuitList.Nano_Assembly.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_SMD_Diode.copy(), 8),
                setStackSize(BartWorksList.Wrap_of_NOR_Memory_Chip.copy(), 4),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 16),
                setStackSize(WireList.Electrum_Wire_4x.copy(), 16))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Nano_Supercomputer.copy(), 16))
            .duration(240 * SECONDS)
            .eut(RECIPE_EV)
            .addTo(CircuitAssemblerLineRecipes);

        // NAND Chip Array - NAND芯片阵列
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Advanced_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Simple_SoC.copy(), 4),
                setStackSize(BoltList.Red_Alloy_Bolt.copy(), 16),
                setStackSize(WireList.Annealed_Copper_Wire_4x.copy(), 1))
            .fluidInputs(GTUtility.copyAmount(18, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.NAND_Chip_Array.copy(), 64))
            .duration(90 * SECONDS)
            .eut(RECIPE_EV)
            .addTo(CircuitAssemblerLineRecipes);

        // NAND Chip Array - NAND芯片阵列
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Advanced_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Simple_SoC.copy(), 4),
                setStackSize(BoltList.Red_Alloy_Bolt.copy(), 16),
                setStackSize(WireList.Copper_Wire_4x.copy(), 1))
            .fluidInputs(GTUtility.copyAmount(18, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.NAND_Chip_Array.copy(), 64))
            .duration(180 * SECONDS)
            .eut(RECIPE_EV)
            .addTo(CircuitAssemblerLineRecipes);

        // Nano Mainframe
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(FrameBoxList.Aluminium_Frame_Box.copy(), 32),
                setStackSize(CircuitList.Nano_Supercomputer.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Inductor.copy(), 4),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Capacitor.copy(), 8),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 16),
                setStackSize(WireList.Annealed_Copper_Wire_16x.copy(), 32))
            .fluidInputs(GTUtility.copyAmount(144 * 2, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Nano_Mainframe.copy(), 16))
            .duration(480 * SECONDS)
            .eut(RECIPE_EV)
            .addTo(CircuitAssemblerLineRecipes);

        // Nano Mainframe
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(FrameBoxList.Aluminium_Frame_Box.copy(), 32),
                setStackSize(CircuitList.Nano_Supercomputer.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_SMD_Inductor.copy(), 16),
                setStackSize(BartWorksList.Wrap_of_SMD_Capacitor.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 16),
                setStackSize(WireList.Annealed_Copper_Wire_16x.copy(), 32))
            .fluidInputs(GTUtility.copyAmount(144 * 2, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Nano_Mainframe.copy(), 16))
            .duration(960 * SECONDS)
            .eut(RECIPE_EV)
            .addTo(CircuitAssemblerLineRecipes);

        // Integrated Processor - 集成处理器
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Better_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_SoC.copy(), 1),
                setStackSize(WireList.Red_Alloy_Wire_4x.copy(), 4),
                setStackSize(BoltList.Annealed_Copper_Bolt.copy(), 64))
            .fluidInputs(GTUtility.copyAmount(72, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Integrated_Processor.copy(), 16))
            .duration(30 * SECONDS)
            .eut(RECIPE_IV)
            .addTo(CircuitAssemblerLineRecipes);

        // Quantum Processor
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_More_Advanced_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_QBit_Processing_Unit.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Nanocomponent_Central_Processing_Unit.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Capacitor.copy(), 3),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Transistor.copy(), 3),
                setStackSize(WireList.Platinum_Wire_4x.copy(), 16))
            .fluidInputs(GTUtility.copyAmount(72, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Quantum_Processor.copy(), 16))
            .duration(60 * SECONDS)
            .eut(RECIPE_IV)
            .addTo(CircuitAssemblerLineRecipes);

        // Quantum Processor
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_More_Advanced_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_QBit_Processing_Unit.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Nanocomponent_Central_Processing_Unit.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_SMD_Capacitor.copy(), 12),
                setStackSize(BartWorksList.Wrap_of_SMD_Transistor.copy(), 12),
                setStackSize(WireList.Platinum_Wire_4x.copy(), 16))
            .fluidInputs(GTUtility.copyAmount(72, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Quantum_Processor.copy(), 16))
            .duration(120 * SECONDS)
            .eut(RECIPE_IV)
            .addTo(CircuitAssemblerLineRecipes);

        // Quantum Assembly
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_More_Advanced_Circuit_Board.copy(), 1),
                setStackSize(CircuitList.Quantum_Processor.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Inductor.copy(), 3),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Capacitor.copy(), 4),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 4),
                setStackSize(WireList.Platinum_Wire_4x.copy(), 24))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Quantum_Assembly.copy(), 16))
            .duration(120 * SECONDS)
            .eut(RECIPE_IV)
            .addTo(CircuitAssemblerLineRecipes);

        // Quantum Supercomputer
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_More_Advanced_Circuit_Board.copy(), 1),
                setStackSize(CircuitList.Quantum_Assembly.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Diode.copy(), 2),
                setStackSize(BartWorksList.Wrap_of_NOR_Memory_Chip.copy(), 4),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 16),
                setStackSize(WireList.Platinum_Wire_4x.copy(), 48))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Quantum_Supercomputer.copy(), 16))
            .duration(120 * SECONDS)
            .eut(RECIPE_IV)
            .addTo(CircuitAssemblerLineRecipes);

        // Quantum Assembly
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_More_Advanced_Circuit_Board.copy(), 1),
                setStackSize(CircuitList.Quantum_Processor.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_SMD_Inductor.copy(), 12),
                setStackSize(BartWorksList.Wrap_of_SMD_Capacitor.copy(), 16),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 4),
                setStackSize(WireList.Platinum_Wire_4x.copy(), 24))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Quantum_Assembly.copy(), 16))
            .duration(240 * SECONDS)
            .eut(RECIPE_IV)
            .addTo(CircuitAssemblerLineRecipes);

        // Quantum Supercomputer
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_More_Advanced_Circuit_Board.copy(), 1),
                setStackSize(CircuitList.Quantum_Assembly.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_SMD_Diode.copy(), 8),
                setStackSize(BartWorksList.Wrap_of_NOR_Memory_Chip.copy(), 4),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 16),
                setStackSize(WireList.Platinum_Wire_4x.copy(), 48))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Quantum_Supercomputer.copy(), 16))
            .duration(240 * SECONDS)
            .eut(RECIPE_IV)
            .addTo(CircuitAssemblerLineRecipes);

        // Quantum Mainframe
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(FrameBoxList.Aluminium_Frame_Box.copy(), 32),
                setStackSize(CircuitList.Quantum_Supercomputer.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Inductor.copy(), 6),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Capacitor.copy(), 12),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 24),
                setStackSize(WireList.Annealed_Copper_Wire_16x.copy(), 48))
            .fluidInputs(GTUtility.copyAmount(144 * 2, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Quantum_Mainframe.copy(), 16))
            .duration(480 * SECONDS)
            .eut(RECIPE_IV)
            .addTo(CircuitAssemblerLineRecipes);

        // Quantum Mainframe
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(FrameBoxList.Aluminium_Frame_Box.copy(), 32),
                setStackSize(CircuitList.Quantum_Supercomputer.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_SMD_Inductor.copy(), 24),
                setStackSize(BartWorksList.Wrap_of_SMD_Capacitor.copy(), 48),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 24),
                setStackSize(WireList.Annealed_Copper_Wire_16x.copy(), 48))
            .fluidInputs(GTUtility.copyAmount(144 * 2, MoltenList.Molten_Soldering_Alloy))
            .itemOutputs(setStackSize(CircuitList.Quantum_Mainframe.copy(), 16))
            .duration(960 * SECONDS)
            .eut(RECIPE_IV)
            .addTo(CircuitAssemblerLineRecipes);

        // High Energy Flow Circuit - 高能量流电路
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Elite_Circuit_Board.copy(), 1),
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 32),
                setStackSize(BartWorksList.Wrap_of_Ultra_High_Power_IC.copy(), 4),
                setStackSize(BartWorksList.Wrap_of_QBit_Processing_Unit.copy(), 2),
                setStackSize(BartWorksList.Wrap_of_Nanocomponent_Central_Processing_Unit.copy(), 2),
                setStackSize(WireList.Superconductor_ZPM_Wire_16x.copy(), 64))
            .fluidInputs(GTUtility.copyAmount(144 * 2, MoltenList.Molten_Indalloy_140))
            .itemOutputs(setStackSize(NewHorizonsCoreModList.High_Energy_Flow_Circuit.copy(), 16))
            .duration(1440 * SECONDS)
            .eut(RECIPE_IV)
            .addTo(CircuitAssemblerLineRecipes);

        // Nano Processor
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Advanced_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_ASoC.copy(), 1),
                setStackSize(WireList.Electrum_Wire_4x.copy(), 8),
                setStackSize(BoltList.Platinum_Bolt.copy(), 64))
            .fluidInputs(GTUtility.copyAmount(72, MoltenList.Molten_Indalloy_140))
            .itemOutputs(setStackSize(CircuitList.Nano_Processor.copy(), 16))
            .duration(30 * SECONDS)
            .eut(RECIPE_LuV)
            .addTo(CircuitAssemblerLineRecipes);

        // Crystal Processor
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Elite_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Crystal_Processing_Unit.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Nanocomponent_Central_Processing_Unit.copy(), 2),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Capacitor.copy(), 6),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Transistor.copy(), 6),
                setStackSize(WireList.Niobium_Titanium_Wire_4x.copy(), 8))
            .fluidInputs(GTUtility.copyAmount(72, MoltenList.Molten_Indalloy_140))
            .itemOutputs(setStackSize(CircuitList.Crystal_Processor.copy(), 16))
            .duration(60 * SECONDS)
            .eut(RECIPE_LuV)
            .addTo(CircuitAssemblerLineRecipes);

        // Crystal Assembly
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Elite_Circuit_Board.copy(), 1),
                setStackSize(CircuitList.Crystal_Processor.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Inductor.copy(), 6),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Capacitor.copy(), 8),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 24),
                setStackSize(WireList.Niobium_Titanium_Wire_4x.copy(), 16))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Indalloy_140))
            .itemOutputs(setStackSize(CircuitList.Crystal_Assembly.copy(), 16))
            .duration(120 * SECONDS)
            .eut(RECIPE_LuV)
            .addTo(CircuitAssemblerLineRecipes);

        // Crystal Supercomputer
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Elite_Circuit_Board.copy(), 1),
                setStackSize(CircuitList.Crystal_Assembly.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 4),
                setStackSize(BartWorksList.Wrap_of_NOR_Memory_Chip.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_NAND_Memory_Chip.copy(), 64),
                setStackSize(WireList.Niobium_Titanium_Wire_4x.copy(), 32))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Indalloy_140))
            .itemOutputs(setStackSize(CircuitList.Crystal_Supercomputer.copy(), 16))
            .duration(240 * SECONDS)
            .eut(RECIPE_LuV)
            .addTo(CircuitAssemblerLineRecipes);

        // Crystal Mainframe
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(FrameBoxList.Aluminium_Frame_Box.copy(), 32),
                setStackSize(CircuitList.Crystal_Supercomputer.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Inductor.copy(), 8),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Capacitor.copy(), 16),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 32),
                setStackSize(WireList.Superconductor_LuV_Wire_16x.copy(), 16))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Indalloy_140))
            .itemOutputs(setStackSize(CircuitList.Crystal_Mainframe.copy(), 16))
            .duration(480 * SECONDS)
            .eut(RECIPE_LuV)
            .addTo(CircuitAssemblerLineRecipes);

        // Quantum Processor
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_More_Advanced_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_ASoC.copy(), 1),
                setStackSize(WireList.Platinum_Wire_4x.copy(), 16),
                setStackSize(BoltList.Niobium_Titanium_Bolt.copy(), 64))
            .fluidInputs(GTUtility.copyAmount(72, MoltenList.Molten_Indalloy_140))
            .itemOutputs(setStackSize(CircuitList.Quantum_Processor.copy(), 16))
            .duration(30 * SECONDS)
            .eut(RECIPE_ZPM)
            .addTo(CircuitAssemblerLineRecipes);

        // Wetware Processor
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Neuro_Processing_Unit.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Crystal_Processing_Unit.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Nanocomponent_Central_Processing_Unit.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Capacitor.copy(), 8),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Transistor.copy(), 8),
                setStackSize(WireList.Yttrium_Barium_Cuprate_Wire_4x.copy(), 8))
            .fluidInputs(GTUtility.copyAmount(72, MoltenList.Molten_Indalloy_140))
            .itemOutputs(setStackSize(CircuitList.Wetware_Processor.copy(), 16))
            .duration(120 * SECONDS)
            .eut(RECIPE_ZPM)
            .addTo(CircuitAssemblerLineRecipes);

        // Wetware Assembly
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Extreme_Wetware_Lifesupport_Circuit_Board.copy(), 1),
                setStackSize(CircuitList.Wetware_Processor.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Inductor.copy(), 8),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Capacitor.copy(), 12),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 24),
                setStackSize(WireList.Yttrium_Barium_Cuprate_Wire_4x.copy(), 16))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Indalloy_140))
            .itemOutputs(setStackSize(CircuitList.Wetware_Assembly.copy(), 16))
            .duration(180 * SECONDS)
            .eut(RECIPE_ZPM)
            .addTo(CircuitAssemblerLineRecipes);

        // Wetware Supercomputer
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Extreme_Wetware_Lifesupport_Circuit_Board.copy(), 2),
                setStackSize(CircuitList.Wetware_Assembly.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Diode.copy(), 8),
                setStackSize(BartWorksList.Wrap_of_NOR_Memory_Chip.copy(), 16),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 64),
                setStackSize(WireList.Yttrium_Barium_Cuprate_Wire_4x.copy(), 24))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Indalloy_140))
            .itemOutputs(setStackSize(CircuitList.Wetware_Supercomputer.copy(), 16))
            .duration(360 * SECONDS)
            .eut(RECIPE_ZPM)
            .addTo(CircuitAssemblerLineRecipes);

        // Wetware Processor
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Neuro_Processing_Unit.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Crystal_Processing_Unit.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Nanocomponent_Central_Processing_Unit.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Optical_SMD_Capacitor.copy(), 2),
                setStackSize(BartWorksList.Wrap_of_Optical_SMD_Transistor.copy(), 2))
            .fluidInputs(GTUtility.copyAmount(72, MoltenList.Molten_Indalloy_140))
            .itemOutputs(setStackSize(CircuitList.Wetware_Processor.copy(), 16))
            .duration(15 * SECONDS)
            .eut(RECIPE_UV)
            .addTo(CircuitAssemblerLineRecipes);

        // Wetware Assembly
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Extreme_Wetware_Lifesupport_Circuit_Board.copy(), 1),
                setStackSize(CircuitList.Wetware_Processor.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_Optical_SMD_Inductor.copy(), 2),
                setStackSize(BartWorksList.Wrap_of_Optical_SMD_Capacitor.copy(), 3),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 24),
                setStackSize(WireList.Yttrium_Barium_Cuprate_Wire_4x.copy(), 16))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Indalloy_140))
            .itemOutputs(setStackSize(CircuitList.Wetware_Assembly.copy(), 16))
            .duration(22 * SECONDS)
            .eut(RECIPE_UV)
            .addTo(CircuitAssemblerLineRecipes);

        // Crystal Processor
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Elite_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Crystal_SoC.copy(), 1),
                setStackSize(WireList.Niobium_Titanium_Wire_4x.copy(), 8),
                setStackSize(BoltList.Yttrium_Barium_Cuprate_Bolt.copy(), 64))
            .fluidInputs(GTUtility.copyAmount(72, MoltenList.Molten_Indalloy_140))
            .itemOutputs(setStackSize(CircuitList.Crystal_Processor.copy(), 16))
            .duration(30 * SECONDS)
            .eut(RECIPE_UV)
            .addTo(CircuitAssemblerLineRecipes);

        // Wetware Supercomputer
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Extreme_Wetware_Lifesupport_Circuit_Board.copy(), 2),
                setStackSize(CircuitList.Wetware_Assembly.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_Optical_SMD_Diode.copy(), 2),
                setStackSize(BartWorksList.Wrap_of_NOR_Memory_Chip.copy(), 16),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 64),
                setStackSize(WireList.Yttrium_Barium_Cuprate_Wire_4x.copy(), 24))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Indalloy_140))
            .itemOutputs(setStackSize(CircuitList.Wetware_Supercomputer.copy(), 16))
            .duration(45 * SECONDS)
            .eut(RECIPE_UV)
            .addTo(CircuitAssemblerLineRecipes);

        // Bioware Processor
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Bio_Processing_Unit.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Raw_Advanced_Crystal_Chip.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Nanocomponent_Central_Processing_Unit.copy(), 2),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Capacitor.copy(), 12),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Transistor.copy(), 12),
                setStackSize(WireList.Niobium_Titanium_Wire_4x.copy(), 16))
            .fluidInputs(GTUtility.copyAmount(72, MoltenList.Molten_Indalloy_140))
            .itemOutputs(setStackSize(CircuitList.Bioware_Processor.copy(), 16))
            .duration(180 * SECONDS)
            .eut(RECIPE_UV)
            .addTo(CircuitAssemblerLineRecipes);

        // Bioware Assembly
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Ultra_Bio_Mutated_Circuit_Board.copy(), 1),
                setStackSize(CircuitList.Bioware_Processor.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Inductor.copy(), 12),
                setStackSize(BartWorksList.Wrap_of_Advanced_SMD_Capacitor.copy(), 16),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 32),
                setStackSize(WireList.Niobium_Titanium_Wire_4x.copy(), 24))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Indalloy_140))
            .itemOutputs(setStackSize(CircuitList.Bioware_Assembly.copy(), 16))
            .duration(240 * SECONDS)
            .eut(RECIPE_UV)
            .addTo(CircuitAssemblerLineRecipes);

        // Bioware Processor
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Bio_Processing_Unit.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Raw_Advanced_Crystal_Chip.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Nanocomponent_Central_Processing_Unit.copy(), 2),
                setStackSize(BartWorksList.Wrap_of_Optical_SMD_Capacitor.copy(), 3),
                setStackSize(BartWorksList.Wrap_of_Optical_SMD_Transistor.copy(), 3),
                setStackSize(WireList.Niobium_Titanium_Wire_4x.copy(), 16))
            .fluidInputs(GTUtility.copyAmount(72, MoltenList.Molten_Indalloy_140))
            .itemOutputs(setStackSize(CircuitList.Bioware_Processor.copy(), 16))
            .duration(22 * SECONDS)
            .eut(RECIPE_UHV)
            .addTo(CircuitAssemblerLineRecipes);

        // Wetware Processor
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Extreme_Wetware_Lifesupport_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Living_Crystal_Chip.copy(), 1),
                setStackSize(WireList.Yttrium_Barium_Cuprate_Wire_4x.copy(), 8),
                setStackSize(BoltList.Cosmic_Neutronium_Bolt.copy(), 64))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Indalloy_140))
            .itemOutputs(setStackSize(CircuitList.Wetware_Processor.copy(), 16))
            .duration(30 * SECONDS)
            .eut(RECIPE_UHV)
            .addTo(CircuitAssemblerLineRecipes);

        // Bioware Assembly
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Ultra_Bio_Mutated_Circuit_Board.copy(), 1),
                setStackSize(CircuitList.Bioware_Processor.copy(), 32),
                setStackSize(BartWorksList.Wrap_of_Optical_SMD_Inductor.copy(), 3),
                setStackSize(BartWorksList.Wrap_of_Optical_SMD_Capacitor.copy(), 4),
                setStackSize(BartWorksList.Wrap_of_Random_Access_Memory_Chip.copy(), 32),
                setStackSize(WireList.Niobium_Titanium_Wire_4x.copy(), 24))
            .fluidInputs(GTUtility.copyAmount(144, MoltenList.Molten_Indalloy_140))
            .itemOutputs(setStackSize(CircuitList.Bioware_Assembly.copy(), 16))
            .duration(30 * SECONDS)
            .eut(RECIPE_UHV)
            .addTo(CircuitAssemblerLineRecipes);

        // Optical Processor - 光学处理器
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Optically_Perfected_CPU.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Optically_Compatible_Memory.copy(), 2),
                setStackSize(BartWorksList.Wrap_of_Optical_SMD_Capacitor.copy(), 16),
                setStackSize(BartWorksList.Wrap_of_Optical_SMD_Diode.copy(), 16),
                setStackSize(GTBlockList.Optical_Fiber_Cable.copy(), 64),
                setStackSize(BoltList.Enriched_Holmium_Bolt.copy(), 64))
            .fluidInputs(GTUtility.copyAmount(144 * 2, MoltenList.Molten_Indalloy_140))
            .itemOutputs(setStackSize(CircuitList.Optical_Processor.copy(), 4))
            .duration(240 * SECONDS)
            .eut(RECIPE_UHV)
            .addTo(CircuitAssemblerLineRecipes);

        // Bioware Processor
        GTValues.RA.stdBuilder()
            .itemInputs(
                setStackSize(BartWorksList.Wrap_of_Ultra_Bio_Mutated_Circuit_Board.copy(), 1),
                setStackSize(BartWorksList.Wrap_of_Living_Bio_Chip.copy(), 1),
                setStackSize(WireList.Niobium_Titanium_Wire_4x.copy(), 16),
                setStackSize(BoltList.Chromatic_Glass_Bolt.copy(), 64))
            .fluidInputs(GTUtility.copyAmount(144, FluidList.Mutated_Living_Solder))
            .itemOutputs(setStackSize(CircuitList.Bioware_Processor.copy(), 16))
            .duration(45 * SECONDS)
            .eut(RECIPE_UEV)
            .addTo(CircuitAssemblerLineRecipes);
    }
}
