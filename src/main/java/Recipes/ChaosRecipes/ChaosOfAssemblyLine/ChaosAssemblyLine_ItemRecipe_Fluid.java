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

public class ChaosAssemblyLine_ItemRecipe_Fluid {
    public static void addChaosAssemblyLine_ItemRecipe_Fluid() {
// "Advanced Radiation Proof Plate"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#1")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(GoodGeneratorList.Advanced_Radiation_Proof_Plate.copy(), 0))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Iridium, 144 * (64 * 2 + 16)),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 32)
            )
            .itemOutputs(setStackSize(GoodGeneratorList.Advanced_Radiation_Proof_Plate.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(50 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Astral Array Fabricator"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Normal#2")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(TecTechList.Astral_Array_Fabricator.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 4169),
                setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 3236),
                setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 64 * 60),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 50912),
                setStackSize(GTItemList.Eternity_Nanites.copy(), 16))
            .fluidInputs(
                requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * (64 * 8)),
                requiredFluid(MoltenList.Molten_Eternity, 144 * (64 * 114)),
                requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 287)),
                requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 7)),
                requiredFluid(MoltenList.Molten_Thulium, 144 * (64 * 174)))
            .itemOutputs(setStackSize(TecTechList.Astral_Array_Fabricator.copy(), 1))
            .eut(RECIPE_UXV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Carbon Nanites"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#3")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(GTItemList.Carbon_Nanites.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 * 3 + 32),
                setStackSize(CircuitList.Stemcells.copy(), 32))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 36)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * (64 + 32)),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 8 + 16)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 11 + 16)),
                requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 14 + 16))
            )
            .itemOutputs(setStackSize(GTItemList.Carbon_Nanites.copy(), 1))
            .eut(RECIPE_UV)
            .duration(50 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // Charge Pack
        {
            // "Containment Unit I"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#4")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Containment_Unit_I.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Lafium_Compound, 144 * 16),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * (64 * 4))
                )
                .itemOutputs(setStackSize(GTPPList.Containment_Unit_I.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Proton Cell Empty"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#5")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Proton_Cell_Empty.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Lafium_Compound, 144 * 32),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * (64 * 8)),
                    requiredFluid(MoltenList.Molten_Zeron_100, 144 * 48)
                )
                .itemOutputs(setStackSize(GTPPList.Proton_Cell_Empty.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Proton Cell"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#6")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(2),
                    setStackSize(GTPPList.Proton_Cell_Empty.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Lafium_Compound, 144 * 32),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * (64 * 8)),
                    requiredFluid(MoltenList.Molten_Zeron_100, 144 * 48)
                )
                .itemOutputs(setStackSize(GTPPList.Proton_Cell.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(240 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Charge Pack [LuV] Empty"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#7")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Charge_Pack_LuV_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 48))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Lafium_Compound, 144 * 64),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * (64 * 16)),
                    requiredFluid(MoltenList.Molten_Zeron_100, 144 * (64 + 48))
                )
                .itemOutputs(setStackSize(GTPPList.Charge_Pack_LuV_Empty.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(180 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Charge Pack [LuV]"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#8")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(2),
                    setStackSize(GTPPList.Charge_Pack_LuV_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 48))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Lafium_Compound, 144 * 64),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * (64 * 16)),
                    requiredFluid(MoltenList.Molten_Zeron_100, 144 * (64 + 48))
                )
                .itemOutputs(setStackSize(GTPPList.Charge_Pack_LuV.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(360 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Containment Unit II"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#9")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Containment_Unit_II.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Cinobite_A243, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 * 4)),
                    requiredFluid(MoltenList.Molten_Platinum, 144 * 64)
                )
                .itemOutputs(setStackSize(GTPPList.Containment_Unit_II.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Electron Cell Empty"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#10")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Electron_Cell_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Cinobite_A243, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 * 8)),
                    requiredFluid(MoltenList.Molten_Pikyonium_64B, 144 * 48),
                    requiredFluid(MoltenList.Molten_Platinum, 144 * 64),
                    requiredFluid(MoltenList.Molten_Trinium_Naquadah_Carbonite, 144 * 16)
                )
                .itemOutputs(setStackSize(GTPPList.Electron_Cell_Empty.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Electron Cell"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#11")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(2),
                    setStackSize(GTPPList.Electron_Cell_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Cinobite_A243, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 * 8)),
                    requiredFluid(MoltenList.Molten_Pikyonium_64B, 144 * 48),
                    requiredFluid(MoltenList.Molten_Platinum, 144 * 64),
                    requiredFluid(MoltenList.Molten_Trinium_Naquadah_Carbonite, 144 * 16)
                )
                .itemOutputs(setStackSize(GTPPList.Electron_Cell.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(240 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Charge Pack [ZPM] Empty"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#12")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Charge_Pack_ZPM_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Cinobite_A243, 144 * 64),
                    requiredFluid(MoltenList.Molten_Gallium, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 * 16)),
                    requiredFluid(MoltenList.Molten_Pikyonium_64B, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Platinum, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Trinium_Naquadah_Carbonite, 144 * 64)
                )
                .itemOutputs(setStackSize(GTPPList.Charge_Pack_ZPM_Empty.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(180 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Charge Pack [ZPM]"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#13")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(2),
                    setStackSize(GTPPList.Charge_Pack_ZPM_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Cinobite_A243, 144 * 64),
                    requiredFluid(MoltenList.Molten_Gallium, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 * 16)),
                    requiredFluid(MoltenList.Molten_Pikyonium_64B, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Platinum, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Trinium_Naquadah_Carbonite, 144 * 64)
                )
                .itemOutputs(setStackSize(GTPPList.Charge_Pack_ZPM.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(360 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Advanced Containment Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#14")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Advanced_Containment_Unit.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Titansteel, 144 * 16),
                    requiredFluid(MoltenList.Molten_Trinium_Naquadah_Carbonite, 144 * 16)
                )
                .itemOutputs(setStackSize(GTPPList.Advanced_Containment_Unit.copy(), 1))
                .eut(RECIPE_UV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Quark Entanglement Empty"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#15")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Quark_Entanglement_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Advanced_Nitinol, 144 * 48),
                    requiredFluid(MoltenList.Molten_Titansteel, 144 * 32),
                    requiredFluid(MoltenList.Molten_Trinium_Naquadah_Carbonite, 144 * 48)
                )
                .itemOutputs(setStackSize(GTPPList.Quark_Entanglement_Empty.copy(), 1))
                .eut(RECIPE_UV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Quark Entanglement"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#16")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(2),
                    setStackSize(GTPPList.Quark_Entanglement_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Advanced_Nitinol, 144 * 48),
                    requiredFluid(MoltenList.Molten_Titansteel, 144 * 32),
                    requiredFluid(MoltenList.Molten_Trinium_Naquadah_Carbonite, 144 * 48)
                )
                .itemOutputs(setStackSize(GTPPList.Quark_Entanglement.copy(), 1))
                .eut(RECIPE_UV)
                .duration(240 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Charge Pack [UV] Empty"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#17")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Charge_Pack_UV_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Advanced_Nitinol, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 48),
                    requiredFluid(MoltenList.Molten_Osmiridium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Titansteel, 144 * 64),
                    requiredFluid(MoltenList.Molten_Trinium_Naquadah_Carbonite, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * (64 * 3))
                )
                .itemOutputs(setStackSize(GTPPList.Charge_Pack_UV_Empty.copy(), 1))
                .eut(RECIPE_UV)
                .duration(180 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Charge Pack [UV]"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#18")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(2),
                    setStackSize(GTPPList.Charge_Pack_UV_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Advanced_Nitinol, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 48),
                    requiredFluid(MoltenList.Molten_Osmiridium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Titansteel, 144 * 64),
                    requiredFluid(MoltenList.Molten_Trinium_Naquadah_Carbonite, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * (64 * 3))
                )
                .itemOutputs(setStackSize(GTPPList.Charge_Pack_UV.copy(), 1))
                .eut(RECIPE_UV)
                .duration(360 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Exotic Containment Unit Empty"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#19")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Exotic_Containment_Unit_Empty.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 12))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * 64),
                    requiredFluid(MoltenList.Molten_Octiron, 144 * 16)
                )
                .itemOutputs(setStackSize(GTPPList.Exotic_Containment_Unit_Empty.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Exotic Containment Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#20")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(2),
                    setStackSize(GTPPList.Exotic_Containment_Unit_Empty.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 12))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * 64),
                    requiredFluid(MoltenList.Molten_Octiron, 144 * 16)
                )
                .itemOutputs(setStackSize(GTPPList.Exotic_Containment_Unit.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(240 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Graviton Anomaly"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#21")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Graviton_Anomaly.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 16),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 28))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Abyssal_Alloy, 144 * 48),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * 64),
                    requiredFluid(MoltenList.Molten_Octiron, 144 * 32)
                )
                .itemOutputs(setStackSize(GTPPList.Graviton_Anomaly.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Charge Pack [UHV] Empty"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#22")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Charge_Pack_UHV_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 56))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Abyssal_Alloy, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 4 + 16)),
                    requiredFluid(MoltenList.Molten_Octiron, 144 * 64)
                )
                .itemOutputs(setStackSize(GTPPList.Charge_Pack_UHV_Empty.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(180 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Charge Pack [UHV]"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#23")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(2),
                    setStackSize(GTPPList.Charge_Pack_UHV_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 56))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Abyssal_Alloy, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 4 + 16)),
                    requiredFluid(MoltenList.Molten_Octiron, 144 * 64)
                )
                .itemOutputs(setStackSize(GTPPList.Charge_Pack_UHV.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(360 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // Circuit
        {
            // "Bio Processing Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#24")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(CircuitList.Bio_Processing_Unit.copy(), 0),

                    // Item List
                    setStackSize(CircuitList.Biocells.copy(), 16),
                    setStackSize(GTItemList.Reinforced_Glass_Tube.copy(), 16))
                .itemOutputs(setStackSize(CircuitList.Bio_Processing_Unit.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Neuro Processing Unit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#25")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(CircuitList.Neuro_Processing_Unit.copy(), 0),

                    // Item List
                    setStackSize(CircuitList.Stemcells.copy(), 16),
                    setStackSize(GTItemList.Reinforced_Glass_Tube.copy(), 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Tungstensteel, 144 * 16)
                )
                .itemOutputs(setStackSize(CircuitList.Neuro_Processing_Unit.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Wetware Mainframe"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#26")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(CircuitList.Wetware_Mainframe.copy(), 0),

                    // Item List
                    setStackSize(CircuitList.Wetware_Supercomputer.copy(), 2),
                    setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64))
                .itemOutputs(setStackSize(CircuitList.Wetware_Mainframe.copy(), 1))
                .eut(RECIPE_UV)
                .duration(100 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Bioware SuperComputer"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#27")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(CircuitList.Bioware_Supercomputer.copy(), 0),

                    // Item List
                    setStackSize(CircuitList.Bioware_Assembly.copy(), 2))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                    requiredFluid(FluidList.Sterilized_Bio_Catalyst_Medium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * 16))
                .itemOutputs(setStackSize(CircuitList.Bioware_Supercomputer.copy(), 1))
                .eut(RECIPE_UV)
                .duration(200 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Bio Mainframe"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#28")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(CircuitList.Bioware_Mainframe.copy(), 0),

                    // Item List
                    setStackSize(CircuitList.Bioware_Supercomputer.copy(), 2),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 2))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                    requiredFluid(FluidList.Sterilized_Bio_Catalyst_Medium, 144 * 16))
                .itemOutputs(setStackSize(CircuitList.Bioware_Mainframe.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Optical Assembly"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#29")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(CircuitList.Optical_Assembly.copy(), 0),

                    // Item List
                    setStackSize(CircuitList.Optical_Processor.copy(), 2))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16))
                .itemOutputs(setStackSize(CircuitList.Optical_Assembly.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Optical Computer"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#30")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(CircuitList.Optical_Supercomputer.copy(), 0),

                    // Item List
                    setStackSize(CircuitList.Optical_Assembly.copy(), 2))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32))
                .itemOutputs(setStackSize(CircuitList.Optical_Supercomputer.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(200 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Optical Mainframe"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#31")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(CircuitList.Optical_Mainframe.copy(), 0),

                    // Item List
                    setStackSize(CircuitList.Optical_Supercomputer.copy(), 2),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 2))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * 48))
                .itemOutputs(setStackSize(CircuitList.Optical_Mainframe.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // Special Circuit
            {
                // "Nano Circuit"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#32")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Nano_Circuit.copy(), 0),

                        // Item List
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64))
                    .fluidInputs(
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 32))
                    .itemOutputs(setStackSize(NewHorizonsCoreModList.Nano_Circuit.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(400 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Pico Circuit"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#33")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Pico_Circuit.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 2))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 16)
                    )
                    .itemOutputs(setStackSize(NewHorizonsCoreModList.Pico_Circuit.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(500 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Quantum Circuit"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#34")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Quantum_Circuit.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 4))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 16)
                    )
                    .itemOutputs(setStackSize(NewHorizonsCoreModList.Quantum_Circuit.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(1000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }
        }

        // Drone
        {
            // "Drone (Level 2)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#35")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTItemList.Drone_Level_2.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 16),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Gallium, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Ledox, 144 * 64),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 48),
                    requiredFluid(MoltenList.Molten_Platinum, 144 * 16),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 16)
                )
                .itemOutputs(setStackSize(GTItemList.Drone_Level_2.copy(), 1))
                .eut(RECIPE_UV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Drone (Level 3)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#36")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTItemList.Drone_Level_3.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 14),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 48))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 36)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 2 + 16)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 7 + 48)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 53)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 95))
                )
                .itemOutputs(setStackSize(GTItemList.Drone_Level_3.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Drone Remote Interface"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#37")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTItemList.Drone_Remote_Interface.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 19),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 48))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 10)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 9 + 32)),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 36)),
                    requiredFluid(MoltenList.Molten_Indalloy_140, 144 * (64 * 15 + 48)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 18 + 16)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 9 + 48)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 53)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 114 + 48))
                )
                .itemOutputs(setStackSize(GTItemList.Drone_Remote_Interface.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Drone (Level 4)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#38")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTItemList.Drone_Level_4.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 9 + 16),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 2),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 16))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 * 24)),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 94)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 32)),
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 26)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 278 + 32)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 100 + 32)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 4 + 48)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 63)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 2)))
                .itemOutputs(setStackSize(GTItemList.Drone_Level_4.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // Dyson
        {
            // "Corona-Resistant Drone Case"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#39")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Corona_Resistant_Drone_Case.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 48),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 32),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 4))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 48),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 64),
                    requiredFluid(MoltenList.Molten_Europium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Indalloy_140, 144 * 32),
                    requiredFluid(MoltenList.Molten_Infinity_Catalyst, 144 * 64),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 32),
                    requiredFluid(MoltenList.Molten_Ledox, 144 * (64 * 4)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Mysterious_Crystal, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 64))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Corona_Resistant_Drone_Case.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(5 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Magnetically Shielded Femtocontroller"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#40")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Magnetically_Shielded_Femtocontroller.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 32),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 16))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 48),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 64),
                    requiredFluid(MoltenList.Molten_Infinity_Catalyst, 144 * 64),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 32))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Magnetically_Shielded_Femtocontroller.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(5 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Dyson Swarm Module"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#41")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Dyson_Swarm_Module.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 16),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 16))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                    requiredFluid(MoltenList.Molten_Enriched_Naquadah, 144 * 16),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 16),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 16))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Dyson_Swarm_Module.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(5 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // Electromagnet
        {
            // "Steel Electromagnet"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#42")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTItemList.Steel_Electromagnet.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 + 32),
                    setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 64 * 2))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Gallium, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 48)
                )
                .itemOutputs(setStackSize(GTItemList.Steel_Electromagnet.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Neodymium Electromagnet"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#43")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTItemList.Neodymium_Electromagnet.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 + 32),
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64 * 4))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 4 + 32)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Osmiridium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Trinium, 144 * (64 * 6))
                )
                .itemOutputs(setStackSize(GTItemList.Neodymium_Electromagnet.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Samarium Electromagnet"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#44")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTItemList.Samarium_Electromagnet.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 + 32),
                    setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64 * 8))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 7 + 32)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 2 + 48)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 8 + 32)),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 4 + 16))
                )
                .itemOutputs(setStackSize(GTItemList.Samarium_Electromagnet.copy(), 1))
                .eut(RECIPE_UV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Tengam Electromagnet"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#45")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTItemList.Tengam_Electromagnet.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 + 32),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 2 + 48)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 3 + 32)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 5 + 16))
                )
                .itemOutputs(setStackSize(GTItemList.Tengam_Electromagnet.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // "Empty Quark Release Catalyst Housing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#46")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(GTItemList.Empty_Quark_Release_Catalyst_Housing.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 48))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 2 + 32)),
                requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 32),
                requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 3)))
            .itemOutputs(setStackSize(GTItemList.Empty_Quark_Release_Catalyst_Housing.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // Energy Orb & Ultimate Battery
        {
            // "Engraved Lapotron Chip"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#47")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.HV, 64))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Vibrant_Alloy, 144 * 64)
                )
                .itemOutputs(setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64))
                .eut(RECIPE_HV)
                .duration(45 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Lapotronic Energy Orb Cluster"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#48")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(BatteryList.Lapotronic_Energy_Orb_Cluster_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 16),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16)
                )
                .itemOutputs(setStackSize(BatteryList.Lapotronic_Energy_Orb_Cluster_Empty.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Lapotronic Energy Orb Cluster"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#49")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(2),
                    setStackSize(BatteryList.Lapotronic_Energy_Orb_Cluster_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 16),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16)
                )
                .itemOutputs(setStackSize(BatteryList.Lapotronic_Energy_Orb_Cluster.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(100 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Energy Module"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#50")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(BatteryList.Energy_Module_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 2))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Gallium, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 48)
                )
                .itemOutputs(setStackSize(BatteryList.Energy_Module_Empty.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(100 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Energy Module"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#51")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(2),
                    setStackSize(BatteryList.Energy_Module_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 2))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Gallium, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 48)
                )
                .itemOutputs(setStackSize(BatteryList.Energy_Module.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(200 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Energy Cluster"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#52")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(BatteryList.Energy_Cluster_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 4))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 4 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 + 48)),
                    requiredFluid(MoltenList.Molten_Osmiridium, 144 * 32)
                )
                .itemOutputs(setStackSize(BatteryList.Energy_Cluster_Empty.copy(), 1))
                .eut(RECIPE_UV)
                .duration(100 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Energy Cluster"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#53")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(2),
                    setStackSize(BatteryList.Energy_Cluster_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 4))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 4 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 + 48)),
                    requiredFluid(MoltenList.Molten_Osmiridium, 144 * 32)
                )
                .itemOutputs(setStackSize(BatteryList.Energy_Cluster.copy(), 1))
                .eut(RECIPE_UV)
                .duration(200 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Ultimate Battery"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#54")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(BatteryList.Ultimate_Battery_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 + 48),
                    setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64 * 2),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 8))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 7 + 16)),
                    requiredFluid(MoltenList.Molten_Europium, 144 * 64),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 2 + 48)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 8 + 32)),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 3 + 16))
                )
                .itemOutputs(setStackSize(BatteryList.Ultimate_Battery_Empty.copy(), 1))
                .eut(RECIPE_UV)
                .duration(150 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Ultimate Battery"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#55")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(2),
                    setStackSize(BatteryList.Ultimate_Battery_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 + 48),
                    setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64 * 2),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 8))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 7 + 16)),
                    requiredFluid(MoltenList.Molten_Europium, 144 * 64),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 2 + 48)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 8 + 32)),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 3 + 16))
                )
                .itemOutputs(setStackSize(BatteryList.Ultimate_Battery.copy(), 1))
                .eut(RECIPE_UV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Really Ultimate Battery"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#56")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(BatteryList.Really_Ultimate_Battery_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 + 48),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 4),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 16))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 2 + 48)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 2 + 16)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 6)))
                .itemOutputs(setStackSize(BatteryList.Really_Ultimate_Battery_Empty.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(200 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Really Ultimate Battery"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#57")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(2),
                    setStackSize(BatteryList.Really_Ultimate_Battery_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 + 48),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 4),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 16))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 2 + 48)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 2 + 16)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 6)))
                .itemOutputs(setStackSize(BatteryList.Really_Ultimate_Battery.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(400 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Extremely Ultimate Battery"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#58")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(BatteryList.Extremely_Ultimate_Battery_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 + 48),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 8),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 32))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 64),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 8)),
                    requiredFluid(MoltenList.Molten_Infinity_Catalyst, 144 * (64 * 10)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 4 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 2)))
                .itemOutputs(setStackSize(BatteryList.Extremely_Ultimate_Battery_Empty.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(250 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Extremely Ultimate Battery"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#59")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(2),
                    setStackSize(BatteryList.Extremely_Ultimate_Battery_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 + 48),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 8),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 32))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 64),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 8)),
                    requiredFluid(MoltenList.Molten_Infinity_Catalyst, 144 * (64 * 10)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 4 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 2)))
                .itemOutputs(setStackSize(BatteryList.Extremely_Ultimate_Battery.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(500 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Insanely Ultimate Battery"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#60")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(BatteryList.Insanely_Ultimate_Battery_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 + 48),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 16),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 64))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 32),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 7)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Hypogen, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 64),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 10)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 4 + 16)))
                .itemOutputs(setStackSize(BatteryList.Insanely_Ultimate_Battery_Empty.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Insanely Ultimate Battery"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#61")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(2),
                    setStackSize(BatteryList.Insanely_Ultimate_Battery_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 + 48),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 16),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 64))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 32),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 7)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Hypogen, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 64),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 10)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 4 + 16)))
                .itemOutputs(setStackSize(BatteryList.Insanely_Ultimate_Battery.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(600 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Mega Ultimate Battery"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#62")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(BatteryList.Mega_Ultimate_Battery_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 + 48),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 128),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 128))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 4 + 16))
                )
                .itemOutputs(setStackSize(BatteryList.Mega_Ultimate_Battery_Empty.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(360 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Mega Ultimate Battery"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#63")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(2),
                    setStackSize(BatteryList.Mega_Ultimate_Battery_Empty.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 + 48),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 128),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 128))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 4 + 16))
                )
                .itemOutputs(setStackSize(BatteryList.Mega_Ultimate_Battery.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(720 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // Fluid Storage Core
        {
            // "Fluid Storage Core T3"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#64")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Storage_Core_T3.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Osmium, 144 * 64),
                    requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Tungstensteel, 144 * 16)
                )
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Storage_Core_T3.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Fluid Storage Core T4"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#65")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Storage_Core_T4.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * 64),
                    requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Titanium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Tungstensteel, 144 * (64 * 6 + 32))
                )
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Storage_Core_T4.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Fluid Storage Core T5"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#66")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Storage_Core_T5.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 * 2 + 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Gallium, 144 * (64 * 24)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Mysterious_Crystal, 144 * 32),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * 64),
                    requiredFluid(MoltenList.Molten_Osmium, 144 * 64),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * (64 * 3 + 16))
                )
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Storage_Core_T5.copy(), 1))
                .eut(RECIPE_UV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Fluid Storage Core T6"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#67")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Storage_Core_T6.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 4 + 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Awakened_Draconium, 144 * (64 * 2 + 16)),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 38 + 32)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 + 16)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 16)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 + 32))
                )
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Storage_Core_T6.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Fluid Storage Core T7"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#68")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Storage_Core_T7.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 5))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Awakened_Draconium, 144 * (64 * 2 + 16)),
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 2 + 16)),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 80)),
                    requiredFluid(MoltenList.Molten_Infinity_Catalyst, 144 * 48),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 + 8)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 3 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 37 + 16)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 6 + 48))
                )
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Storage_Core_T7.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Fluid Storage Core T8"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#69")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Storage_Core_T8.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 5))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 7)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 15 + 32))
                )
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Storage_Core_T8.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Fluid Storage Core T9"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#70")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Storage_Core_T9.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 48))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 54 + 48)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 16)
                )
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Storage_Core_T9.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Fluid Storage Core T10"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#71")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Storage_Core_T10.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 48))
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Storage_Core_T10.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // "Gravitation Engine"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#72")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(GTItemList.Gravitation_Engine.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.MV, 64),
                setStackSize(WireList.Superconductor_MV_Wire_1x.copy(), 64 * 6))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Aluminium, 144 * 64),
                requiredFluid(MoltenList.Molten_Tungstensteel, 144 * 16)
            )
            .itemOutputs(setStackSize(GTItemList.Gravitation_Engine.copy(), 1))
            .eut(RECIPE_HV)
            .duration(5 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // GT Part Items
        {
            // LuV
            {
                // "Electric Motor (LuV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#73")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Motor_LuV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Samarium, 144 * 16)
                    )
                    .itemOutputs(setStackSize(GTItemList.Electric_Motor_LuV.copy(), 1))
                    .eut(RECIPE_IV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Electric Pump (LuV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#74")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Pump_LuV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_HSS_S, 144 * 16),
                        requiredFluid(MoltenList.Molten_Samarium, 144 * 16)
                    )
                    .itemOutputs(setStackSize(GTItemList.Electric_Pump_LuV.copy(), 1))
                    .eut(RECIPE_IV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Conveyor Module (LuV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#75")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Conveyor_Module_LuV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_HSS_S, 144 * 16),
                        requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 16)
                    )
                    .itemOutputs(setStackSize(GTItemList.Conveyor_Module_LuV.copy(), 1))
                    .eut(RECIPE_IV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Electric Piston (LuV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#76")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Piston_LuV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_HSS_S, 144 * 16),
                        requiredFluid(MoltenList.Molten_Samarium, 144 * 16)
                    )
                    .itemOutputs(setStackSize(GTItemList.Electric_Piston_LuV.copy(), 1))
                    .eut(RECIPE_IV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Robot Arm (LuV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#77")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Robot_Arm_LuV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.EV, 32))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_HSS_S, 144 * 32),
                        requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 16)
                    )
                    .itemOutputs(setStackSize(GTItemList.Robot_Arm_LuV.copy(), 1))
                    .eut(RECIPE_IV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Field Generator (LuV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#78")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Field_Generator_LuV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.EV, 64 + 32))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Gallium, 144 * (64 * 3)),
                        requiredFluid(MoltenList.Molten_HSS_S, 144 * 32),
                        requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 32)
                    )
                    .itemOutputs(setStackSize(GTItemList.Field_Generator_LuV.copy(), 1))
                    .eut(RECIPE_IV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Emitter (LuV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#79")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Emitter_LuV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.EV, 48))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Gallium, 144 * 48),
                        requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 16)
                    )
                    .itemOutputs(setStackSize(GTItemList.Emitter_LuV.copy(), 1))
                    .eut(RECIPE_IV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Sensor (LuV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#80")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Sensor_LuV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.EV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Gallium, 144 * 48),
                        requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 16)
                    )
                    .itemOutputs(setStackSize(GTItemList.Sensor_LuV.copy(), 1))
                    .eut(RECIPE_IV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // ZPM
            {
                // "Electric Motor (ZPM)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#81")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Motor_ZPM.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Europium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16)
                    )
                    .itemOutputs(setStackSize(GTItemList.Electric_Motor_ZPM.copy(), 1))
                    .eut(RECIPE_LuV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Electric Pump (ZPM)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#82")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Pump_ZPM.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Europium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 32)
                    )
                    .itemOutputs(setStackSize(GTItemList.Electric_Pump_ZPM.copy(), 1))
                    .eut(RECIPE_LuV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Conveyor Module (ZPM)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#83")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Conveyor_Module_ZPM.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Europium, 144 * 48),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 32)
                    )
                    .itemOutputs(setStackSize(GTItemList.Conveyor_Module_ZPM.copy(), 1))
                    .eut(RECIPE_LuV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Electric Piston (ZPM)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#84")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Piston_ZPM.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Europium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 32)
                    )
                    .itemOutputs(setStackSize(GTItemList.Electric_Piston_ZPM.copy(), 1))
                    .eut(RECIPE_LuV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Robot Arm (ZPM)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#85")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Robot_Arm_ZPM.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.IV, 32))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Europium, 144 * 64),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 64)
                    )
                    .itemOutputs(setStackSize(GTItemList.Robot_Arm_ZPM.copy(), 1))
                    .eut(RECIPE_LuV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Field Generator (ZPM)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#86")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Field_Generator_ZPM.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 + 32))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 2)),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 48),
                        requiredFluid(MoltenList.Molten_Osmiridium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Trinium, 144 * (64 * 3))
                    )
                    .itemOutputs(setStackSize(GTItemList.Field_Generator_ZPM.copy(), 1))
                    .eut(RECIPE_LuV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Emitter (ZPM)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#87")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Emitter_ZPM.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.IV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Europium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16),
                        requiredFluid(MoltenList.Molten_Trinium, 144 * 48)
                    )
                    .itemOutputs(setStackSize(GTItemList.Emitter_ZPM.copy(), 1))
                    .eut(RECIPE_LuV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Sensor (ZPM)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#88")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Sensor_ZPM.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.IV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Europium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16),
                        requiredFluid(MoltenList.Molten_Trinium, 144 * 48)
                    )
                    .itemOutputs(setStackSize(GTItemList.Sensor_ZPM.copy(), 1))
                    .eut(RECIPE_LuV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // UV
            {
                // "Electric Motor (UV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#89")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Motor_UV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Americium, 144 * 48),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 16),
                        requiredFluid(MoltenList.Molten_Neutronium, 144 * 16)
                    )
                    .itemOutputs(setStackSize(GTItemList.Electric_Motor_UV.copy(), 1))
                    .eut(RECIPE_ZPM)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Electric Pump (UV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#90")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Pump_UV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Americium, 144 * 48),
                        requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 16),
                        requiredFluid(MoltenList.Molten_Neutronium, 144 * 32)
                    )
                    .itemOutputs(setStackSize(GTItemList.Electric_Pump_UV.copy(), 1))
                    .eut(RECIPE_ZPM)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Conveyor Module (UV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#91")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Conveyor_Module_UV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Americium, 144 * (64 + 32)),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 32),
                        requiredFluid(MoltenList.Molten_Neutronium, 144 * 32)
                    )
                    .itemOutputs(setStackSize(GTItemList.Conveyor_Module_UV.copy(), 1))
                    .eut(RECIPE_ZPM)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Electric Piston (UV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#92")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Piston_UV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Americium, 144 * 48),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 16),
                        requiredFluid(MoltenList.Molten_Neutronium, 144 * 32)
                    )
                    .itemOutputs(setStackSize(GTItemList.Electric_Piston_UV.copy(), 1))
                    .eut(RECIPE_ZPM)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Robot Arm (UV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#93")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Robot_Arm_UV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.LuV, 32))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 2 + 16)),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 32),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 48),
                        requiredFluid(MoltenList.Molten_Neutronium, 144 * 64)
                    )
                    .itemOutputs(setStackSize(GTItemList.Robot_Arm_UV.copy(), 1))
                    .eut(RECIPE_ZPM)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Field Generator (UV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#94")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Field_Generator_UV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 + 32))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 3 + 48)),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 + 32)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 4 + 16)),
                        requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 + 48))
                    )
                    .itemOutputs(setStackSize(GTItemList.Field_Generator_UV.copy(), 1))
                    .eut(RECIPE_ZPM)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Emitter (UV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#95")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Emitter_UV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.LuV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Americium, 144 * 48),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 64),
                        requiredFluid(MoltenList.Molten_Neutronium, 144 * 32)
                    )
                    .itemOutputs(setStackSize(GTItemList.Emitter_UV.copy(), 1))
                    .eut(RECIPE_ZPM)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Sensor (UV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#96")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Sensor_UV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.LuV, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Americium, 144 * 48),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 64),
                        requiredFluid(MoltenList.Molten_Neutronium, 144 * 32)
                    )
                    .itemOutputs(setStackSize(GTItemList.Sensor_UV.copy(), 1))
                    .eut(RECIPE_ZPM)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // UHV
            {
                // "Electric Motor (UHV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#97")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Motor_UHV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 16),
                        requiredFluid(MoltenList.Molten_Neutronium, 144 * 64)
                    )
                    .itemOutputs(setStackSize(GTItemList.Electric_Motor_UHV.copy(), 1))
                    .eut(RECIPE_UV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Electric Pump (UHV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#98")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Pump_UHV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 48),
                        requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 + 16))
                    )
                    .itemOutputs(setStackSize(GTItemList.Electric_Pump_UHV.copy(), 1))
                    .eut(RECIPE_UV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Conveyor Module (UHV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#99")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Conveyor_Module_UHV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Bedrockium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 64),
                        requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 2))
                    )
                    .itemOutputs(setStackSize(GTItemList.Conveyor_Module_UHV.copy(), 1))
                    .eut(RECIPE_UV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Electric Piston (UHV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#100")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Piston_UHV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 48),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 48),
                        requiredFluid(MoltenList.Molten_Neutronium, 144 * 64)
                    )
                    .itemOutputs(setStackSize(GTItemList.Electric_Piston_UHV.copy(), 1))
                    .eut(RECIPE_UV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Robot Arm (UHV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#101")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Robot_Arm_UHV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 32))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Bedrockium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 + 32)),
                        requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 + 32)),
                        requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 3))
                    )
                    .itemOutputs(setStackSize(GTItemList.Robot_Arm_UHV.copy(), 1))
                    .eut(RECIPE_UV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Field Generator (UHV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#102")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Field_Generator_UHV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 + 32))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 + 32)),
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 2 + 32)),
                        requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 6))
                    )
                    .itemOutputs(setStackSize(GTItemList.Field_Generator_UHV.copy(), 1))
                    .eut(RECIPE_UV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Emitter (UHV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#103")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Emitter_UHV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Bedrockium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 32),
                        requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 + 16))
                    )
                    .itemOutputs(setStackSize(GTItemList.Emitter_UHV.copy(), 1))
                    .eut(RECIPE_UV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Sensor (UHV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#104")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Sensor_UHV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Bedrockium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 32),
                        requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 + 16))
                    )
                    .itemOutputs(setStackSize(GTItemList.Sensor_UHV.copy(), 1))
                    .eut(RECIPE_UV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // UEV
            {
                // "Electric Motor (UEV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#105")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Motor_UEV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 64),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * 32))
                    .itemOutputs(setStackSize(GTItemList.Electric_Motor_UEV.copy(), 1))
                    .eut(RECIPE_UHV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Electric Pump (UEV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#106")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Pump_UEV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 64),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * 64))
                    .itemOutputs(setStackSize(GTItemList.Electric_Pump_UEV.copy(), 1))
                    .eut(RECIPE_UHV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Conveyor Module (UEV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#107")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Conveyor_Module_UEV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 48),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 2)),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * 64))
                    .itemOutputs(setStackSize(GTItemList.Conveyor_Module_UEV.copy(), 1))
                    .eut(RECIPE_UHV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Electric Piston (UEV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#108")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Piston_UEV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 64),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * 64))
                    .itemOutputs(setStackSize(GTItemList.Electric_Piston_UEV.copy(), 1))
                    .eut(RECIPE_UHV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Robot Arm (UEV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#109")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Robot_Arm_UEV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UV, 32))
                    .fluidInputs(
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 32)),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 32),
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 3)),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 2)))
                    .itemOutputs(setStackSize(GTItemList.Robot_Arm_UEV.copy(), 1))
                    .eut(RECIPE_UHV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Field Generator (UEV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#110")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Field_Generator_UEV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 + 32))
                    .fluidInputs(
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 2 + 32)),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 32),
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 4)),
                        requiredFluid(MoltenList.Molten_Infinity_Catalyst, 144 * (64 * 4)),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 2 + 16)))
                    .itemOutputs(setStackSize(GTItemList.Field_Generator_UEV.copy(), 1))
                    .eut(RECIPE_UHV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Emitter (UEV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#111")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Emitter_UEV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UV, 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 64),
                        requiredFluid(MoltenList.Molten_Infinity_Catalyst, 144 * 64),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * 32))
                    .itemOutputs(setStackSize(GTItemList.Emitter_UEV.copy(), 1))
                    .eut(RECIPE_UHV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Sensor (UEV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#112")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Sensor_UEV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UV, 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 64),
                        requiredFluid(MoltenList.Molten_Infinity_Catalyst, 144 * 64),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * 32))
                    .itemOutputs(setStackSize(GTItemList.Sensor_UEV.copy(), 1))
                    .eut(RECIPE_UHV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // UIV
            {
                // "Electric Motor (UIV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#113")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Motor_UIV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                        requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 64),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 32))
                    .itemOutputs(setStackSize(GTItemList.Electric_Motor_UIV.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Electric Pump (UIV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#114")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Pump_UIV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                        requiredFluid(MoltenList.Molten_Awakened_Draconium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 64),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 48))
                    .itemOutputs(setStackSize(GTItemList.Electric_Pump_UIV.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Conveyor Module (UIV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#115")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Conveyor_Module_UIV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 48),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 32),
                        requiredFluid(MoltenList.Molten_Celestial_Tungsten, 144 * 16),
                        requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 2)),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 64))
                    .itemOutputs(setStackSize(GTItemList.Conveyor_Module_UIV.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Electric Piston (UIV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#116")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Piston_UIV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                        requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 64),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 64))
                    .itemOutputs(setStackSize(GTItemList.Electric_Piston_UIV.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Robot Arm (UIV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#117")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Robot_Arm_UIV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UHV, 32))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 32)),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 48),
                        requiredFluid(MoltenList.Molten_Celestial_Tungsten, 144 * 16),
                        requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 3)),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 2)))
                    .itemOutputs(setStackSize(GTItemList.Robot_Arm_UIV.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Field Generator (UIV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#118")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Field_Generator_UIV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 + 32))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 2 + 32)),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 64),
                        requiredFluid(MoltenList.Molten_Celestial_Tungsten, 144 * 32),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * 32),
                        requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 5)),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 2)))
                    .itemOutputs(setStackSize(GTItemList.Field_Generator_UIV.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Emitter (UIV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#119")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Emitter_UIV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                        requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 64),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 32))
                    .itemOutputs(setStackSize(GTItemList.Emitter_UIV.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Sensor (UIV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#120")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Sensor_UIV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                        requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 64),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 32))
                    .itemOutputs(setStackSize(GTItemList.Sensor_UIV.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // UMV
            {
                // "Electric Motor (UMV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#121")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Motor_UMV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 32),
                        requiredFluid(MoltenList.Molten_Hypogen, 144 * 64),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 16))
                    .itemOutputs(setStackSize(GTItemList.Electric_Motor_UMV.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Electric Pump (UMV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#122")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Pump_UMV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 32),
                        requiredFluid(MoltenList.Molten_Hypogen, 144 * 64),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * 16),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 48))
                    .itemOutputs(setStackSize(GTItemList.Electric_Pump_UMV.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Conveyor Module (UMV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#123")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Conveyor_Module_UMV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 64),
                        requiredFluid(MoltenList.Molten_Hypogen, 144 * (64 * 2 + 16)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 64))
                    .itemOutputs(setStackSize(GTItemList.Conveyor_Module_UMV.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Electric Piston (UMV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#124")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Piston_UMV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 32),
                        requiredFluid(MoltenList.Molten_Hypogen, 144 * 64),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 64))
                    .itemOutputs(setStackSize(GTItemList.Electric_Piston_UMV.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Robot Arm (UMV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#125")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Robot_Arm_UMV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 32))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 32)),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 + 32)),
                        requiredFluid(MoltenList.Molten_Hypogen, 144 * (64 * 3 + 16)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 2)))
                    .itemOutputs(setStackSize(GTItemList.Robot_Arm_UMV.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Field Generator (UMV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#126")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Field_Generator_UMV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 3))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 2 + 32)),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 2)),
                        requiredFluid(MoltenList.Molten_Hypogen, 144 * (64 * 5 + 32)),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * 48),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 2)))
                    .itemOutputs(setStackSize(GTItemList.Field_Generator_UMV.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Emitter (UMV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#127")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Emitter_UMV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 32))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 32),
                        requiredFluid(MoltenList.Molten_Hypogen, 144 * 64),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 32))
                    .itemOutputs(setStackSize(GTItemList.Emitter_UMV.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Sensor (UMV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#128")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Sensor_UMV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 32))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 32),
                        requiredFluid(MoltenList.Molten_Hypogen, 144 * 64),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 32))
                    .itemOutputs(setStackSize(GTItemList.Sensor_UMV.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // UXV
            {
                // "Electric Motor (UXV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#129")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Motor_UXV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * 16),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * 48),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 16),
                        requiredFluid(MoltenList.Molten_Universium, 144 * 32)
                    )
                    .itemOutputs(setStackSize(GTItemList.Electric_Motor_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Electric Pump (UXV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#130")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Pump_UXV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 16),
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * 32),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * 64),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 32),
                        requiredFluid(MoltenList.Molten_Universium, 144 * 48)
                    )
                    .itemOutputs(setStackSize(GTItemList.Electric_Pump_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Conveyor Module (UXV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#131")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Conveyor_Module_UXV.copy(), 0),

                        // Item List
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * 32),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 + 32)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 32),
                        requiredFluid(MoltenList.Molten_Universium, 144 * (64 + 32))
                    )
                    .itemOutputs(setStackSize(GTItemList.Conveyor_Module_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Electric Piston (UXV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#132")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Electric_Piston_UXV.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * 32),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 32),
                        requiredFluid(MoltenList.Molten_Universium, 144 * 48)
                    )
                    .itemOutputs(setStackSize(GTItemList.Electric_Piston_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Robot Arm (UXV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#133")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Robot_Arm_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 32),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 16),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 32))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 3)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 2))
                    )
                    .itemOutputs(setStackSize(GTItemList.Robot_Arm_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Field Generator (UXV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#134")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Field_Generator_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 + 32),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 16),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 2 + 16)),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 5)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 4 + 16)),
                        requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 4 + 48))
                    )
                    .itemOutputs(setStackSize(GTItemList.Field_Generator_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Emitter (UXV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#135")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Emitter_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 16),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * 32),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * 64),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 64),
                        requiredFluid(MoltenList.Molten_Universium, 144 * 64)
                    )
                    .itemOutputs(setStackSize(GTItemList.Emitter_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Sensor (UXV)"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#136")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GTItemList.Sensor_UXV.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 16),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 16))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * 32),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * 64),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 64),
                        requiredFluid(MoltenList.Molten_Universium, 144 * 64)
                    )
                    .itemOutputs(setStackSize(GTItemList.Sensor_UXV.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }
        }

        // Heavy Duty Alloy Ingot
        {
            // "Heavy Duty Alloy Ingot T1"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#137")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(IngotList.Heavy_Duty_Alloy_Ingot_T1.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Aluminium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Steel_GregTech, 144 * 16)
                )
                .itemOutputs(setStackSize(IngotList.Heavy_Duty_Alloy_Ingot_T1.copy(), 1))
                .eut(RECIPE_HV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Heavy Duty Alloy Ingot T2"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#138")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(IngotList.Heavy_Duty_Alloy_Ingot_T2.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Meteoric_Iron, 144 * 16),
                    requiredFluid(MoltenList.Molten_Steel_GregTech, 144 * 16)
                )
                .itemOutputs(setStackSize(IngotList.Heavy_Duty_Alloy_Ingot_T2.copy(), 2))
                .eut(RECIPE_EV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Heavy Duty Alloy Ingot T3"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#139")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(IngotList.Heavy_Duty_Alloy_Ingot_T3.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Desh, 144 * 16),
                    requiredFluid(MoltenList.Molten_Meteoric_Iron, 144 * 16)
                )
                .itemOutputs(setStackSize(IngotList.Heavy_Duty_Alloy_Ingot_T3.copy(), 1))
                .eut(RECIPE_IV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Heavy Duty Alloy Ingot T4"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#140")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(NewHorizonsCoreModList.Heavy_Duty_Alloy_Ingot_T4.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Ledox, 144 * 16),
                    requiredFluid(MoltenList.Molten_Meteoric_Iron, 144 * 16)
                )
                .itemOutputs(setStackSize(NewHorizonsCoreModList.Heavy_Duty_Alloy_Ingot_T4.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Heavy Duty Alloy Ingot T5"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#141")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(NewHorizonsCoreModList.Heavy_Duty_Alloy_Ingot_T5.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Ledox, 144 * 16)
                )
                .itemOutputs(setStackSize(NewHorizonsCoreModList.Heavy_Duty_Alloy_Ingot_T5.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Heavy Duty Alloy Ingot T6"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#142")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(NewHorizonsCoreModList.Heavy_Duty_Alloy_Ingot_T6.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Ledox, 144 * 16)
                )
                .itemOutputs(setStackSize(NewHorizonsCoreModList.Heavy_Duty_Alloy_Ingot_T6.copy(), 1))
                .eut(RECIPE_UV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Heavy Duty Alloy Ingot T7"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#143")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(NewHorizonsCoreModList.Heavy_Duty_Alloy_Ingot_T7.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Ledox, 144 * 16),
                    requiredFluid(MoltenList.Molten_Mysterious_Crystal, 144 * 32)
                )
                .itemOutputs(setStackSize(NewHorizonsCoreModList.Heavy_Duty_Alloy_Ingot_T7.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Heavy Duty Alloy Ingot T8"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#144")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(NewHorizonsCoreModList.Heavy_Duty_Alloy_Ingot_T8.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * 16)
                )
                .itemOutputs(setStackSize(NewHorizonsCoreModList.Heavy_Duty_Alloy_Ingot_T8.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Lightweight Alloy Ingot"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#145")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(NewHorizonsCoreModList.Lightweight_Alloy_Ingot.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Kevlar, 144 * 16)
                )
                .itemOutputs(setStackSize(NewHorizonsCoreModList.Lightweight_Alloy_Ingot.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // Matter Manipulator
        {
            // "Matter Manipulator Power Core MKII"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#146")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MatterManipulatorList.Matter_Manipulator_Power_Core_MKII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 16),
                    setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 32),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16),
                    requiredFluid(MoltenList.Molten_Platinum, 144 * 16)
                )
                .itemOutputs(setStackSize(MatterManipulatorList.Matter_Manipulator_Power_Core_MKII.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Matter Manipulator Computer Core MKII"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#147")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MatterManipulatorList.Matter_Manipulator_Computer_Core_MKII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 16),
                    setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 64 * 2 + 16))
                .itemOutputs(setStackSize(MatterManipulatorList.Matter_Manipulator_Computer_Core_MKII.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Matter Manipulator Teleporter Core MKII"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#148")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MatterManipulatorList.Matter_Manipulator_Teleporter_Core_MKII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 + 32),
                    setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 64 * 3))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Gallium, 144 * (64 * 4 + 32)),
                    requiredFluid(MoltenList.Molten_Tungsten, 144 * 16),
                    requiredFluid(MoltenList.Molten_Tungstensteel, 144 * 32),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 32)
                )
                .itemOutputs(setStackSize(MatterManipulatorList.Matter_Manipulator_Teleporter_Core_MKII.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Matter Manipulator Lens Assembly MKII"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#149")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MatterManipulatorList.Matter_Manipulator_Lens_Assembly_MKII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 48))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Gallium, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 32)
                )
                .itemOutputs(setStackSize(MatterManipulatorList.Matter_Manipulator_Lens_Assembly_MKII.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Matter Manipulator Power Core MKIII"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#150")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MatterManipulatorList.Matter_Manipulator_Power_Core_MKIII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64),
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 48),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 2))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Gallium, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 48)
                )
                .itemOutputs(setStackSize(MatterManipulatorList.Matter_Manipulator_Power_Core_MKIII.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Matter Manipulator Computer Core MKIII"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#151")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MatterManipulatorList.Matter_Manipulator_Computer_Core_MKIII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 16),
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64))
                .itemOutputs(setStackSize(MatterManipulatorList.Matter_Manipulator_Computer_Core_MKIII.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Matter Manipulator Teleporter Core MKIII"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#152")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MatterManipulatorList.Matter_Manipulator_Teleporter_Core_MKIII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 2),
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64 * 6))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 2 + 48)),
                    requiredFluid(MoltenList.Molten_Mysterious_Crystal, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 64),
                    requiredFluid(MoltenList.Molten_Osmiridium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Trinium, 144 * (64 * 4 + 32)),
                    requiredFluid(MoltenList.Molten_Tungsten, 144 * 48),
                    requiredFluid(MoltenList.Molten_Tungstensteel, 144 * (64 * 2))
                )
                .itemOutputs(setStackSize(MatterManipulatorList.Matter_Manipulator_Teleporter_Core_MKIII.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Matter Manipulator Lens Assembly MKIII"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#153")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MatterManipulatorList.Matter_Manipulator_Lens_Assembly_MKIII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 48))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 + 48)),
                    requiredFluid(MoltenList.Molten_Osmiridium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Trinium, 144 * (64 * 3))
                )
                .itemOutputs(setStackSize(MatterManipulatorList.Matter_Manipulator_Lens_Assembly_MKIII.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Matter Manipulator Quantum Downlink"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#154")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MatterManipulatorList.Matter_Manipulator_Quantum_Downlink.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 2 + 16)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 + 16)),
                    requiredFluid(MoltenList.Molten_Titanium, 144 * 64)
                )
                .itemOutputs(setStackSize(MatterManipulatorList.Matter_Manipulator_Quantum_Downlink.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Energy Tunnel Manipulator Upgrade"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#155")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MatterManipulatorList.Energy_Tunnel_Manipulator_Upgrade.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 32)
                )
                .itemOutputs(setStackSize(MatterManipulatorList.Energy_Tunnel_Manipulator_Upgrade.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(10 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // Mining Drone
        {
            // "Mining Drone MK-IV (EV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#156")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Mining_Drone_MKIV_EV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.HV, 64 * 2))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Desh, 144 * (64 * 3 + 16)),
                    requiredFluid(MoltenList.Molten_Meteoric_Iron, 144 * (64 * 2 + 48)),
                    requiredFluid(MoltenList.Molten_Neodymium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Platinum, 144 * 32),
                    requiredFluid(MoltenList.Molten_Steel_GregTech, 144 * (64 * 8 + 32)),
                    requiredFluid(MoltenList.Molten_Titanium, 144 * (64 + 48)),
                    requiredFluid(MoltenList.Molten_Trinium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Tungstensteel, 144 * 32)
                )
                .itemOutputs(setStackSize(GTNHIntergalacticList.Mining_Drone_MKIV_EV.copy(), 1))
                .eut(RECIPE_EV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Mining Drone MK-V (IV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#157")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Mining_Drone_MKV_IV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.EV, 64 * 2))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Callisto_Ice, 144 * (64 * 9)),
                    requiredFluid(MoltenList.Molten_Iridium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Ledox, 144 * (64 * 9)),
                    requiredFluid(MoltenList.Molten_Meteoric_Iron, 144 * (64 + 56)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 32),
                    requiredFluid(MoltenList.Molten_Platinum, 144 * 32),
                    requiredFluid(MoltenList.Molten_Tungsten, 144 * 64),
                    requiredFluid(MoltenList.Molten_Tungstensteel, 144 * (64 * 2))
                )
                .itemOutputs(setStackSize(GTNHIntergalacticList.Mining_Drone_MKV_IV.copy(), 1))
                .eut(RECIPE_IV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Mining Drone MK-VI (LuV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#158")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Mining_Drone_MKVI_LuV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 * 4 + 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Gallium, 144 * (64 * 12)),
                    requiredFluid(MoltenList.Molten_Indalloy_140, 144 * 16),
                    requiredFluid(MoltenList.Molten_Ledox, 144 * (64 * 13)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Meteoric_Iron, 144 * (64 * 7 + 16)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * 32),
                    requiredFluid(MoltenList.Molten_Osmiridium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Platinum, 144 * 64),
                    requiredFluid(MoltenList.Molten_Quantium, 144 * (64 * 7 + 32)),
                    requiredFluid(MoltenList.Molten_Tungstensteel, 144 * 64),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * (64 * 2 + 32))
                )
                .itemOutputs(setStackSize(GTNHIntergalacticList.Mining_Drone_MKVI_LuV.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Mining Drone MK-VII (ZPM)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#159")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Mining_Drone_MKVII_ZPM.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 4))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 16 + 48)),
                    requiredFluid(MoltenList.Molten_Indalloy_140, 144 * 16),
                    requiredFluid(MoltenList.Molten_Ledox, 144 * (64 * 13)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 9)),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Osmiridium, 144 * (64 + 48)),
                    requiredFluid(MoltenList.Molten_Platinum, 144 * 64),
                    requiredFluid(MoltenList.Molten_Trinium, 144 * (64 * 12)),
                    requiredFluid(MoltenList.Molten_Tungstensteel, 144 * 64)
                )
                .itemOutputs(setStackSize(GTNHIntergalacticList.Mining_Drone_MKVII_ZPM.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Mining Drone MK-VIII (UV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#160")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Mining_Drone_MKVIII_UV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 * 4 + 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Indalloy_140, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Ledox, 144 * (64 * 25 + 16)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 + 16)),
                    requiredFluid(MoltenList.Molten_Mysterious_Crystal, 144 * (64 * 29 + 16)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 9)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 22 + 32)),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 29)),
                    requiredFluid(MoltenList.Molten_Platinum, 144 * (64 * 2 + 16))
                )
                .itemOutputs(setStackSize(GTNHIntergalacticList.Mining_Drone_MKVIII_UV.copy(), 1))
                .eut(RECIPE_UV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Mining Drone MK-IX (UHV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#161")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Mining_Drone_MKIX_UHV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 11 + 16))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 8 + 32)),
                    requiredFluid(MoltenList.Molten_Black_Plutonium, 144 * (64 * 21 + 48)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 16)),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Indalloy_140, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 32),
                    requiredFluid(MoltenList.Molten_Ledox, 144 * (64 * 25 + 16)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 2 + 32)),
                    requiredFluid(MoltenList.Molten_Mysterious_Crystal, 144 * (64 * 29 + 16)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 22 + 16)))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Mining_Drone_MKIX_UHV.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Mining Drone MK-X (UEV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#162")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Mining_Drone_MKX_UEV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 4 + 16))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 21)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 5)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 33 + 32)),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 3 + 32)),
                    requiredFluid(MoltenList.Molten_Indalloy_140, 144 * (64 * 4)),
                    requiredFluid(MoltenList.Molten_Infinity_Catalyst, 144 * (64 * 16)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 24 + 32)),
                    requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 7)))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Mining_Drone_MKX_UEV.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Mining Drone MK-XI (UIV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#163")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Mining_Drone_MKXI_UIV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 10 + 32))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 * 3 + 32)),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 21 + 32)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 10)),
                    requiredFluid(MoltenList.Molten_Celestial_Tungsten, 144 * (64 * 4 + 48)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 6 + 48)),
                    requiredFluid(MoltenList.Molten_Indalloy_140, 144 * (64 * 8)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 14)),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 42)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 23)))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Mining_Drone_MKXI_UIV.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Mining Drone MK-XII (UMV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#164")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Mining_Drone_MKXII_UMV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 4 + 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 13 + 32)),
                    requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 28)),
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 23 + 48))
                )
                .itemOutputs(setStackSize(GTNHIntergalacticList.Mining_Drone_MKXII_UMV.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Mining Drone MK-XIII (UXV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#165")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Mining_Drone_MKXIII_UXV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 4 + 16),
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 + 16),
                    setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 * 6 + 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 56)),
                    requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 17 + 48)),
                    requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 42)),
                    requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 35))
                )
                .itemOutputs(setStackSize(GTNHIntergalacticList.Mining_Drone_MKXIII_UXV.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // "Raw Deep Dark Portal Block"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#166")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(BlockList.Raw_Deep_Dark_Portal_Block.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 11 + 32))
            )
            .itemOutputs(setStackSize(BlockList.Raw_Deep_Dark_Portal_Block.copy(), 1))
            .eut(RECIPE_UMV)
            .duration(180 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // Schematic
        {
            // "Draconic Core Schematic"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#167")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KubaTechList.Draconic_Core_Schematic.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Void_Metal, 144 * (64 * 3))
                )
                .itemOutputs(setStackSize(KubaTechList.Draconic_Core_Schematic.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(180 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Wyvern Core Schematic"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#168")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KubaTechList.Wyvern_Core_Schematic.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Ichorium, 144 * 16)
                )
                .itemOutputs(setStackSize(KubaTechList.Wyvern_Core_Schematic.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(180 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Awakened Core Schematic"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#169")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KubaTechList.Awakened_Core_Schematic.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Ichorium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 + 32))
                )
                .itemOutputs(setStackSize(KubaTechList.Awakened_Core_Schematic.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(180 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Chaotic Core Schematic"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#170")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KubaTechList.Chaotic_Core_Schematic.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 + 32))
                )
                .itemOutputs(setStackSize(KubaTechList.Chaotic_Core_Schematic.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(180 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Shuttle Schematic"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#171")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(AmunRaList.Shuttle_Schematic.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 4 + 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Awakened_Draconium, 144 * 64),
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 28 + 16)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 31 + 48)),
                    requiredFluid(MoltenList.Molten_Infinity_Catalyst, 144 * 64),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 64),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 5 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 48))
                )
                .itemOutputs(setStackSize(AmunRaList.Shuttle_Schematic.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(360 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // Stargate Part
        {
            // 2.1.0.0
            {
                // "Nano Circuit of Split Origin"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#172")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Nano_Circuit_of_Split_Origin.copy(), 0),

                        // Item List
                        setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 2))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 32)
                    )
                    .itemOutputs(setStackSize(NewHorizonsCoreModList.Nano_Circuit_of_Split_Origin.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(400 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Stargate Plate of Split Origin"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#173")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Stargate_Plate_of_Split_Origin.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 3),
                        setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 66))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 2 + 16)),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 2 + 16)),
                        requiredFluid(MoltenList.Molten_Samarium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 31 + 32)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 24 + 32))
                    )
                    .itemOutputs(setStackSize(NewHorizonsCoreModList.Stargate_Plate_of_Split_Origin.copy(), 1))
                    .eut(RECIPE_UHV)
                    .duration(3600 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Stargate Chevron of Split Origin"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#174")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Stargate_Chevron_of_Split_Origin.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 4),
                        setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 128 + 32))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 2 + 16)),
                        requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 2 + 32)),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 16)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 29 + 32))
                    )
                    .itemOutputs(setStackSize(NewHorizonsCoreModList.Stargate_Chevron_of_Split_Origin.copy(), 1))
                    .eut(RECIPE_UHV)
                    .duration(3600 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Stargate Frame Part of Split Origin"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#175")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Stargate_Frame_Part_of_Split_Origin.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 64),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * 64),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 64)
                    )
                    .itemOutputs(setStackSize(NewHorizonsCoreModList.Stargate_Frame_Part_of_Split_Origin.copy(), 1))
                    .eut(RECIPE_UHV)
                    .duration(3600 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // 2.1.2.3qf
            {
                // "Pico Circuit of Polychrome Contest"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#176")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Pico_Circuit_of_Polychrome_Contest.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16),
                        setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 4))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Lanthanum, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 64)
                    )
                    .itemOutputs(setStackSize(NewHorizonsCoreModList.Pico_Circuit_of_Polychrome_Contest.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(500 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Quantum Circuit of Polychrome Contest"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#177")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Quantum_Circuit_of_Polychrome_Contest.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 16),
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 4))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 2))
                    )
                    .itemOutputs(setStackSize(NewHorizonsCoreModList.Quantum_Circuit_of_Polychrome_Contest.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(1000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Stargate Plate of Polychrome Contest"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#178")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Stargate_Plate_of_Polychrome_Contest.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 3),
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 66))
                    .fluidInputs(
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 9)),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 2)),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 10 + 48)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 32)))
                    .itemOutputs(setStackSize(NewHorizonsCoreModList.Stargate_Plate_of_Polychrome_Contest.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(3600 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Stargate Chevron of Polychrome Contest"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#179")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Stargate_Chevron_of_Polychrome_Contest.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 4),
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 128 + 32))
                    .fluidInputs(
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 27)),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 10)),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 40 + 16)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 64)))
                    .itemOutputs(setStackSize(NewHorizonsCoreModList.Stargate_Chevron_of_Polychrome_Contest.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(3600 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Stargate Frame Part of Polychrome Contest"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#180")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Stargate_Frame_Part_of_Polychrome_Contest.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Infinity, 144 * 64)
                    )
                    .itemOutputs(
                        setStackSize(NewHorizonsCoreModList.Stargate_Frame_Part_of_Polychrome_Contest.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(3600 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // 2.2.3
            {
                // "Pico Circuit of Dimensional Duplicity"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#181")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Pico_Circuit_of_Dimensional_Duplicity.copy(), 0),

                        // Item List
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 64)
                    )
                    .itemOutputs(setStackSize(NewHorizonsCoreModList.Pico_Circuit_of_Dimensional_Duplicity.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(500 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Quantum Circuit of Dimensional Duplicity"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#182")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Quantum_Circuit_of_Dimensional_Duplicity.copy(), 0),

                        // Item List
                        setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64))
                    .itemOutputs(
                        setStackSize(NewHorizonsCoreModList.Quantum_Circuit_of_Dimensional_Duplicity.copy(), 1))
                    .eut(RECIPE_UXV)
                    .duration(1000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Stargate Plate of Dimensional Duplicity"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#183")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Stargate_Plate_of_Dimensional_Duplicity.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 9 + 32),
                        setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 32 + 48),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 128))
                    .itemOutputs(setStackSize(NewHorizonsCoreModList.Stargate_Plate_of_Dimensional_Duplicity.copy(), 1))
                    .eut(RECIPE_UXV)
                    .duration(3600 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Stargate Chevron of Dimensional Duplicity"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#184")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Stargate_Chevron_of_Dimensional_Duplicity.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 21),
                        setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 49 + 32),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 256))
                    .itemOutputs(
                        setStackSize(NewHorizonsCoreModList.Stargate_Chevron_of_Dimensional_Duplicity.copy(), 1))
                    .eut(RECIPE_UXV)
                    .duration(3600 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Stargate Frame Part of Dimensional Duplicity"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#185")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Stargate_Frame_Part_of_Dimensional_Duplicity.copy(), 0),

                        // Item List
                        setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 17))
                    .itemOutputs(
                        setStackSize(NewHorizonsCoreModList.Stargate_Frame_Part_of_Dimensional_Duplicity.copy(), 1))
                    .eut(RECIPE_UXV)
                    .duration(3600 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // 2.3.0
            {
                // "Stargate Plate of Harmonic Breakthrough"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#186")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Stargate_Plate_of_Harmonic_Breakthrough.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 2983),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 2803 + 32),
                        setStackSize(GTItemList.Black_Dwarf_Matter_Nanites.copy(), 16),
                        setStackSize(GTItemList.Universium_Nanites.copy(), 16),
                        setStackSize(GTItemList.White_Dwarf_Matter_Nanites.copy(), 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 * 200)),
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * (64 * 192)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 90)),
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 16)),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 41)),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 200)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 119088)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * (64 * 37 + 8)),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * (64 * 80)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 2939 + 16)),
                        requiredFluid(MoltenList.Molten_Thulium, 144 * (64 * 60)),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 32772)),
                        requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 35)))
                    .itemOutputs(setStackSize(NewHorizonsCoreModList.Stargate_Plate_of_Harmonic_Breakthrough.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(125_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Stargate Chevron of Harmonic Breakthrough"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#187")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Stargate_Chevron_of_Harmonic_Breakthrough.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 26),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 73),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 * 51))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 * 4)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 4)),
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 80)),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 146)),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 80)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 210)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * (64 * 22)),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * (64 * 32)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 131 + 32)),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 525)),
                        requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 162 + 32)))
                    .itemOutputs(
                        setStackSize(NewHorizonsCoreModList.Stargate_Chevron_of_Harmonic_Breakthrough.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(125_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Stargate Frame Part of Harmonic Breakthrough"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#188")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Stargate_Frame_Part_of_Harmonic_Breakthrough.copy(), 0),

                        // Item List
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 2))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * 64),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 64),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 17)),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 64),
                        requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 17))
                    )
                    .itemOutputs(
                        setStackSize(NewHorizonsCoreModList.Stargate_Frame_Part_of_Harmonic_Breakthrough.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(125_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // 2.7.0
            {
                // "Pico Circuit of Heavenly Fire"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#189")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Pico_Circuit_of_Heavenly_Fire.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 16)
                    )
                    .itemOutputs(setStackSize(NewHorizonsCoreModList.Pico_Circuit_of_Heavenly_Fire.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(500 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Quantum Circuit of Heavenly Fire"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#190")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Quantum_Circuit_of_Heavenly_Fire.copy(), 0))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 16)
                    )
                    .itemOutputs(setStackSize(NewHorizonsCoreModList.Quantum_Circuit_of_Heavenly_Fire.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(1000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Stargate Plate of Heavenly Fire"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#191")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Stargate_Plate_of_Heavenly_Fire.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 1553),
                        setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 1479),
                        setStackSize(GTItemList.Black_Dwarf_Matter_Nanites.copy(), 16),
                        setStackSize(GTItemList.Universium_Nanites.copy(), 16),
                        setStackSize(GTItemList.White_Dwarf_Matter_Nanites.copy(), 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * (64 * 8)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 90)),
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 33)),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 41)),
                        requiredFluid(MoltenList.Molten_Thulium, 144 * (64 * 60)),
                        requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 42)))
                    .itemOutputs(setStackSize(NewHorizonsCoreModList.Stargate_Plate_of_Heavenly_Fire.copy(), 1))
                    .eut(RECIPE_UXV)
                    .duration(125_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Stargate Chevron of Heavenly Fire"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#192")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Stargate_Chevron_of_Heavenly_Fire.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 24 + 32),
                        setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 31 + 32))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 * 20)),
                        requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * (64 * 8)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 4)),
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 226)),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 149)),
                        requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 162 + 32)))
                    .itemOutputs(setStackSize(NewHorizonsCoreModList.Stargate_Chevron_of_Heavenly_Fire.copy(), 1))
                    .eut(RECIPE_UXV)
                    .duration(125_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Stargate Frame Part of Heavenly Fire"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Fluid#193")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(NewHorizonsCoreModList.Stargate_Frame_Part_of_Heavenly_Fire.copy(), 0),

                        // Item List
                        setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64))
                    .fluidInputs(
                        requiredFluid(FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst, 1000 * (64 * 8)),
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * 64),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * 64),
                        requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 17)))
                    .itemOutputs(setStackSize(NewHorizonsCoreModList.Stargate_Frame_Part_of_Heavenly_Fire.copy(), 1))
                    .eut(RECIPE_UXV)
                    .duration(125_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }
        }

        // "Transdimensional Alignment Matrix"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_ItemRecipe_Normal#194")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(GTItemList.Transdimensional_Alignment_Matrix.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 20),
                setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 34),
                setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 128),
                setStackSize(GTItemList.Transcendent_Metal_Nanites.copy(), 16))
            .fluidInputs(
                requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 64),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 81 + 48)),
                requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 182)),
                requiredFluid(MoltenList.Molten_Thulium, 144 * (64 + 16)),
                requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 4 + 16)))
            .itemOutputs(setStackSize(GTItemList.Transdimensional_Alignment_Matrix.copy(), 1))
            .eut(RECIPE_UMV)
            .duration(50 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);
    }
}
