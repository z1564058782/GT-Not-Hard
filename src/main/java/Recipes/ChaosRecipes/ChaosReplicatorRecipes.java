package Recipes.ChaosRecipes;

import static Recipes.ChaosRecipes.ChaosRecipeMap.ReplicatorRecipes_Fluid;
import static Recipes.ChaosRecipes.ChaosRecipeMap.ReplicatorRecipes_Item;
import static gregtech.api.enums.TierEU.RECIPE_LV;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;
import static util.Utils.setStackSize;

import EnumList.EnumFluidList.FluidList;
import EnumList.EnumFluidList.GasList;
import EnumList.EnumItemList.EnumOreProductList.DustList;
import gregtech.api.enums.GTValues;
import gregtech.api.util.GTUtility;

public class ChaosReplicatorRecipes {

    public static void addReplicatorRecipes_Item() {
        // Lithium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Lithium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(10, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Lithium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(256 * SECONDS)
            .addTo(ReplicatorRecipes_Item);

        // Beryllium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Beryllium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(13, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Beryllium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(6656)
            .addTo(ReplicatorRecipes_Item);

        // Boron Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Boron_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(15, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Boron_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(384 * SECONDS)
            .addTo(ReplicatorRecipes_Item);

        // Carbon Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Carbon_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(19, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Carbon_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(9728)
            .addTo(ReplicatorRecipes_Item);

        // Sodium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Sodium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(40, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Sodium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(1024 * SECONDS)
            .addTo(ReplicatorRecipes_Item);

        // Magnesium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Magnesium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(45, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Magnesium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(1152 * SECONDS)
            .addTo(ReplicatorRecipes_Item);

        // Aluminium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Aluminium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(49, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Aluminium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(25088)
            .addTo(ReplicatorRecipes_Item);

        // Raw Silicon Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Raw_Silicon_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(54, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Raw_Silicon_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(27648)
            .addTo(ReplicatorRecipes_Item);

        // Phosphorus Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Phosphorus_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(59, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Phosphorus_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(30208)
            .addTo(ReplicatorRecipes_Item);

        // Sulfur Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Sulfur_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(64, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Sulfur_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(32768)
            .addTo(ReplicatorRecipes_Item);

        // Potassium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Potassium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(81, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Potassium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(41472)
            .addTo(ReplicatorRecipes_Item);

        // Calcium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Calcium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(83, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Calcium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(42496)
            .addTo(ReplicatorRecipes_Item);

        // Scandium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Scandium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(96, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Scandium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(49152)
            .addTo(ReplicatorRecipes_Item);

        // Titanium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Titanium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(104, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Titanium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(53248)
            .addTo(ReplicatorRecipes_Item);

        // Desh Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Desh_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(106, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Desh_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(54272)
            .addTo(ReplicatorRecipes_Item);

        // Vanadium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Vanadium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(111, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Vanadium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(56832)
            .addTo(ReplicatorRecipes_Item);

        // Chrome Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Chrome_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(114, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Chrome_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(58368)
            .addTo(ReplicatorRecipes_Item);

        // Manganese Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Manganese_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(122, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Manganese_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(62464)
            .addTo(ReplicatorRecipes_Item);

        // Iron Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Iron_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(125, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Iron_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(3200 * SECONDS)
            .addTo(ReplicatorRecipes_Item);

        // Nickel Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Nickel_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(130, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Nickel_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(3328 * SECONDS)
            .addTo(ReplicatorRecipes_Item);

        // Cobalt Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Cobalt_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(133, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Cobalt_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(68096)
            .addTo(ReplicatorRecipes_Item);

        // Copper Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Copper_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(144, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Copper_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(73728)
            .addTo(ReplicatorRecipes_Item);

        // Zinc Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Zinc_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(149, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Zinc_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(76288)
            .addTo(ReplicatorRecipes_Item);

        // Meteoric Iron Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Meteoric_Iron_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(158, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Meteoric_Iron_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(80896)
            .addTo(ReplicatorRecipes_Item);

        // Gallium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Gallium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(163, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Gallium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(83456)
            .addTo(ReplicatorRecipes_Item);

        // Arsenic Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Arsenic_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(177, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Arsenic_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(90624)
            .addTo(ReplicatorRecipes_Item);

        // Rubidium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Rubidium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(206, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Rubidium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(105472)
            .addTo(ReplicatorRecipes_Item);

        // Strontium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Strontium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(212, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Strontium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(108544)
            .addTo(ReplicatorRecipes_Item);

        // Yttrium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Yttrium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(218, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Yttrium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(111616)
            .addTo(ReplicatorRecipes_Item);

        // Zirconium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Zirconium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(224, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Zirconium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(114688)
            .addTo(ReplicatorRecipes_Item);

        // Niobium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Niobium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(233, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Niobium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(119296)
            .addTo(ReplicatorRecipes_Item);

        // Molybdenum Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Molybdenum_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(236, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Molybdenum_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(120832)
            .addTo(ReplicatorRecipes_Item);

        // Neutronium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Neutronium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(251, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Neutronium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(128512)
            .addTo(ReplicatorRecipes_Item);

        // Ruthenium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Ruthenium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(254, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Ruthenium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(130048)
            .addTo(ReplicatorRecipes_Item);

        // Rhodium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Rhodium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(260, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Rhodium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(6656 * SECONDS)
            .addTo(ReplicatorRecipes_Item);

        // Palladium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Palladium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(269, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Palladium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(137728)
            .addTo(ReplicatorRecipes_Item);

        // Silver Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Silver_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(272, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Silver_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(139264)
            .addTo(ReplicatorRecipes_Item);

        // Cadmium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Cadmium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(287, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Cadmium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(146944)
            .addTo(ReplicatorRecipes_Item);

        // Indium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Indium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(293, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Indium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(150016)
            .addTo(ReplicatorRecipes_Item);

        // Tin Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Tin_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(306, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Tin_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(156672)
            .addTo(ReplicatorRecipes_Item);

        // Antimony Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Antimony_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(315, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Antimony_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(8064 * SECONDS)
            .addTo(ReplicatorRecipes_Item);

        // Tellurium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Tellurium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(334, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Tellurium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(171008)
            .addTo(ReplicatorRecipes_Item);

        // Iodine Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Iodine_Dust_BartWorks.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(334, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Iodine_Dust_BartWorks.copy(), 64))
            .eut(RECIPE_LV)
            .duration(171008)
            .addTo(ReplicatorRecipes_Item);

        // Caesium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Caesium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(350, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Caesium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(8960 * SECONDS)
            .addTo(ReplicatorRecipes_Item);

        // Barium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Barium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(366, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Barium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(187392)
            .addTo(ReplicatorRecipes_Item);

        // Lanthanum Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Lanthanum_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(369, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Lanthanum_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(188928)
            .addTo(ReplicatorRecipes_Item);

        // Cerium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Cerium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(376, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Cerium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(192512)
            .addTo(ReplicatorRecipes_Item);

        // Praseodymium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Praseodymium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(376, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Praseodymium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(192512)
            .addTo(ReplicatorRecipes_Item);

        // Neodymium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Neodymium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(389, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Neodymium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(199168)
            .addTo(ReplicatorRecipes_Item);

        // Promethium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Promethium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(389, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Promethium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(199168)
            .addTo(ReplicatorRecipes_Item);

        // Samarium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Samarium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(408, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Samarium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(208896)
            .addTo(ReplicatorRecipes_Item);

        // Europium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Europium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(411, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Europium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(210432)
            .addTo(ReplicatorRecipes_Item);

        // Gadolinium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Gadolinium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(431, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Gadolinium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(220672)
            .addTo(ReplicatorRecipes_Item);

        // Terbium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Terbium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(434, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Terbium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(222208)
            .addTo(ReplicatorRecipes_Item);

        // Dysprosium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Dysprosium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(448, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Dysprosium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(229376)
            .addTo(ReplicatorRecipes_Item);

        // Holmium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Holmium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(454, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Holmium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(232448)
            .addTo(ReplicatorRecipes_Item);

        // Erbium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Erbium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(464, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Erbium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(237568)
            .addTo(ReplicatorRecipes_Item);

        // Thulium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Thulium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(468, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Thulium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(239616)
            .addTo(ReplicatorRecipes_Item);

        // Ytterbium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Ytterbium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(484, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Ytterbium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(247808)
            .addTo(ReplicatorRecipes_Item);

        // Lutetium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Lutetium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(488, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Lutetium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(249856)
            .addTo(ReplicatorRecipes_Item);

        // Hafnium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Hafnium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(501, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Hafnium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(256512)
            .addTo(ReplicatorRecipes_Item);

        // Tantalum Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Tantalum_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(508, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Tantalum_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(260096)
            .addTo(ReplicatorRecipes_Item);

        // Tungsten Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Tungsten_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(518, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Tungsten_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(265216)
            .addTo(ReplicatorRecipes_Item);

        // Osmium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Osmium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(542, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Osmium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(277504)
            .addTo(ReplicatorRecipes_Item);

        // Iridium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Iridium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(549, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Iridium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(281088)
            .addTo(ReplicatorRecipes_Item);

        // Platinum Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Platinum_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(559, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Platinum_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(286208)
            .addTo(ReplicatorRecipes_Item);

        // Gold Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Gold_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(563, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Gold_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(288256)
            .addTo(ReplicatorRecipes_Item);

        // Oriharukon Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Oriharukon_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(580, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Oriharukon_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(14848 * SECONDS)
            .addTo(ReplicatorRecipes_Item);

        // Lead Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Lead_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(601, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Lead_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(307712)
            .addTo(ReplicatorRecipes_Item);

        // Bismuth Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Bismuth_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(604, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Bismuth_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(309248)
            .addTo(ReplicatorRecipes_Item);

        // Francium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Francium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(650, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Francium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(16640 * SECONDS)
            .addTo(ReplicatorRecipes_Item);

        // Thorium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Thorium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(682, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Thorium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(349184)
            .addTo(ReplicatorRecipes_Item);

        // Uranium 238 Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Uranium_238_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(711, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Uranium_238_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(364032)
            .addTo(ReplicatorRecipes_Item);

        // Americium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Americium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(736, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Americium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(376832)
            .addTo(ReplicatorRecipes_Item);

        // Plutonium 239 Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Plutonium_239_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(739, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Plutonium_239_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(378368)
            .addTo(ReplicatorRecipes_Item);

        // Californium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Californium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(757, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Californium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(387584)
            .addTo(ReplicatorRecipes_Item);

        // Flerovium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Flerovium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(897, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Flerovium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(459264)
            .addTo(ReplicatorRecipes_Item);

        // Tritanium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Tritanium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(1025, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Tritanium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(26240 * SECONDS)
            .addTo(ReplicatorRecipes_Item);

        // Tiberium Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Tiberium_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(1037, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Tiberium_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(530944)
            .addTo(ReplicatorRecipes_Item);

        // Naquadah Dust
        GTValues.RA.stdBuilder()
            .itemInputs(setStackSize(DustList.Naquadah_Dust.copy(), 0))
            .fluidInputs(GTUtility.copyAmount(1052, FluidList.UU_Matter))
            .itemOutputs(setStackSize(DustList.Naquadah_Dust.copy(), 64))
            .eut(RECIPE_LV)
            .duration(538624)
            .addTo(ReplicatorRecipes_Item);
    }

    public static void addReplicatorRecipes_Fluid() {
        // Hydrogen
        GTValues.RA.stdBuilder()
            .fluidInputs(GTUtility.copyAmount(0, GasList.Helium), GTUtility.copyAmount(1, FluidList.UU_Matter))
            .fluidOutputs(GTUtility.copyAmount(1000 * 64, GasList.Hydrogen))
            .eut(RECIPE_LV)
            .duration(512)
            .addTo(ReplicatorRecipes_Fluid);

        // Helium
        GTValues.RA.stdBuilder()
            .fluidInputs(GTUtility.copyAmount(0, GasList.Helium), GTUtility.copyAmount(5, FluidList.UU_Matter))
            .fluidOutputs(GTUtility.copyAmount(1000 * 64, GasList.Helium))
            .eut(RECIPE_LV)
            .duration(128 * SECONDS)
            .addTo(ReplicatorRecipes_Fluid);

        // Nitrogen
        GTValues.RA.stdBuilder()
            .fluidInputs(GTUtility.copyAmount(0, GasList.Nitrogen), GTUtility.copyAmount(23, FluidList.UU_Matter))
            .fluidOutputs(GTUtility.copyAmount(1000 * 64, GasList.Nitrogen))
            .eut(RECIPE_LV)
            .duration(11776)
            .addTo(ReplicatorRecipes_Fluid);

        // Oxygen
        GTValues.RA.stdBuilder()
            .fluidInputs(GTUtility.copyAmount(0, GasList.Oxygen), GTUtility.copyAmount(27, FluidList.UU_Matter))
            .fluidOutputs(GTUtility.copyAmount(1000 * 64, GasList.Oxygen))
            .eut(RECIPE_LV)
            .duration(13824)
            .addTo(ReplicatorRecipes_Fluid);

        // Fluorine
        GTValues.RA.stdBuilder()
            .fluidInputs(GTUtility.copyAmount(0, GasList.Fluorine), GTUtility.copyAmount(32, FluidList.UU_Matter))
            .fluidOutputs(GTUtility.copyAmount(1000 * 64, GasList.Fluorine))
            .eut(RECIPE_LV)
            .duration(16384)
            .addTo(ReplicatorRecipes_Fluid);

        // Neon
        GTValues.RA.stdBuilder()
            .fluidInputs(GTUtility.copyAmount(0, GasList.Neon), GTUtility.copyAmount(36, FluidList.UU_Matter))
            .fluidOutputs(GTUtility.copyAmount(1000 * 64, GasList.Neon))
            .eut(RECIPE_LV)
            .duration(18432)
            .addTo(ReplicatorRecipes_Fluid);

        // Chlorine
        GTValues.RA.stdBuilder()
            .fluidInputs(GTUtility.copyAmount(0, GasList.Chlorine), GTUtility.copyAmount(71, FluidList.UU_Matter))
            .fluidOutputs(GTUtility.copyAmount(1000 * 64, GasList.Chlorine))
            .eut(RECIPE_LV)
            .duration(36352)
            .addTo(ReplicatorRecipes_Fluid);

        // Argon
        GTValues.RA.stdBuilder()
            .fluidInputs(GTUtility.copyAmount(0, GasList.Argon), GTUtility.copyAmount(83, FluidList.UU_Matter))
            .fluidOutputs(GTUtility.copyAmount(1000 * 64, GasList.Argon))
            .eut(RECIPE_LV)
            .duration(42496)
            .addTo(ReplicatorRecipes_Fluid);

        // Krypton
        GTValues.RA.stdBuilder()
            .fluidInputs(GTUtility.copyAmount(0, GasList.Krypton), GTUtility.copyAmount(203, FluidList.UU_Matter))
            .fluidOutputs(GTUtility.copyAmount(1000 * 64, GasList.Krypton))
            .eut(RECIPE_LV)
            .duration(103936)
            .addTo(ReplicatorRecipes_Fluid);

        // Xenon
        GTValues.RA.stdBuilder()
            .fluidInputs(GTUtility.copyAmount(0, GasList.Xenon), GTUtility.copyAmount(347, FluidList.UU_Matter))
            .fluidOutputs(GTUtility.copyAmount(1000 * 64, GasList.Xenon))
            .eut(RECIPE_LV)
            .duration(177664)
            .addTo(ReplicatorRecipes_Fluid);

        // Mercury
        GTValues.RA.stdBuilder()
            .fluidInputs(GTUtility.copyAmount(0, FluidList.Mercury), GTUtility.copyAmount(577, FluidList.UU_Matter))
            .fluidOutputs(GTUtility.copyAmount(1000 * 64, FluidList.Mercury))
            .eut(RECIPE_LV)
            .duration(295424)
            .addTo(ReplicatorRecipes_Fluid);

        // Radon
        GTValues.RA.stdBuilder()
            .fluidInputs(GTUtility.copyAmount(0, GasList.Radon), GTUtility.copyAmount(647, FluidList.UU_Matter))
            .fluidOutputs(GTUtility.copyAmount(1000 * 64, GasList.Radon))
            .eut(RECIPE_LV)
            .duration(331264)
            .addTo(ReplicatorRecipes_Fluid);

        // Oganesson
        GTValues.RA.stdBuilder()
            .fluidInputs(GTUtility.copyAmount(0, GasList.Oganesson), GTUtility.copyAmount(916, FluidList.UU_Matter))
            .fluidOutputs(GTUtility.copyAmount(1000 * 64, GasList.Oganesson))
            .eut(RECIPE_LV)
            .duration(468992)
            .addTo(ReplicatorRecipes_Fluid);
    }
}
