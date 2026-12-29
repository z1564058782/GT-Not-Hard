package Recipes.ChaosRecipes;

import static Recipes.ChaosRecipes.ChaosRecipeMap.SpecialCompressRecipes_BHC;
import static Recipes.ChaosRecipes.ChaosRecipeMap.SpecialCompressRecipes_HIP;
import static gregtech.api.enums.TierEU.RECIPE_EV;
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
import static util.Utils.setStackSize;

import EnumList.EnumItemList.EnumGTList.CircuitList;
import EnumList.EnumItemList.EnumGTList.GTItemList;
import EnumList.EnumItemList.EnumMaterialList.BlockList;
import EnumList.EnumItemList.EnumMaterialList.PlateList;
import EnumList.EnumItemList.EnumMaterialList.SuperdensePlateList;
import EnumList.EnumItemList.EnumModList.KubaTechList;
import EnumList.EnumItemList.EnumModList.TecTechList;
import EnumList.EnumItemList.EnumOreProductList.IngotList;
import gregtech.api.enums.GTValues;

public class ChaosSpecialCompressRecipes {

    public static void addSpecialCompressRecipes_HIP() {
        // Superdense Polyethylene Sheet
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Polyethylene_PE_Sheet.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Polyethylene_PE_Sheet.copy(), 1))
            .eut(96)
            .duration(128)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Polycaprolactam Sheet
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Polycaprolactam_PCL_Sheet.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Polycaprolactam_PCL_Sheet.copy(), 1))
            .eut(96)
            .duration(8 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Styrene-Butadiene Rubber Sheet
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Styrene_Butadiene_Rubber_SBR_Sheet.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Styrene_Butadiene_Rubber_SBR_Sheet.copy(), 1))
            .eut(96)
            .duration(8 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Rubber Sheet
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Rubber_Sheet.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Rubber_Sheet.copy(), 1))
            .eut(96)
            .duration(8 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Epoxid Sheet
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Epoxid_Sheet.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Epoxid_Sheet.copy(), 1))
            .eut(96)
            .duration(192)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Fiber-Reinforced Epoxy Resin Sheet
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Fiber_Reinforced_Epoxy_Resin_Sheet.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Fiber_Reinforced_Epoxy_Resin_Sheet.copy(), 1))
            .eut(96)
            .duration(192)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Polystyrene Sheet
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Polystyrene_PS_Sheet.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Polystyrene_PS_Sheet.copy(), 1))
            .eut(96)
            .duration(192)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Lithium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Lithium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Lithium_Plate.copy(), 1))
            .eut(96)
            .duration(224)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Silicone Rubber Sheet
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Silicone_Rubber_Sheet.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Silicone_Rubber_Sheet.copy(), 1))
            .eut(96)
            .duration(224)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Polybenzimidazole Sheet
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Polybenzimidazole_PBI_Sheet.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Polybenzimidazole_PBI_Sheet.copy(), 1))
            .eut(96)
            .duration(256)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Beryllium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Beryllium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Beryllium_Plate.copy(), 1))
            .eut(96)
            .duration(288)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Polyphenylene Sulfide Sheet
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Polyphenylene_Sulfide_PPS_Sheet.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Polyphenylene_Sulfide_PPS_Sheet.copy(), 1))
            .eut(96)
            .duration(288)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Polyvinyl Chloride Sheet
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Polyvinyl_Chloride_PVC_Sheet.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Polyvinyl_Chloride_PVC_Sheet.copy(), 1))
            .eut(96)
            .duration(16 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Carbon Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Carbon_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Carbon_Plate.copy(), 1))
            .eut(96)
            .duration(384)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Chrysotile Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Chrysotile_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Chrysotile_Plate.copy(), 1))
            .eut(96)
            .duration(24 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Polytetrafluoroethylene Sheet
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Polytetrafluoroethylene_PTFE_Sheet.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Polytetrafluoroethylene_PTFE_Sheet.copy(), 1))
            .eut(96)
            .duration(512)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Magnesium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Magnesium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Magnesium_Plate.copy(), 1))
            .eut(96)
            .duration(768)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Magnalium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Magnalium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Magnalium_Plate.copy(), 1))
            .eut(96)
            .duration(40 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Aluminium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Aluminium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Aluminium_Plate.copy(), 1))
            .eut(96)
            .duration(832)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Dark Steel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Dark_Steel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Dark_Steel_Plate.copy(), 1))
            .eut(96)
            .duration(864)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Raw Silicon Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Raw_Silicon_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Raw_Silicon_Plate.copy(), 1))
            .eut(96)
            .duration(896)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Chromium Dioxide Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Chromium_Dioxide_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Chromium_Dioxide_Plate.copy(), 1))
            .eut(96)
            .duration(896)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Duralumin Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Duralumin_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Duralumin_Plate.copy(), 1))
            .eut(96)
            .duration(1056)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Nickel-Zinc Ferrite Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Nickel_Zinc_Ferrite_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Nickel_Zinc_Ferrite_Plate.copy(), 1))
            .eut(96)
            .duration(1056)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Nickel Aluminide Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Nickel_Aluminide_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Nickel_Aluminide_Plate.copy(), 1))
            .eut(96)
            .duration(1088)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Electrical Steel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Electrical_Steel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Electrical_Steel_Plate.copy(), 1))
            .eut(96)
            .duration(1152)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Potassium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Potassium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Potassium_Plate.copy(), 1))
            .eut(96)
            .duration(1248)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Kanthal Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Kanthal_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Kanthal_Plate.copy(), 1))
            .eut(96)
            .duration(1408)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Scandium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Scandium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Scandium_Plate.copy(), 1))
            .eut(96)
            .duration(72 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Redstone Alloy Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Redstone_Alloy_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Redstone_Alloy_Plate.copy(), 1))
            .eut(96)
            .duration(72 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Clay Compound Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Clay_Compound_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Clay_Compound_Plate.copy(), 1))
            .eut(96)
            .duration(72 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Titanium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Titanium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Titanium_Plate.copy(), 1))
            .eut(96)
            .duration(1536)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Desh Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Desh_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Desh_Plate.copy(), 1))
            .eut(96)
            .duration(1568)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Vanadium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Vanadium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Vanadium_Plate.copy(), 1))
            .eut(96)
            .duration(1632)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Yttrium Barium Cuprate Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Yttrium_Barium_Cuprate_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Yttrium_Barium_Cuprate_Plate.copy(), 1))
            .eut(96)
            .duration(1632)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Chrome Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Chrome_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Chrome_Plate.copy(), 1))
            .eut(96)
            .duration(1664)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Obzinite Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Obzinite_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Obzinite_Plate.copy(), 1))
            .eut(96)
            .duration(1696)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Realgar Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Realgar_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Realgar_Plate.copy(), 1))
            .eut(96)
            .duration(1696)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Niobium Nitride Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Niobium_Nitride_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Niobium_Nitride_Plate.copy(), 1))
            .eut(96)
            .duration(1728)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Manganese Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Manganese_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Manganese_Plate.copy(), 1))
            .eut(96)
            .duration(88 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Stainless Steel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Stainless_Steel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Stainless_Steel_Plate.copy(), 1))
            .eut(96)
            .duration(88 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Vanadium-Gallium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Vanadium_Gallium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Vanadium_Gallium_Plate.copy(), 1))
            .eut(96)
            .duration(88 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Vanadiumsteel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Vanadiumsteel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Vanadiumsteel_Plate.copy(), 1))
            .eut(96)
            .duration(88 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Superconductor Base HV Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Superconductor_Base_HV_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Superconductor_Base_HV_Plate.copy(), 1))
            .eut(96)
            .duration(88 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Superconductor Base LuV Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Superconductor_Base_LuV_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Superconductor_Base_LuV_Plate.copy(), 1))
            .eut(96)
            .duration(88 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Iron Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Iron_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Iron_Plate.copy(), 1))
            .eut(96)
            .duration(1792)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Invar Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Invar_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Invar_Plate.copy(), 1))
            .eut(96)
            .duration(1792)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Cast Iron Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Cast_Iron_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Cast_Iron_Plate.copy(), 1))
            .eut(96)
            .duration(1792)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Steel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Steel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Steel_Plate.copy(), 1))
            .eut(96)
            .duration(1792)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Pig Iron Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Pig_Iron_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Pig_Iron_Plate.copy(), 1))
            .eut(96)
            .duration(1792)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Nichrome Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Nichrome_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Nichrome_Plate.copy(), 1))
            .eut(96)
            .duration(1792)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Damascus Steel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Damascus_Steel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Damascus_Steel_Plate.copy(), 1))
            .eut(96)
            .duration(1792)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Magnetic Iron Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Magnetic_Iron_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Magnetic_Iron_Plate.copy(), 1))
            .eut(96)
            .duration(1792)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Magnetic Steel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Magnetic_Steel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Magnetic_Steel_Plate.copy(), 1))
            .eut(96)
            .duration(1792)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Deep Iron Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Deep_Iron_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Deep_Iron_Plate.copy(), 1))
            .eut(96)
            .duration(1792)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Superconductor Base MV Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Superconductor_Base_MV_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Superconductor_Base_MV_Plate.copy(), 1))
            .eut(96)
            .duration(1792)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Nickel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Nickel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Nickel_Plate.copy(), 1))
            .eut(96)
            .duration(1856)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Cobalt Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Cobalt_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Cobalt_Plate.copy(), 1))
            .eut(96)
            .duration(1888)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Ironwood Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Ironwood_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Ironwood_Plate.copy(), 1))
            .eut(96)
            .duration(1888)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Cupronickel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Cupronickel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Cupronickel_Plate.copy(), 1))
            .eut(96)
            .duration(96 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Ultimet Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Ultimet_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Ultimet_Plate.copy(), 1))
            .eut(96)
            .duration(1952)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Pulsating Iron Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Pulsating_Iron_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Pulsating_Iron_Plate.copy(), 1))
            .eut(96)
            .duration(1952)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Copper Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Copper_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Copper_Plate.copy(), 1))
            .eut(96)
            .duration(2016)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Brass Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Brass_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Brass_Plate.copy(), 1))
            .eut(96)
            .duration(2016)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Annealed Copper Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Annealed_Copper_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Annealed_Copper_Plate.copy(), 1))
            .eut(96)
            .duration(2016)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Black Steel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Black_Steel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Black_Steel_Plate.copy(), 1))
            .eut(96)
            .duration(2048)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Zinc Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Zinc_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Zinc_Plate.copy(), 1))
            .eut(96)
            .duration(104 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Meteoric Iron Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Meteoric_Iron_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Meteoric_Iron_Plate.copy(), 1))
            .eut(96)
            .duration(2176)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Meteoric Steel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Meteoric_Steel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Meteoric_Steel_Plate.copy(), 1))
            .eut(96)
            .duration(2176)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Cobalt Brass Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Cobalt_Brass_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Cobalt_Brass_Plate.copy(), 1))
            .eut(96)
            .duration(2176)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Red Steel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Red_Steel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Red_Steel_Plate.copy(), 1))
            .eut(96)
            .duration(2208)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Conductive Iron Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Conductive_Iron_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Conductive_Iron_Plate.copy(), 1))
            .eut(96)
            .duration(2208)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Gallium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Gallium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Gallium_Plate.copy(), 1))
            .eut(96)
            .duration(112 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Knightmetal Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Knightmetal_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Knightmetal_Plate.copy(), 1))
            .eut(96)
            .duration(112 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Niobium-Titanium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Niobium_Titanium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Niobium_Titanium_Plate.copy(), 1))
            .eut(96)
            .duration(2272)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Indium Gallium Phosphide Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Indium_Gallium_Phosphide_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Indium_Gallium_Phosphide_Plate.copy(), 1))
            .eut(96)
            .duration(2272)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Gallium Arsenide Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Gallium_Arsenide_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Gallium_Arsenide_Plate.copy(), 1))
            .eut(96)
            .duration(2304)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Arsenic Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Arsenic_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Arsenic_Plate.copy(), 1))
            .eut(96)
            .duration(120 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Blue Steel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Blue_Steel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Blue_Steel_Plate.copy(), 1))
            .eut(96)
            .duration(120 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Bronze Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Bronze_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Bronze_Plate.copy(), 1))
            .eut(96)
            .duration(2432)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Radox Polymer Sheet
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Radox_Polymer_Sheet.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Radox_Polymer_Sheet.copy(), 1))
            .eut(96)
            .duration(2464)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Steeleaf Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Steeleaf_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Steeleaf_Plate.copy(), 1))
            .eut(96)
            .duration(2496)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Manyullyn Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Manyullyn_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Manyullyn_Plate.copy(), 1))
            .eut(96)
            .duration(2496)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Energetic Silver Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Energetic_Silver_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Energetic_Silver_Plate.copy(), 1))
            .eut(96)
            .duration(128 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense HSS-E Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.HSSE_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_HSSE_Plate.copy(), 1))
            .eut(96)
            .duration(2592)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Rubidium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Rubidium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Rubidium_Plate.copy(), 1))
            .eut(96)
            .duration(136 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Strontium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Strontium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Strontium_Plate.copy(), 1))
            .eut(96)
            .duration(2784)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Tin Alloy Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Tin_Alloy_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Tin_Alloy_Plate.copy(), 1))
            .eut(96)
            .duration(2784)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Yttrium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Yttrium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Yttrium_Plate.copy(), 1))
            .eut(96)
            .duration(2848)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Bismuth Bronze Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Bismuth_Bronze_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Bismuth_Bronze_Plate.copy(), 1))
            .eut(96)
            .duration(2944)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Niobium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Niobium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Niobium_Plate.copy(), 1))
            .eut(96)
            .duration(3008)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Molybdenum Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Molybdenum_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Molybdenum_Plate.copy(), 1))
            .eut(96)
            .duration(152 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Tungstencarbide Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Tungstencarbide_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Tungstencarbide_Plate.copy(), 1))
            .eut(96)
            .duration(3104)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Vivid Alloy Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Vivid_Alloy_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Vivid_Alloy_Plate.copy(), 1))
            .eut(96)
            .duration(3104)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Hellish Metal Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Hellish_Metal_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Hellish_Metal_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Manasteel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Manasteel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Manasteel_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Terrasteel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Terrasteel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Terrasteel_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Elven Elementium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Elven_Elementium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Elven_Elementium_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Gaia Spirit Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Gaia_Spirit_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Gaia_Spirit_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Sunnarium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Sunnarium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Sunnarium_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Adamantium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Adamantium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Adamantium_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Fluxed Electrum Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Fluxed_Electrum_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Fluxed_Electrum_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Infused Gold Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Infused_Gold_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Infused_Gold_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Naquadah Alloy Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Naquadah_Alloy_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Naquadah_Alloy_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Enriched Naquadah Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Enriched_Naquadah_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Enriched_Naquadah_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Naquadria Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Naquadria_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Naquadria_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Duranium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Duranium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Duranium_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Deep Dark Iron Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Deep_Dark_Iron_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Deep_Dark_Iron_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Fiery Steel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Fiery_Steel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Fiery_Steel_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Sterling Silver Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Sterling_Silver_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Sterling_Silver_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Black Bronze Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Black_Bronze_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Black_Bronze_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Shadow Metal Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Shadow_Metal_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Shadow_Metal_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense HSS-G Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.HSSG_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_HSSG_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Ardite Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Ardite_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Ardite_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Reinforced Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Reinforced_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Reinforced_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Galgadorian Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Galgadorian_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Galgadorian_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Enhanced Galgadorian Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Enhanced_Galgadorian_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Enhanced_Galgadorian_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Mytryl Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Mytryl_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Mytryl_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Black Plutonium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Black_Plutonium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Black_Plutonium_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Callisto Ice Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Callisto_Ice_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Callisto_Ice_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Ledox Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Ledox_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Ledox_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Quantium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Quantium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Quantium_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Mysterious Crystal Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Mysterious_Crystal_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Mysterious_Crystal_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Alduorite Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Alduorite_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Alduorite_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Rubracium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Rubracium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Rubracium_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Vulcanite Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Vulcanite_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Vulcanite_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Force Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Force_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Force_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Enriched Holmium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Enriched_Holmium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Enriched_Holmium_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Kevlar Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Kevlar_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Kevlar_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Endium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Endium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Endium_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Silicon Solar Grade (Poly SI) Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Silicon_Solar_Grade_Poly_SI_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Silicon_Solar_Grade_Poly_SI_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Trinium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Trinium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Trinium_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Vyroxeres Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Vyroxeres_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Vyroxeres_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Ceruclase Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Ceruclase_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Ceruclase_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Tartarite Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Tartarite_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Tartarite_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Orichalcum Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Orichalcum_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Orichalcum_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Void Metal Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Void_Metal_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Void_Metal_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Draconium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Draconium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Draconium_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Awakened Draconium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Awakened_Draconium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Awakened_Draconium_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Blood Infused Iron Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Blood_Infused_Iron_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Blood_Infused_Iron_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Ichorium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Ichorium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Ichorium_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Superconductor Base IV Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Superconductor_Base_IV_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Superconductor_Base_IV_Plate.copy(), 1))
            .eut(96)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Soularium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Soularium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Soularium_Plate.copy(), 1))
            .eut(96)
            .duration(3264)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense End Steel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.End_Steel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_End_Steel_Plate.copy(), 1))
            .eut(96)
            .duration(3264)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Palladium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Palladium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Palladium_Plate.copy(), 1))
            .eut(96)
            .duration(3392)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Silver Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Silver_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Silver_Plate.copy(), 1))
            .eut(96)
            .duration(3424)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Vibrant Alloy Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Vibrant_Alloy_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Vibrant_Alloy_Plate.copy(), 1))
            .eut(96)
            .duration(3424)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Energetic Alloy Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Energetic_Alloy_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Energetic_Alloy_Plate.copy(), 1))
            .eut(96)
            .duration(3488)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense TPV-Alloy Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.TPV_Alloy_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_TPV_Alloy_Plate.copy(), 1))
            .eut(96)
            .duration(3552)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Indium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Indium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Indium_Plate.copy(), 1))
            .eut(96)
            .duration(3648)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Blue Alloy Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Blue_Alloy_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Blue_Alloy_Plate.copy(), 1))
            .eut(96)
            .duration(184 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Tin Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Tin_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Tin_Plate.copy(), 1))
            .eut(96)
            .duration(3776)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Soldering Alloy Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Soldering_Alloy_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Soldering_Alloy_Plate.copy(), 1))
            .eut(96)
            .duration(3776)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Tungstensteel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Tungstensteel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Tungstensteel_Plate.copy(), 1))
            .eut(96)
            .duration(3808)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Antimony Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Antimony_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Antimony_Plate.copy(), 1))
            .eut(96)
            .duration(3872)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Astral Silver Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Astral_Silver_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Astral_Silver_Plate.copy(), 1))
            .eut(96)
            .duration(3936)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Tellurium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Tellurium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Tellurium_Plate.copy(), 1))
            .eut(96)
            .duration(4064)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Enderium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Enderium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Enderium_Plate.copy(), 1))
            .eut(96)
            .duration(4128)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense HSS-S Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.HSSS_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_HSSS_Plate.copy(), 1))
            .eut(96)
            .duration(4128)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Shadow Iron Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Shadow_Iron_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Shadow_Iron_Plate.copy(), 1))
            .eut(96)
            .duration(4192)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Shadow Steel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Shadow_Steel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Shadow_Steel_Plate.copy(), 1))
            .eut(96)
            .duration(4192)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Caesium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Caesium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Caesium_Plate.copy(), 1))
            .eut(96)
            .duration(4224)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Barium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Barium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Barium_Plate.copy(), 1))
            .eut(96)
            .duration(4384)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Lanthanum Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Lanthanum_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Lanthanum_Plate.copy(), 1))
            .eut(96)
            .duration(4416)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Cerium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Cerium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Cerium_Plate.copy(), 1))
            .eut(96)
            .duration(224 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Praseodymium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Praseodymium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Praseodymium_Plate.copy(), 1))
            .eut(96)
            .duration(224 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Enderium Base Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Enderium_Base_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Enderium_Base_Plate.copy(), 1))
            .eut(96)
            .duration(224 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Neodymium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Neodymium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Neodymium_Plate.copy(), 1))
            .eut(96)
            .duration(4608)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Promethium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Promethium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Promethium_Plate.copy(), 1))
            .eut(96)
            .duration(4608)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Magnetic Neodymium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Magnetic_Neodymium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Magnetic_Neodymium_Plate.copy(), 1))
            .eut(96)
            .duration(4608)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Samarium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Samarium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Samarium_Plate.copy(), 1))
            .eut(96)
            .duration(240 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Magnetic Samarium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Magnetic_Samarium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Magnetic_Samarium_Plate.copy(), 1))
            .eut(96)
            .duration(240 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Europium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Europium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Europium_Plate.copy(), 1))
            .eut(96)
            .duration(4832)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Electrum Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Electrum_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Electrum_Plate.copy(), 1))
            .eut(96)
            .duration(4832)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Melodic Alloy Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Melodic_Alloy_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Melodic_Alloy_Plate.copy(), 1))
            .eut(96)
            .duration(4928)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Thaumium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Thaumium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Thaumium_Plate.copy(), 1))
            .eut(96)
            .duration(4992)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Vinteum Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Vinteum_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Vinteum_Plate.copy(), 1))
            .eut(96)
            .duration(4992)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Gadolinium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Gadolinium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Gadolinium_Plate.copy(), 1))
            .eut(96)
            .duration(5024)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Terbium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Terbium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Terbium_Plate.copy(), 1))
            .eut(96)
            .duration(5056)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Dysprosium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Dysprosium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Dysprosium_Plate.copy(), 1))
            .eut(96)
            .duration(5184)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Holmium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Holmium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Holmium_Plate.copy(), 1))
            .eut(96)
            .duration(5248)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Erbium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Erbium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Erbium_Plate.copy(), 1))
            .eut(96)
            .duration(5344)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Thulium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Thulium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Thulium_Plate.copy(), 1))
            .eut(96)
            .duration(5376)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Rose Gold Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Rose_Gold_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Rose_Gold_Plate.copy(), 1))
            .eut(96)
            .duration(5408)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Ytterbium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Ytterbium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Ytterbium_Plate.copy(), 1))
            .eut(96)
            .duration(5536)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Lutetium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Lutetium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Lutetium_Plate.copy(), 1))
            .eut(96)
            .duration(5568)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Tantalum Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Tantalum_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Tantalum_Plate.copy(), 1))
            .eut(96)
            .duration(288 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Mithril Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Mithril_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Mithril_Plate.copy(), 1))
            .eut(96)
            .duration(5824)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Superconductor Base ZPM Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Superconductor_Base_ZPM_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Superconductor_Base_ZPM_Plate.copy(), 1))
            .eut(96)
            .duration(5824)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Tungsten Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Tungsten_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Tungsten_Plate.copy(), 1))
            .eut(96)
            .duration(5856)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Battery Alloy Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Battery_Alloy_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Battery_Alloy_Plate.copy(), 1))
            .eut(96)
            .duration(6048)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Osmium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Osmium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Osmium_Plate.copy(), 1))
            .eut(96)
            .duration(304 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Osmiridium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Osmiridium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Osmiridium_Plate.copy(), 1))
            .eut(96)
            .duration(6112)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Iridium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Iridium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Iridium_Plate.copy(), 1))
            .eut(96)
            .duration(6144)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Stellar Alloy Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Stellar_Alloy_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Stellar_Alloy_Plate.copy(), 1))
            .eut(96)
            .duration(6208)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Platinum Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Platinum_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Platinum_Plate.copy(), 1))
            .eut(96)
            .duration(312 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Gold Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Gold_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Gold_Plate.copy(), 1))
            .eut(96)
            .duration(6272)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Oriharukon Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Oriharukon_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Oriharukon_Plate.copy(), 1))
            .eut(96)
            .duration(6432)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Superconductor Base EV Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Superconductor_Base_EV_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Superconductor_Base_EV_Plate.copy(), 1))
            .eut(96)
            .duration(328 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Lead Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Lead_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Lead_Plate.copy(), 1))
            .eut(96)
            .duration(6624)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Bismuth Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Bismuth_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Bismuth_Plate.copy(), 1))
            .eut(96)
            .duration(6656)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Thorium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Thorium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Thorium_Plate.copy(), 1))
            .eut(96)
            .duration(368 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Uranium 235 Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Uranium_235_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Uranium_235_Plate.copy(), 1))
            .eut(96)
            .duration(376 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Uranium 238 Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Uranium_238_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Uranium_238_Plate.copy(), 1))
            .eut(96)
            .duration(7616)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Plutonium 241 Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Plutonium_241_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Plutonium_241_Plate.copy(), 1))
            .eut(96)
            .duration(7776)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Americium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Americium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Americium_Plate.copy(), 1))
            .eut(96)
            .duration(392 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Plutonium 239 Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Plutonium_239_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Plutonium_239_Plate.copy(), 1))
            .eut(96)
            .duration(7872)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Flerovium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Flerovium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Flerovium_Plate.copy(), 1))
            .eut(96)
            .duration(9248)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Tritanium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Tritanium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Tritanium_Plate.copy(), 1))
            .eut(96)
            .duration(10336)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Naquadah Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Naquadah_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Naquadah_Plate.copy(), 1))
            .eut(96)
            .duration(528 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Crystalline Alloy Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Crystalline_Alloy_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Crystalline_Alloy_Plate.copy(), 1))
            .eut(96)
            .duration(10912)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Red Alloy Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Red_Alloy_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Red_Alloy_Plate.copy(), 1))
            .eut(96)
            .duration(12896)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Crystalline Pink Slime Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Crystalline_Pink_Slime_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Crystalline_Pink_Slime_Plate.copy(), 1))
            .eut(96)
            .duration(17728)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Bedrockium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Bedrockium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Bedrockium_Plate.copy(), 1))
            .eut(RECIPE_EV)
            .duration(32 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense MAR-M200 Steel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.MAR_M200_Steel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_MAR_M200_Steel_Plate.copy(), 1))
            .eut(RECIPE_EV)
            .duration(2624)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Rhodium-Plated Palladium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Rhodium_Plated_Palladium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Rhodium_Plated_Palladium_Plate.copy(), 1))
            .eut(RECIPE_EV)
            .duration(168 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Ruridit Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Ruridit_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Ruridit_Plate.copy(), 1))
            .eut(RECIPE_EV)
            .duration(4192)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Mu-metal Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Mu_metal_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Mu_metal_Plate.copy(), 1))
            .eut(RECIPE_EV)
            .duration(288 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Ademic Steel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Ademic_Steel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Ademic_Steel_Plate.copy(), 1))
            .eut(RECIPE_IV)
            .duration(1056)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Atomic Separation Catalyst Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Atomic_Separation_Catalyst_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Atomic_Separation_Catalyst_Plate.copy(), 1))
            .eut(RECIPE_IV)
            .duration(8288)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense MAR-Ce-M200 Steel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.MAR_Ce_M200_Steel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_MAR_Ce_M200_Steel_Plate.copy(), 1))
            .eut(RECIPE_IV)
            .duration(12544)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Neutronium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Neutronium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Neutronium_Plate.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(160 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense High Durability Compound Steel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.High_Durability_Compound_Steel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_High_Durability_Compound_Steel_Plate.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(3424)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Superconductor Base UV Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Superconductor_Base_UV_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Superconductor_Base_UV_Plate.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(224 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Extremely Unstable Naquadah Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Extremely_Unstable_Naquadah_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Extremely_Unstable_Naquadah_Plate.copy(), 1))
            .eut(RECIPE_LuV)
            .duration(392 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Laurenium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Laurenium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Laurenium_Plate.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(176)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Tairitsu Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Tairitsu_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Tairitsu_Plate.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(2976)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Prismatic Naquadah Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Prismatic_Naquadah_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Prismatic_Naquadah_Plate.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Shijima Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Shijima_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Shijima_Plate.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Churitsu Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Churitsu_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Churitsu_Plate.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Cosmic Neutronium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Cosmic_Neutronium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Cosmic_Neutronium_Plate.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Adamantium Alloy Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Adamantium_Alloy_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Adamantium_Alloy_Plate.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(4992)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Superconductor Base UHV Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Superconductor_Base_UHV_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Superconductor_Base_UHV_Plate.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(5792)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Enriched Naquadah Alloy Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Enriched_Naquadah_Alloy_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Enriched_Naquadah_Alloy_Plate.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(5952)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Netherite Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Netherite_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Netherite_Plate.copy(), 1))
            .eut(RECIPE_ZPM)
            .duration(500 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Botmium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Botmium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Botmium_Plate.copy(), 1))
            .eut(RECIPE_UV)
            .duration(11 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Advanced Nitinol Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Advanced_Nitinol_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Advanced_Nitinol_Plate.copy(), 1))
            .eut(RECIPE_UV)
            .duration(364)
            .addTo(SpecialCompressRecipes_HIP);

        // Block of Ichorium
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(IngotList.Ichorium_Ingot.copy(), 9))
            .itemOutputs(setStackSize(BlockList.Block_of_Ichorium.copy(), 1))
            .eut(RECIPE_UV)
            .duration(120 * SECONDS)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Purified Tengam Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Purified_Tengam_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Purified_Tengam_Plate.copy(), 1))
            .eut(RECIPE_UV)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Attuned Tengam Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Attuned_Tengam_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Attuned_Tengam_Plate.copy(), 1))
            .eut(RECIPE_UV)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Infinity Catalyst Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Infinity_Catalyst_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Infinity_Catalyst_Plate.copy(), 1))
            .eut(RECIPE_UV)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Infinity Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Infinity_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Infinity_Plate.copy(), 1))
            .eut(RECIPE_UV)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Superconductor Base UEV Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Superconductor_Base_UEV_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Superconductor_Base_UEV_Plate.copy(), 1))
            .eut(RECIPE_UV)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Abyssal Alloy Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Abyssal_Alloy_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Abyssal_Alloy_Plate.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(156)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Chromatic Glass Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Chromatic_Glass_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Chromatic_Glass_Plate.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(364)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Celestial Tungsten Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Celestial_Tungsten_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Celestial_Tungsten_Plate.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(1044)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Astral Titanium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Astral_Titanium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Astral_Titanium_Plate.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(1112)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Rhugnor Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Rhugnor_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Rhugnor_Plate.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(1304)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Superconductor Base UIV Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Superconductor_Base_UIV_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Superconductor_Base_UIV_Plate.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(3136)
            .addTo(SpecialCompressRecipes_HIP);

        // Superdense Precious Metals Alloy Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Precious_Metals_Alloy_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Precious_Metals_Alloy_Plate.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(4704)
            .addTo(SpecialCompressRecipes_HIP);
    }

    public static void addSpecialCompressRecipes_BHC() {
        // Superdense Transcendent Metal Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Transcendent_Metal_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Transcendent_Metal_Plate.copy(), 1))
            .eut(RECIPE_UHV)
            .duration(3136)
            .addTo(SpecialCompressRecipes_BHC);

        // Superdense Dragonblood Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Dragonblood_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Dragonblood_Plate.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(804)
            .addTo(SpecialCompressRecipes_BHC);

        // Superdense Quantum Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Quantum_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Quantum_Plate.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(70 * SECONDS)
            .addTo(SpecialCompressRecipes_BHC);

        // Superdense Hypogen Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Hypogen_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Hypogen_Plate.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(1964)
            .addTo(SpecialCompressRecipes_BHC);

        // Superdense Superconductor Base UMV Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Superconductor_Base_UMV_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Superconductor_Base_UMV_Plate.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(3136)
            .addTo(SpecialCompressRecipes_BHC);

        // Superdense Six-Phased Copper Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Six_Phased_Copper_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Six_Phased_Copper_Plate.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(3136)
            .addTo(SpecialCompressRecipes_BHC);

        // Superdense Mellion Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Mellion_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Mellion_Plate.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(3136)
            .addTo(SpecialCompressRecipes_BHC);

        // Superdense Creon Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Creon_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Creon_Plate.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(3136)
            .addTo(SpecialCompressRecipes_BHC);

        // Superdense SpaceTime Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.SpaceTime_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_SpaceTime_Plate.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(3136)
            .addTo(SpecialCompressRecipes_BHC);

        // Superdense Metastable Oganesson Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Metastable_Oganesson_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Metastable_Oganesson_Plate.copy(), 1))
            .eut(RECIPE_UEV)
            .duration(9408)
            .addTo(SpecialCompressRecipes_BHC);

        // Superdense Hot Proto-Halkonite Steel Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Hot_Proto_Halkonite_Steel_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Hot_Proto_Halkonite_Steel_Plate.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(225)
            .addTo(SpecialCompressRecipes_BHC);

        // Transcendent Nanite Electrode
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(GTItemList.Transcendent_Metal_Nanites.copy(), 16))
            .itemOutputs(setStackSize(KubaTechList.Transcendent_Nanite_Electrode.copy(), 1))
            .eut(RECIPE_UIV)
            .duration(240 * SECONDS)
            .addTo(SpecialCompressRecipes_BHC);

        // Superdense Shirabon Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Shirabon_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Shirabon_Plate.copy(), 1))
            .eut(75497472)
            .duration(4096)
            .addTo(SpecialCompressRecipes_BHC);

        // Pseudo Star
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(GTItemList.Nuclear_Star.copy(), 64))
            .itemOutputs(setStackSize(GTItemList.Pseudo_Star.copy(), 4))
            .eut(RECIPE_UMV)
            .duration(48 * SECONDS)
            .addTo(SpecialCompressRecipes_BHC);

        // Gravitational Lens
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(TecTechList.Spatially_Transcendent_Gravitational_Lens_Block.copy(), 1))
            .itemOutputs(setStackSize(CircuitList.Gravitational_Lens.copy(), 1))
            .eut(RECIPE_UMV)
            .duration(120 * SECONDS)
            .addTo(SpecialCompressRecipes_BHC);

        // Superdense Eternity Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Eternity_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Eternity_Plate.copy(), 1))
            .eut(RECIPE_UMV)
            .duration(3136)
            .addTo(SpecialCompressRecipes_BHC);

        // Superdense Magmatter Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Magmatter_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Magmatter_Plate.copy(), 1))
            .eut(RECIPE_UMV)
            .duration(3136)
            .addTo(SpecialCompressRecipes_BHC);

        // Superdense Universium Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Universium_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Universium_Plate.copy(), 1))
            .eut(RECIPE_UXV)
            .duration(3136)
            .addTo(SpecialCompressRecipes_BHC);

        // Superdense White Dwarf Matter Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.White_Dwarf_Matter_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_White_Dwarf_Matter_Plate.copy(), 1))
            .eut(RECIPE_UXV)
            .duration(3136)
            .addTo(SpecialCompressRecipes_BHC);

        // Superdense Black Dwarf Matter Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Black_Dwarf_Matter_Plate.copy(), 64))
            .itemOutputs(setStackSize(SuperdensePlateList.Superdense_Black_Dwarf_Matter_Plate.copy(), 1))
            .eut(RECIPE_UXV)
            .duration(3136)
            .addTo(SpecialCompressRecipes_BHC);

        // Universium Nanite Electrode
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(GTItemList.Universium_Nanites.copy(), 4))
            .itemOutputs(setStackSize(KubaTechList.Universium_Nanite_Electrode.copy(), 1))
            .eut(RECIPE_UXV)
            .duration(480 * SECONDS)
            .addTo(SpecialCompressRecipes_BHC);

        // Superdense Magnetohydrodynamically Constrained Star Matter Plate
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(PlateList.Magnetohydrodynamically_Constrained_Star_Matter_Plate.copy(), 64))
            .itemOutputs(
                setStackSize(
                    SuperdensePlateList.Superdense_Magnetohydrodynamically_Constrained_Star_Matter_Plate.copy(),
                    1))
            .eut(RECIPE_UXV)
            .duration(4500 * SECONDS)
            .addTo(SpecialCompressRecipes_BHC);
    }
}
