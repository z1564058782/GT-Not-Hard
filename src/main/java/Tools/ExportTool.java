package Tools;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.JarURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.jar.JarFile;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.oredict.OreDictionary;

import com.github.dcysteine.neicustomdiagram.api.diagram.DiagramGroup;
import com.github.dcysteine.neicustomdiagram.api.diagram.component.DisplayComponent;
import com.github.dcysteine.neicustomdiagram.api.diagram.interactable.CustomInteractable;
import com.github.dcysteine.neicustomdiagram.api.diagram.interactable.Interactable;
import com.github.dcysteine.neicustomdiagram.api.diagram.interactable.InteractiveComponentGroup;
import com.github.dcysteine.neicustomdiagram.api.diagram.tooltip.Tooltip;
import com.github.dcysteine.neicustomdiagram.api.diagram.tooltip.TooltipElement;
import com.github.dcysteine.neicustomdiagram.api.diagram.tooltip.TooltipLine;
import com.github.dcysteine.neicustomdiagram.main.Lang;
import com.github.dcysteine.neicustomdiagram.util.gregtech5.GregTechFluidDictUtil;
import com.github.dcysteine.neicustomdiagram.util.gregtech5.GregTechOreDictUtil;
import com.mofoga.gtnothard.MyMod;

import codechicken.nei.ItemList;
import codechicken.nei.NEIClientConfig;
import codechicken.nei.PositionedStack;
import codechicken.nei.SearchField;
import codechicken.nei.api.ItemFilter;
import codechicken.nei.recipe.GuiCraftingRecipe;
import codechicken.nei.recipe.GuiUsageRecipe;
import codechicken.nei.recipe.ICraftingHandler;
import codechicken.nei.recipe.IRecipeHandler;
import codechicken.nei.recipe.IUsageHandler;
import codechicken.nei.recipe.StackInfo;
import codechicken.nei.recipe.TemplateRecipeHandler;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtech.api.enums.Mods;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.recipe.RecipeMetadataKey;
import gregtech.api.util.GTRecipe;
import gregtech.api.util.GTRecipeConstants;
import gregtech.nei.GTNEIDefaultHandler;
import util.SnbtCodec;

/** 导出 NEI 页面配方、图表及物品和流体清单。所有导出共用客户端任务队列。 */
@SideOnly(Side.CLIENT)
public final class ExportTool extends CommandBase {

    // 命令字也用作输出文件后缀。刷新候选项时只读取 handler 注册表和语言资源。
    private static final String dataCommand = "DataExport";
    private static final String recipeCommand = "RecipeExport";
    private static final DateTimeFormatter catalogTime = DateTimeFormatter.ofPattern("uuuuMMdd_HHmmss", Locale.ROOT);
    private static final Pattern laserHatchName = Pattern
        .compile("^([A-Za-z][A-Za-z0-9]*)\\s+([0-9][0-9,]*)A/t\\s+Laser\\s+(Source|Target)\\s+Hatch$");
    private static final int listPageSize = 12; // 每次聊天窗口展示的页名数量。
    private static final long sliceNanos = 2_000_000L; // 串行查询每段的目标耗时上限。
    private static final int sliceRows = 32; // 快速 handler 每段最多读取的条目数。
    private static final Object[] noFormatArgs = new Object[0]; // 页面标题翻译没有格式参数。
    private static final AtomicBoolean exporting = new AtomicBoolean(); // 页面和清单任务共用的运行标记。
    // 后台线程最多提交一个同步任务，客户端在下一次 tick 的末尾接手。
    private static final AtomicReference<FutureTask<?>> clientTask = new AtomicReference<>();
    private static final Map<String, String> modNames = new HashMap<>(); // 注册 Mod ID 到 GT 枚举名。
    private static final Set<String> modConstantNames;
    // 游戏运行时可能只提供 JRE。标识符检查不依赖 javax.lang.model 等编译器模块。
    private static final Set<String> reservedIdentifiers = new HashSet<>(
        Arrays.asList(
            "abstract",
            "assert",
            "boolean",
            "break",
            "byte",
            "case",
            "catch",
            "char",
            "class",
            "const",
            "continue",
            "default",
            "do",
            "double",
            "else",
            "enum",
            "extends",
            "false",
            "final",
            "finally",
            "float",
            "for",
            "goto",
            "if",
            "implements",
            "import",
            "instanceof",
            "int",
            "interface",
            "long",
            "native",
            "new",
            "null",
            "package",
            "private",
            "protected",
            "public",
            "return",
            "short",
            "static",
            "strictfp",
            "super",
            "switch",
            "synchronized",
            "this",
            "throw",
            "throws",
            "transient",
            "true",
            "try",
            "void",
            "volatile",
            "while",
            "var",
            "yield",
            "record",
            "sealed",
            "permits"));
    private static boolean registered; // 仅客户端初始化线程访问的重复注册标记。
    private static Catalog catalog; // 客户端聊天线程使用的页名缓存。
    private static EnumIndex enumIndex; // 仅有导出任务在运行时访问的 EnumList 缓存。

    static {
        // 技能约定优先使用 Mods 中与实际注册 Mod ID 对应的枚举名。
        for (Mods mod : Mods.values()) {
            modNames.putIfAbsent(mod.ID, mod.name());
        }
        modConstantNames = new HashSet<>(modNames.values());
    }

    /** 当前实例处理的命令字，决定同一页面用哪一种输出格式。 */
    private final String commandName;

    /** 以一个独立实例处理一个命令字。 */
    private ExportTool(String commandName) {
        this.commandName = commandName;
    }

    /** 由客户端代理注册一次。NEI 主菜单与服务器生命周期均不触发实际导出。 */
    public static void registerCommands() {
        if (registered) return;
        ClientCommandHandler.instance.registerCommand(new ExportTool(dataCommand));
        ClientCommandHandler.instance.registerCommand(new ExportTool(recipeCommand));
        FMLCommonHandler.instance()
            .bus()
            .register(new ClientTasks());
        registered = true;
    }

    /** Forge 注册表使用的命令字。 */
    @Override
    public String getCommandName() {
        return commandName;
    }

    /** 另外接受同一命令的全小写形式。 */
    @Override
    public List<String> getCommandAliases() {
        return Collections.singletonList(commandName.toLowerCase(Locale.ROOT));
    }

    /** 使用双引号包裹多词标题，或者查看分页候选项。 */
    @Override
    public String getCommandUsage(ICommandSender sender) {
        String pages = "/" + commandName + " \"NEI 页面名称\" 或 /" + commandName + " --list [页码]";
        return commandName.equals(dataCommand) ? pages + " 或 /DataExport <ItemNEI|FluidNEI|ItemALL|FluidALL>" : pages;
    }

    /** 文件由本地客户端创建，玩家无需服务器 OP。 */
    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }

    /** 旧版聊天框替换光标前的最后一个词，因此仅返回应该被写入的后缀。 */
    @Override
    public List<String> addTabCompletionOptions(ICommandSender sender, String[] args) {
        List<String> candidates = new ArrayList<>();
        if (commandName.equals(dataCommand) && args.length <= 1) {
            String prefix = args.length == 0 ? "" : args[0];
            for (CatalogMode mode : CatalogMode.values()) {
                if (mode.name()
                    .regionMatches(true, 0, prefix, 0, prefix.length())) candidates.add(mode.name());
            }
        }
        if (NEIClientConfig.isLoaded()) {
            for (String page : tabCandidates(args, getCatalog().pages.keySet())) {
                if (!candidates.contains(page)) candidates.add(page);
            }
        }
        return candidates;
    }

    /** 按整个已输入标题过滤，只返回旧聊天框将要覆盖的部分。 */
    private static List<String> tabCandidates(String[] args, Set<String> names) {
        String prefix = String.join(" ", args);
        boolean quoted = prefix.startsWith("\"");
        int wordStart = prefix.lastIndexOf(' ') + 1;
        List<String> candidates = new ArrayList<>();
        for (String name : names) {
            String candidate = quoted ? quotePage(name) : name;
            if (candidate.regionMatches(true, 0, prefix, 0, prefix.length())) {
                candidates.add(candidate.substring(wordStart));
            }
        }
        return candidates;
    }

    /** 查找已经注册的页面名，并把同名页面的所有 handler 放到同一个导出任务。 */
    @Override
    public void processCommand(ICommandSender sender, String[] args) {
        // 未加引号的单参数指定清单模式。通过双引号仍可访问同名 NEI 页面。
        if (commandName.equals(dataCommand) && args.length == 1) {
            CatalogMode mode = CatalogMode.match(args[0]);
            if (mode != null) {
                startCatalogExport(sender, mode);
                return;
            }
        }
        if (!NEIClientConfig.isLoaded()) {
            message(sender, "NEI 尚未加载完成，请进入世界并等待物品列表加载。");
            return;
        }
        Catalog pages = getCatalog();
        if (args.length == 0 || args[0].equals("--list")) {
            listPages(sender, args, pages);
            return;
        }
        // Forge 以空格切分参数且保留引号，需要先还原页面名。
        String name = String.join(" ", args)
            .trim();
        if (name.startsWith("\"") && name.endsWith("\"") && name.length() > 1) {
            name = name.substring(1, name.length() - 1);
        }
        List<PageHandler> handlers = pages.pages.get(name);
        if (handlers == null) {
            message(sender, "找不到 NEI 页面「" + name + "」。" + getCommandUsage(sender));
            return;
        }
        if (!exporting.compareAndSet(false, true)) {
            message(sender, "已有一个导出任务正在运行。");
            return;
        }
        // 使用目录中的实际标题，确保大小写不同的命令生成同一个文件名。
        String page = pages.pages.ceilingKey(name);
        Minecraft client = Minecraft.getMinecraft();
        Path directory = client.mcDataDir.toPath()
            .toAbsolutePath()
            .normalize()
            .resolve("DataExport");
        boolean recipes = commandName.equals(recipeCommand);
        // ItemList 在加载结束后发布替换后的列表，备用查询重复使用此快照引用。
        List<ItemStack> items = ItemList.loadFinished ? ItemList.items : Collections.emptyList();
        ExportJob job = new ExportJob(client, sender, page, directory, recipes, handlers, items);
        Thread worker = new Thread(job, "GTNotHard-NEIExport");
        worker.setDaemon(true);
        try {
            worker.start();
            message(sender, "正在导出「" + page + "」。");
        } catch (RuntimeException | Error failure) {
            exporting.set(false);
            throw failure;
        }
    }

    private enum CatalogMode {

        ItemNEI(true, false),
        FluidNEI(true, true),
        ItemALL(false, false),
        FluidALL(false, true);

        private final boolean nei;
        private final boolean fluid;

        CatalogMode(boolean nei, boolean fluid) {
            this.nei = nei;
            this.fluid = fluid;
        }

        private static CatalogMode match(String name) {
            for (CatalogMode mode : values()) {
                if (mode.name()
                    .equalsIgnoreCase(name)) return mode;
            }
            return null;
        }
    }

    /** 清单共用页面导出的互斥标记和客户端 tick 队列。ALL 无需等待 NEI 列表初始化。 */
    private static void startCatalogExport(ICommandSender sender, CatalogMode mode) {
        Minecraft client = Minecraft.getMinecraft();
        if (client.theWorld == null || client.thePlayer != sender) {
            message(sender, "进入游戏世界后再导出清单。");
            return;
        }
        if (!"en_US".equals(client.gameSettings.language)) {
            message(sender, "请先将游戏语言切换为 English (US)，以按规则生成英文变量名。");
            return;
        }
        if (mode.nei && (!NEIClientConfig.isLoaded() || !ItemList.loadFinished)) {
            message(sender, "NEI 列表尚未就绪，请打开背包等待物品面板加载后重试。");
            return;
        }
        if (!exporting.compareAndSet(false, true)) {
            message(sender, "已有一个导出任务正在运行。");
            return;
        }
        try {
            Thread worker = new Thread(new CatalogExport(client, sender, mode), "GTNotHard-" + mode.name());
            worker.setDaemon(true);
            worker.start();
        } catch (RuntimeException | Error failure) {
            exporting.set(false);
            throw failure;
        }
        message(sender, "正在导出 " + mode.name() + " 清单。");
    }

    /** 在客户端线程读取模组对象和显示名，在后台去重、生成声明并写盘。 */
    private static final class CatalogExport implements Runnable {

        private final Minecraft client;
        private final ICommandSender sender;
        private final CatalogMode mode;
        private final WorldClient world;
        private final Set<StackKey> written = new HashSet<>();
        private final Names names;
        private final List<String> notes = new ArrayList<>();

        private CatalogExport(Minecraft client, ICommandSender sender, CatalogMode mode) {
            this.client = client;
            this.sender = sender;
            this.mode = mode;
            this.world = client.theWorld;
            names = mode.fluid ? new Names() : new Names(modConstantNames);
            for (String type : Arrays
                .asList("Mods", "ItemUtils", "ItemStack", "FluidStack", "FluidRegistry", "String")) {
                names.reserve(type);
            }
        }

        @Override
        public void run() {
            String completion;
            try {
                Path file = writeFile();
                completion = "已写入 " + written.size()
                    + " 条至 "
                    + file
                    + (notes.isEmpty() ? "" : "（有 " + notes.size() + " 条读取说明，见文件末尾）");
            } catch (Exception | LinkageError error) {
                MyMod.LOG.error("DataExport {} failed", mode, error);
                completion = "导出 " + mode.name() + " 失败：" + error;
            } finally {
                exporting.set(false);
            }
            String text = completion;
            client.func_152344_a(
                () -> { if (client.thePlayer == sender && client.theWorld == world) message(sender, text); });
        }

        private Path writeFile() throws Exception {
            Path directory = client.mcDataDir.toPath()
                .toAbsolutePath()
                .normalize()
                .resolve("DataExport")
                .resolve(mode.name());
            Files.createDirectories(directory);
            String timestamp = LocalDateTime.now()
                .format(catalogTime);
            Path target = directory.resolve(timestamp + ".txt");
            // 同一秒重复导出保留已有文件。这份清单写完后才将临时文件提交为 TXT。
            for (int suffix = 2; Files.exists(target); suffix++) {
                target = directory.resolve(timestamp + "_" + suffix + ".txt");
            }
            Path part = Files.createTempFile(directory, "catalog-", ".tmp");
            try {
                try (BufferedWriter writer = Files.newBufferedWriter(part, StandardCharsets.UTF_8)) {
                    writer.write("// /DataExport " + mode.name() + " · English (US)\n");
                    writer.write(
                        mode.fluid
                            ? "// 导入 net.minecraftforge.fluids.FluidStack 和 net.minecraftforge.fluids.FluidRegistry。\n"
                            : "// 导入 net.minecraft.item.ItemStack 和 util.ItemUtils。\n"
                                + "// import static gregtech.api.enums.Mods.*;\n"
                                + "// import static gregtech.api.util.GTModHandler.getModItem;\n");
                    writer.newLine();
                    if (mode.nei) {
                        NeiCatalog snapshot = runQuery(true, () -> {
                            checkSession();
                            return new NeiCatalog();
                        });
                        writeEntries(writer, snapshot.items, (stack, rows) -> captureNei(snapshot, stack, rows));
                    } else {
                        List<String> registry = runQuery(true, this::registryNames);
                        writeEntries(writer, registry, (name, rows) -> {
                            if (mode.fluid) rows.add(catalogFluid(name));
                            else captureRegisteredItem(name, rows);
                        });
                    }
                    writer.write("\n// 写入 " + written.size() + " 条，读取说明 " + notes.size() + " 条。\n");
                    for (String note : notes) writer.write("// " + comment(note) + "\n");
                }
                runQuery(true, () -> {
                    checkSession();
                    return null;
                });
                try {
                    Files.move(part, target, StandardCopyOption.ATOMIC_MOVE);
                } catch (AtomicMoveNotSupportedException ignored) {
                    Files.move(part, target);
                }
                return target;
            } finally {
                Files.deleteIfExists(part);
            }
        }

        private List<String> registryNames() throws IOException {
            checkSession();
            Set<String> sorted = new TreeSet<>();
            if (mode.fluid) {
                sorted.addAll(
                    FluidRegistry.getRegisteredFluids()
                        .keySet());
            } else {
                for (Object name : Item.itemRegistry.getKeys()) sorted.add(name.toString());
            }
            if (sorted.isEmpty()) throw new IOException("游戏注册表为空。");
            return new ArrayList<>(sorted);
        }

        /** 每个 tick 处理有限条目。单个 getSubItems 回调完整执行，保留模组自己的枚举语义。 */
        private <T> void writeEntries(BufferedWriter writer, List<T> source, CatalogReader<T> reader) throws Exception {
            int next = 0;
            while (next < source.size()) {
                int first = next;
                CatalogBatch batch = runQuery(true, () -> {
                    checkSession();
                    CatalogBatch result = new CatalogBatch(first);
                    long deadline = System.nanoTime() + sliceNanos;
                    do {
                        int index = result.next++;
                        T entry = source.get(index);
                        try {
                            reader.read(entry, result.rows);
                        } catch (RuntimeException | LinkageError error) {
                            String origin = entry instanceof String ? "注册项 " + entry : "NEI 列表第 " + (index + 1) + " 项";
                            notes.add(origin + "读取失败：" + error);
                        }
                    } while (result.next < source.size() && System.nanoTime() < deadline);
                    return result;
                });
                for (Value value : batch.rows) {
                    if (!written.add(value.key)) continue;
                    String field = names.claim(catalogIdentifier(value));
                    // 物品按注册名、原始 meta 和完整 NBT 去重，流体按注册名去重。输出数量统一为 1。
                    writer.write(
                        "public static final " + (value.fluid ? "FluidStack " : "ItemStack ")
                            + field
                            + " = "
                            + expression(value, 1, null)
                            + ";\n");
                }
                next = batch.next;
            }
        }

        private void checkSession() throws IOException {
            assertWorld(client, sender);
            if (client.theWorld != world) throw new IOException("游戏世界已切换，导出中止。");
            if (!"en_US".equals(client.gameSettings.language)) throw new IOException("游戏语言已切换，导出中止。");
        }

        private void captureNei(NeiCatalog snapshot, ItemStack stack, List<Value> rows) throws IOException {
            if (stack == null || stack.getItem() == null) throw new IllegalArgumentException("NEI 列表含空物品");
            try {
                if (!ItemList.itemMatchesAll(stack, snapshot.filters)) return;
            } catch (RuntimeException | LinkageError error) {
                // 无法判断可见性时终止导出，避免把漏项的文件当成有效清单。
                throw new IOException("读取 NEI 可见性规则失败。", error);
            }
            boolean fluidDisplay = StackInfo.isFluidDisplayItem(stack);
            if (fluidDisplay != mode.fluid) return;
            if (fluidDisplay) {
                FluidStack fluid = StackInfo.getFluid(stack);
                String name = fluid == null ? null : FluidRegistry.getFluidName(fluid.getFluid());
                if (name == null) throw new IllegalArgumentException("NEI 流体图标缺少注册流体");
                rows.add(catalogFluid(name));
            } else {
                // 盛有流体的桶、罐和单元仍按 ItemStack 导出。
                rows.add(catalogItem(stack));
            }
        }

        private void captureRegisteredItem(String name, List<Value> rows) {
            Item item = (Item) Item.itemRegistry.getObject(name);
            if (item == null) throw new IllegalArgumentException("注册项没有 Item 对象");
            Set<CreativeTabs> tabs = new LinkedHashSet<>();
            try {
                CreativeTabs[] declared = item.getCreativeTabs();
                if (declared != null) tabs.addAll(Arrays.asList(declared));
            } catch (RuntimeException | LinkageError error) {
                notes.add(name + " 获取创造栏失败：" + error);
            }
            if (tabs.isEmpty()) tabs.add(null);
            tabs.add(CreativeTabs.tabAllSearch);
            boolean found = false;
            for (CreativeTabs tab : tabs) {
                List<ItemStack> subItems = new ArrayList<>();
                try {
                    item.getSubItems(item, tab, subItems);
                } catch (RuntimeException | LinkageError error) {
                    // 回调可能已填入部分结果，保留成功枚举的堆栈，再继续扫描注册表。
                    notes.add(name + " 枚举子项失败：" + error);
                }
                for (Object entry : subItems) {
                    try {
                        if (!(entry instanceof ItemStack)) throw new IllegalArgumentException("子项不是 ItemStack");
                        ItemStack stack = (ItemStack) entry;
                        rows.add(catalogItem(stack));
                        if (stack.getItem() == item) found = true;
                    } catch (RuntimeException | LinkageError error) {
                        notes.add(name + " 读取子项失败：" + error);
                    }
                }
            }
            // 隐藏物品可能不公开子项。没有本注册项的结果时，仍尝试输出其默认堆栈。
            if (!found) rows.add(catalogItem(new ItemStack(item, 1, 0)));
        }

        private Value catalogItem(ItemStack original) {
            if (original == null || original.getItem() == null) throw new IllegalArgumentException("空物品堆栈");
            // 先取得原始 meta 和 NBT。显示名回调只接触副本，保护 NEI 或模组共用的堆栈。
            Value raw = Value.item(original, false);
            String label;
            try {
                label = clean(
                    original.copy()
                        .getDisplayName());
            } catch (RuntimeException | LinkageError error) {
                notes.add(raw.label + " 获取显示名失败，使用注册名：" + error);
                label = "";
            }
            return new Value(false, raw.key, 1, label.isEmpty() ? raw.key.name : label);
        }

        private Value catalogFluid(String name) {
            Fluid fluid = FluidRegistry.getFluid(name);
            if (fluid == null) throw new IllegalArgumentException("注册流体不可用：" + name);
            String label;
            try {
                label = clean(new FluidStack(fluid, 1).getLocalizedName());
            } catch (RuntimeException | LinkageError error) {
                notes.add(name + " 获取本地化名称失败，使用注册名：" + error);
                label = "";
            }
            // 流体技能以注册名为身份，NEI 图标的数量与标签属于展示数据。
            return new Value(true, new StackKey(null, name, 0, null), 1, label.isEmpty() ? name : label);
        }
    }

    @FunctionalInterface
    private interface CatalogReader<T> {

        void read(T source, List<Value> rows) throws IOException;
    }

    private static final class CatalogBatch {

        private final List<Value> rows = new ArrayList<>();
        private int next;

        private CatalogBatch(int next) {
            this.next = next;
        }
    }

    /** 读取 NEI 为面板加载的全列表和可见性过滤器，跳过搜索词以覆盖所有分页。 */
    private static final class NeiCatalog {

        private final List<ItemStack> items;
        private final List<ItemFilter> filters = new ArrayList<>();

        private NeiCatalog() throws IOException {
            items = ItemList.items;
            if (!ItemList.loadFinished || items == null || items.isEmpty()) {
                throw new IOException("NEI 列表尚未就绪或为空，请打开背包等待加载后重试。");
            }
            // NEI 通过替换 ItemList.items 发布新列表，固定引用即可避免处理中途改换数据源。
            for (ItemFilter.ItemFilterProvider provider : ItemList.itemFilterers) {
                if (provider instanceof SearchField) continue;
                ItemFilter filter = provider.getFilter();
                if (filter != null) filters.add(filter);
            }
        }
    }

    private static String catalogIdentifier(Value value) {
        if (value.fluid) return identifier(value.label, "Fluid");
        // 激光仓沿用技能示例及 HatchList 命名，电流紧随 Hatch，等级放在末尾。
        Matcher laser = laserHatchName.matcher(value.label);
        if (laser.matches()) {
            String tier = laser.group(1);
            String amperage = laser.group(2)
                .replace(",", "");
            // UXV 的这两个字段沿用技能示例和 HatchList 已有的数字拼写，以便直接对照。
            if ("UXV".equals(tier) && "16777216".equals(amperage)
                && "gregtech".equals(value.key.mod)
                && "gt.blockmachines".equals(value.key.name)) {
                amperage = "1677216";
            }
            return "Laser_" + laser.group(3) + "_Hatch" + amperage + "_" + tier;
        }
        return asciiIdentifier(value.label, "Item");
    }

    /** 分批列举所有候选项，避免一次刷满聊天记录。 */
    private void listPages(ICommandSender sender, String[] args, Catalog pages) {
        int requested = 1;
        try {
            if (args.length == 2) requested = Integer.parseInt(args[1]);
        } catch (NumberFormatException ignored) {
            requested = 0;
        }
        int last = Math.max(1, (pages.pages.size() + listPageSize - 1) / listPageSize);
        if (requested < 1 || requested > last || args.length > 2) {
            message(sender, "/" + commandName + " --list <1-" + last + ">");
            return;
        }
        List<String> names = new ArrayList<>(pages.pages.keySet());
        int first = (requested - 1) * listPageSize;
        message(sender, "NEI 页面共 " + names.size() + " 个 · 第 " + requested + "/" + last + " 页");
        for (String name : names.subList(first, Math.min(first + listPageSize, names.size()))) {
            message(sender, "/" + commandName + " " + quotePage(name));
        }
    }

    private static String quotePage(String name) {
        return '"' + name + '"';
    }

    private static void message(ICommandSender sender, String text) {
        sender.addChatMessage(new ChatComponentText(text));
    }

    /** NEI 插件可在命令注册后加载；列表大小或翻译版本变化时重新枚举。 */
    private static Catalog getCatalog() {
        int size = GuiCraftingRecipe.craftinghandlers.size() + GuiCraftingRecipe.serialCraftingHandlers.size()
            + GuiUsageRecipe.usagehandlers.size()
            + GuiUsageRecipe.serialUsageHandlers.size();
        long translations = StatCollector.getLastTranslationUpdateTimeInMilliseconds();
        if (catalog != null && catalog.size == size && catalog.translations == translations) return catalog;
        Map<List<String>, PageHandler> handlers = new LinkedHashMap<>();
        collectHandlers(handlers, GuiCraftingRecipe.serialCraftingHandlers, true, true);
        collectHandlers(handlers, GuiCraftingRecipe.craftinghandlers, true, false);
        collectHandlers(handlers, GuiUsageRecipe.serialUsageHandlers, false, true);
        collectHandlers(handlers, GuiUsageRecipe.usagehandlers, false, false);

        // GT 的完整标题用未截断的 RecipeTabName。已知语言键还可以直接解析英文别名。
        Catalog result = new Catalog(size, translations);
        net.minecraft.client.resources.Locale english = new net.minecraft.client.resources.Locale();
        Minecraft client = Minecraft.getMinecraft();
        String language = client.getLanguageManager()
            .getCurrentLanguage()
            .getLanguageCode();
        boolean englishClient = language.equals("en_US");
        Map<String, String> englishAliases = Collections.emptyMap();
        if (!englishClient) {
            IResourceManager resources = client.getResourceManager();
            english.loadLocaleDataFiles(resources, Collections.singletonList("en_US"));
            Set<String> titles = new HashSet<>();
            for (PageHandler handler : handlers.values()) titles.add(handler.title);
            englishAliases = findEnglishAliases(resources, language, titles, english);
        }
        for (PageHandler handler : handlers.values()) {
            result.add(handler.title, handler);
            if (englishClient) continue;
            String key = handler.sample() instanceof GTNEIDefaultHandler ? handler.overlay
                : diagramLanguageKey(handler.id);
            String title = key == null ? null : english.formatMessage(key, noFormatArgs);
            if (title == null || title.equals(key)) title = englishAliases.get(handler.title);
            if (title != null) result.add(clean(title), handler);
        }
        catalog = result;
        return result;
    }

    /** 用当前语言包中的完整标题反查英文译文，不改动客户端或服务器的语言设置。 */
    private static Map<String, String> findEnglishAliases(IResourceManager resources, String language,
        Set<String> titles, net.minecraft.client.resources.Locale english) {
        Map<String, String> aliases = new HashMap<>();
        Set<String> ambiguous = new HashSet<>();
        for (String domain : resources.getResourceDomains()) {
            List<IResource> translations;
            try {
                translations = resources.getAllResources(new ResourceLocation(domain, "lang/" + language + ".lang"));
            } catch (IOException ignored) {
                continue; // 当前资源域没有这一语言。
            }
            for (IResource translation : translations) {
                try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(translation.getInputStream(), StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        int split = line.indexOf('=');
                        if (split <= 0 || line.charAt(0) == '#') continue;
                        String title = clean(line.substring(split + 1));
                        if (!titles.contains(title)) continue;
                        String key = line.substring(0, split);
                        String englishTitle = english.formatMessage(key, noFormatArgs);
                        if (englishTitle.equals(key) || englishTitle.contains("%")) continue;
                        String previous = aliases.putIfAbsent(title, englishTitle);
                        if (previous != null && !previous.equals(englishTitle)) ambiguous.add(title);
                    }
                } catch (IOException error) {
                    MyMod.LOG.debug("Could not read NEI title translations for {}", domain, error);
                }
            }
        }
        // 不根据与页面同名、但实际无关的翻译键猜测候选项。
        ambiguous.forEach(aliases::remove);
        return aliases;
    }

    /** 配方和用途注册可能使用同一个 handler 或同类的两个不同实例。 */
    private static void collectHandlers(Map<List<String>, PageHandler> result, List<? extends IRecipeHandler> source,
        boolean crafting, boolean serial) {
        List<? extends IRecipeHandler> snapshot;
        synchronized (source) {
            snapshot = new ArrayList<>(source);
        }
        for (IRecipeHandler handler : snapshot) {
            try {
                String title = clean(handler.getRecipeTabName());
                if (title.isEmpty()) title = clean(handler.getRecipeName());
                if (title.isEmpty()) continue;
                String id = handler.getHandlerId();
                String overlay = handler.getOverlayIdentifier();
                List<String> key = Arrays.asList(
                    handler.getClass()
                        .getName(),
                    id,
                    overlay,
                    title);
                PageHandler entry = result.get(key);
                if (entry == null) {
                    entry = new PageHandler(title, id, overlay);
                    result.put(key, entry);
                }
                if (crafting) entry.crafting = (ICraftingHandler) handler;
                else entry.usage = (IUsageHandler) handler;
                entry.serial |= serial;
            } catch (RuntimeException | LinkageError error) {
                MyMod.LOG.warn(
                    "Could not read NEI title for {}",
                    handler.getClass()
                        .getName(),
                    error);
            }
        }
    }

    private static String diagramLanguageKey(String id) {
        String prefix = "neicustomdiagram.diagramgroup.";
        if (id == null || !id.startsWith(prefix)) return null;
        String suffix = id.substring(prefix.length());
        if (suffix.startsWith("gregtech.")) suffix = "gregtech5." + suffix.substring("gregtech.".length());
        return "neicustomdiagram.generators." + suffix + ".groupname";
    }

    /** 候选标题有序且忽略输入大小写。候选名可对应多个独立 NEI handler。 */
    private static final class Catalog {

        private final int size; // 当时四个注册表的总大小。
        private final long translations; // 语言资源最近一次加载时间。
        private final TreeMap<String, List<PageHandler>> pages = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

        private Catalog(int size, long translations) {
            this.size = size;
            this.translations = translations;
        }

        private void add(String title, PageHandler handler) {
            if (title.isEmpty()) return;
            List<PageHandler> matches = pages.computeIfAbsent(title, ignored -> new ArrayList<>());
            if (!matches.contains(handler)) matches.add(handler);
        }
    }

    /** 保存一个标签对应的原型以及其可用的查询入口。 */
    private static final class PageHandler {

        private final String title; // NEI 标签的完整可见名称。
        private final String id; // Handler 注册 ID，多个 GT 页可共享原型类。
        private final String overlay; // 可用于整页查询和 GT 翻译的标识。
        private ICraftingHandler crafting; // NEI 查询该页产物的入口。
        private IUsageHandler usage; // NEI 查询该页用途的入口。
        private boolean serial; // 任一入口被插件标记为串行时使用客户端线程。

        private PageHandler(String title, String id, String overlay) {
            this.title = title;
            this.id = id;
            this.overlay = overlay;
        }

        private IRecipeHandler sample() {
            return crafting == null ? usage : crafting;
        }

        /** 优先使用 NEI 自己的全页查询逻辑，再尝试该类型的 overlay ID。 */
        private IRecipeHandler loadAll() {
            if (crafting instanceof TemplateRecipeHandler) {
                IRecipeHandler loaded = ((TemplateRecipeHandler) crafting).getAllRecipeHandler();
                if (hasRows(loaded)) return loaded;
            } else if (crafting != null) {
                IRecipeHandler loaded = crafting.getRecipeHandler("all");
                if (hasRows(loaded)) return loaded;
            }
            if (crafting != null && overlay != null && !overlay.equals("all")) {
                IRecipeHandler loaded = crafting.getRecipeHandler(overlay);
                if (hasRows(loaded)) return loaded;
            }
            if (usage != null && crafting == null) {
                IRecipeHandler loaded = usage.getUsageHandler("all");
                if (hasRows(loaded)) return loaded;
                if (overlay != null && !overlay.equals("all")) {
                    loaded = usage.getUsageHandler(overlay);
                    if (hasRows(loaded)) return loaded;
                }
            }
            return hasRows(sample()) ? sample() : null;
        }
    }

    /** 复用通用 NEI 查询和 Builder 格式。手持机器指令已校验 catalyst，并在客户端线程调用。 */
    static int collectAspectDrafts(IRecipeHandler source, Function<Field, String> stackReference, List<String> drafts,
        List<String> problems) {
        PageHandler page = new PageHandler(
            source.getRecipeName(),
            source.getHandlerId(),
            source.getOverlayIdentifier());
        if (source instanceof ICraftingHandler) page.crafting = (ICraftingHandler) source;
        if (source instanceof IUsageHandler) page.usage = (IUsageHandler) source;
        IRecipeHandler loaded = page.loadAll();
        if (loaded == null) return 0;

        RecipeReferences references = null;
        int count = 0;
        for (int i = 0, size = loaded.numRecipes(); i < size; i++) {
            try {
                Row row = neiRow(loaded, i, true);
                // 手持机器指令在通用 NEI 页仅收集带要素的条目。
                if (row.slots.stream()
                    .noneMatch(ExportTool::hasAspectInput)) continue;
                if (references == null) references = new RecipeReferences(getEnumIndex(), page.title, stackReference);
                drafts.add(formatRecipe(row, null, null, references));
                count++;
            } catch (RuntimeException | LinkageError error) {
                problems.add(page.id + " 的 NEI 条目 " + (i + 1) + " 读取失败：" + error);
            }
        }
        return count;
    }

    /** FML 的客户端事件总线只执行一个排队片段；空闲时没有扫描或文件操作。 */
    public static final class ClientTasks {

        @SubscribeEvent
        public void onClientTick(TickEvent.ClientTickEvent event) {
            if (event.phase != TickEvent.Phase.END || clientTask.get() == null) return;
            FutureTask<?> task = clientTask.getAndSet(null);
            if (task != null) task.run();
        }
    }

    /** 普通 NEI handler 可在后台运行；注册为 serial 的 handler 必须按段返回客户端线程。 */
    private static <T> T runQuery(boolean serial, Callable<T> action) throws Exception {
        if (!serial) return action.call();
        FutureTask<T> task = new FutureTask<>(action);
        clientTask.set(task);
        try {
            return task.get();
        } catch (ExecutionException error) {
            Throwable cause = error.getCause();
            if (cause instanceof Error) throw (Error) cause;
            throw (Exception) cause;
        } finally {
            clientTask.compareAndSet(task, null);
        }
    }

    private static boolean hasRows(IRecipeHandler handler) {
        return handler != null && handler.numRecipes() > 0;
    }

    /** 后台任务负责遍历所选页面、批量写盘及提交输出文件。 */
    private static final class ExportJob implements Runnable {

        private final Minecraft client; // 用于检查当前世界和调度完成消息。
        private final ICommandSender sender; // 启动任务时的客户端玩家。
        private final String page; // 用户选择的规范页面标题。
        private final Path directory; // 当前实例下的 DataExport 目录。
        private final boolean recipes; // true 写 GT Builder，false 写堆栈字段。
        private final List<PageHandler> handlers; // 同名页面的全部注册入口。
        private final List<ItemStack> items; // 仅无全页查询时用于兼容性补查。

        private ExportJob(Minecraft client, ICommandSender sender, String page, Path directory, boolean recipes,
            List<PageHandler> handlers, List<ItemStack> items) {
            this.client = client;
            this.sender = sender;
            this.page = page;
            this.directory = directory;
            this.recipes = recipes;
            this.handlers = handlers;
            this.items = items;
        }

        @Override
        public void run() {
            String completion;
            try {
                completion = writeFile();
            } catch (Exception | LinkageError error) {
                MyMod.LOG.error("NEI export failed for {}", page, error);
                completion = "导出失败：" + error;
            } finally {
                exporting.set(false);
            }
            String text = completion;
            client.func_152344_a(() -> {
                // 世界切换后旧的玩家对象已不能再接收本次消息。
                if (client.thePlayer == sender) message(sender, text);
            });
        }

        /** 写完配方正文后已知实际引用的类型，再补写 import。正文落盘，超大 NEI 页面也无需驻留在内存。 */
        private String writeFile() throws Exception {
            String safePage = page.replaceAll("[\\x00-\\x1f<>:\"/\\\\|?*]", "_");
            if (safePage.length() > 160) {
                safePage = safePage.substring(0, 150) + "_" + Integer.toHexString(page.hashCode());
            }
            String suffix = recipes ? recipeCommand : dataCommand;
            Path target = directory.resolve(safePage + suffix + ".txt");
            Files.createDirectories(directory);
            Path part = Files.createTempFile(directory, "nei-export-", ".tmp");
            List<String> notes = new ArrayList<>();
            try {
                // 客户端缓存真实物品身份。短类名和导入列表必须按导出文件单独分配。
                RecipeReferences references = recipes ? new RecipeReferences(getEnumIndex(), page) : null;
                Path body = recipes ? Files.createTempFile(directory, "nei-recipe-body-", ".tmp") : part;
                int count;
                try {
                    count = writeBody(body, references, notes);
                    if (recipes) {
                        try (BufferedWriter writer = Files.newBufferedWriter(part, StandardCharsets.UTF_8)) {
                            writeHeader(writer, page, references);
                        }
                        try (OutputStream output = Files.newOutputStream(part, StandardOpenOption.APPEND)) {
                            Files.copy(body, output);
                        }
                    }
                } finally {
                    if (recipes) Files.deleteIfExists(body);
                }
                assertWorld(client, sender);
                try {
                    Files.move(part, target, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                } catch (AtomicMoveNotSupportedException ignored) {
                    Files.move(part, target, StandardCopyOption.REPLACE_EXISTING);
                }
                return "已写入 " + count + " 条至 " + target + (notes.isEmpty() ? "" : "（文件末尾有 " + notes.size() + " 条说明）");
            } finally {
                Files.deleteIfExists(part);
            }
        }

        private int writeBody(Path path, RecipeReferences references, List<String> notes) throws Exception {
            int count = 0;
            try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
                if (!recipes) writeHeader(writer, page, null);
                if (references != null && references.index.problemCount > 0) {
                    notes.add("EnumList 有 " + references.index.problemCount + " 个读取异常，相关条目使用注册名表达式；详情见日志。");
                }
                Names typeNames = new Names(modConstantNames);
                if (!recipes) {
                    typeNames.reserve(exportClassName(page, false));
                    for (String type : Arrays
                        .asList("ItemStack", "FluidStack", "ItemUtils", "FluidRegistry", "Mods", "String")) {
                        typeNames.reserve(type);
                    }
                }
                for (PageHandler handler : handlers) {
                    try {
                        assertWorld(client, sender);
                        String indent = recipes ? "        " : "";
                        writer.write(
                            "\n" + indent
                                + "// NEI handler: "
                                + comment(handler.id)
                                + " / "
                                + comment(handler.overlay)
                                + "\n");
                        count += exportHandler(writer, handler, references, typeNames, notes);
                    } catch (IOException | InterruptedException error) {
                        throw error;
                    } catch (Exception | LinkageError error) {
                        notes.add(handler.id + " 的部分或全部条目读取失败：" + error);
                        MyMod.LOG.warn("Could not read NEI handler {}", handler.id, error);
                    }
                }
                if (recipes) writer.write("    }\n");
                writer.write("\n// 已写入条目数：" + count + "\n");
                for (String note : notes) writer.write("// " + comment(note) + "\n");
                writer.write("}\n");
            }
            return count;
        }

        private int exportHandler(BufferedWriter writer, PageHandler handler, RecipeReferences index, Names typeNames,
            List<String> notes) throws Exception {
            IRecipeHandler prototype = handler.sample();
            if (prototype instanceof GTNEIDefaultHandler) {
                GTNEIDefaultHandler gt = (GTNEIDefaultHandler) prototype;
                List<GTNEIDefaultHandler.CachedDefaultRecipe> cache = runQuery(handler.serial, gt::getCache);
                // GT 的缓存按 NEI 分组筛选，包含用于界面展示的 fake 配方。
                int written = 0;
                for (int position = 0; position < cache.size(); position++) {
                    if (position % sliceRows == 0) assertWorld(client, sender);
                    try {
                        GTRecipe recipe = cache.get(position).mRecipe;
                        // 配方代码主要使用注册身份，只有数据字段需要逐项调用本地化名称。
                        Row row = gtRow(recipe, !recipes);
                        if (recipes) {
                            writer.write(formatRecipe(row, recipe, gt.getRecipeMap().unlocalizedName, index));
                        } else {
                            writeDataRow(writer, row, typeNames);
                        }
                        written++;
                    } catch (RuntimeException | LinkageError error) {
                        notes.add(handler.id + " 的 GT 条目 " + (position + 1) + " 读取失败：" + error);
                    }
                }
                return written;
            }
            // 可选插件只在确认已加载后才解析含有其类型的适配器。
            if (Loader.isModLoaded("neicustomdiagram") && DiagramAdapter.accepts(prototype)) {
                List<DiagramRow> diagrams = runQuery(handler.serial, () -> DiagramAdapter.read(prototype));
                if (recipes) {
                    writer.write("        // 资料图表只展示物品和流体，无配方参数。各图表内容列在下方。\n");
                    for (DiagramRow diagram : diagrams) writeDiagramComments(writer, diagram, index);
                    notes.add(handler.title + " 是资料图表，已保留图表内容，GT 配方数为 0。");
                } else {
                    writeDiagrams(writer, diagrams, typeNames);
                }
                return diagrams.size();
            }
            IRecipeHandler loaded;
            try {
                loaded = runQuery(handler.serial, handler::loadAll);
            } catch (RuntimeException | LinkageError error) {
                notes.add(handler.id + " 的全页查询异常：" + error);
                loaded = null;
            }
            int written;
            if (loaded != null) {
                written = writeRows(writer, handler, loaded, index, typeNames, notes);
            } else {
                notes.add(handler.title + " 未提供全页查询结果，已用 NEI 物品列表做逐项查询，覆盖范围由该插件决定。");
                written = writeLookupRows(writer, handler, index, typeNames, notes);
            }
            if (recipes && written > 0) {
                notes.add(handler.title + " 的通用 NEI 数据使用 GT Builder 表示，待指定机器的 EU/t、时间和配方表。");
            }
            if (written == 0) notes.add(handler.title + " 未返回可读取条目。");
            return written;
        }

        /** 限制 serial handler 在单个客户端 tick 中读取的条数和时间。 */
        private int writeRows(BufferedWriter writer, PageHandler source, IRecipeHandler loaded, RecipeReferences index,
            Names typeNames, List<String> notes) throws Exception {
            int size = runQuery(source.serial, loaded::numRecipes);
            int written = 0;
            for (int start = 0; start < size;) {
                assertWorld(client, sender);
                int first = start;
                Batch batch = runQuery(source.serial, () -> {
                    Batch rows = new Batch(first);
                    long deadline = System.nanoTime() + sliceNanos;
                    do {
                        int position = rows.next++;
                        try {
                            rows.rows.add(neiRow(loaded, position, recipes));
                        } catch (RuntimeException | LinkageError error) {
                            rows.failures++;
                        }
                    } while (rows.next < size && rows.next - first < sliceRows && System.nanoTime() < deadline);
                    return rows;
                });
                for (Row row : batch.rows) writeRow(writer, row, index, typeNames);
                if (batch.failures > 0) notes.add(source.id + " 无法读取 " + batch.failures + " 个条目，起始序号 " + first);
                written += batch.rows.size();
                start = batch.next;
            }
            return written;
        }

        /** 兼容只支持单个物品查询的 handler，按完整槽位数据去重。 */
        private int writeLookupRows(BufferedWriter writer, PageHandler source, RecipeReferences index, Names typeNames,
            List<String> notes) throws Exception {
            Set<List<Slot>> seen = new HashSet<>();
            int failures = 0;
            for (int start = 0; start < items.size();) {
                assertWorld(client, sender);
                int first = start;
                Batch batch = runQuery(source.serial, () -> {
                    Batch rows = new Batch(first);
                    long deadline = System.nanoTime() + sliceNanos;
                    do {
                        ItemStack stack = items.get(rows.next++);
                        if (source.crafting != null) {
                            try {
                                collectRows(rows, source.crafting.getRecipeHandler("item", stack.copy()), recipes);
                            } catch (RuntimeException | LinkageError error) {
                                rows.failures++;
                            }
                        }
                        if (source.usage != null) {
                            try {
                                collectRows(rows, source.usage.getUsageHandler("item", stack.copy()), recipes);
                            } catch (RuntimeException | LinkageError error) {
                                rows.failures++;
                            }
                        }
                    } while (rows.next < items.size() && rows.next - first < sliceRows && System.nanoTime() < deadline);
                    return rows;
                });
                for (Row row : batch.rows) {
                    if (seen.add(row.slots)) writeRow(writer, row, index, typeNames);
                }
                failures += batch.failures;
                start = batch.next;
            }
            if (failures > 0) notes.add(source.id + " 有 " + failures + " 次逐项查询或条目读取失败。");
            return seen.size();
        }

        private void writeRow(BufferedWriter writer, Row row, RecipeReferences index, Names typeNames)
            throws IOException {
            if (recipes) writer.write(formatRecipe(row, null, null, index));
            else writeDataRow(writer, row, typeNames);
        }
    }

    /** 离开世界后终止任务，避免把两次世界会话的数据混入一个文件。 */
    private static void assertWorld(Minecraft client, ICommandSender sender) throws IOException {
        if (client.thePlayer != sender) throw new IOException("游戏世界已切换，导出中止。");
    }

    /** 一批待写入的条目，同时记录查询迭代位置和失败计数。 */
    private static final class Batch {

        private final List<Row> rows = new ArrayList<>(); // 这一段成功读取的条目。
        private int next; // 下一段将读取的原始下标。
        private int failures; // 这一段无法读取的条目或查询次数。

        private Batch(int next) {
            this.next = next;
        }
    }

    /** 为备用逐物品查询收集结果，个别损坏条目不会阻止处理其余条目。 */
    private static void collectRows(Batch batch, IRecipeHandler loaded, boolean recipes) {
        if (loaded == null) return;
        for (int position = 0, count = loaded.numRecipes(); position < count; position++) {
            try {
                batch.rows.add(neiRow(loaded, position, recipes));
            } catch (RuntimeException | LinkageError error) {
                batch.failures++;
            }
        }
    }

    /** NEI 的标准书签规则把无主结果时的 other stacks 当作结果组。 */
    private static Row neiRow(IRecipeHandler handler, int position, boolean recipes) {
        List<Slot> slots = new ArrayList<>();
        List<PositionedStack> inputs = handler.getIngredientStacks(position);
        if (inputs != null) for (PositionedStack input : inputs) addPositioned(slots, Role.Input, input);
        PositionedStack result = handler.getResultStack(position);
        addPositioned(slots, Role.Output, result);
        List<PositionedStack> others = handler.getOtherStacks(position);
        if (others != null) {
            for (PositionedStack other : others) {
                int next = slots.size();
                addPositioned(slots, result == null ? Role.Output : Role.Other, other);
                // 无主结果时 NEI 通常把 other stacks 当产物，但要素占位物依然表示需求。
                if (recipes && result == null && slots.size() > next) {
                    Slot slot = slots.get(next);
                    if (slot.values.stream()
                        .allMatch(Value::isAspectDisplay)) {
                        slots.set(next, new Slot(Role.Other, slot.values, slot.chance, slot.position, null));
                    }
                }
            }
        }
        return new Row(rowTitle(slots, "Entry"), slots);
    }

    /** 从 NEI 槽位读取完整轮播数组，兼容只提供当前显示物的 handler。 */
    private static void addPositioned(List<Slot> slots, Role role, PositionedStack stack) {
        if (stack == null) return;
        List<Value> variants = new ArrayList<>();
        if (stack.items != null && stack.items.length > 0) {
            for (ItemStack item : stack.items) addVariant(variants, fromDisplay(item));
        } else {
            addVariant(variants, fromDisplay(stack.item));
        }
        if (!variants.isEmpty())
            slots.add(new Slot(role, variants, stack.getChance(), stack.relx + ", " + stack.rely, null));
    }

    /** 真正的容器保留 ItemStack；只有 NEI 流体展示物会被还原为 FluidStack。 */
    private static Value fromDisplay(ItemStack stack) {
        if (stack == null || stack.getItem() == null) return null;
        if (StackInfo.isFluidDisplayItem(stack)) {
            FluidStack fluid = StackInfo.getFluid(stack);
            if (fluid != null) return Value.fluid(fluid, true);
        }
        return Value.item(stack, true);
    }

    /** 使用原始 GT 数组及概率，避免读取 NEI 为展示替换的数量或合并后的槽位。 */
    private static Row gtRow(GTRecipe recipe, boolean named) {
        List<Slot> slots = new ArrayList<>();
        GTRecipe.GTRecipe_WithAlt extended = recipe instanceof GTRecipe.GTRecipe_WithAlt
            ? (GTRecipe.GTRecipe_WithAlt) recipe
            : null;
        ItemStack[][] itemAlternatives = extended == null ? null : extended.mOreDictAlt;
        for (int i = 0; i < Math.max(length(recipe.mInputs), length(itemAlternatives)); i++) {
            ItemStack[] alternatives = at(itemAlternatives, i);
            List<Value> values = itemVariants(at(recipe.mInputs, i), alternatives, named);
            int oreId = extended != null && extended.mOreDictIds != null && i < extended.mOreDictIds.length
                ? extended.mOreDictIds[i]
                : -1;
            String ore = oreId >= 0 ? OreDictionary.getOreName(oreId) : null;
            addSlot(slots, Role.Input, values, recipe.getInputChance(i), ore);
        }
        for (int i = 0; i < Math.max(length(recipe.mFluidInputs), length(recipe.mAltFluidInputs)); i++) {
            List<Value> values = new ArrayList<>();
            FluidStack[] alternatives = at(recipe.mAltFluidInputs, i);
            if (alternatives != null) {
                for (FluidStack alternative : alternatives) addVariant(values, Value.fluid(alternative, named));
            }
            if (values.isEmpty()) addVariant(values, Value.fluid(at(recipe.mFluidInputs, i), named));
            addSlot(slots, Role.Input, values, recipe.getFluidInputChance(i), null);
        }
        for (int i = 0; i < length(recipe.mOutputs); i++) {
            addSlot(slots, Role.Output, itemVariants(recipe.mOutputs[i], null, named), recipe.getOutputChance(i), null);
        }
        for (int i = 0; i < length(recipe.mFluidOutputs); i++) {
            List<Value> values = new ArrayList<>();
            addVariant(values, Value.fluid(recipe.mFluidOutputs[i], named));
            addSlot(slots, Role.Output, values, recipe.getFluidOutputChance(i), null);
        }
        if (recipe.mSpecialItems instanceof ItemStack || recipe.mSpecialItems instanceof ItemStack[]) {
            ItemStack[] special = recipe.mSpecialItems instanceof ItemStack[] ? (ItemStack[]) recipe.mSpecialItems
                : new ItemStack[] { (ItemStack) recipe.mSpecialItems };
            // 特殊槽数组可能表示替代品。原类型在 RecipeExport 写回时保留。
            addSlot(slots, Role.Special, itemVariants(null, special, named), PositionedStack.CHANCE_FULL, null);
        }
        return new Row(rowTitle(slots, "Entry"), slots);
    }

    private static int length(Object[] values) {
        return values == null ? 0 : values.length;
    }

    private static <T> T at(T[] values, int index) {
        return index < length(values) ? values[index] : null;
    }

    private static List<Value> itemVariants(ItemStack stack, ItemStack[] alternatives, boolean named) {
        List<Value> values = new ArrayList<>();
        if (alternatives != null) {
            for (ItemStack alternative : alternatives) addVariant(values, Value.item(alternative, named));
        }
        if (values.isEmpty()) addVariant(values, Value.item(stack, named));
        return values;
    }

    private static void addVariant(List<Value> values, Value value) {
        if (value != null) values.add(value);
    }

    private static void addSlot(List<Slot> slots, Role role, List<Value> values, int chance, String ore) {
        if (!values.isEmpty()) slots.add(new Slot(role, values, chance, null, ore));
    }

    private static String rowTitle(List<Slot> slots, String fallback) {
        for (Slot slot : slots) {
            if (slot.role == Role.Output) return slot.values.get(0).label;
        }
        return slots.isEmpty() ? fallback : slots.get(0).values.get(0).label;
    }

    private enum Role {
        Input,
        Output,
        Other,
        Special
    }

    private static final class Row {

        private final String name;
        private final List<Slot> slots;

        private Row(String name, List<Slot> slots) {
            this.name = name;
            this.slots = slots;
        }
    }

    /** 槽位同时保存轮播选项、概率及 NEI 用于区分槽位的逻辑坐标。 */
    private static final class Slot {

        private final Role role; // 输入、输出、额外展示或 GT 特殊槽。
        private final List<Value> values; // 该槽接受或展示的全部备选。
        private final int chance; // GT 与 NEI 使用万分比。
        private final String position; // 普通 NEI 页的相对坐标，GT 原始数组无需坐标。
        private final String ore; // GT 原始 Ore Dictionary 键，可用于重建替代原料。

        private Slot(Role role, List<Value> values, int chance, String position, String ore) {
            this.role = role;
            this.values = values;
            this.chance = chance;
            this.position = position;
            this.ore = ore;
        }

        @Override
        public boolean equals(Object other) {
            if (!(other instanceof Slot)) return false;
            Slot slot = (Slot) other;
            return role == slot.role && chance == slot.chance
                && Objects.equals(position, slot.position)
                && Objects.equals(ore, slot.ore)
                && values.equals(slot.values);
        }

        @Override
        public int hashCode() {
            return Objects.hash(role, values, chance, position, ore);
        }
    }

    /** 缓存实际注册身份和 NBT，数量独立保存，避免修改插件或 EnumList 持有的堆栈。 */
    private static final class Value {

        private final boolean fluid; // 决定输出 ItemStack 还是 FluidStack 表达式。
        private final StackKey key; // 堆栈类型的实际注册身份。
        private final int amount; // 原始物品数量或流体 mB。
        private final String label; // 用于数据字段和导出说明的名称。

        private final Field crystal; // 从要素换算时强制引用 EssenceList 中的结晶常量。

        private Value(boolean fluid, StackKey key, int amount, String label) {
            this(fluid, key, amount, label, null);
        }

        private Value(boolean fluid, StackKey key, int amount, String label, Field crystal) {
            this.fluid = fluid;
            this.key = key;
            this.amount = amount;
            this.label = label;
            this.crystal = crystal;
        }

        private boolean isAspectDisplay() {
            return !fluid && ThaumcraftAspectInputs.isDisplay(key.mod, key.name);
        }

        private Field constant(EnumIndex index) {
            return crystal == null ? index.stacks.get(key) : crystal;
        }

        private static Value item(ItemStack stack, boolean named) {
            if (stack == null || stack.getItem() == null) return null;
            GameRegistry.UniqueIdentifier id = GameRegistry.findUniqueIdentifierFor(stack.getItem());
            if (id == null) throw new IllegalArgumentException(
                "未注册的 ItemStack：" + stack.getItem()
                    .getClass()
                    .getName());
            // 使用原版 Item 的通用实现读取原始 meta，绕过带 NBT 的子类显示值。
            StackKey key = new StackKey(id.modId, id.name, Items.feather.getDamage(stack), stack.getTagCompound());
            String label = named ? clean(stack.getDisplayName()) : id.modId + ":" + id.name;
            return new Value(false, key, stack.stackSize, label.isEmpty() ? id.name : label);
        }

        private static Value fluid(FluidStack stack, boolean named) {
            if (stack == null || stack.getFluid() == null) return null;
            String name = FluidRegistry.getFluidName(stack.getFluid());
            if (name == null) throw new IllegalArgumentException(
                "未注册的 FluidStack：" + stack.getFluid()
                    .getName());
            StackKey key = new StackKey(null, name, 0, stack.tag);
            String label = named ? clean(stack.getLocalizedName()) : name;
            return new Value(true, key, stack.amount, label.isEmpty() ? name : label);
        }

        @Override
        public boolean equals(Object other) {
            if (!(other instanceof Value)) return false;
            Value value = (Value) other;
            return amount == value.amount && key.equals(value.key);
        }

        @Override
        public int hashCode() {
            return 31 * key.hashCode() + amount;
        }
    }

    /** 注册名、原始 meta 与完整 NBT 相同，才可使用同一个 EnumList 常量。 */
    private static final class StackKey {

        private final String mod; // 物品所属 Mod ID，流体使用全局注册名。
        private final String name; // 不含 Mod ID 的物品注册名或全局流体名。
        private final int meta; // 物品原始损伤或子类型，流体固定为 0。
        private final NBTTagCompound tag; // 匹配时必须完全一致的 NBT 副本。

        private StackKey(String mod, String name, int meta, NBTTagCompound tag) {
            this.mod = mod;
            this.name = name;
            this.meta = meta;
            this.tag = tag == null ? null : (NBTTagCompound) tag.copy();
        }

        @Override
        public boolean equals(Object other) {
            if (!(other instanceof StackKey)) return false;
            StackKey key = (StackKey) other;
            return meta == key.meta && Objects.equals(mod, key.mod)
                && name.equals(key.name)
                && Objects.equals(tag, key.tag);
        }

        @Override
        public int hashCode() {
            return Objects.hash(mod, name, meta, tag);
        }
    }

    /** 自定义图表的每一行对应一张图表，组名到 Stack 的映射保留每一种轮播选项。 */
    private static final class DiagramRow {

        private final String title;
        private final Map<Form, List<Value>> fields;

        private DiagramRow(String title, Map<Form, List<Value>> fields) {
            this.title = title;
            this.fields = fields;
        }
    }

    /** 同名的 ItemStack 和 FluidStack 槽位分别建字段。 */
    private static final class Form {

        private final String name;
        private final boolean fluid;

        private Form(String name, boolean fluid) {
            this.name = name;
            this.fluid = fluid;
        }

        @Override
        public boolean equals(Object other) {
            if (!(other instanceof Form)) return false;
            Form form = (Form) other;
            return fluid == form.fluid && name.equals(form.name);
        }

        @Override
        public int hashCode() {
            return 31 * name.hashCode() + Boolean.hashCode(fluid);
        }
    }

    /** 单独链接 NEI Custom Diagram，未装该插件时普通 NEI 页仍可使用。 */
    private static final class DiagramAdapter {

        private static boolean accepts(IRecipeHandler handler) {
            return handler instanceof DiagramGroup;
        }

        private static List<DiagramRow> read(IRecipeHandler prototype) {
            DiagramGroup group = (DiagramGroup) ((DiagramGroup) prototype).getRecipeHandler(prototype.getHandlerId());
            // 两张材料图表所用的 tooltip 有固定语义，可把压缩排列的槽位还原成材料形态。
            String id = prototype.getHandlerId();
            boolean parts = id.endsWith(".materialparts");
            boolean tools = id.endsWith(".materialtools");
            Lang lang = tools ? Lang.GREGTECH_5_MATERIAL_TOOLS : Lang.GREGTECH_5_MATERIAL_PARTS;
            Map<String, List<OrePrefixes>> prefixes = new HashMap<>();
            // Ore prefix 的译名可能相同，因此先保留所有同名形态。
            if (parts || tools) {
                for (OrePrefixes prefix : OrePrefixes.VALUES) {
                    String label = clean(lang.transf("prefixlabel", prefix.getDefaultLocalName()));
                    prefixes.computeIfAbsent(label, ignored -> new ArrayList<>())
                        .add(prefix);
                }
            }
            String handleLabel = tools ? clean(lang.trans("handlelabel")) : "";
            String[] fluidForms = { "Fluid", "Gas", "Solid", "Molten", "Plasma", "LightlyHydroCracked",
                "ModeratelyHydroCracked", "SeverelyHydroCracked", "LightlySteamCracked", "ModeratelySteamCracked",
                "SeverelySteamCracked" };
            Map<String, String> fluidLabels = new HashMap<>();
            if (parts) {
                for (String form : fluidForms) {
                    String type = lang.trans("fluidtype" + form.toLowerCase(Locale.ROOT));
                    fluidLabels.put(clean(lang.transf("fluidtypelabel", type)), form);
                }
            }
            List<DiagramRow> rows = new ArrayList<>(group.numRecipes());
            for (int position = 0; position < group.numRecipes(); position++) {
                Map<Form, List<Value>> fields = new LinkedHashMap<>();
                String title = "Diagram_" + (position + 1);
                boolean headingFound = false;
                for (Interactable interactable : group.diagrams.get(position)
                    .interactables(group.diagramState)) {
                    if (!headingFound && interactable instanceof CustomInteractable) {
                        String heading = firstText(((CustomInteractable) interactable).tooltip());
                        if (!heading.isEmpty()) {
                            title = heading.replaceFirst("\\s*\\(#-?\\d+\\)$", "");
                            headingFound = true;
                        }
                    }
                    if (!(interactable instanceof InteractiveComponentGroup)) continue;
                    InteractiveComponentGroup slot = (InteractiveComponentGroup) interactable;
                    String slotTitle = firstText(slot.slotTooltip);
                    for (DisplayComponent display : slot.components) {
                        String detail = firstText(display.additionalTooltip());
                        Object stack = display.stack();
                        String name = prefixName(prefixes.get(detail), display);
                        if (tools && detail.equals(handleLabel)) name = "Handle";
                        Value value;
                        if (parts && fluidLabels.containsKey(detail)) {
                            // 材料图表常用装满的单元显示熔体，这个槽的含义仍是流体。
                            name = fluidLabels.get(detail);
                            value = GregTechFluidDictUtil.getFluidContents(display.component())
                                .map(fluid -> Value.fluid(fluid.stack(), true))
                                .orElse(null);
                            if (value == null && stack instanceof ItemStack) value = fromDisplay((ItemStack) stack);
                        } else {
                            value = stack instanceof FluidStack ? Value.fluid((FluidStack) stack, true)
                                : stack instanceof ItemStack ? fromDisplay((ItemStack) stack) : null;
                            if (parts && slotTitle.equals(clean(lang.trans("relatedmaterialsslot"))))
                                name = "RelatedMaterials";
                        }
                        if (value == null) continue;
                        if (name == null && tools) {
                            // 工具名称可能带材料前缀，使用工具类型的注册名和 meta 对齐。
                            name = value.key.name + "_" + value.key.meta;
                        }
                        if (name == null) name = slotTitle.isEmpty() ? value.label : slotTitle;
                        fields.computeIfAbsent(new Form(name, value.fluid), ignored -> new ArrayList<>())
                            .add(value);
                    }
                }
                rows.add(new DiagramRow(title, fields));
            }
            return rows;
        }

        /** 优先按实际 ore-dict 前缀区分同名形态，例如来自不同 Mod 的杆或齿轮。 */
        private static String prefixName(List<OrePrefixes> candidates, DisplayComponent display) {
            if (candidates == null) return null;
            OrePrefixes prefix = candidates.get(0);
            if (candidates.size() > 1) {
                OrePrefixes registeredPrefix = GregTechOreDictUtil.getItemData(display.component())
                    .map(data -> data.mPrefix)
                    .orElse(null);
                if (candidates.contains(registeredPrefix)) prefix = registeredPrefix;
            }
            if (prefix == OrePrefixes.nanite) return "Nanites";
            if (prefix == OrePrefixes.dustSmall) return "SmallDust";
            if (prefix == OrePrefixes.dustTiny) return "TinyDust";
            if (prefix == OrePrefixes.stick) return "Rod";
            if (prefix == OrePrefixes.stickLong) return "LongRod";
            String name = prefix.name();
            return Character.toUpperCase(name.charAt(0)) + name.substring(1);
        }

        private static String firstText(Tooltip tooltip) {
            for (TooltipLine line : tooltip.lines()) {
                for (TooltipElement element : line.elements()) {
                    if (element.type() == TooltipElement.ElementType.TEXT) return clean(element.text());
                }
            }
            return "";
        }
    }

    /** 普通页每条 recipe 一组字段，字段名从英文物品或流体名称生成。 */
    private static void writeDataRow(BufferedWriter writer, Row row, Names typeNames) throws IOException {
        writer.write("\n    public static final class " + typeNames.claim(identifier(row.name, "Entry")) + " {\n");
        Names names = new Names(modConstantNames);
        for (Role role : Role.values()) {
            for (boolean fluid : new boolean[] { false, true }) {
                String type = fluid ? "FluidStack" : "ItemStack";
                boolean any = false;
                for (Slot slot : row.slots) {
                    if (slot.role != role) continue;
                    List<String> expressions = new ArrayList<>();
                    String label = null;
                    for (Value value : slot.values) {
                        if (value.fluid != fluid) continue;
                        if (label == null) label = value.label;
                        expressions.add(expression(value, 1, null));
                    }
                    if (expressions.isEmpty()) continue;
                    any = true;
                    String name = names.claim(identifier(label, type));
                    writer.write(
                        "        // " + role
                            + (slot.position == null ? "" : " at " + slot.position)
                            + (slot.ore == null ? "" : " / " + comment(slot.ore))
                            + "\n");
                    writeField(writer, type, name, expressions.size() > 1, expressions);
                }
                if (!any) writeField(writer, type, names.claim(role + type), false, null);
            }
        }
        writer.write("    }\n");
    }

    /** 图表有共享的形态字段，先收集列，再为没有该形态的行写出 null。 */
    private static void writeDiagrams(BufferedWriter writer, List<DiagramRow> rows, Names typeNames)
        throws IOException {
        Map<Form, Boolean> schema = new LinkedHashMap<>();
        for (DiagramRow row : rows) {
            row.fields.forEach((form, values) -> schema.merge(form, values.size() > 1, (left, right) -> left || right));
        }
        Map<Form, String> names = new LinkedHashMap<>();
        Names fields = new Names(modConstantNames);
        for (Form form : schema.keySet()) names.put(form, fields.claim(identifier(form.name, "Form")));
        for (DiagramRow row : rows) {
            writer
                .write("\n    public static final class " + typeNames.claim(identifier(row.title, "Diagram")) + " {\n");
            for (Map.Entry<Form, Boolean> column : schema.entrySet()) {
                Form form = column.getKey();
                List<Value> values = row.fields.get(form);
                List<String> expressions = null;
                if (values != null) {
                    expressions = new ArrayList<>(values.size());
                    for (Value value : values) expressions.add(expression(value, 1, null));
                }
                writeField(
                    writer,
                    form.fluid ? "FluidStack" : "ItemStack",
                    names.get(form),
                    column.getValue(),
                    expressions);
            }
            writer.write("    }\n");
        }
    }

    private static void writeField(BufferedWriter writer, String type, String name, boolean array, List<String> values)
        throws IOException {
        String initializer = values == null ? "null" : array ? "{ " + String.join(", ", values) + " }" : values.get(0);
        writer
            .write("        public static final " + type + (array ? "[] " : " ") + name + " = " + initializer + ";\n");
    }

    private static void writeDiagramComments(BufferedWriter writer, DiagramRow row, RecipeReferences index)
        throws IOException {
        writer.write("\n        // " + comment(row.title) + "\n");
        for (Map.Entry<Form, List<Value>> field : row.fields.entrySet()) {
            for (Value value : field.getValue()) {
                writer.write(
                    "        //   " + comment(field.getKey().name)
                        + " = "
                        + expression(value, value.amount, index)
                        + "\n");
            }
        }
    }

    private static boolean hasAspectInput(Slot slot) {
        return (slot.role == Role.Input && slot.ore == null
            && slot.values.stream()
                .anyMatch(Value::isAspectDisplay))
            || (slot.role == Role.Other && slot.values.stream()
                .allMatch(Value::isAspectDisplay));
    }

    /** 先将已知要素需求换成真实堆栈身份，再和普通原料一起排序、合并数量和写入概率。 */
    private static List<Slot> crystallizeAspects(List<Slot> slots, StringBuilder notes) {
        List<Slot> result = new ArrayList<>(slots.size());
        for (Slot slot : slots) {
            if (!hasAspectInput(slot)) {
                result.add(slot);
                continue;
            }
            List<Value> values = new ArrayList<>(slot.values.size());
            for (Value value : slot.values) {
                if (!value.isAspectDisplay()) {
                    values.add(value);
                    continue;
                }
                ThaumcraftAspectInputs.Crystal crystal = ThaumcraftAspectInputs.find(value.key.tag);
                if (crystal == null) {
                    notes.append("        // 未找到对应的结晶要素：")
                        .append(comment(ThaumcraftAspectInputs.aspectName(value.key.tag)))
                        .append("（原始 meta：")
                        .append(value.key.meta)
                        .append("）\n");
                    values.add(value);
                    continue;
                }
                // 原始 meta 是要素量，结晶自身的 meta 和 NBT 仍使用 EssenceList 的定义。
                Value converted = Value.item(crystal.copyWithAmount(value.key.meta), false);
                values.add(new Value(false, converted.key, converted.amount, value.label, crystal.field));
            }
            // other 槽的轮播项都能转换才提升为输入，未识别的展示槽整体保留在注释里。
            if (slot.role == Role.Other && values.stream()
                .anyMatch(Value::isAspectDisplay)) result.add(slot);
            else result.add(new Slot(Role.Input, values, slot.chance, slot.position, null));
        }
        return result;
    }

    /** 先构造整条代码，某条配方读取异常时不会留下半个 Builder。 */
    private static String formatRecipe(Row row, GTRecipe recipe, String map, RecipeReferences index) {
        StringBuilder code = new StringBuilder("\n        // ").append(comment(row.name))
            .append('\n');
        if (recipe == null) {
            code.append("        // 此 NEI 页只提供显示槽位。补充配方表、EU/t 和耗时后再调用 .addTo(...)。\n");
        } else if (map == null || recipe.mEUt == -1 || recipe.mDuration == -1) {
            code.append("        // 配方表或必填数值缺失。补齐后再调用 .addTo(...)。\n");
        }
        List<Slot> slots = crystallizeAspects(row.slots, code);
        // 保留语义不明的 other 槽及输出轮播；输出替代品不能作为多个同时产出的结果。
        for (Slot slot : slots) {
            boolean mixed = slot.values.stream()
                .anyMatch(value -> value.fluid != slot.values.get(0).fluid);
            if (slot.role == Role.Other || (slot.role == Role.Output && slot.values.size() > 1)
                || mixed
                || (slot.ore != null && slot.values.size() > 1)) {
                List<String> options = recipeValues(slot.values, index);
                code.append("        // ")
                    .append(slot.role)
                    .append(" [")
                    .append(comment(slot.position))
                    .append("] ")
                    .append(slot.chance)
                    .append("/10000: ")
                    .append(String.join(" | ", options))
                    .append('\n');
            }
        }

        StringBuilder builder = new StringBuilder("        GTValues.RA.stdBuilder()\n");
        appendSlots(builder, slots, Role.Input, false, index);
        appendSlots(builder, slots, Role.Input, true, index);
        appendSlots(builder, slots, Role.Output, false, index);
        appendSlots(builder, slots, Role.Output, true, index);
        if (recipe != null) appendNativeFields(code, builder, recipe, index);
        // 同名 NEI 页面可能有多个 GT handler；按注册名绑定每条原生配方自己的目标表。
        if (map != null && recipe != null && recipe.mEUt != -1 && recipe.mDuration != -1) {
            chain(builder, "addTo", index.mapVariable(map));
        }
        // 删除最后一个换行，让结束分号附在最后一个链式调用上。
        builder.setLength(builder.length() - 1);
        return code.append(builder)
            .append(";\n")
            .toString();
    }

    /** 把同一原料槽的替代品打包给 GT 对应的 Object[] 重载，并保留独立输入或输出概率。 */
    private static void appendSlots(StringBuilder builder, List<Slot> slots, Role role, boolean fluid,
        RecipeReferences index) {
        boolean inputs = role == Role.Input;
        String prefix = fluid ? "fluid" : "item";
        String operation = prefix + (inputs ? "Inputs" : "Outputs");
        String chanceMethod = (fluid ? "fluid" + (inputs ? "Input" : "Output") : inputs ? "input" : "output")
            + "Chances";
        List<String> values = new ArrayList<>();
        List<String> chances = new ArrayList<>();
        boolean alternatives = false;
        List<Slot> selected = new ArrayList<>();
        for (Slot slot : slots) {
            if (slot.role == role && slot.values.get(0).fluid == fluid) selected.add(slot);
        }
        // 替代数组、替代流体和矿辞输入作为整组排在前面。输出轮播只写入注释，按实际输出项参与排序。
        List<Slot> ordered = RecipeExport.ExportCommand.sortAndMergeSlots(
            selected,
            slot -> inputs && (slot.ore != null || slot.values.stream()
                .filter(value -> value.fluid == fluid)
                .limit(2)
                .count() > 1),
            slot -> {
                Value first = slot.values.get(0);
                String registryName = fluid ? first.key.name : first.key.mod + ":" + first.key.name;
                return RecipeExport.ExportCommand
                    .recipeSortName(index.index.stacks.get(first.key), fluid, registryName);
            },
            slot -> slot.ore == null && slot.values.size() == 1 && slot.chance == PositionedStack.CHANCE_FULL
                ? slot.values.get(0).key
                : null,
            slot -> slot.values.get(0).amount,
            (slot, quantity) -> {
                Value first = slot.values.get(0);
                Value merged = new Value(first.fluid, first.key, quantity, first.label, first.crystal);
                return new Slot(slot.role, Collections.singletonList(merged), slot.chance, slot.position, null);
            });
        for (Slot slot : ordered) {
            List<Value> options = new ArrayList<>();
            for (Value value : slot.values) if (value.fluid == fluid) options.add(value);
            Value first = options.get(0);
            String expression;
            if (inputs && slot.ore != null) {
                alternatives = true;
                expression = "new OreDictItemStack(" + quote(slot.ore)
                    + ", "
                    + RecipeExport.ExportCommand.recipeItemCount(first.amount)
                    + ")";
            } else if (inputs && options.size() > 1) {
                alternatives = true;
                String list = String.join(", ", recipeValues(options, index));
                expression = fluid ? "new SubstituteFluidStack(" + list + ")" : "new ItemStack[] { " + list + " }";
            } else {
                expression = expression(first, first.amount, index);
            }
            values.add(expression);
            chances.add(Integer.toString(slot.chance));
        }
        if (values.isEmpty()) return;
        // GT 的 Unsafe 重载只接受 ItemStack；有替代品或矿辞键时使用 Object[]，把结晶放在同一组输入中。
        if (inputs && !fluid && !alternatives) operation = "itemInputsUnsafe";
        builder.append("            .")
            .append(operation)
            .append('(');
        if (alternatives) builder.append("new Object[] {");
        builder.append("\n                ")
            .append(String.join(",\n                ", values));
        builder.append(alternatives ? "\n            })\n" : "\n            )\n");
        if (chances.stream()
            .anyMatch(chance -> !chance.equals(Integer.toString(PositionedStack.CHANCE_FULL)))) {
            chain(builder, chanceMethod, String.join(", ", chances));
        }
    }

    /** GT 原始配方还提供耗时、EU/t、特殊槽、分类与元数据。 */
    private static void appendNativeFields(StringBuilder notes, StringBuilder builder, GTRecipe recipe,
        RecipeReferences index) {
        if (recipe.mEUt != -1) chain(builder, "eut", index.tier(recipe.mEUt));
        else notes.append("        // 原始 EU/t = -1，Builder 将它作为未设定值。\n");
        if (recipe.mDuration != -1)
            chain(builder, "duration", RecipeExport.ExportCommand.duration(recipe.mDuration, true));
        else notes.append("        // 原始耗时 = -1 tick，Builder 将它作为未设定值。\n");
        if (recipe.mSpecialValue != 0) chain(builder, "specialValue", Integer.toString(recipe.mSpecialValue));
        if (!recipe.mEnabled) chain(builder, "disabled", "");
        if (recipe.mHidden) chain(builder, "hidden", "");
        if (recipe.mFakeRecipe) chain(builder, "fake", "");
        if (!recipe.mCanBeBuffered) chain(builder, "noBuffer", "");
        if (recipe.mNeedsEmptyOutput) chain(builder, "needsEmptyOutput", "");
        if (recipe.isNBTSensitive) chain(builder, "nbtSensitive", "");
        if (recipe.getRecipeCategory() != null) {
            chain(
                builder,
                "recipeCategory",
                "RecipeCategory.ALL_RECIPE_CATEGORIES.get(" + quote(recipe.getRecipeCategory().unlocalizedName) + ")");
        }
        if (recipe.getNeiDesc() != null) {
            List<String> descriptions = new ArrayList<>();
            for (String description : recipe.getNeiDesc()) descriptions.add(quote(description));
            chain(builder, "setNEIDesc", String.join(", ", descriptions));
        }
        if (recipe.mSpecialItems != null) {
            String special = javaValue(recipe.mSpecialItems, index);
            if (special != null) chain(builder, "special", special);
            else notes.append("        // 特殊槽的原始数据依赖插件：")
                .append(comment(recipe.mSpecialItems))
                .append('\n');
        }
        if (recipe.getMetadataStorage() == null) return;
        for (Map.Entry<RecipeMetadataKey<?>, Object> entry : recipe.getMetadataStorage()
            .getEntries()) {
            String key = index.index.metadata.get(entry.getKey());
            String value = javaValue(entry.getValue(), index);
            if (key != null && value != null) chain(builder, "metadata", key + ", " + value);
            else notes.append("        // 需按插件 API 还原 metadata ")
                .append(comment(entry.getKey()))
                .append(" = ")
                .append(comment(entry.getValue()))
                .append('\n');
        }
    }

    private static void chain(StringBuilder builder, String method, String args) {
        builder.append("            .")
            .append(method)
            .append('(')
            .append(args)
            .append(")\n");
    }

    /** 结构稳定的 metadata 可直接还原，插件自定义对象在输出中保留文字描述。 */
    private static String javaValue(Object source, RecipeReferences index) {
        if (source == null) return "null";
        if (source instanceof String) return quote((String) source);
        if (source instanceof Integer || source instanceof Boolean) return source.toString();
        if (source instanceof Long) return source + "L";
        if (source instanceof ItemStack || source instanceof FluidStack) {
            Value value = source instanceof ItemStack ? Value.item((ItemStack) source, false)
                : Value.fluid((FluidStack) source, false);
            return value == null ? "null" : expression(value, value.amount, index);
        }
        if (source instanceof ItemStack[]) {
            List<String> values = new ArrayList<>();
            for (ItemStack stack : (ItemStack[]) source) values.add(javaValue(stack, index));
            return "new ItemStack[] { " + String.join(", ", values) + " }";
        }
        if (source instanceof Enum<?>) {
            Enum<?> value = (Enum<?>) source;
            Class<?> type = value.getDeclaringClass();
            if (Modifier.isPublic(type.getModifiers())) return type.getCanonicalName() + "." + value.name();
        }
        return null;
    }

    private static List<String> recipeValues(List<Value> values, RecipeReferences index) {
        List<String> result = new ArrayList<>(values.size());
        for (Value value : values) result.add(expression(value, value.amount, index));
        return result;
    }

    /** 变量表达式总是构造副本；注册名回退使用两个技能中约定的获取 API。 */
    private static String expression(Value value, int amount, RecipeReferences index) {
        StackKey key = value.key;
        Field constant = index == null ? null : value.constant(index.index);
        String reference = constant == null ? null : index.stack(constant);
        if (reference == null && value.crystal != null) {
            // 类名冲突时仍保留明确的结晶常量，而不是退回 getModItem + NBT。
            reference = value.crystal.getDeclaringClass()
                .getName() + "." + value.crystal.getName();
        }
        if (reference != null) {
            if (value.fluid) {
                // 两个命令按同一个声明字段决定单位。流体常量由 copyAmount 自行复制并保留 NBT。
                return "GTUtility.copyAmount(" + RecipeExport.ExportCommand.indexedFluidAmount(amount, constant)
                    + ", "
                    + reference
                    + ")";
            }
            return RecipeExport.ExportCommand.recipeItemAmount(reference + ".copy()", amount);
        }
        if (value.fluid) {
            String base = "FluidRegistry.getFluidStack(" + quote(key.name) + ", " + amount + ")";
            return attachTag(base, key.tag, true);
        }
        String mod = modNames.get(key.mod);
        // 文件头静态导入 Mods 常量，模板字段可直接使用 GregTech.ID 等短引用。
        String modArgument = mod == null ? quote(key.mod) : mod + ".ID";
        // 手持机器导出的类已有 Mods 导入，跨导出器复用时采用同一引用方式。
        if (mod != null && index != null && index.stackReference != null) modArgument = "Mods." + modArgument;
        boolean resize = amount < 0 || amount > 64;
        String item = "getModItem(" + modArgument
            + ", "
            + quote(key.name)
            + ", "
            + (resize ? 1 : amount)
            + "L"
            + (key.meta == 0 ? "" : ", " + key.meta)
            + ")";
        item = attachTag(item, key.tag, false);
        return resize ? RecipeExport.ExportCommand.recipeItemAmount(item, amount) : item;
    }

    /** 将完整 SNBT 作为获取堆栈时的文本参数，物品和流体分别使用对应的 ItemUtils 方法。 */
    private static String attachTag(String expression, NBTTagCompound tag, boolean fluid) {
        if (tag == null) return expression;
        String snbt = quoteSnbt(SnbtCodec.format(tag));
        return fluid ? "ItemUtils.getFluidStack(" + expression + ", " + snbt + ")"
            : "ItemUtils.getItemStack(" + expression + ", " + snbt + ", null)";
    }

    /** 字符串很长时在运行时拼接，避免 javac 将全部 SNBT 折叠成超限的单个常量。 */
    private static String quoteSnbt(String snbt) {
        int chunkSize = 12_000;
        if (snbt.length() <= chunkSize) return quote(snbt);
        List<String> chunks = new ArrayList<>();
        for (int start = 0; start < snbt.length(); start += chunkSize) {
            chunks.add(quote(snbt.substring(start, Math.min(snbt.length(), start + chunkSize))));
        }
        return "String.join(\"\", " + String.join(", ", chunks) + ")";
    }

    /** 单个配方文件收集常量导入、TierEU 档位和目标表，供流式正文写完后生成方法头。 */
    private static final class RecipeReferences {

        private final EnumIndex index;
        private final Function<Field, String> stackReference;
        private final String targetName;
        private final Map<String, String> stackImports = new TreeMap<>();
        private final Set<String> tierImports = new TreeSet<>();
        private final Map<String, String> mapVariables = new LinkedHashMap<>();
        private final Set<String> reservedTypes = new HashSet<>(
            Arrays.asList(
                "ItemStack",
                "FluidStack",
                "FluidRegistry",
                "ItemUtils",
                "Mods",
                "GTValues",
                "OreDictItemStack",
                "SubstituteFluidStack",
                "RecipeCategory",
                "RecipeMap",
                "GTRecipeConstants",
                "GTUtility",
                "Object",
                "String",
                "EnumList"));

        private final Names mapNames = new Names(reservedTypes);

        private RecipeReferences(EnumIndex index, String page) {
            this(index, page, null);
        }

        private RecipeReferences(EnumIndex index, String page, Function<Field, String> stackReference) {
            this.index = index;
            this.stackReference = stackReference;
            // 延用页面命名规则清洗标题，再拼成 Java 方法和配方表局部变量使用的 UpperCamelCase。
            StringBuilder name = new StringBuilder();
            for (String word : identifier(page, "NeiPage").split("_")) {
                name.append(Character.toUpperCase(word.charAt(0)))
                    .append(word.substring(1));
            }
            targetName = name.append("Recipe")
                .toString();
            reservedTypes.add(exportClassName(page, true));
            reservedTypes.addAll(modConstantNames);
            // 首个可注册表的变量固定用方法名中的目标名称，所以先占用该名称，供可能同名的常量避让。
            reservedTypes.add(targetName);
        }

        private String stack(Field field) {
            if (stackReference != null) return stackReference.apply(field);
            Class<?> type = field.getDeclaringClass();
            String owner = type.getName();
            String simpleName = type.getSimpleName();
            if (!reservedTypes.contains(simpleName)) {
                String previousOwner = stackImports.putIfAbsent(simpleName, owner);
                if (previousOwner == null || previousOwner.equals(owner)) {
                    mapNames.reserve(simpleName);
                    return simpleName + "." + field.getName();
                }
            }
            // 流体使用全限定名以保留其单位；同名物品类仍使用原有的注册名与 NBT 回退。
            return field.getType() == FluidStack.class ? owner + "." + field.getName() : null;
        }

        private String mapVariable(String map) {
            return mapVariables.computeIfAbsent(map, ignored -> {
                if (mapVariables.isEmpty()) return targetName;
                String name = mapNames.claim(targetName);
                reservedTypes.add(name);
                return name;
            });
        }

        private String tier(int eut) {
            String value = RecipeExport.ExportCommand.eut(eut, true);
            if (value.startsWith("RECIPE_")) tierImports.add(value);
            return value;
        }
    }

    /** 延迟扫描当前 Mod 的编译目录或安装 JAR，结果整个客户端进程只构建一次。 */
    // 页面导出在后台线程，手持机器导出在客户端线程；首次构建索引只允许一个调用者执行。
    private static synchronized EnumIndex getEnumIndex() {
        if (enumIndex == null) enumIndex = new EnumIndex();
        return enumIndex;
    }

    private static final class EnumIndex {

        private final Map<StackKey, Field> stacks = new HashMap<>();
        private final Map<RecipeMetadataKey<?>, String> metadata = new HashMap<>();
        private int problemCount;

        private EnumIndex() {
            // 排序使注册身份相同的多个常量每次选到同一个全限定引用。
            Set<String> classes = new TreeSet<>();
            try {
                URL location = ExportTool.class.getProtectionDomain()
                    .getCodeSource()
                    .getLocation();
                if ("jar".equals(location.getProtocol())) {
                    JarURLConnection connection = (JarURLConnection) location.openConnection();
                    connection.setUseCaches(false);
                    try (JarFile jar = connection.getJarFile()) {
                        jar.stream()
                            .forEach(entry -> addClass(classes, entry.getName()));
                    }
                } else {
                    Path source = Paths.get(location.toURI());
                    // LaunchWrapper 在展开的开发目录中可能把 CodeSource 指向具体的 .class 文件。
                    Path classFile = Paths.get("Tools", "ExportTool.class");
                    Path classesDirectory = source.endsWith(classFile) ? source.getParent()
                        .getParent() : source;
                    if (Files.isDirectory(classesDirectory)) {
                        Path root = classesDirectory.resolve("EnumList");
                        try (Stream<Path> files = Files.walk(root)) {
                            files.filter(Files::isRegularFile)
                                .forEach(
                                    path -> {
                                        addClass(
                                            classes,
                                            classesDirectory.relativize(path)
                                                .toString()
                                                .replace('\\', '/'));
                                    });
                        }
                    } else {
                        try (JarFile jar = new JarFile(source.toFile())) {
                            jar.stream()
                                .forEach(entry -> addClass(classes, entry.getName()));
                        }
                    }
                }
            } catch (Exception | LinkageError error) {
                problemCount++;
                MyMod.LOG.warn("Could not discover EnumList for NEI export", error);
            }
            for (String name : classes) {
                try {
                    addFields(Class.forName(name, false, ExportTool.class.getClassLoader()));
                } catch (Exception | LinkageError error) {
                    problemCount++;
                    MyMod.LOG.debug("Could not index EnumList class {}", name, error);
                }
            }
            try {
                for (Field field : GTRecipeConstants.class.getFields()) {
                    if (Modifier.isStatic(field.getModifiers())
                        && RecipeMetadataKey.class.isAssignableFrom(field.getType())) {
                        RecipeMetadataKey<?> key = (RecipeMetadataKey<?>) field.get(null);
                        if (key != null) metadata.put(key, "GTRecipeConstants." + field.getName());
                    }
                }
            } catch (ReflectiveOperationException | RuntimeException | LinkageError error) {
                MyMod.LOG.warn("Could not read GT recipe metadata keys", error);
            }
        }

        private static void addClass(Set<String> classes, String entry) {
            if (entry.startsWith("EnumList/") && entry.endsWith(".class") && !entry.contains("$")) {
                classes.add(
                    entry.substring(0, entry.length() - ".class".length())
                        .replace('/', '.'));
            }
        }

        private void addFields(Class<?> type) throws IllegalAccessException {
            if (!Modifier.isPublic(type.getModifiers())) return;
            Field[] fields = type.getDeclaredFields();
            Arrays.sort(fields, Comparator.comparing(Field::getName));
            for (Field field : fields) {
                int modifiers = field.getModifiers();
                if (!Modifier.isPublic(modifiers) || !Modifier.isStatic(modifiers)) continue;
                Value value;
                if (field.getType() == ItemStack.class) value = Value.item((ItemStack) field.get(null), false);
                else if (field.getType() == FluidStack.class) value = Value.fluid((FluidStack) field.get(null), false);
                else continue;
                if (value != null) stacks.putIfAbsent(value.key, field);
            }
        }
    }

    /** 命令参数可用 Unicode 标识符；游戏启动器的类加载器可能看不到 javax.lang.model。 */
    static boolean isJavaIdentifier(String value) {
        return !value.isEmpty() && Character.isJavaIdentifierStart(value.codePointAt(0))
            && value.codePoints()
                .skip(1)
                .allMatch(Character::isJavaIdentifierPart)
            && !reservedIdentifiers.contains(value);
    }

    /** 输出按技能约定的命名；诸如 1,4-Butanediol 的前导数字移到字段名尾部。 */
    private static String identifier(String label, String fallback) {
        return asciiIdentifier(clean(label).replaceAll("(?<=[A-Za-z])['’](?=[sS]\\b)", ""), fallback);
    }

    /** 合并连续分隔符，保留单词大小写，并把连续的前导数字词移至末尾。 */
    private static String asciiIdentifier(String label, String fallback) {
        String safe = label.replaceAll("[^A-Za-z0-9]+", "_")
            .replaceAll("^_+|_+$", "");
        if (safe.isEmpty()) return fallback;
        String[] words = safe.split("_");
        int firstLetter = 0;
        while (firstLetter < words.length && Character.isDigit(words[firstLetter].charAt(0))) firstLetter++;
        if (firstLetter == words.length) return fallback + "_" + safe;
        if (firstLetter != 0) {
            safe = String.join("_", Arrays.copyOfRange(words, firstLetter, words.length)) + "_"
                + String.join("_", Arrays.copyOfRange(words, 0, firstLetter));
        }
        return reservedIdentifiers.contains(safe) ? fallback + "_" + safe : safe;
    }

    /** 记录上次使用的后缀，重复名称很多时仍可顺序分配。 */
    private static final class Names {

        private final Set<String> used = new HashSet<>();
        private final Map<String, Integer> nextSuffix = new HashMap<>();
        private final Set<String> reserved;

        private Names() {
            this(Collections.emptySet());
        }

        private Names(Set<String> reserved) {
            // 物品字段和嵌套类须避开静态导入的 Mod 常量，例如 GregTech。
            this.reserved = reserved;
        }

        private void reserve(String name) {
            used.add(name);
        }

        private String claim(String base) {
            if (!reserved.contains(base) && used.add(base)) return base;
            int suffix = nextSuffix.getOrDefault(base, 2);
            String candidate;
            do {
                candidate = base + "_" + suffix++;
            } while (reserved.contains(candidate) || !used.add(candidate));
            nextSuffix.put(base, suffix);
            return candidate;
        }
    }

    private static String clean(String value) {
        return value == null ? ""
            : EnumChatFormatting.getTextWithoutFormattingCodes(value)
                .trim();
    }

    private static String comment(Object value) {
        // Java 会在分析注释前解读 Unicode 转义，先处理反斜线及所有换行符。
        return value == null ? ""
            : clean(value.toString()).replace('\\', '/')
                .replaceAll("[\\r\\n\\p{Zl}\\p{Zp}]", " ");
    }

    private static String quote(String value) {
        if (value == null) return "null";
        StringBuilder result = new StringBuilder("\"");
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            switch (c) {
                case '\\':
                    result.append("\\\\");
                    break;
                case '"':
                    result.append("\\\"");
                    break;
                case '\r':
                    result.append("\\r");
                    break;
                case '\n':
                    result.append("\\n");
                    break;
                case '\t':
                    result.append("\\t");
                    break;
                default:
                    if (c < 32 || c == 127) result.append('\\')
                        .append(String.format(Locale.ROOT, "%03o", (int) c));
                    // 只写入 ASCII 转义，允许 SNBT 分片保留任意 UTF-16 代码单元。
                    else if (Character.isSurrogate(c)) result.append(String.format(Locale.ROOT, "\\u%04x", (int) c));
                    else result.append(c);
            }
        }
        return result.append('"')
            .toString();
    }

    private static String exportClassName(String page, boolean recipes) {
        return identifier(page, "NeiPage") + (recipes ? recipeCommand : dataCommand);
    }

    private static void writeHeader(BufferedWriter writer, String page, RecipeReferences references)
        throws IOException {
        writer.write("// NEI 页面：" + comment(page) + "\n");
        writer.write(
            "import static gregtech.api.enums.Mods.*;\n"
                + "import static gregtech.api.util.GTModHandler.getModItem;\n");
        if (references != null) {
            for (String tier : references.tierImports) {
                writer.write("import static gregtech.api.enums.TierEU." + tier + ";\n");
            }
            writer.write(
                "import static gregtech.api.util.GTRecipeBuilder.SECONDS;\n"
                    + "import static util.Utils.setStackSize;\n");
        }
        writer.write(
            "\nimport net.minecraft.item.ItemStack;\n" + "import net.minecraftforge.fluids.FluidRegistry;\n"
                + "import net.minecraftforge.fluids.FluidStack;\n"
                + "import util.ItemUtils;\n");
        if (references != null) {
            writer.write(
                "import gregtech.api.enums.GTValues;\n" + "import gregtech.api.objects.OreDictItemStack;\n"
                    + "import gregtech.api.objects.SubstituteFluidStack;\n"
                    + "import gregtech.api.recipe.RecipeCategory;\n"
                    + "import gregtech.api.recipe.RecipeMap;\n"
                    + "import gregtech.api.util.GTRecipeConstants;\n"
                    + "import gregtech.api.util.GTUtility;\n");
            for (String owner : references.stackImports.values()) writer.write("import " + owner + ";\n");
        }
        writer.write("\npublic final class " + exportClassName(page, references != null) + " {\n");
        if (references != null) {
            writer.write("    public static void add" + references.targetName + "() {\n");
            // 先绑定所有表，再执行任何注册。原注册名不一定是合法 Java 标识符，作为字符串保留。
            for (Map.Entry<String, String> binding : references.mapVariables.entrySet()) {
                String map = quote(binding.getKey());
                writer.write(
                    "        RecipeMap<?> " + binding.getValue()
                        + " = java.util.Objects.requireNonNull(RecipeMap.ALL_RECIPE_MAPS.get("
                        + map
                        + "), "
                        + quote("Unknown recipe map: " + binding.getKey())
                        + ");\n");
            }
        }
    }
}
