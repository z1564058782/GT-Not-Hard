package util;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;

import gregtech.api.enums.Mods;
import gregtech.api.util.GTModHandler;

public class ItemUtils {

    public static NBTTagCompound writeItemStackToNBT(ItemStack stack) {
        NBTTagCompound compound = new NBTTagCompound();

        stack.writeToNBT(compound);
        compound.setInteger("IntCount", stack.stackSize);

        return compound;
    }

    public static ItemStack readItemStackFromNBT(NBTTagCompound compound) {
        ItemStack stack = ItemStack.loadItemStackFromNBT(compound);

        if (stack == null) return null;

        if (compound.hasKey("IntCount")) stack.stackSize = compound.getInteger("IntCount");

        return stack;
    }

    public static ItemStack getItemStack(ItemStack baseStack, String aNBTString, ItemStack aReplacement) {
        if (baseStack == null) return aReplacement;
        baseStack.stackTagCompound = parseNbt(aNBTString);
        return baseStack;
    }

    public static ItemStack getItemStack(String aModID, String aItem, long aAmount, String aNBTString) {
        ItemStack s = GTModHandler.getModItem(aModID, aItem, aAmount);

        if (s == null) {
            return null;
        }

        s.stackTagCompound = parseNbt(aNBTString);
        return s;
    }

    public static ItemStack getItemStack(String aModID, String aItem, long aAmount, int aMeta, String aNBTString) {
        ItemStack s = GTModHandler.getModItem(aModID, aItem, aAmount, aMeta);

        if (s == null) {
            return null;
        }

        s.stackTagCompound = parseNbt(aNBTString);
        return s;
    }

    public static ItemStack getItemStack(String aModID, String aItem, long aAmount, int aMeta, String aNBTString,
        ItemStack aReplacement) {
        ItemStack itemStack = GTModHandler.getModItem(aModID, aItem, aAmount, aMeta);
        if (itemStack == null) return aReplacement;
        itemStack.stackTagCompound = parseNbt(aNBTString);
        return itemStack;
    }

    /** 给刚生成的 FluidStack 设置完整 SNBT，与物品标签共用同一解析逻辑。 */
    public static FluidStack getFluidStack(FluidStack baseStack, String snbt) {
        if (baseStack == null) return null;
        baseStack.tag = parseNbt(snbt);
        return baseStack;
    }

    /** 带引号的首个根键采用标准 SNBT。保留旧调用中无引号根键的 1.7.10 解析语义。 */
    private static NBTTagCompound parseNbt(String snbt) {
        try {
            String normalized = snbt.trim();
            if (normalized.startsWith("{")) {
                int firstKey = 1;
                while (firstKey < normalized.length() && Character.isWhitespace(normalized.charAt(firstKey)))
                    firstKey++;
                if (firstKey < normalized.length()) {
                    char quote = normalized.charAt(firstKey);
                    if (quote == '"' || quote == '\'') return SnbtCodec.parse(normalized);
                }
            }
            return (NBTTagCompound) JsonToNBT.func_150315_a(snbt);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static FluidStack getFluidFromItemFluidDisplay(ItemStack stack) {
        if (stack == null || !stack.hasTagCompound()) {
            return null;
        }

        NBTTagCompound nbt = stack.getTagCompound();
        if (nbt == null) {
            return null;
        }

        Fluid tFluid = FluidRegistry.getFluid(stack.getItemDamage());
        if (tFluid == null) return null;
        long fluidAmount = nbt.getLong("mFluidDisplayAmount");

        return new FluidStack(tFluid, (int) fluidAmount);
    }

    public static ItemStack getSpecialFlower(String typeName, int amount) {
        ItemStack stack = GTModHandler.getModItem(Mods.Botania.ID, "specialFlower", amount);
        if (stack == null) return null;

        NBTTagCompound tag = stack.getTagCompound();
        if (tag == null) {
            tag = new NBTTagCompound();
            stack.setTagCompound(tag);
        }

        tag.setString("type", typeName);
        return stack;
    }

    public static ItemStack getSpecialFlower(String typeName) {
        ItemStack stack = GTModHandler.getModItem(Mods.Botania.ID, "specialFlower", 1);
        if (stack == null) return null;

        NBTTagCompound tag = stack.getTagCompound();
        if (tag == null) {
            tag = new NBTTagCompound();
            stack.setTagCompound(tag);
        }

        tag.setString("type", typeName);
        return stack;
    }
}
