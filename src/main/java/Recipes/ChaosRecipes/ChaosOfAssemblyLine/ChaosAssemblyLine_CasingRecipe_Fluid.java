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

public class ChaosAssemblyLine_CasingRecipe_Fluid {
    public static void addChaosAssemblyLine_CasingRecipe_Fluid() {
// Antenna Casing
        {
            // "Antenna Casing (T1)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#1")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHLanthanidesList.Antenna_Casing_T1.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 64),
                    setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Gallium, 144 * (64 * 4 + 32)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Tungstensteel, 144 * 16),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 32)
                )
                .itemOutputs(setStackSize(GTNHLanthanidesList.Antenna_Casing_T1.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Antenna Casing (T2)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#2")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHLanthanidesList.Antenna_Casing_T2.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64),
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 2 + 16)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 64),
                    requiredFluid(MoltenList.Molten_Osmiridium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Trinium, 144 * (64 * 4 + 32)),
                    requiredFluid(MoltenList.Molten_Tungstencarbide, 144 * 16)
                )
                .itemOutputs(setStackSize(GTNHLanthanidesList.Antenna_Casing_T2.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // "Antimatter Annihilation Matrix"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#3")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(GoodGeneratorList.Antimatter_Annihilation_Matrix.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 16),
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 + 32))
            .fluidInputs(
                requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 8),
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 2)),
                requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 32),
                requiredFluid(MoltenList.Molten_Hypogen, 144 * 16),
                requiredFluid(MoltenList.Molten_Infinity, 144 * (64 + 32)),
                requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 + 16)),
                requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 48))
            .itemOutputs(setStackSize(GoodGeneratorList.Antimatter_Annihilation_Matrix.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // Bose-Einstein Condensate
        {
            // "Coherence-Preserving Plasma Conduit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#4")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Coherence_Preserving_Plasma_Conduit.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 32),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 6 + 16))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 32),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 + 16)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 8 + 16)),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 32),
                    requiredFluid(MoltenList.Molten_Shijima, 144 * 16),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 48))
                .itemOutputs(setStackSize(MultiMachineCasingList.Coherence_Preserving_Plasma_Conduit.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Electromagnetically-Isolated Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#5")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Electromagnetically_Isolated_Casing.copy(), 0))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * 16))
                .itemOutputs(setStackSize(MultiMachineCasingList.Electromagnetically_Isolated_Casing.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Fine-Structure Constant Manipulator"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#6")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Fine_Structure_Constant_Manipulator.copy(), 0))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * 16),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 32),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 16))
                .itemOutputs(setStackSize(MultiMachineCasingList.Fine_Structure_Constant_Manipulator.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Electromagnetic Waveguide"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#7")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTBlockList.Electromagnetic_Waveguide.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 16),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 32))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 32),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 48),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 64),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 32))
                .itemOutputs(setStackSize(GTBlockList.Electromagnetic_Waveguide.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Condensate Transformative Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#8")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Condensate_Transformative_Coil.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 + 32),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 2 + 32))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 2 + 48)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 30)),
                    requiredFluid(MoltenList.Molten_Shijima, 144 * 16))
                .itemOutputs(setStackSize(MultiMachineCasingList.Condensate_Transformative_Coil.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Condensate Guidance Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#9")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Condensate_Guidance_Coil.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 32),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 24)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 7 + 32)),
                    requiredFluid(MoltenList.Molten_Shijima, 144 * 16))
                .itemOutputs(setStackSize(MultiMachineCasingList.Condensate_Guidance_Coil.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // Coil Block
        {
            // "Infinity Coil Block"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#10")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Infinity_Coil_Block.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 16)
                )
                .itemOutputs(setStackSize(MultiMachineCasingList.Infinity_Coil_Block.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Hypogen Coil Block"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#11")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Hypogen_Coil_Block.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Hypogen, 144 * 16)
                )
                .itemOutputs(setStackSize(MultiMachineCasingList.Hypogen_Coil_Block.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Eternal Coil Block"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#12")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Eternal_Coil_Block.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * 16)
                )
                .itemOutputs(setStackSize(MultiMachineCasingList.Eternal_Coil_Block.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // Component Assembly Line Casing
        {
            // "Component Assembly Line Casing (LuV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#13")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_LuV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.EV, 64 * 4))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Artherium_Sn, 144 * 16),
                    requiredFluid(MoltenList.Molten_HSS_S, 144 * (46 * 8 + 16)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 64),
                    requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * (64 + 48)),
                    requiredFluid(MoltenList.Molten_Zeron_100, 144 * 16)
                )
                .itemOutputs(setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_LuV.copy(), 1))
                .eut(RECIPE_IV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Component Assembly Line Casing (ZPM)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#14")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_ZPM.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 * 4))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 18 + 48)),
                    requiredFluid(MoltenList.Molten_Iridium, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 64),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 12 + 16)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                    requiredFluid(MoltenList.Molten_Pikyonium_64B, 144 * 16)
                )
                .itemOutputs(setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_ZPM.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Component Assembly Line Casing (UV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#15")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 4))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Advanced_Nitinol, 144 * 16),
                    requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 28 + 32)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 7)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 11)),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 13 + 48)),
                    requiredFluid(MoltenList.Molten_Osmium, 144 * (64 + 32))
                )
                .itemOutputs(setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UV.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Component Assembly Line Casing (UHV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#16")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UHV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 * 4))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Abyssal_Alloy, 144 * 16),
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 23)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 22)),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 50)),
                    requiredFluid(MoltenList.Molten_Precious_Metals_Alloy, 144 * 16)
                )
                .itemOutputs(setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UHV.copy(), 1))
                .eut(RECIPE_UV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Component Assembly Line Casing (UEV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#17")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UEV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 4))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 22)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 6 + 16)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 50)),
                    requiredFluid(MoltenList.Molten_Enriched_Naquadah_Alloy, 144 * 16),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 32)),
                    requiredFluid(MoltenList.Molten_Quantum, 144 * 32))
                .itemOutputs(setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UEV.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Component Assembly Line Casing (UIV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#18")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UIV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 4))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 * 5)),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 22)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 12 + 32)),
                    requiredFluid(MoltenList.Molten_Celestial_Tungsten, 144 * (64 * 4 + 48)),
                    requiredFluid(MoltenList.Molten_Hypogen, 144 * 32),
                    requiredFluid(MoltenList.Molten_Metastable_Oganesson, 144 * 16),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 50 + 16)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 29 + 48)))
                .itemOutputs(setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UIV.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Component Assembly Line Casing (UMV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#19")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UMV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 4))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 * 5)),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 15 + 32)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 25)),
                    requiredFluid(MoltenList.Molten_Hypogen, 144 * (64 * 55)),
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 30 + 32)))
                .itemOutputs(setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UMV.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Component Assembly Line Casing (UXV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#20")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UXV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 4),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 3),
                    setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 * 5 + 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Black_Dwarf_Matter, 144 * 32),
                    requiredFluid(MoltenList.Molten_Eternity, 144 * 16),
                    requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 18 + 16)),
                    requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 47)),
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 18 + 32)),
                    requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 34))
                )
                .itemOutputs(setStackSize(GoodGeneratorList.Component_Assembly_Line_Casing_UXV.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // "Containment Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#21")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineCasingList.Containment_Casing.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 32))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                requiredFluid(MoltenList.Molten_Platinum, 144 * 32),
                requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 16)
            )
            .itemOutputs(setStackSize(MultiMachineCasingList.Containment_Casing.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(40 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Coolant Delivery Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#22")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(GTNHLanthanidesList.Coolant_Delivery_Casing.copy(), 0))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * 16),
                requiredFluid(MoltenList.Molten_Titanium, 144 * 16),
                requiredFluid(MoltenList.Molten_Tungstensteel, 144 * 16),
                requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 16)
            )
            .itemOutputs(setStackSize(GTNHLanthanidesList.Coolant_Delivery_Casing.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(50 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Dimensional Bridge"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#23")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineCasingList.Dimensional_Bridge.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 32),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 2))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                requiredFluid(MoltenList.Molten_Enriched_Naquadah, 144 * 16),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 48),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 11)))
            .itemOutputs(setStackSize(MultiMachineCasingList.Dimensional_Bridge.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(240 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Dimensional Injection Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#24")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineCasingList.Dimensional_Injection_Casing.copy(), 0))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                requiredFluid(MoltenList.Molten_Enriched_Naquadah, 144 * 16))
            .itemOutputs(setStackSize(MultiMachineCasingList.Dimensional_Injection_Casing.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(20 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Dimensionally Transcendent Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#25")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineCasingList.Dimensionally_Transcendent_Casing.copy(), 0))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                requiredFluid(MoltenList.Molten_Enriched_Naquadah, 144 * 16))
            .itemOutputs(setStackSize(MultiMachineCasingList.Dimensionally_Transcendent_Casing.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(20 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // Dyson Swarm Ground Unit
        {
            // "Dyson Swarm Control Center Base Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#26")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Dyson_Swarm_Control_Center_Base_Casing.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 16))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                    requiredFluid(MoltenList.Molten_Indalloy_140, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * 16))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Dyson_Swarm_Control_Center_Base_Casing.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(80 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Dyson Swarm Control Center Primary Windings"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#27")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Dyson_Swarm_Control_Center_Primary_Windings.copy(), 0))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                    requiredFluid(MoltenList.Molten_Europium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16),
                    requiredFluid(MoltenList.Molten_Trinium, 144 * 16))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Dyson_Swarm_Control_Center_Primary_Windings.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(40 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Dyson Swarm Control Center Secondary Windings"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#28")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Dyson_Swarm_Control_Center_Secondary_Windings.copy(), 0),

                    // Ingot List
                    setStackSize(IngotList.Netherite_Ingot.copy(), 16))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                    requiredFluid(MoltenList.Molten_Awakened_Draconium, 144 * 16))
                .itemOutputs(
                    setStackSize(GTNHIntergalacticList.Dyson_Swarm_Control_Center_Secondary_Windings.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(40 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Dyson Swarm Control Center Toroid Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#29")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Dyson_Swarm_Control_Center_Toroid_Casing.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 16))
                .fluidInputs(requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 16)))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Dyson_Swarm_Control_Center_Toroid_Casing.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(10 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Dyson Swarm Energy Receiver Base Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#30")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Dyson_Swarm_Energy_Receiver_Base_Casing.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 32))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Celestial_Tungsten, 144 * 32))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Dyson_Swarm_Energy_Receiver_Base_Casing.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(40 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Dyson Swarm Energy Receiver Dish Block"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#31")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Dyson_Swarm_Energy_Receiver_Dish_Block.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 48))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 16)),
                    requiredFluid(MoltenList.Molten_Awakened_Draconium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 + 16)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 2 + 16)),
                    requiredFluid(MoltenList.Molten_Fluxed_Electrum, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Indalloy_140, 144 * (64 * 2 + 48)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 32),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 6 + 48)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 3 + 16)),
                    requiredFluid(MoltenList.Molten_Trinium, 144 * (64 + 16)))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Dyson_Swarm_Energy_Receiver_Dish_Block.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Dyson Swarm Module Deployment Unit Base Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#32")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Dyson_Swarm_Module_Deployment_Unit_Base_Casing.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 32))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 * 2 + 48)),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 12)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Awakened_Draconium, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Celestial_Tungsten, 144 * (64 * 2 + 32)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 64),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 4 + 32)),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 24)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 13)))
                .itemOutputs(
                    setStackSize(GTNHIntergalacticList.Dyson_Swarm_Module_Deployment_Unit_Base_Casing.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(40 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Dyson Swarm Module Deployment Unit Core"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#33")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Dyson_Swarm_Module_Deployment_Unit_Core.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 12))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 * 21)),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 91 + 16)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 48)),
                    requiredFluid(MoltenList.Molten_Celestial_Tungsten, 144 * (64 * 20)),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 192)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 113 + 32)))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Dyson_Swarm_Module_Deployment_Unit_Core.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(10 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Dyson Swarm Module Deployment Unit Superconducting Magnet"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#34")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(
                        GTNHIntergalacticList.Dyson_Swarm_Module_Deployment_Unit_Superconducting_Magnet.copy(),
                        0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 2))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 16)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 16))
                .itemOutputs(
                    setStackSize(
                        GTNHIntergalacticList.Dyson_Swarm_Module_Deployment_Unit_Superconducting_Magnet.copy(),
                        1))
                .eut(RECIPE_UEV)
                .duration(40 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // "Eye of Harmony"
        {
            // "Reinforced Spatial Structure Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#35")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Reinforced_Spatial_Structure_Casing.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 32),
                    setStackSize(GTItemList.Neutronium_Nanites.copy(), 16))
                .fluidInputs(
                    requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 16),
                    requiredFluid(MoltenList.Molten_Mellion, 144 * 48),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 + 48)),
                    requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 16),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 4)))
                .itemOutputs(setStackSize(TecTechList.Reinforced_Spatial_Structure_Casing.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(500 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Reinforced Temporal Structure Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#36")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Reinforced_Temporal_Structure_Casing.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 16),
                    setStackSize(GTItemList.Neutronium_Nanites.copy(), 16))
                .fluidInputs(
                    requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 16),
                    requiredFluid(MoltenList.Molten_Mellion, 144 * 48),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 3 + 16)),
                    requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 16),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 4)))
                .itemOutputs(setStackSize(TecTechList.Reinforced_Temporal_Structure_Casing.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(500 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Infinite Spacetime Energy Boundary Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#37")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Infinite_Spacetime_Energy_Boundary_Casing.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 5),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 10 + 32),
                    setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 64))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 82)),
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 37 + 32))
                )
                .itemOutputs(setStackSize(TecTechList.Infinite_Spacetime_Energy_Boundary_Casing.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(500 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // Spacetime Compression Field Generator
            {
                // "Crude Spacetime Compression Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#38")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Crude_Spacetime_Compression_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 5 + 32),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 3 + 48),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 48))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 16),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 2 + 32)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 136)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 64),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 16),
                        requiredFluid(MoltenList.Molten_Thulium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 16)))
                    .itemOutputs(setStackSize(TecTechList.Crude_Spacetime_Compression_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(4_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Primitive Spacetime Compression Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#39")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Primitive_Spacetime_Compression_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 9),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4 + 48),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 48))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 32),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 16),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 2 + 32)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 265)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 64),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 16),
                        requiredFluid(MoltenList.Molten_Thulium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 16)))
                    .itemOutputs(setStackSize(TecTechList.Primitive_Spacetime_Compression_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(8_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Stable Spacetime Compression Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#40")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Stable_Spacetime_Compression_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 16 + 48),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 5 + 48),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 48))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 48),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 16),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 2 + 32)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 394 + 32)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 64),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 16),
                        requiredFluid(MoltenList.Molten_Thulium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 16)))
                    .itemOutputs(setStackSize(TecTechList.Stable_Spacetime_Compression_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(12_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Advanced Spacetime Compression Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#41")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Advanced_Spacetime_Compression_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 16 + 16),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4 + 48),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 48))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 64),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 16),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 2 + 32)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 481 + 16)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 64),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 16),
                        requiredFluid(MoltenList.Molten_Thulium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 18)))
                    .itemOutputs(setStackSize(TecTechList.Advanced_Spacetime_Compression_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(16_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Superb Spacetime Compression Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#42")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Superb_Spacetime_Compression_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 25),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 6 + 48),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 48))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 64),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 16),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 2 + 32)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 623 + 16)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 64),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 16),
                        requiredFluid(MoltenList.Molten_Thulium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 20)))
                    .itemOutputs(setStackSize(TecTechList.Superb_Spacetime_Compression_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Exotic Spacetime Compression Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#43")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Exotic_Spacetime_Compression_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 32 + 32),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 8 + 48),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 48))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 64),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 16),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 2 + 32)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 765 + 16)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 64),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 32),
                        requiredFluid(MoltenList.Molten_Thulium, 144 * 48),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 22)))
                    .itemOutputs(setStackSize(TecTechList.Exotic_Spacetime_Compression_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(24_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Perfect Spacetime Compression Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#44")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Perfect_Spacetime_Compression_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 22),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 9 + 32),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 48))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 16),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 2 + 32)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 892 + 32)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 64),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 2 + 32)),
                        requiredFluid(MoltenList.Molten_Thulium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 22)))
                    .itemOutputs(setStackSize(TecTechList.Perfect_Spacetime_Compression_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(28_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Tipler Spacetime Compression Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#45")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Tipler_Spacetime_Compression_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 27),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 11 + 48),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 48))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 + 32)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 16),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 2 + 32)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 1113)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 64),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 4 + 32)),
                        requiredFluid(MoltenList.Molten_Thulium, 144 * 48),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 28 + 48)))
                    .itemOutputs(setStackSize(TecTechList.Tipler_Spacetime_Compression_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(32_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Gallifreyan Spacetime Compression Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#46")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Gallifreyan_Spacetime_Compression_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 29),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 12 + 48),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 48),

                        // Ingot List
                        setStackSize(IngotList.Netherite_Ingot.copy(), 64 + 32))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 + 48)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 16),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 2 + 32)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 1333 + 16)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 64),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 6 + 32)),
                        requiredFluid(MoltenList.Molten_Thulium, 144 * 64),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 35)))
                    .itemOutputs(setStackSize(TecTechList.Gallifreyan_Spacetime_Compression_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(36_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // Time Dilation Field Generator
            {
                // "Crude Time Dilation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#47")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Crude_Time_Dilation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 + 32),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 2),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 48))
                    .fluidInputs(
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 16),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 16),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 2 + 32)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 66)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 64),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 16),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 68 + 32)))
                    .itemOutputs(setStackSize(TecTechList.Crude_Time_Dilation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(4_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Primitive Time Dilation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#48")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Primitive_Time_Dilation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 2 + 16),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 3),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 4),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 16),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 16),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 16),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * 48),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 93 + 16)),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 16),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 16),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 109)))
                    .itemOutputs(setStackSize(TecTechList.Primitive_Time_Dilation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(8_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Stable Time Dilation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#49")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Stable_Time_Dilation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 3 + 32),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 4 + 16),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 6),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 16),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 32),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 32),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * 48),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 138 + 16)),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 16),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 16),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 161 + 32)))
                    .itemOutputs(setStackSize(TecTechList.Stable_Time_Dilation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(12_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Advanced Time Dilation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#50")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Advanced_Time_Dilation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 4 + 32),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 5 + 48),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 8),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 48),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 32),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * 48),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 192)),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 16),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 16),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 214)))
                    .itemOutputs(setStackSize(TecTechList.Advanced_Time_Dilation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(16_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Superb Time Dilation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#51")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Superb_Time_Dilation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 5 + 32),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 7 + 16),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 10),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 16),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 48),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 48),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * 48),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 245 + 32)),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 16),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 16),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 266 + 32)))
                    .itemOutputs(setStackSize(TecTechList.Superb_Time_Dilation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Exotic Time Dilation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#52")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Exotic_Time_Dilation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 7),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 18 + 32),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 12),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 64),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 48),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * 48),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 299)),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 16),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 16),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 319)))
                    .itemOutputs(setStackSize(TecTechList.Exotic_Time_Dilation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(24_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Perfect Time Dilation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#53")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Perfect_Time_Dilation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 8 + 32),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 9 + 48),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 126),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 64),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 64),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * 48),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 338)),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 16),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 16),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 371 + 32)))
                    .itemOutputs(setStackSize(TecTechList.Perfect_Time_Dilation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(28_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Tipler Time Dilation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#54")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Tipler_Time_Dilation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 9 + 48),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 11 + 32),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 144),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 16),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 64),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * 48),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 393 + 16)),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 16),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 16),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 424)))
                    .itemOutputs(setStackSize(TecTechList.Tipler_Time_Dilation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(32_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Gallifreyan Time Dilation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#55")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Gallifreyan_Time_Dilation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 11 + 32),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 13 + 16),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 210),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 16),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * (64 + 32)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * 48),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 435)),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 16),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * 16),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 476 + 32)))
                    .itemOutputs(setStackSize(TecTechList.Gallifreyan_Time_Dilation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(36_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // Stabilisation Field Generator
            {
                // "Crude Stabilisation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#56")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Crude_Stabilisation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 12),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 22),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 67),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64 + 32))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 32),
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 32),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 32),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 5)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 283 + 48)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * (64 * 2)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 38)),
                        requiredFluid(MoltenList.Molten_Thulium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 84 + 32)))
                    .itemOutputs(setStackSize(TecTechList.Crude_Stabilisation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(4_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Primitive Stabilisation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#57")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Primitive_Stabilisation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 16 + 32),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 22 + 16),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 32),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 70),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 48),
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 48),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 32),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 3)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 440 + 16)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 38 + 16)),
                        requiredFluid(MoltenList.Molten_Thulium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 125)))
                    .itemOutputs(setStackSize(TecTechList.Primitive_Stabilisation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(8_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Stable Stabilisation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#58")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Stable_Stabilisation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 25 + 48),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 25),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 32),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 73),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 + 16)),
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 3)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 614 + 32)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 38 + 16)),
                        requiredFluid(MoltenList.Molten_Thulium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 177 + 48)))
                    .itemOutputs(setStackSize(TecTechList.Stable_Stabilisation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(12_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Advanced Stabilisation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#59")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Advanced_Stabilisation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 26 + 16),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 25 + 48),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 76),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 + 32)),
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 48),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 3)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 755)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 38 + 32)),
                        requiredFluid(MoltenList.Molten_Thulium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 232 + 16)))
                    .itemOutputs(setStackSize(TecTechList.Advanced_Stabilisation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(16_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Superb Stabilisation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#60")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Superb_Stabilisation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 36 + 16),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 30),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 32),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 79),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 + 48)),
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * (64 + 32)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 64),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 3)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 950 + 32)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 38 + 32)),
                        requiredFluid(MoltenList.Molten_Thulium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 287)))
                    .itemOutputs(setStackSize(TecTechList.Superb_Stabilisation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(20_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Exotic Stabilisation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#61")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Exotic_Stabilisation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 45),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 43 + 32),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 32),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 82),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 * 2)),
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * (64 * 2)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * 64),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 3)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 1146)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 38 + 48)),
                        requiredFluid(MoltenList.Molten_Thulium, 144 * 48),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 341 + 32)))
                    .itemOutputs(setStackSize(TecTechList.Exotic_Stabilisation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(24_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Perfect Stabilisation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#62")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Perfect_Stabilisation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 36 + 16),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 36),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 197),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 * 2 + 16)),
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * (64 * 2 + 16)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 3)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 1320)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 41)),
                        requiredFluid(MoltenList.Molten_Thulium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 394 + 16)))
                    .itemOutputs(setStackSize(TecTechList.Perfect_Stabilisation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(28_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Tipler Stabilisation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#63")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Tipler_Stabilisation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 42 + 32),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 40 + 32),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 32),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 216),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 * 2 + 48)),
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * (64 + 32)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 3)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 1588)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 43)),
                        requiredFluid(MoltenList.Molten_Thulium, 144 * 48),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 453)))
                    .itemOutputs(setStackSize(TecTechList.Tipler_Stabilisation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(32_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Gallifreyan Stabilisation Field Generator"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#64")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Gallifreyan_Stabilisation_Field_Generator.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 46 + 16),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 43 + 48),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 32),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 283),
                        setStackSize(GTItemList.Neutronium_Nanites.copy(), 64))
                    .fluidInputs(
                        requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * (64 * 3)),
                        requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * (64 * 3)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 + 32)),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * (64 * 3)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 1850)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 16),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 45)),
                        requiredFluid(MoltenList.Molten_Thulium, 144 * 64),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 512)))
                    .itemOutputs(setStackSize(TecTechList.Gallifreyan_Stabilisation_Field_Generator.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(36_000 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }
        }

        // Exo-Foundry
        {
            // S.O.C
            {
                // "Sentient Overclocker Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#65")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Sentient_Overclocker_Casing.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 2 + 48),
                        setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 18),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Mellion, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_Shirabon, 144 * 48),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 64),
                        requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 5)),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 64)
                    )
                    .itemOutputs(setStackSize(MultiMachineCasingList.Sentient_Overclocker_Casing.copy(), 1))
                    .eut(RECIPE_UMV)
                    .duration(45 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Magnetic Flux Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#66")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GoodGeneratorList.Magnetic_Flux_Casing.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 16),
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 + 32))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                        requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 + 16)),
                        requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 32),
                        requiredFluid(MoltenList.Molten_Purified_Tengam, 144 * 16),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 16))
                    .itemOutputs(setStackSize(GoodGeneratorList.Magnetic_Flux_Casing.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(60 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Gravity Stabilization Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#67")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GoodGeneratorList.Gravity_Stabilization_Casing.copy(), 0),

                        // Item List,
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 2 + 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                        requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 32),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 16))
                    .itemOutputs(setStackSize(GoodGeneratorList.Gravity_Stabilization_Casing.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(60 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Antimatter Containment Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#68")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(GoodGeneratorList.Antimatter_Containment_Casing.copy(), 0),

                        // Item List
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 32))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                        requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 32),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 32))
                    .itemOutputs(setStackSize(GoodGeneratorList.Antimatter_Containment_Casing.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(60 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Infinite Magnetic Chassis"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#69")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Infinite_Magnetic_Chassis.copy(), 0))
                    .fluidInputs(
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                        requiredFluid(MoltenList.Molten_Bedrockium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 32))
                    .itemOutputs(setStackSize(MultiMachineCasingList.Infinite_Magnetic_Chassis.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Eternal Magnetic Chassis"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#70")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Eternal_Magnetic_Chassis.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 3 + 32),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 4)),
                        requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (16 + 64)),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 64),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 3 + 32)),
                        requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 6)),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 48),
                        requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 * 12)),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 64),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 32))
                    .itemOutputs(setStackSize(MultiMachineCasingList.Eternal_Magnetic_Chassis.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(45 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Celestial Magnetic Chassis"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Normal#71")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Celestial_Magnetic_Chassis.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 7 + 32),
                        setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 19 + 48),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 64))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 17 + 48))
                    )
                    .itemOutputs(setStackSize(MultiMachineCasingList.Celestial_Magnetic_Chassis.copy(), 1))
                    .eut(RECIPE_UXV)
                    .duration(60 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // S.L.C
            {
                // "Streamlined Casting Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#72")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Streamlined_Casting_Casing.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64))
                    .fluidInputs(
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                        requiredFluid(MoltenList.Molten_Bedrockium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Celestial_Tungsten, 144 * 16),
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 64),
                        requiredFluid(MoltenList.Molten_Enriched_Naquadah_Alloy, 144 * 16),
                        requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 2 + 32)),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 14 + 16)),
                        requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 + 32)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 32 + 32)))
                    .itemOutputs(setStackSize(MultiMachineCasingList.Streamlined_Casting_Casing.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Elemental Confinement Shell"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#73")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Elemental_Confinement_Shell.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.LuV, 32))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * 64),
                        requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 48)
                    )
                    .itemOutputs(setStackSize(MultiMachineCasingList.Elemental_Confinement_Shell.copy(), 1))
                    .eut(RECIPE_ZPM)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // P.V.S
            {
                // "Proto-Volt Stabilizer Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#74")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Proto_Volt_Stabilizer_Casing.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64),
                        setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 4),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 4))
                    .fluidInputs(
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                        requiredFluid(MoltenList.Molten_Bedrockium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 4 + 32)),
                        requiredFluid(MoltenList.Molten_Fluxed_Electrum, 144 * (64 * 2)),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * 32),
                        requiredFluid(MoltenList.Molten_Samarium, 144 * (48 + 64 * 2)),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 4 + 32)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 10 + 16)),
                        requiredFluid(MoltenList.Molten_Purified_Tengam, 144 * 64))
                    .itemOutputs(setStackSize(MultiMachineCasingList.Proto_Volt_Stabilizer_Casing.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // H.C
            {
                // "Hypercooler Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#75")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Hypercooler_Casing.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 48))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 * 2 + 32)),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 20 + 32)),
                        requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (16 + 64 * 8)),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 2)),
                        requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 3 + 16)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 24 + 16)),
                        requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * (64 * 16)),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 6)))
                    .itemOutputs(setStackSize(MultiMachineCasingList.Hypercooler_Casing.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(45 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // S.C.B
            {
                // "Superdense Casting Basin Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#76")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Superdense_Casting_Basin_Casing.copy(), 0),

                        // Item List
                        setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 2)),
                        requiredFluid(MoltenList.Molten_Bedrockium, 144 * 16),
                        requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 2 + 16)),
                        requiredFluid(MoltenList.Molten_Infinity_Catalyst, 144 * (64 * 2)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 7)),
                        requiredFluid(MoltenList.Molten_Precious_Metals_Alloy, 144 * 16))
                    .itemOutputs(setStackSize(MultiMachineCasingList.Superdense_Casting_Basin_Casing.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(30 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Primary Exo-Foundry Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#77")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Primary_Exo_Foundry_Casing.copy(), 0))
                    .fluidInputs(
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 2 + 32)))
                    .itemOutputs(setStackSize(MultiMachineCasingList.Primary_Exo_Foundry_Casing.copy(), 1))
                    .eut(RECIPE_UEV)
                    .duration(15 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // H.R
            {
                // "Heliocast Reinforcement Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#78")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Heliocast_Reinforcement_Casing.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 30 + 16),
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 24),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 16),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 96))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 * 13)),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 86)),
                        requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (32 + 64 * 137)),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 36)),
                        requiredFluid(MoltenList.Molten_Creon, 144 * (64 + 32)),
                        requiredFluid(MoltenList.Molten_Enriched_Naquadah_Alloy, 144 * 16),
                        requiredFluid(MoltenList.Molten_Hypogen, 144 * (64 * 18)),
                        requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 25)),
                        requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 24)),
                        requiredFluid(MoltenList.Molten_Mellion, 144 * 64),
                        requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 48),
                        requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 * 12)),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 614 + 16)),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 85)))
                    .itemOutputs(setStackSize(MultiMachineCasingList.Heliocast_Reinforcement_Casing.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(45 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Transcendentally Amplified Magnetic Confinement Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#79")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Transcendentally_Amplified_Magnetic_Confinement_Casing.copy(), 0),

                        // Item List
                        setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 16))
                    .fluidInputs(
                        requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000),
                        requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                        requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                        requiredFluid(MoltenList.Molten_Naquadria, 144 * 16))
                    .itemOutputs(
                        setStackSize(TecTechList.Transcendentally_Amplified_Magnetic_Confinement_Casing.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(50 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);

                // "Spatially Transcendent Gravitational Lens Block"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#80")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(TecTechList.Spatially_Transcendent_Gravitational_Lens_Block.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UEV, 32),

                        // Ingot List
                        setStackSize(IngotList.Netherite_Ingot.copy(), 32))
                    .fluidInputs(
                        requiredFluid(MoltenList.Molten_Creon, 144 * 16),
                        requiredFluid(MoltenList.Molten_Samarium, 144 * 32),
                        requiredFluid(MoltenList.Molten_Osmium, 144 * 64),
                        requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 64)
                    )
                    .itemOutputs(setStackSize(TecTechList.Spatially_Transcendent_Gravitational_Lens_Block.copy(), 1))
                    .eut(RECIPE_UIV)
                    .duration(10 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }

            // U.C
            {
                // "Universal Collapser Casing"
                ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#81")
                    .itemInputsUnsafe(
                        GTUtility.getIntegratedCircuit(1),
                        setStackSize(MultiMachineCasingList.Universal_Collapser_Casing.copy(), 0),

                        // Item List
                        getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 1010),
                        setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 1039 + 48),
                        setStackSize(MultiMachineCasingList.Superconducting_Coil_Block.copy(), 64 * 14),
                        setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 10720),
                        setStackSize(GTItemList.Universium_Nanites.copy(), 16))
                    .fluidInputs(
                        requiredFluid(
                            FluidList.Excited_Dimensionally_Transcendent_Stellar_Catalyst,
                            1000 * (64 * 34 + 32)),
                        requiredFluid(MoltenList.Molten_Kevlar, 144 * (64 * 62)),
                        requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 174 + 32)),
                        requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 224 + 32)),
                        requiredFluid(MoltenList.Molten_Metastable_Oganesson, 144 * 32),
                        requiredFluid(MoltenList.Molten_Thulium, 144 * (64 * 30 + 32)),
                        requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 196)))
                    .itemOutputs(setStackSize(MultiMachineCasingList.Universal_Collapser_Casing.copy(), 1))
                    .eut(RECIPE_UXV)
                    .duration(60 * SECONDS)
                    .addTo(AssemblyLineFluidRecipe);
            }
        }

        // "Femtometer-Calibrated Particle Beam Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#82")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineCasingList.Femtometer_Calibrated_Particle_Beam_Casing.copy(), 0))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                requiredFluid(MoltenList.Molten_Infinity, 144 * 32),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * 48))
            .itemOutputs(setStackSize(MultiMachineCasingList.Femtometer_Calibrated_Particle_Beam_Casing.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // Fluid Cell Block
        {
            // "Fluid Cell Block T3"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#83")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Cell_Block_T3.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.IV, 64 + 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Adamantium_Alloy, 144 * 32),
                    requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Osmium, 144 * (64 * 11 + 16)),
                    requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * (64 + 16)),
                    requiredFluid(MoltenList.Molten_Tungstensteel, 144 * (64 + 16))
                )
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Cell_Block_T3.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Fluid Cell Block T4"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#84")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Cell_Block_T4.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 * 2 + 48))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 11 + 16)),
                    requiredFluid(MoltenList.Molten_Fluxed_Electrum, 144 * 32),
                    requiredFluid(MoltenList.Molten_Mysterious_Crystal, 144 * 32),
                    requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * (64 * 5)),
                    requiredFluid(MoltenList.Molten_Titanium, 144 * (64 * 5 + 48)),
                    requiredFluid(MoltenList.Molten_Tungstensteel, 144 * (64 * 65)),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 16)
                )
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Cell_Block_T4.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Fluid Cell Block T5"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#85")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Cell_Block_T5.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 * 25 + 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Awakened_Draconium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Gallium, 144 * (64 * 240)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 6 + 32)),
                    requiredFluid(MoltenList.Molten_Mysterious_Crystal, 144 * (64 * 5 + 48)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 2 + 32)),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 12 + 16)),
                    requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * (64 * 2 + 32)),
                    requiredFluid(MoltenList.Molten_Osmium, 144 * (64 * 10)),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * (64 * 32 + 32))
                )
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Cell_Block_T5.copy(), 1))
                .eut(RECIPE_UV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Fluid Cell Block T6"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#86")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Cell_Block_T6.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 6 + 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Awakened_Draconium, 144 * (64 * 4 + 48)),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 77)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 6 + 48)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 33)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 * 3 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 2 + 16))
                )
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Cell_Block_T6.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Fluid Cell Block T7"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#87")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Cell_Block_T7.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 10 + 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Awakened_Draconium, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 5)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 9 + 32)),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 160)),
                    requiredFluid(MoltenList.Molten_Infinity_Catalyst, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 2 + 48)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 7 + 48)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 74 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 18 + 32))
                )
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Cell_Block_T7.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Fluid Cell Block T8"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#88")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Cell_Block_T8.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 10 + 32))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 4 + 32)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 64),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 13 + 16)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 14 + 16)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 31)))
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Cell_Block_T8.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Fluid Cell Block T9"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#89")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Cell_Block_T9.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 + 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 109 + 32)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 6 + 16))
                )
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Cell_Block_T9.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Fluid Cell Block T10"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#90")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Fluid_Cell_Block_T10.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 2))
                .itemOutputs(setStackSize(GoodGeneratorList.Fluid_Cell_Block_T10.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // "Focus Manipulator"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#91")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(GTNHLanthanidesList.Focus_Manipulator.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 48))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 32)
            )
            .itemOutputs(setStackSize(GTNHLanthanidesList.Focus_Manipulator.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // Forge of the Gods
        {
            // "Singularity Reinforced Stellar Shielding Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#92")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Singularity_Reinforced_Stellar_Shielding_Casing.copy(), 0),

                    // Ingot List
                    setStackSize(IngotList.Netherite_Ingot.copy(), 32))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 32),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 32))
                .itemOutputs(setStackSize(TecTechList.Singularity_Reinforced_Stellar_Shielding_Casing.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Remote Graviton Flow Modulator"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#93")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Remote_Graviton_Flow_Modulator.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 10))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 48),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 6 + 16)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Creon, 144 * 16),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 6 + 16)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * 48),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 2 + 16)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 + 48)))
                .itemOutputs(setStackSize(TecTechList.Remote_Graviton_Flow_Modulator.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(10 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Celestial Matter Guidance Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#94")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Celestial_Matter_Guidance_Casing.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 4 + 32),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 4),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 8))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 14 + 32)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 3 + 16)),
                    requiredFluid(MoltenList.Molten_Creon, 144 * 48),
                    requiredFluid(MoltenList.Molten_Enriched_Naquadah_Alloy, 144 * 16),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 11 + 32)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 2 + 32)),
                    requiredFluid(MoltenList.Molten_Mellion, 144 * 48),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 22 + 16)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 76 + 32)),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 32),
                    requiredFluid(MoltenList.Molten_Thulium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 + 48)))
                .itemOutputs(setStackSize(TecTechList.Celestial_Matter_Guidance_Casing.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(10 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Boundless Gravitationally Severed Structure Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#95")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Boundless_Gravitationally_Severed_Structure_Casing.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 2 + 32),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 + 32))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 5 + 16)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 64),
                    requiredFluid(MoltenList.Molten_Enriched_Naquadah_Alloy, 144 * 16),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 4 + 32)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Mellion, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 22 + 16)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 68)),
                    requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 32),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 16))
                .itemOutputs(setStackSize(TecTechList.Boundless_Gravitationally_Severed_Structure_Casing.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(10 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Stellar Energy Siphon Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#96")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Stellar_Energy_Siphon_Casing.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 25 + 16),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 24))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 * 12)),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 77 + 32)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 32)),
                    requiredFluid(MoltenList.Molten_Creon, 144 * 64),
                    requiredFluid(MoltenList.Molten_Enriched_Naquadah_Alloy, 144 * 16),
                    requiredFluid(MoltenList.Molten_Hypogen, 144 * (64 * 18)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 20 + 32)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 18)),
                    requiredFluid(MoltenList.Molten_Mellion, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 614 + 16)),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 128)),
                    requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 32),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 80 + 16)))
                .itemOutputs(setStackSize(TecTechList.Stellar_Energy_Siphon_Casing.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(10 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Medial Graviton Flow Modulator"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#97")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Medial_Graviton_Flow_Modulator.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 2),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 22))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Mellion, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 5 + 16)),
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 5)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 11 + 32))
                )
                .itemOutputs(setStackSize(TecTechList.Medial_Graviton_Flow_Modulator.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(10 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Central Graviton Flow Modulator"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#98")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Medial_Graviton_Flow_Modulator.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 5 + 32),
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 51))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Magmatter, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Magnetohydrodynamically_Constrained_Star_Matter, 144 * (64 * 4 + 32)),
                    requiredFluid(MoltenList.Molten_Metastable_Oganesson, 144 * 32),
                    requiredFluid(MoltenList.Molten_Thulium, 144 * (64 * 2 + 32)),
                    requiredFluid(MoltenList.Molten_Universium, 144 * (64 * 4 + 16))
                )
                .itemOutputs(setStackSize(TecTechList.Medial_Graviton_Flow_Modulator.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(10 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Harmonic Phonon Transmission Conduit"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#99")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(TecTechList.Harmonic_Phonon_Transmission_Conduit.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 8 + 16),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 8),
                    setStackSize(GTItemList.Energised_Tesseract.copy(), 16),

                    // Ingot List
                    setStackSize(IngotList.Netherite_Ingot.copy(), 64 * 7))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 + 48)),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 39 + 16)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 9 + 32)),
                    requiredFluid(MoltenList.Molten_Creon, 144 * 16),
                    requiredFluid(MoltenList.Molten_Hypogen, 144 * 32),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 28)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 6 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 72 + 16)),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 14 + 48)),
                    requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 64),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 12 + 32)))
                .itemOutputs(setStackSize(TecTechList.Harmonic_Phonon_Transmission_Conduit.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(10 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // Fusion Computer
        {
            // "Advanced Fusion Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#100")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Advanced_Fusion_Coil.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 48),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Astral_Titanium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 4)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 + 14)),
                    requiredFluid(MoltenList.Molten_Octiron, 144 * 16)
                )
                .itemOutputs(setStackSize(MultiMachineCasingList.Advanced_Fusion_Coil.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Advanced Fusion Coil II"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#101")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Advanced_Fusion_Coil_II.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 2 + 16),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 32))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 4)),
                    requiredFluid(MoltenList.Molten_Infinity_Catalyst, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 64),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 * 4)))
                .itemOutputs(setStackSize(MultiMachineCasingList.Advanced_Fusion_Coil_II.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Fusion Machine Casing MK III"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#102")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Fusion_Machine_Casing_MK_III.copy(), 0),

                    // Ingot List
                    setStackSize(IngotList.Netherite_Ingot.copy(), 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 64),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 + 16))
                )
                .itemOutputs(setStackSize(MultiMachineCasingList.Fusion_Machine_Casing_MK_III.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Fusion Machine Casing MK IV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#103")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Fusion_Machine_Casing_MK_IV.copy(), 0),

                    // Ingot List
                    setStackSize(IngotList.Netherite_Ingot.copy(), 64 + 32))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 32),
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 4)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 + 48)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 + 16)))
                .itemOutputs(setStackSize(MultiMachineCasingList.Fusion_Machine_Casing_MK_IV.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(15 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // "Hollow Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#104")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(TecTechList.Hollow_Casing.copy(), 0))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Europium, 144 * 16),
                requiredFluid(MoltenList.Molten_Iridium, 144 * 16),
                requiredFluid(MoltenList.Molten_Osmiridium, 144 * 32),
                requiredFluid(MoltenList.Molten_Osmium, 144 * 16)
            )
            .itemOutputs(setStackSize(TecTechList.Hollow_Casing.copy(), 1))
            .eut(RECIPE_UV)
            .duration(10 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Ion Thruster Base"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#105")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(AmunRaList.Ion_Thruster_Base.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64),
                setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 2))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 4)),
                requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 3 + 32)),
                requiredFluid(MoltenList.Molten_Infinity, 144 * 64),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 48),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 5)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 7 + 32)))
            .itemOutputs(setStackSize(AmunRaList.Ion_Thruster_Base.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Ion Thruster Jet"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#106")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(AmunRaList.Ion_Thruster_Jet.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 10 + 16),
                setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 18))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                requiredFluid(MoltenList.Molten_Awakened_Draconium, 144 * (64 * 8)),
                requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 45 + 32)),
                requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 69)),
                requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 9 + 48)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 11)),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 20)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 109 + 32)))
            .itemOutputs(setStackSize(AmunRaList.Ion_Thruster_Jet.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(360 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // Lapotronic Capacitor
        {
            // "Lapotronic Capacitor (LuV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#107")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.Lapotronic_Capacitor_LuV.copy(), 0),

                    // Item List
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 32),
                    requiredFluid(MoltenList.Molten_Osmiridium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Platinum, 144 * 16)
                )
                .itemOutputs(setStackSize(KekzTechList.Lapotronic_Capacitor_LuV.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(50 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Lapotronic Capacitor (ZPM)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#108")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.Lapotronic_Capacitor_ZPM.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 + 32),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 8))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Gallium, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 2 + 16)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                    requiredFluid(MoltenList.Molten_Platinum, 144 * 64),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 48)
                )
                .itemOutputs(setStackSize(KekzTechList.Lapotronic_Capacitor_ZPM.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(100 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Lapotronic Capacitor (UV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#109")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.Lapotronic_Capacitor_UV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 * 4 + 32),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 16))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Americium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Gallium, 144 * (64 * 48)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 64),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 + 48)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Osmiridium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Trinium, 144 * (64 * 6)),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * (64 * 6))
                )
                .itemOutputs(setStackSize(KekzTechList.Lapotronic_Capacitor_UV.copy(), 1))
                .eut(RECIPE_UV)
                .duration(100 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Ultimate Capacitor (UHV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#110")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.Ultimate_Capacitor_UHV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 10 + 16),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 12),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 64))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 32),
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 5 + 32)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 5)),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 8)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 3)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 22)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 79 + 32)))
                .itemOutputs(setStackSize(KekzTechList.Ultimate_Capacitor_UHV.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(200 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Extremely Ultimate Capacitor (UEV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#111")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.Extremely_Ultimate_Capacitor_UEV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 10 + 16),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 24),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 128))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 15)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 22)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 35)),
                    requiredFluid(MoltenList.Molten_Infinity_Catalyst, 144 * (64 * 18)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 9 + 16)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 4)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 50 + 32)))
                .itemOutputs(setStackSize(KekzTechList.Extremely_Ultimate_Capacitor_UEV.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(250 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Insanely Ultimate Capacitor (UIV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#112")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.Insanely_Ultimate_Capacitor_UIV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 64 * 10 + 16),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 48),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 256))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 64),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 60 + 48)),
                    requiredFluid(MoltenList.Molten_Hypogen, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 38 + 16)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 16)),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 20)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 8 + 48)))
                .itemOutputs(setStackSize(KekzTechList.Insanely_Ultimate_Capacitor_UIV.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(300 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Mega Ultimate Capacitor (UMV)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#113")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.Mega_Ultimate_Capacitor_UMV.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 10 + 16),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 96),
                    setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 512))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 8 + 48)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 34))
                )
                .itemOutputs(setStackSize(KekzTechList.Mega_Ultimate_Capacitor_UMV.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(360 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // "Laser Vacuum Mirror"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#114")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(GTBlockList.Laser_Vacuum_Mirror.copy(), 0))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Chromatic_Glass, 144 * 16)
            )
            .itemOutputs(setStackSize(GTBlockList.Laser_Vacuum_Mirror.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(10 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Magnetic Anchor Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#115")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineCasingList.Magnetic_Anchor_Casing.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 + 48),
                setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 13 + 32))
            .fluidInputs(
                requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 16),
                requiredFluid(MoltenList.Molten_Magmatter, 144 * 16),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 24)),
                requiredFluid(MoltenList.Molten_Shirabon, 144 * (64 * 2 + 16)),
                requiredFluid(MoltenList.Molten_SpaceTime, 144 * 34),
                requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 6)))
            .itemOutputs(setStackSize(MultiMachineCasingList.Magnetic_Anchor_Casing.copy(), 1))
            .eut(RECIPE_UMV)
            .duration(20 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Molecular Coil"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#116")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(TecTechList.Molecular_Coil.copy(), 0))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Europium, 144 * 16),
                requiredFluid(MoltenList.Molten_Osmiridium, 144 * 16)
            )
            .itemOutputs(setStackSize(TecTechList.Molecular_Coil.copy(), 1))
            .eut(RECIPE_UV)
            .duration(25 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // Nanochip Assembly Complex
        {
            // "Nanochip Computational Matrix Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#117")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Nanochip_Computational_Matrix_Casing.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 16))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                    requiredFluid(MoltenList.Molten_Black_Plutonium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Purified_Tengam, 144 * 16))
                .itemOutputs(setStackSize(MultiMachineCasingList.Nanochip_Computational_Matrix_Casing.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Nanochip Firewall Projection Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#118")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.Nanochip_Firewall_Projection_Casing.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 + 16),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 2 + 32))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 4 + 16)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 8 + 32)),
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 5 + 16)),
                    requiredFluid(MoltenList.Molten_Infinity_Catalyst, 144 * (64 * 4)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 2 + 16)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 3 + 48)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 15)))
                .itemOutputs(setStackSize(MultiMachineCasingList.Nanochip_Firewall_Projection_Casing.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // "Naquadah Fuel Refinery"
        {
            // "Advanced Field Restriction Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#119")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Advanced_Field_Restriction_Coil.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 64 * 2 + 32),
                    setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64 * 8))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Awakened_Draconium, 144 * 64),
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 3 + 48)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 7)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 64),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 64),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 10)),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 22 + 32))
                )
                .itemOutputs(setStackSize(GoodGeneratorList.Advanced_Field_Restriction_Coil.copy(), 1))
                .eut(RECIPE_UV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Field Restriction Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#120")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Field_Restriction_Coil.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.LuV, 64 + 48),
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 64 * 4))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 11)),
                    requiredFluid(MoltenList.Molten_Black_Plutonium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Fluxed_Electrum, 144 * 64),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 2 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 6 + 32)),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * (64 * 4 + 32))
                )
                .itemOutputs(setStackSize(GoodGeneratorList.Field_Restriction_Coil.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Naquadah Fuel Refinery Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#121")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Naquadah_Fuel_Refinery_Casing.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Fluxed_Electrum, 144 * 32),
                    requiredFluid(MoltenList.Molten_Iridium, 144 * (64 * 13 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Osmiridium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Trinium, 144 * 32)
                )
                .itemOutputs(setStackSize(GoodGeneratorList.Naquadah_Fuel_Refinery_Casing.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(25 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Temporal Field Restriction Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#122")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Temporal_Field_Restriction_Coil.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 3 + 16),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 16))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * (64 * 2 + 32)),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 9 + 36)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 4)),
                    requiredFluid(MoltenList.Molten_Awakened_Draconium, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Celestial_Tungsten, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 64),
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 10 + 16)))
                .itemOutputs(setStackSize(GoodGeneratorList.Temporal_Field_Restriction_Coil.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Ultimate Field Restriction Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#123")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GoodGeneratorList.Ultimate_Field_Restriction_Coil.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UV, 64 * 3),
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64 * 16))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 64),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 9 + 32)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 16)),
                    requiredFluid(MoltenList.Molten_Infinity_Catalyst, 144 * (64 * 8)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 11 + 32)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 64))
                .itemOutputs(setStackSize(GoodGeneratorList.Ultimate_Field_Restriction_Coil.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // "Particle Beam Guidance Pipe Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#124")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineCasingList.Particle_Beam_Guidance_Pipe_Casing.copy(), 0))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Infinity, 144 * 64),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * 16)
            )
            .itemOutputs(setStackSize(MultiMachineCasingList.Particle_Beam_Guidance_Pipe_Casing.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Precision Field Sync Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#125")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineCasingList.Precision_Field_Sync_Casing.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 2),
                setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 6),
                setStackSize(CircuitList.Engraved_Lapotron_Chip.copy(), 64 * 8 + 32),
                setStackSize(GTItemList.Neutronium_Nanites.copy(), 16))
            .fluidInputs(
                requiredFluid(FluidList.Spatially_Enlarged_Fluid, 144 * 16),
                requiredFluid(FluidList.Tachyon_Rich_Temporal_Fluid, 144 * 16),
                requiredFluid(MoltenList.Molten_Mellion, 144 * 48),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 35 + 32)),
                requiredFluid(MoltenList.Molten_Six_Phased_Copper, 144 * 16),
                requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 * 5 + 32)),
                requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 13 + 40)))
            .itemOutputs(setStackSize(MultiMachineCasingList.Precision_Field_Sync_Casing.copy(), 1))
            .eut(RECIPE_UMV)
            .duration(10 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Protomatter Activation Coil"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#126")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(GoodGeneratorList.Protomatter_Activation_Coil.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UEV, 32),
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 2))
            .fluidInputs(
                requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 64),
                requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 5)),
                requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 32),
                requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 48))
            .itemOutputs(setStackSize(GoodGeneratorList.Protomatter_Activation_Coil.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Quantum Force Transformer"
        {
            // "Neutron Pulse Manipulator"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#127")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Neutron_Pulse_Manipulator.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16),
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64 * 2))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 2 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 4)),
                    requiredFluid(MoltenList.Molten_Thulium, 144 * 16)
                )
                .itemOutputs(setStackSize(GTPPList.Neutron_Pulse_Manipulator.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Neutron Shielding Core"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#128")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Neutron_Shielding_Core.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 16),

                    // Ingot List
                    setStackSize(IngotList.Netherite_Ingot.copy(), 64 * 2))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 4 + 16)),
                    requiredFluid(MoltenList.Molten_Precious_Metals_Alloy, 144 * 32))
                .itemOutputs(setStackSize(GTPPList.Neutron_Shielding_Core.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Cosmic Fabric Manipulator"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#129")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Cosmic_Fabric_Manipulator.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 32),
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64 * 2))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 2 + 16)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 32),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Thulium, 144 * 16))
                .itemOutputs(setStackSize(GTPPList.Cosmic_Fabric_Manipulator.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(75 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Cosmic Fabric Shielding Core"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#130")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Cosmic_Fabric_Shielding_Core.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UEV, 32))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 * 2 + 48)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 32),
                    requiredFluid(MoltenList.Molten_Enriched_Naquadah_Alloy, 144 * 32),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 4 + 16)))
                .itemOutputs(setStackSize(GTPPList.Cosmic_Fabric_Shielding_Core.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(75 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Infinity Infused Manipulator"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#131")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Infinity_Infused_Manipulator.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 48),
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64 * 2))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 32),
                    requiredFluid(MoltenList.Molten_Thulium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 2))
                )
                .itemOutputs(setStackSize(GTPPList.Infinity_Infused_Manipulator.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(90 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Infinity Infused Shielding Core"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#132")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.Infinity_Infused_Shielding_Core.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 32),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 * 2))
                )
                .itemOutputs(setStackSize(GTPPList.Infinity_Infused_Shielding_Core.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(90 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "SpaceTime Continuum Ripper"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#133")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.SpaceTime_Continuum_Ripper.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64),
                    setStackSize(WireList.Superconductor_UMV_Wire_1x.copy(), 64 * 2))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Thulium, 144 * 16)
                )
                .itemOutputs(setStackSize(GTPPList.SpaceTime_Continuum_Ripper.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "SpaceTime Bending Core"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#134")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTPPList.SpaceTime_Bending_Core.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 32))
                .itemOutputs(setStackSize(GTPPList.SpaceTime_Bending_Core.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(120 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // "Quark Exclusion Casing"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#135")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(MultiMachineCasingList.Quark_Exclusion_Casing.copy(), 0),

                // Item List
                setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 16))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Enriched_Holmium, 144 * 16),
                requiredFluid(MoltenList.Molten_Infinity, 144 * 16),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * 16)
            )
            .itemOutputs(setStackSize(MultiMachineCasingList.Quark_Exclusion_Casing.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Rocket Engine Base"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#136")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(AmunRaList.Rocket_Engine_Base.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 32))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                requiredFluid(MoltenList.Molten_Bedrockium, 144 * 32),
                requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 2 + 16)),
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 4 + 48)),
                requiredFluid(MoltenList.Molten_Infinity, 144 * 48),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 32),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 2)),
                requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 2 + 32)))
            .itemOutputs(setStackSize(AmunRaList.Rocket_Engine_Base.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(50 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Rocket Engine Jet"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#137")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(AmunRaList.Rocket_Engine_Jet.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.UV, 16))
            .fluidInputs(
                requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 2)),
                requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 9)),
                requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 23)),
                requiredFluid(MoltenList.Molten_Indalloy_140, 144 * (64 * 32 + 16)),
                requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 2 + 16)),
                requiredFluid(MoltenList.Molten_Ledox, 144 * (64 * 261)),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 64),
                requiredFluid(MoltenList.Molten_Mysterious_Crystal, 144 * (64 * 180)),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 9 + 48)))
            .itemOutputs(setStackSize(AmunRaList.Rocket_Engine_Jet.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(300 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // Solenoid Superconductor Coil
        {
            // "LuV Solenoid Superconductor Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#138")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.LuV_Solenoid_Superconductor_Coil.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_IV_Wire_1x.copy(), 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * 16)
                )
                .itemOutputs(setStackSize(MultiMachineCasingList.LuV_Solenoid_Superconductor_Coil.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "ZPM Solenoid Superconductor Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#139")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.ZPM_Solenoid_Superconductor_Coil.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_LuV_Wire_1x.copy(), 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Europium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 32)
                )
                .itemOutputs(setStackSize(MultiMachineCasingList.ZPM_Solenoid_Superconductor_Coil.copy(), 1))
                .eut(RECIPE_ZPM)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UV Solenoid Superconductor Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#140")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.UV_Solenoid_Superconductor_Coil.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_ZPM_Wire_1x.copy(), 64))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Americium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * 32),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * 32)
                )
                .itemOutputs(setStackSize(MultiMachineCasingList.UV_Solenoid_Superconductor_Coil.copy(), 1))
                .eut(RECIPE_UV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UHV Solenoid Superconductor Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#141")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.UHV_Solenoid_Superconductor_Coil.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UV_Wire_1x.copy(), 64))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * 48)
                )
                .itemOutputs(setStackSize(MultiMachineCasingList.UHV_Solenoid_Superconductor_Coil.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UEV Solenoid Superconductor Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#142")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.UEV_Solenoid_Superconductor_Coil.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UHV_Wire_1x.copy(), 64))
                .fluidInputs(
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 48),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 64),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * 48),
                    requiredFluid(MoltenList.Molten_Metastable_Oganesson, 144 * 16))
                .itemOutputs(setStackSize(MultiMachineCasingList.UEV_Solenoid_Superconductor_Coil.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UIV Solenoid Superconductor Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#143")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.UIV_Solenoid_Superconductor_Coil.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UEV_Wire_1x.copy(), 64))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 16),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * 64),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 16),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * 64),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 + 16)))
                .itemOutputs(setStackSize(MultiMachineCasingList.UIV_Solenoid_Superconductor_Coil.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "UMV Solenoid Superconductor Coil"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#144")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(MultiMachineCasingList.UMV_Solenoid_Superconductor_Coil.copy(), 0),

                    // Item List
                    setStackSize(WireList.Superconductor_UIV_Wire_1x.copy(), 64))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * 64)
                )
                .itemOutputs(setStackSize(MultiMachineCasingList.UMV_Solenoid_Superconductor_Coil.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(20 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // Space Elevator
        {
            // "Space Elevator Base Casing"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#145")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Space_Elevator_Base_Casing.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Americium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Osmiridium, 144 * 16)
                )
                .itemOutputs(setStackSize(GTNHIntergalacticList.Space_Elevator_Base_Casing.copy(), 1))
                .eut(RECIPE_UV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Space Elevator Support Structure"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#146")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Space_Elevator_Support_Structure.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Osmiridium, 144 * 16)
                )
                .itemOutputs(setStackSize(GTNHIntergalacticList.Space_Elevator_Support_Structure.copy(), 1))
                .eut(RECIPE_UV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Space Elevator Internal Structure"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#147")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Space_Elevator_Internal_Structure.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Iridium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * 16)
                )
                .itemOutputs(setStackSize(GTNHIntergalacticList.Space_Elevator_Internal_Structure.copy(), 1))
                .eut(RECIPE_UV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Space Elevator Motor MK-I"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#148")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Space_Elevator_Motor_MKI.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Americium, 144 * (64 * 3 + 16)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * 48),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Osmiridium, 144 * 32)
                )
                .itemOutputs(setStackSize(GTNHIntergalacticList.Space_Elevator_Motor_MKI.copy(), 1))
                .eut(RECIPE_UV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Space Elevator Motor MK-II"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#149")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Space_Elevator_Motor_MKII.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 + 16))
                )
                .itemOutputs(setStackSize(GTNHIntergalacticList.Space_Elevator_Motor_MKII.copy(), 1))
                .eut(RECIPE_UHV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Space Elevator Motor MK-III"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#150")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Space_Elevator_Motor_MKIII.copy(), 0))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 32),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 32),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 4)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * 16))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Space_Elevator_Motor_MKIII.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Space Elevator Motor MK-IV"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#151")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Space_Elevator_Motor_MKIV.copy(), 0))
                .fluidInputs(
                    requiredFluid(FluidList.Dimensionally_Shifted_Superfluid, 1000 * 48),
                    requiredFluid(FluidList.Mutated_Living_Solder, 144 * (64 + 32)),
                    requiredFluid(MoltenList.Molten_Attuned_Tengam, 144 * 64),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * 16),
                    requiredFluid(MoltenList.Molten_Proto_Halkonite_Steel_Base, 144 * (64 * 4)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * (64 + 32)))
                .itemOutputs(setStackSize(GTNHIntergalacticList.Space_Elevator_Motor_MKIV.copy(), 1))
                .eut(RECIPE_UIV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "Space Elevator Motor MK-V"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#152")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(GTNHIntergalacticList.Space_Elevator_Motor_MKV.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * 16),
                    requiredFluid(MoltenList.Molten_SpaceTime, 144 * (64 + 32))
                )
                .itemOutputs(setStackSize(GTNHIntergalacticList.Space_Elevator_Motor_MKV.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(60 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }

        // "Super Stock Replenisher"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#153")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(AE2FluidCraftingList.Super_Stock_Replenisher.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 32))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Americium, 144 * 64),
                requiredFluid(MoltenList.Molten_Samarium, 144 * 64),
                requiredFluid(MoltenList.Molten_Mysterious_Crystal, 144 * (64 + 32)),
                requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * 32),
                requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                requiredFluid(MoltenList.Molten_Naquadria, 144 * 32),
                requiredFluid(MoltenList.Molten_Neutronium, 144 * 16),
                requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * 16),
                requiredFluid(MoltenList.Molten_Osmium, 144 * 32),
                requiredFluid(MoltenList.Molten_Platinum, 144 * 16),
                requiredFluid(MoltenList.Molten_Rhodium_Plated_Palladium, 144 * 48),
                requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * (64 * 2 + 16))
            )
            .itemOutputs(setStackSize(AE2FluidCraftingList.Super_Stock_Replenisher.copy(), 1))
            .eut(RECIPE_UV)
            .duration(30 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // "Target Receptacle"
        ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#154")
            .itemInputsUnsafe(
                GTUtility.getIntegratedCircuit(1),
                setStackSize(GTNHLanthanidesList.Target_Receptacle.copy(), 0),

                // Item List
                getMaterialInput(OrePrefixes.circuit, Materials.IV, 48))
            .fluidInputs(
                requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * 32)
            )
            .itemOutputs(setStackSize(GTNHLanthanidesList.Target_Receptacle.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(60 * SECONDS)
            .addTo(AssemblyLineFluidRecipe);

        // TFFT Storage Field Block
        {
            // "TFFT Storage Field Block (Tier VI)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#155")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.TFFT_Storage_Field_Block_TierVI.copy(), 0))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Iridium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * 32),
                    requiredFluid(MoltenList.Molten_Niobium_Titanium, 144 * 32)
                )
                .itemOutputs(setStackSize(KekzTechList.TFFT_Storage_Field_Block_TierVI.copy(), 1))
                .eut(RECIPE_LuV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "TFFT Storage Field Block (Tier VII)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#156")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.TFFT_Storage_Field_Block_TierVII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.ZPM, 48))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Americium, 144 * 48),
                    requiredFluid(MoltenList.Molten_Gallium, 144 * (64 * 12)),
                    requiredFluid(MoltenList.Molten_Infinity, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Mysterious_Crystal, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * 16),
                    requiredFluid(MoltenList.Molten_Neutronium, 144 * 16),
                    requiredFluid(MoltenList.Molten_Yttrium_Barium_Cuprate, 144 * (64 + 32))
                )
                .itemOutputs(setStackSize(KekzTechList.TFFT_Storage_Field_Block_TierVII.copy(), 1))
                .eut(RECIPE_UV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "TFFT Storage Field Block (Tier VIII)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#157")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.TFFT_Storage_Field_Block_TierVIII.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UHV, 64 * 2 + 48))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Awakened_Draconium, 144 * 32),
                    requiredFluid(MoltenList.Molten_Bedrockium, 144 * (64 * 2)),
                    requiredFluid(MoltenList.Molten_Cosmic_Neutronium, 144 * (64 * 2 + 16)),
                    requiredFluid(MoltenList.Molten_Europium, 144 * (64 * 32)),
                    requiredFluid(MoltenList.Molten_Infinity_Catalyst, 144 * 32),
                    requiredFluid(MoltenList.Molten_Samarium, 144 * (64 * 2 + 32)),
                    requiredFluid(MoltenList.Molten_Naquadah_Alloy, 144 * (64 * 21 + 48)),
                    requiredFluid(MoltenList.Molten_Naquadah, 144 * 16),
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 28 + 16))
                )
                .itemOutputs(setStackSize(KekzTechList.TFFT_Storage_Field_Block_TierVIII.copy(), 1))
                .eut(RECIPE_UEV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "TFFT Storage Field Block (Tier IX)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#158")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.TFFT_Storage_Field_Block_TierIX.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UIV, 64 * 2 + 32))
                .fluidInputs(
                    requiredFluid(MoltenList.Molten_Naquadria, 144 * (64 * 72 + 16)),
                    requiredFluid(MoltenList.Molten_Transcendent_Metal, 144 * 48)
                )
                .itemOutputs(setStackSize(KekzTechList.TFFT_Storage_Field_Block_TierIX.copy(), 1))
                .eut(RECIPE_UMV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);

            // "TFFT Storage Field Block (Tier X)"
            ChaosAssemblyRecipeBuilder.builder("ChaosAssemblyLine_CasingRecipe_Fluid#159")
                .itemInputsUnsafe(
                    GTUtility.getIntegratedCircuit(1),
                    setStackSize(KekzTechList.TFFT_Storage_Field_Block_TierX.copy(), 0),

                    // Item List
                    getMaterialInput(OrePrefixes.circuit, Materials.UMV, 64 * 3))
                .itemOutputs(setStackSize(KekzTechList.TFFT_Storage_Field_Block_TierX.copy(), 1))
                .eut(RECIPE_UXV)
                .duration(30 * SECONDS)
                .addTo(AssemblyLineFluidRecipe);
        }
    }
}
