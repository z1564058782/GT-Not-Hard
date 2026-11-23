package EnumList.EnumMaterialPartsList;

import java.util.function.BiConsumer;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

import EnumList.MaterialListReader;
import EnumList.MaterialListReader.EntryConsumer;

/**
 * Reads material parts after the game's items and fluids have been registered.
 * Visitors receive copies of non-null stacks, including each non-null array element.
 */
public final class MaterialPartsList {

    private static final MaterialListReader READER = new MaterialListReader(MaterialPartsList.class, "_Parts");

    private MaterialPartsList() {}

    public static void forEachItem(EntryConsumer<ItemStack> consumer) {
        READER.forEach(ItemStack.class, ItemStack::copy, consumer);
    }

    /** Visits the given item field, such as "Dust", with its material name and stack. */
    public static void forEachItem(String form, BiConsumer<String, ItemStack> consumer) {
        READER.forEachForm(form, ItemStack.class, ItemStack::copy, consumer);
    }

    public static void forEachFluid(EntryConsumer<FluidStack> consumer) {
        READER.forEach(FluidStack.class, FluidStack::copy, consumer);
    }

    /** Visits the given fluid field, such as "Molten", with its material name and stack. */
    public static void forEachFluid(String form, BiConsumer<String, FluidStack> consumer) {
        READER.forEachForm(form, FluidStack.class, FluidStack::copy, consumer);
    }
}
