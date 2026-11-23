package Tools;

import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;

import javax.lang.model.SourceVersion;

import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.fluids.FluidContainerRegistry;
import net.minecraftforge.fluids.FluidContainerRegistry.FluidContainerData;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.IFluidContainerItem;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.kuba6000.mobsinfo.api.SpawnInfo;
import com.kuba6000.mobsinfo.config.Config;
import com.kuba6000.mobsinfo.nei.MobHandler;
import com.kuba6000.mobsinfo.nei.MobHandler.MobPositionedStack;

import codechicken.nei.PositionedStack;
import codechicken.nei.recipe.TemplateRecipeHandler.CachedRecipe;
import codechicken.nei.util.NBTHelper;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.common.registry.GameRegistry.UniqueIdentifier;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtech.api.enums.ItemList;
import gregtech.api.enums.Mods;
import gregtech.api.util.GTUtility;

/** 从 MobsInfo 已经建立的 NEI「Mob Info」页面导出怪物的刷怪物品和掉落物。 */
@SideOnly(Side.CLIENT)
public final class MobDataExport extends CommandBase {

    private static final String NAME = "MobDataExport";
    private static final String FILE_NAME = NAME + ".txt";
    private static final Logger LOG = LogManager.getLogger("GTNotHard/" + NAME);
    private final AtomicBoolean exporting = new AtomicBoolean();

    private MobDataExport() {}

    public static void registerCommand() {
        ClientCommandHandler.instance.registerCommand(new MobDataExport());
    }

    @Override
    public String getCommandName() {
        return NAME;
    }

    @Override
    public List<String> getCommandAliases() {
        return Collections.singletonList("mobdataexport");
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/MobDataExport [输出目录]";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }

    @Override
    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        // 这是本地文件导出，连接服务器时也由客户端执行。
        return sender == Minecraft.getMinecraft().thePlayer;
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {
        Minecraft minecraft = Minecraft.getMinecraft();
        Path directory;
        try {
            directory = Paths.get(args.length == 0 ? "MobInfoExport" : String.join(" ", args));
        } catch (IllegalArgumentException e) {
            throw new WrongUsageException(getCommandUsage(sender));
        }
        Path output = minecraft.mcDataDir.toPath()
            .resolve(directory)
            .toAbsolutePath()
            .normalize()
            .resolve(FILE_NAME);
        if (!exporting.compareAndSet(false, true)) {
            message(sender, "上一次导出仍在进行。");
            return;
        }

        boolean workerStarted = false;
        try {
            if (!Config.MobHandler.mobHandlerEnabled) {
                message(sender, "MobsInfo 配置已关闭 Mob Info 页面。");
                return;
            }
            List<MobEntry> entries = snapshot();
            if (entries.isEmpty()) {
                message(sender, "Mob Info 缓存为空。请在进入世界且页面加载后重试。");
                return;
            }
            Thread worker = new Thread(() -> export(minecraft, sender, output, entries), NAME);
            worker.setDaemon(true);
            worker.start();
            workerStarted = true;
            message(sender, "正在写入 " + entries.size() + " 个怪物条目。");
        } catch (ReflectiveOperationException | RuntimeException | LinkageError e) {
            LOG.error("Could not read the MobsInfo NEI cache", e);
            message(sender, "无法读取 Mob Info 缓存，详细信息见客户端日志。");
        } finally {
            if (!workerStarted) exporting.set(false);
        }
    }

    /**
     * 在客户端线程读取 NEI 缓存。临时 handler 的 addAllRecipes() 只复制配方引用，
     * 不触发掉落模拟、页面绘制或物品轮播。快照保留副本，后台线程无需访问 NEI 或物品注册表。
     */
    private static List<MobEntry> snapshot() throws ReflectiveOperationException {
        List<CachedRecipe> recipes = new MobHandler().addAllRecipes().arecipes;
        List<MobEntry> entries = new ArrayList<>(recipes.size());
        if (recipes.isEmpty()) return entries;

        // MobsInfo 0.6.x 的 MobCachedRecipe 是私有内部类。查找一次公开字段，避免逐怪物查找。
        Class<?> type = recipes.get(0)
            .getClass();
        Field id = type.getField("mobname");
        Field name = type.getField("localizedName");
        Field inputs = type.getField("mInput");
        Field places = type.getField("spawnList");
        AccessibleObject.setAccessible(new Field[] { id, name, inputs, places }, true);
        // 多个怪物共享同一 SpawnInfo。每个地点只读取一次本地化名称。
        Map<SpawnInfo, String> placeNames = new IdentityHashMap<>();
        // 先识别注册过的容器物品类型，避免对常见的工具、材料及其所有随机损伤值做流体查询。
        Set<Item> fluidItems = Collections.newSetFromMap(new IdentityHashMap<>());
        fluidItems.add(ItemList.Display_Fluid.getItem());
        for (FluidContainerData container : FluidContainerRegistry.getRegisteredFluidContainerData()) {
            fluidItems.add(container.filledContainer.getItem());
        }

        for (CachedRecipe recipe : recipes) {
            MobEntry entry = new MobEntry((String) id.get(recipe), (String) name.get(recipe));
            // mInput 保存完整的来源，包含带 NBT 的 Ender IO 物品。getIngredient() 会推进 NEI 的轮播。
            for (Object input : (List<?>) inputs.get(recipe)) {
                ItemStack stack = (ItemStack) input;
                if (stack != null && stack.getItem() != null) {
                    entry.sources.add(new StackEntry(stack, Collections.emptySet(), fluidItems));
                }
            }
            Set<?> spawnList = (Set<?>) places.get(recipe);
            if (spawnList != null) {
                for (Object place : spawnList) {
                    if (place != null)
                        entry.places.add(placeNames.computeIfAbsent((SpawnInfo) place, SpawnInfo::getInfo));
                }
            }

            // getOtherStacks() 保持与当前页面一致，包括隐藏模式的限制和 NEI 掉落顺序。
            for (PositionedStack output : recipe.getOtherStacks()) {
                DropEntry drop = new DropEntry((MobPositionedStack) output, fluidItems);
                if (!drop.stacks.isEmpty()) entry.drops.add(drop);
            }
            entries.add(entry);
        }
        return entries;
    }

    private void export(Minecraft minecraft, ICommandSender sender, Path output, List<MobEntry> entries) {
        String result = "导出失败，详细信息见客户端日志。";
        try {
            writeFile(output, entries);
            result = "已导出 " + entries.size() + " 个怪物条目至 " + output;
        } catch (IOException | RuntimeException e) {
            LOG.error("Could not write " + output, e);
        } finally {
            exporting.set(false);
            String completion = result;
            minecraft.func_152344_a(() -> { if (minecraft.thePlayer == sender) message(sender, completion); });
        }
    }

    private static void writeFile(Path output, List<MobEntry> entries) throws IOException {
        Path directory = Files.createDirectories(output.getParent());
        Path temporary = Files.createTempFile(directory, NAME + "-", ".tmp");
        try {
            try (BufferedWriter writer = Files.newBufferedWriter(temporary, StandardCharsets.UTF_8)) {
                writer.write("// NEI Mob Info / " + entries.size() + " 个怪物条目\n");
                writer.write("// 物品采用 getModItem，带 NBT 的物品采用 ItemUtils.getItemStack。\n");
                writer.write("// 流体注释给出单件容器的内容量或 NEI 流体图标标注的量（mB）。\n");
                writer.write("// 生物群系、结构和事件以注释列出。Drop 遵循当前客户端的 Mob Info 可见性。\n\n");
                writer.write("import static gregtech.api.enums.Mods.*;\n");
                writer.write("import static gregtech.api.util.GTModHandler.getModItem;\n\n");
                writer.write("import net.minecraft.item.ItemStack;\n");
                writer.write("import Tools.MobDataExport;\n");
                writer.write("import util.ItemUtils;\n\n");
                // GTNH 的 Mods 枚举提供同一套 Mod 名称。未知 Mod 保留注册域字符串。
                Map<String, String> modNames = new HashMap<>();
                for (Mods mod : Mods.values()) modNames.putIfAbsent(mod.ID, mod.name());
                Set<String> names = new HashSet<>();
                for (MobEntry entry : entries) writeMob(writer, entry, names, modNames);
            }
            // 先写完临时文件再替换目标，导出报错时保留上一次成功的文件。
            try {
                Files.move(temporary, output, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temporary, output, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporary);
        }
    }

    private static void writeMob(BufferedWriter writer, MobEntry entry, Set<String> usedNames,
        Map<String, String> modNames) throws IOException {
        String base = identifier(entry.name, entry.id);
        String className = base;
        // Java 文件使用 Windows 路径时，纯大小写差异也会造成类文件名冲突。
        for (int suffix = 2; !usedNames.add(className.toLowerCase(Locale.ROOT)); suffix++) {
            className = base + "_" + suffix;
        }
        writer.write("// " + comment(entry.name) + " [" + comment(entry.id) + "]\n");
        writer.write("class " + className + " {\n");
        for (String place : new TreeSet<>(entry.places)) writer.write("    // " + comment(place) + "\n");
        writer.write("    ItemStack[] Mob = new ItemStack[] {\n");
        for (StackEntry source : entry.sources) source.write(writer, modNames);
        writer.write("    };\n\n    ItemStack[] Drop = new ItemStack[] {\n");
        for (DropEntry drop : entry.drops) {
            writer.write("        // " + drop.category + "\n");
            for (String line : drop.tooltip) writer.write("        // " + comment(line) + "\n");
            for (StackEntry stack : drop.stacks) stack.write(writer, modNames);
        }
        writer.write("    };\n}\n\n");
    }

    private static String identifier(String displayName, String entityId) {
        String candidate = asciiName(displayName);
        if (candidate.isEmpty()) candidate = asciiName(entityId);
        if (candidate.isEmpty()) return "Mob";

        // 例如 180K Space Cell 转为 Space_Cell_180K，1,4-Butanediol 转为 Butanediol_1_4。
        int firstNameWord = 0;
        while (firstNameWord < candidate.length() && Character.isDigit(candidate.charAt(firstNameWord))) {
            int nextWord = candidate.indexOf('_', firstNameWord);
            if (nextWord == -1) {
                firstNameWord = candidate.length();
                break;
            }
            firstNameWord = nextWord + 1;
        }
        if (firstNameWord == candidate.length()) return "Mob_" + candidate;
        if (firstNameWord > 0) {
            candidate = candidate.substring(firstNameWord) + "_" + candidate.substring(0, firstNameWord - 1);
        }
        if (SourceVersion.isKeyword(candidate) || "var".equals(candidate)
            || "yield".equals(candidate)
            || "record".equals(candidate)
            || "sealed".equals(candidate)
            || "permits".equals(candidate)) {
            return "Mob_" + candidate;
        }
        return candidate;
    }

    private static String asciiName(String name) {
        return comment(name).replaceAll("(?<=[A-Za-z])['’](?=[sS]\\b)", "")
            .replaceAll("[^A-Za-z0-9]+", "_")
            .replaceAll("^_|_$", "");
    }

    private static String comment(String value) {
        // 转义反斜杠以防止怪物名称或提示中的 Java Unicode 转义结束行注释。
        return EnumChatFormatting.getTextWithoutFormattingCodes(value)
            .replace('\\', '/')
            .replace('\r', ' ')
            .replace('\n', ' ');
    }

    private static String quote(String value) {
        return "\"" + value.replace("\\", "\\\\")
            .replace("\"", "\\\"")
            .replace("\r", "\\r")
            .replace("\n", "\\n")
            .replace("\t", "\\t")
            .replace("\b", "\\b")
            .replace("\f", "\\f") + "\"";
    }

    private static String textTag(NBTTagCompound nbt) {
        String preferred = NBTHelper.toString(nbt);
        if (isLossless(nbt, preferred)) return preferred;

        // 1.7.10 的列表解析会查找首个冒号。为列表元素添加旧式序号，可保留 Lore 中的冒号。
        // NEI 的字符串输出不会转义内嵌引号，备用写法补齐该转义后仍需通过往返校验。
        String legacy = legacyTag(nbt);
        return isLossless(nbt, legacy) ? legacy : null;
    }

    private static String legacyTag(NBTBase tag) {
        if (tag instanceof NBTTagCompound compound) {
            StringJoiner fields = new StringJoiner(",", "{", "}");
            for (String key : new TreeSet<>(compound.func_150296_c())) {
                fields.add(key + ":" + legacyTag(compound.getTag(key)));
            }
            return fields.toString();
        }
        if (tag instanceof NBTTagList list) {
            NBTTagList copy = (NBTTagList) list.copy();
            String[] elements = new String[copy.tagCount()];
            for (int i = elements.length - 1; i >= 0; i--) {
                elements[i] = i + ":" + legacyTag(copy.removeTag(i));
            }
            return "[" + String.join(",", elements) + "]";
        }
        if (tag instanceof NBTTagString string) {
            return "\"" + string.func_150285_a_()
                .replace("\"", "\\\"") + "\"";
        }
        return tag.toString();
    }

    private static boolean isLossless(NBTTagCompound nbt, String tag) {
        try {
            return nbt.equals(JsonToNBT.func_150315_a(tag));
        } catch (NBTException | RuntimeException e) {
            return false;
        }
    }

    /** 仅供 1.7.10 文本解析器无法无损还原的 NBT 使用，例如 NBTTagByteArray。 */
    public static ItemStack withBinaryTag(ItemStack stack, String encodedTag) {
        if (stack == null) return null;
        try {
            byte[] nbt = Base64.getDecoder()
                .decode(encodedTag);
            stack.setTagCompound(CompressedStreamTools.readCompressed(new ByteArrayInputStream(nbt)));
        } catch (IOException e) {
            throw new IllegalArgumentException("Cannot read exported item NBT", e);
        }
        return stack;
    }

    private static void message(ICommandSender sender, String text) {
        sender.addChatMessage(new ChatComponentText("[" + NAME + "] " + text));
    }

    private static final class MobEntry {

        private final String id;
        private final String name;
        private final List<String> places = new ArrayList<>();
        private final List<StackEntry> sources = new ArrayList<>();
        private final List<DropEntry> drops = new ArrayList<>();

        private MobEntry(String id, String name) {
            this.id = id;
            this.name = name;
        }
    }

    private static final class DropEntry {

        private final String category;
        private final List<String> tooltip;
        private final List<StackEntry> stacks = new ArrayList<>();

        private DropEntry(MobPositionedStack output, Set<Item> fluidItems) {
            category = output.type.name();
            tooltip = new ArrayList<>(output.extraTooltip);
            if (output.enchantable) tooltip.add("随机附魔等级 " + output.enchantmentLevel);
            Set<Integer> damages = output.randomdamage ? new TreeSet<>(output.damages) : Collections.emptySet();
            // item 是正在轮播的显示样本，可能已随机附魔或改变损伤值。items 保存原始堆栈。
            for (ItemStack stack : output.items) {
                if (stack != null && stack.getItem() != null) stacks.add(new StackEntry(stack, damages, fluidItems));
            }
        }
    }

    private static final class StackEntry {

        private final UniqueIdentifier id;
        private final int count;
        private final int damage;
        private final NBTTagCompound nbt;
        private final Set<Integer> variants;
        private final Map<Integer, String> fluids;

        private StackEntry(ItemStack stack, Set<Integer> variants, Set<Item> fluidItems) {
            id = GameRegistry.findUniqueIdentifierFor(stack.getItem());
            if (id == null) throw new IllegalArgumentException("Unregistered item: " + stack.getItem());
            count = stack.stackSize;
            // Forge 会将 getItemDamage() 分派给模组物品，有些实现会更新 NBT。
            // 对副本调用它，避免改动 NEI 共用的原始物品，同时取得可一同还原的 meta 和 NBT。
            ItemStack copy = stack.copy();
            damage = copy.getItemDamage();
            nbt = copy.getTagCompound();
            this.variants = variants;

            // 容器和 GT 流体显示图标仍是 Mob Info 的 ItemStack，流体读取式随对应物品另外注明。
            if (fluidItems.contains(copy.getItem()) || copy.getItem() instanceof IFluidContainerItem) {
                fluids = new HashMap<>();
                for (int meta : variants.isEmpty() ? Collections.singleton(damage) : variants) {
                    // 容器查询可能进入模组回调，给它单独的副本以保护将要导出的 NBT。
                    ItemStack probe = copy.copy();
                    if (meta != damage) Items.feather.setDamage(probe, meta);
                    FluidStack fluid = GTUtility.getFluidFromDisplayStack(probe);
                    if (fluid == null) fluid = GTUtility.getFluidForFilledItem(probe, true);
                    if (fluid == null || fluid.getFluid() == null) continue;
                    String name = FluidRegistry.getFluidName(fluid);
                    if (name != null) {
                        fluids.put(meta, "FluidRegistry.getFluidStack(" + quote(name) + ", " + fluid.amount + ")");
                    }
                }
            } else {
                fluids = Collections.emptyMap();
            }
        }

        private void write(BufferedWriter writer, Map<String, String> modNames) throws IOException {
            String modName = modNames.get(id.modId);
            String mod = modName == null ? quote(id.modId) : modName + ".ID";
            String item = "getModItem(" + mod + ", " + quote(id.name) + ", " + count + "L";
            String prefix = "";
            String suffix = "";
            if (nbt != null) {
                // 与仓库的 MaterialDataExport 使用相同的 SNBT。后台验证旧版解析器能无损往返。
                String tag = textTag(nbt);
                if (tag != null) {
                    prefix = "ItemUtils.getItemStack(";
                    suffix = ", " + quote(tag) + ", null)";
                } else {
                    ByteArrayOutputStream bytes = new ByteArrayOutputStream();
                    CompressedStreamTools.writeCompressed(nbt, bytes);
                    prefix = "MobDataExport.withBinaryTag(";
                    suffix = ", " + quote(
                        Base64.getEncoder()
                            .encodeToString(bytes.toByteArray()))
                        + ")";
                }
            }
            for (int meta : variants.isEmpty() ? Collections.singleton(damage) : variants) {
                String fluid = fluids.get(meta);
                if (fluid != null) writer.write("        // 流体 " + fluid + "\n");
                writer.write("        " + prefix + item + (meta == 0 ? "" : ", " + meta) + ")" + suffix + ",\n");
            }
        }

    }
}
