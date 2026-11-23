package EnumList.EnumMaterialToolsList;

import java.util.function.BiConsumer;

import net.minecraft.item.ItemStack;

import EnumList.MaterialListReader;
import EnumList.MaterialListReader.EntryConsumer;

/**
 * Reads material tools after the game's items have been registered.
 * Visitors receive copies of non-null stacks, including each non-null array element.
 */
public final class MaterialToolsList {

    private static final MaterialListReader READER = new MaterialListReader(MaterialToolsList.class, "_Tools");

    private MaterialToolsList() {}

    public static void forEachTool(EntryConsumer<ItemStack> consumer) {
        READER.forEach(ItemStack.class, ItemStack::copy, consumer);
    }

    /** Visits the given tool field, such as "Hardhammer", with its material name and stack. */
    public static void forEachTool(String form, BiConsumer<String, ItemStack> consumer) {
        READER.forEachForm(form, ItemStack.class, ItemStack::copy, consumer);
    }
}
