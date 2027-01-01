package Tools;

import static gregtech.api.enums.Mods.Thaumcraft;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;

import com.mofoga.gtnothard.MyMod;

import EnumList.EnumItemList.EnumMagicList.EssenceList;
import cpw.mods.fml.common.registry.GameRegistry;

/** Aspect Recipe Index 的展示堆栈与本模组结晶要素之间的转换。 */
final class ThaumcraftAspectInputs {

    private ThaumcraftAspectInputs() {}

    static boolean isDisplay(String mod, String name) {
        return "aspectrecipeindex".equals(mod) && "aspect".equals(name);
    }

    static Crystal find(NBTTagCompound displayTag) {
        String aspect = aspectName(displayTag);
        return aspect.isEmpty() ? null : Crystals.byAspect.get(aspect);
    }

    static String aspectName(NBTTagCompound displayTag) {
        return displayTag == null ? "" : displayTag.getString("Aspect");
    }

    /** 展示物的原始 meta 存要素量，stackSize 通常为 1，例如 aqua:25 表示 25 份水要素。 */
    static int amount(ItemStack display) {
        return Items.feather.getDamage(display);
    }

    static final class Crystal {

        final Field field;
        private final ItemStack template;

        private Crystal(Field field, ItemStack template) {
            this.field = field;
            this.template = template;
        }

        ItemStack copyWithAmount(int amount) {
            ItemStack copy = template.copy();
            copy.stackSize = amount;
            return copy;
        }
    }

    private static final class Crystals {

        // 遇到带有效 Aspect 标签的展示物才读取结晶常量，避免在物品注册前初始化 EssenceList。
        private static final Map<String, Crystal> byAspect = load();

        private static Map<String, Crystal> load() {
            Map<String, Crystal> result = new HashMap<>();
            Item crystalItem = GameRegistry.findItem(Thaumcraft.ID, "ItemCrystalEssence");
            if (crystalItem == null) return result;
            try {
                for (Field field : EssenceList.class.getFields()) {
                    if (!field.getName()
                        .startsWith("Crystallized_Essence_") || field.getType() != ItemStack.class
                        || !Modifier.isStatic(field.getModifiers())) continue;
                    ItemStack stack = (ItemStack) field.get(null);
                    if (stack == null || stack.getItem() != crystalItem || !stack.hasTagCompound()) continue;
                    // 按结晶实际的 NBT 键索引，兼容 custom1 → Aequalitas 等字段名与要素 ID 不同的情况。
                    NBTTagList aspects = stack.getTagCompound()
                        .getTagList("Aspects", 10);
                    if (aspects.tagCount() != 1) continue;
                    NBTTagCompound aspect = aspects.getCompoundTagAt(0);
                    if (aspect.getInteger("amount") != 1) continue;
                    String key = aspect.getString("key");
                    if (!key.isEmpty()) result.put(key, new Crystal(field, stack));
                }
            } catch (ReflectiveOperationException | RuntimeException | LinkageError error) {
                MyMod.LOG.warn("Could not read crystallized essence constants", error);
            }
            return result;
        }
    }
}
