package EnumList.EnumListCheck;

import static EnumList.EnumListCheck.GTItemNBT.GregTech_gt_metaitem_01;
import static gregtech.api.enums.Mods.Minecraft;
import static gregtech.api.util.GTModHandler.getModItem;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;
import static util.AggregateItemStackArray.addSplitAggregateArray;
import static util.AggregateItemStackArray.checkItemStack;

import net.minecraft.item.ItemStack;

import EnumList.EnumItemList.EnumBiologyList.MobSoulList;
import EnumList.EnumItemList.EnumBiologyList.SoulVialList;
import gregtech.api.enums.GTValues;
import gregtech.api.recipe.RecipeMap;
import gregtech.api.recipe.RecipeMapBackend;
import gregtech.api.recipe.RecipeMapBuilder;
import util.RecipesFrontend.OneToManyItemsFrontend_Large;

public class ItemNBTCheck {

    public static int NEI_ItemOutput_Size = 90;

    public static final RecipeMap<RecipeMapBackend> addItemNBTCheckRecipes = RecipeMapBuilder.of("Item NBT Check")
        .maxIO(1, NEI_ItemOutput_Size, 0, 0)
        .minInputs(1, 0)
        .neiHandlerInfo(builder -> builder.setHeight(335))
        .frontend(OneToManyItemsFrontend_Large::new)
        .build();

    public static void addItemNBTCheckRecipes() {

        // GregTech:gt.metaitem.01
        ItemStack[][] Fake_GregTech_gt_metaitem_01_Split = addSplitAggregateArray(
            GregTech_gt_metaitem_01,
            NEI_ItemOutput_Size);
        for (ItemStack[] tempItemStacks : Fake_GregTech_gt_metaitem_01_Split) {
            GTValues.RA.stdBuilder()
                .itemInputs(getModItem(Minecraft.ID, "stone", 1L))
                .itemOutputs(tempItemStacks)
                .fake()
                .duration(3 * SECONDS)
                .setNEIDesc("Debug Item NBT Check")
                .eut(0)
                .addTo(addItemNBTCheckRecipes);
        }

        // EnderIO:itemSoulVessel
        ItemStack[] SoulVial_List_Checked = checkItemStack(SoulVialList.SoulVial_List);
        ItemStack[][] SoulVial_List_Split = addSplitAggregateArray(SoulVial_List_Checked, NEI_ItemOutput_Size);
        for (ItemStack[] tempItemStacks : SoulVial_List_Split) {
            GTValues.RA.stdBuilder()
                .itemInputs(getModItem(Minecraft.ID, "stone", 1L))
                .itemOutputs(tempItemStacks)
                .fake()
                .duration(3 * SECONDS)
                .setNEIDesc("Debug Soul Vial NBT Check")
                .eut(0)
                .addTo(addItemNBTCheckRecipes);
        }

        // DraconicEvolution:mobSoul
        ItemStack[] MobSoul_List_Checked = checkItemStack(MobSoulList.MobSoul_List);
        ItemStack[][] MobSoul_List_Split = addSplitAggregateArray(SoulVial_List_Checked, NEI_ItemOutput_Size);
        for (ItemStack[] tempItemStacks : MobSoul_List_Split) {
            GTValues.RA.stdBuilder()
                .itemInputs(getModItem(Minecraft.ID, "stone", 1L))
                .itemOutputs(tempItemStacks)
                .fake()
                .duration(3 * SECONDS)
                .setNEIDesc("Debug Mob Soul NBT Check")
                .eut(0)
                .addTo(addItemNBTCheckRecipes);
        }
    }
}
