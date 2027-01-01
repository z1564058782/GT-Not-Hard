package Tools;

import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.JarURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.IntUnaryOperator;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.jar.JarFile;
import java.util.stream.Stream;

import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;

import org.apache.logging.log4j.Logger;

import com.mofoga.gtnothard.MyMod;

import codechicken.nei.recipe.GuiCraftingRecipe;
import codechicken.nei.recipe.GuiUsageRecipe;
import codechicken.nei.recipe.IRecipeHandler;
import codechicken.nei.recipe.IUsageHandler;
import codechicken.nei.recipe.RecipeCatalysts;
import codechicken.nei.recipe.TemplateRecipeHandler;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.common.registry.GameRegistry.UniqueIdentifier;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtech.api.enums.Mods;
import gregtech.api.enums.TierEU;
import gregtech.api.util.GTRecipe;
import gregtech.nei.GTNEIDefaultHandler;

/**
 * GTNH 2.9.0 / Minecraft 1.7.10 客户端配方导出器。
 *
 * <p>
 * 由 GT Not Hard 的客户端生命周期注册，复用 MyMod 的日志。
 * 不要向服务端命令处理器注册；NEI 的配方处理器及 catalyst 表只存在于客户端。
 *
 * <p>
 * 手持机器执行 /ExportRecipe 或 /ExportRecipeEnum [目标配方表变量名]。
 * 后者优先引用 EnumList 中已有的物品和流体变量，并把配方集中在 {@code add<配方表名>()} 中。
 * 默认使用机器显示名称加 Recipe，如 AssemblyLineRecipe。
 * 输出位于客户端游戏目录的
 * recipe-exports/机器名_随机后缀/Recipes/Exported/ExportedRecipes.java，另附 report.txt。
 * 将生成的 Recipes 目录加入 Mod 源码，在正常配方注册阶段调用
 * Recipes.Exported.ExportedRecipes.register(你的普通RecipeMap)。
 * Assembly Line 的默认导出另提供 loadRecipes()，直接写入 ChaosRecipeMap.AssemblyLineNormalRecipe。
 *
 * <p>
 * 导出机器作为 NEI catalyst 所关联的 GTRecipe 配方。枚举指令也从关联的通用页面提取带神秘要素的草稿。
 * 保留 NEI 的分类、隐藏状态和手持机器电压筛选；炉温、重力、研究等条件不写入生成代码。
 * Assembly Line 的 fake 展示配方也会导出，特殊槽的研究闪存不会作为原料。
 * 不支持的非 GT NEI 页面和失败条目会明确记录，避免把不完整导出报告为成功。
 */
@SideOnly(Side.CLIENT)
public final class RecipeExport {

    private RecipeExport() {}

    public static void registerCommand() {
        ExportCommand.register();
    }

    @SideOnly(Side.CLIENT)
    public static final class ExportCommand extends CommandBase {

        private static final Logger LOG = MyMod.LOG;
        private static final int RECIPES_PER_BATCH = 32;
        private static boolean registered;
        private final boolean useEnums;

        public ExportCommand() {
            this(false);
        }

        public ExportCommand(boolean useEnums) {
            this.useEnums = useEnums;
        }

        /** 也可从已有的 ClientProxy.init 中调用；重复调用不会重复注册。 */
        public static void register() {
            if (!registered) {
                ClientCommandHandler.instance.registerCommand(new ExportCommand());
                ClientCommandHandler.instance.registerCommand(new ExportCommand(true));
                registered = true;
            }
        }

        @Override
        public String getCommandName() {
            return useEnums ? "ExportRecipeEnum" : "ExportRecipe";
        }

        @Override
        public List<String> getCommandAliases() {
            return Collections.singletonList(useEnums ? "exportrecipeenum" : "exportrecipe");
        }

        @Override
        public String getCommandUsage(ICommandSender sender) {
            return "/" + getCommandName() + " [目标配方表变量名]";
        }

        @Override
        public int getRequiredPermissionLevel() {
            return 0;
        }

        @Override
        public boolean canCommandSenderUseCommand(ICommandSender sender) {
            return sender instanceof EntityPlayer;
        }

        @Override
        public void processCommand(ICommandSender sender, String[] args) {
            if (args.length > 1 || (args.length == 1 && !validIdentifier(args[0]))) {
                throw new WrongUsageException(getCommandUsage(sender));
            }
            if (!(sender instanceof EntityPlayer)) {
                message(sender, "请在游戏客户端手持机器执行此命令。", true);
                return;
            }
            ItemStack held = ((EntityPlayer) sender).getHeldItem();
            if (held == null || held.getItem() == null) {
                message(sender, "请先将需要导出配方的机器拿在主手。", true);
                return;
            }

            try {
                String target = args.length == 1 ? args[0] : machineRecipeName(held.getDisplayName());
                EnumIndex enums = useEnums ? EnumIndex.load(target) : null;
                ExportData data = collect(held.copy(), enums);
                if (data.matchedHandlers == 0) {
                    message(sender, "NEI 没有将此物品登记为机器配方页的 catalyst，请确认已进入世界且 NEI 已加载。", true);
                    return;
                }
                Path root = Minecraft.getMinecraft().mcDataDir.toPath()
                    .resolve("recipe-exports");
                Files.createDirectories(root);
                String name = safeFileName(held.getDisplayName());
                String time = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
                Path directory = Files.createTempDirectory(root, name + "_" + time + "_");
                Path sourceDirectory = directory.resolve("Recipes")
                    .resolve("Exported");
                Files.createDirectories(sourceDirectory);
                writeSource(sourceDirectory.resolve("ExportedRecipes.java"), held, target, data);
                writeReport(directory.resolve("report.txt"), held, data);
                boolean incomplete = !data.problems.isEmpty();
                boolean emptyEnums = enums != null && enums.items.isEmpty() && enums.fluids.isEmpty();
                message(
                    sender,
                    "已导出 " + data.recipes.size()
                        + " 条配方（"
                        + data.matchedHandlers
                        + " 个 NEI 页面）"
                        + (incomplete ? "；存在未导出内容，详见 report.txt。" : "。"),
                    incomplete || emptyEnums);
                if (!data.aspectDrafts.isEmpty()) {
                    message(sender, "另写入 " + data.aspectDrafts.size() + " 条要素配方草稿，详见 report.txt。", false);
                }
                if (enums != null) {
                    message(
                        sender,
                        "EnumList 索引：" + enums.items.size()
                            + " 个物品、"
                            + enums.fluids.size()
                            + " 个流体。"
                            + (emptyEnums ? "索引为空，本次未替换变量，请查看 report.txt。" : ""),
                        emptyEnums);
                }
                message(sender, "导出目录：" + directory.toAbsolutePath(), false);
            } catch (Exception e) {
                LOG.error("Recipe export failed", e);
                message(
                    sender,
                    "导出失败：" + e.getClass()
                        .getSimpleName() + "：" + e.getMessage() + "。详细信息见客户端日志。",
                    true);
            }
        }

        private static boolean validIdentifier(String value) {
            // 禁止用户变量名与生成器的局部变量、导入的类或辅助方法冲突。
            return ExportTool.isJavaIdentifier(value) && !value.matches("Batch[0-9]+")
                && !value.startsWith("RECIPE_")
                && !Arrays
                    .asList(
                        "targetMap",
                        "registeredMap",
                        "REGISTRATION_TARGET",
                        "builder",
                        "recipe",
                        "GTValues",
                        "Mods",
                        "SECONDS",
                        "FluidRegistry",
                        "ItemStack",
                        "FluidStack",
                        "SubstituteFluidStack",
                        "String",
                        "Collections",
                        "ExportedRecipes",
                        "EnumList",
                        "GTUtility",
                        "setStackSize",
                        "getModItem",
                        "withNBT")
                    .contains(value);
        }

        private static String machineRecipeName(String displayName) {
            String name = EnumChatFormatting.getTextWithoutFormattingCodes(displayName);
            StringBuilder result = new StringBuilder();
            boolean wordStart = true;
            for (int offset = 0; offset < name.length();) {
                int codePoint = name.codePointAt(offset);
                offset += Character.charCount(codePoint);
                if (Character.isLetterOrDigit(codePoint)) {
                    result.appendCodePoint(wordStart ? Character.toUpperCase(codePoint) : codePoint);
                    wordStart = false;
                } else {
                    wordStart = true;
                }
            }
            if (result.length() == 0 || !Character.isJavaIdentifierStart(result.codePointAt(0))) {
                result.insert(0, "Machine");
            }
            String target = result.append("Recipe")
                .toString();
            return validIdentifier(target) ? target : "Machine" + target;
        }

        private static void message(ICommandSender sender, String text, boolean warning) {
            sender.addChatMessage(
                new ChatComponentText(
                    (warning ? EnumChatFormatting.YELLOW : EnumChatFormatting.GREEN) + "[RecipeExport] " + text));
        }

        private static String safeFileName(String name) {
            String clean = EnumChatFormatting.getTextWithoutFormattingCodes(name)
                .replaceAll("[^\\p{L}\\p{N}_-]", "_");
            return clean.isEmpty() ? "machine" : clean.substring(0, Math.min(48, clean.length()));
        }

        private static ExportData collect(ItemStack held, EnumIndex enums) {
            // NEI 同时维护普通和串行注册表；漏掉 serial* 会漏导部分配方页。
            Map<String, IRecipeHandler> handlers = new LinkedHashMap<>();
            addHandlers(handlers, GuiUsageRecipe.usagehandlers);
            addHandlers(handlers, GuiUsageRecipe.serialUsageHandlers);
            addHandlers(handlers, GuiCraftingRecipe.craftinghandlers);
            addHandlers(handlers, GuiCraftingRecipe.serialCraftingHandlers);
            ExportData data = new ExportData(enums);
            Set<GTRecipe> seen = Collections.newSetFromMap(new IdentityHashMap<GTRecipe, Boolean>());
            for (IRecipeHandler source : handlers.values()) {
                try {
                    if (!RecipeCatalysts.containsCatalyst(source, held)) continue;
                    data.matchedHandlers++;
                    if (!(source instanceof GTNEIDefaultHandler)) {
                        if (enums != null) {
                            int drafts = ExportTool
                                .collectAspectDrafts(source, enums::reference, data.aspectDrafts, data.problems);
                            if (drafts > 0) {
                                data.pages.add(
                                    source.getRecipeName() + " [" + source.getHandlerId() + "]：" + drafts + " 条要素配方草稿");
                                continue;
                            }
                        }
                        data.problems.add(
                            "不支持的非 GT 配方页：" + source.getRecipeName()
                                + " ["
                                + source.getHandlerId()
                                + "]；NEI 通用接口不提供真实 EU/t、耗时与原料数量。");
                        continue;
                    }
                    GTNEIDefaultHandler gtSource = (GTNEIDefaultHandler) source;
                    // 与在 NEI 点击该机器一致：保留电压筛选，并涵盖关联的每个模式/分类。
                    IUsageHandler loaded = gtSource.getUsageAndCatalystHandler("item", held.copy());
                    if (!(loaded instanceof GTNEIDefaultHandler)) {
                        throw new IllegalStateException("GT 配方页返回了无法读取的 handler");
                    }
                    GTNEIDefaultHandler handler = (GTNEIDefaultHandler) loaded;
                    String mapName = handler.getRecipeMap().unlocalizedName;
                    data.assemblyLine |= "gt.recipe.fakeAssemblylineProcess".equals(mapName);
                    data.pages.add(handler.getRecipeName() + " [" + mapName + "]：" + handler.numRecipes() + " 条");
                    for (TemplateRecipeHandler.CachedRecipe cached : handler.arecipes) {
                        if (!(cached instanceof GTNEIDefaultHandler.CachedDefaultRecipe)) {
                            data.problems.add("无法读取的缓存配方：" + source.getHandlerId());
                            continue;
                        }
                        GTRecipe recipe = ((GTNEIDefaultHandler.CachedDefaultRecipe) cached).mRecipe;
                        // 不按 mFakeRecipe/mEnabled 过滤：NEI 会显示 Assembly Line 等 fake 配方。
                        if (recipe == null || recipe.mHidden || !seen.add(recipe)) continue;
                        try {
                            data.recipes.add(formatRecipe(recipe, handler.getRecipeName(), mapName, enums));
                        } catch (Exception e) {
                            data.problems.add("配方导出失败：" + mapName + " / " + outputName(recipe) + " / " + e);
                            LOG.warn("Could not export recipe from " + mapName, e);
                        }
                    }
                } catch (Exception | LinkageError e) {
                    data.problems.add("配方页读取失败：" + source.getHandlerId() + " / " + e);
                    LOG.warn("Could not read NEI handler " + source.getHandlerId(), e);
                }
            }
            return data;
        }

        private static void addHandlers(Map<String, IRecipeHandler> result, List<? extends IRecipeHandler> handlers) {
            for (IRecipeHandler handler : new ArrayList<IRecipeHandler>(handlers)) {
                // GT 的多个配方页共享 Java handler 类名；用 NEI 的 overlay/catalyst ID 区分页面。
                result.putIfAbsent(RecipeCatalysts.getRecipeID(handler), handler);
            }
        }

        private static String formatRecipe(GTRecipe recipe, String page, String mapName, EnumIndex enums)
            throws IOException {
            if (recipe.mDuration == -1 || recipe.mEUt == -1) {
                throw new IllegalArgumentException("该展示配方的耗时或 EU/t 为 -1，GTRecipeBuilder 无法还原");
            }
            StringBuilder code = new StringBuilder();
            code.append("// ")
                .append(comment(outputName(recipe)))
                .append('\n');
            code.append("// NEI: ")
                .append(comment(page))
                .append(" [")
                .append(comment(mapName))
                .append("]\n");
            code.append("GTValues.RA.stdBuilder()\n");
            GTRecipe.GTRecipe_WithAlt extended = recipe instanceof GTRecipe.GTRecipe_WithAlt
                ? (GTRecipe.GTRecipe_WithAlt) recipe
                : null;
            appendItemSlots(
                code,
                recipeSlots(
                    recipe.mInputs,
                    extended == null ? null : extended.mOreDictAlt,
                    extended == null ? null : extended.mOreDictIds,
                    recipe::getInputChance),
                enums,
                true);
            appendFluidSlots(
                code,
                recipeSlots(recipe.mFluidInputs, recipe.mAltFluidInputs, null, recipe::getFluidInputChance),
                enums,
                true);
            appendItemSlots(code, recipeSlots(recipe.mOutputs, null, null, recipe::getOutputChance), enums, false);
            appendFluidSlots(
                code,
                recipeSlots(recipe.mFluidOutputs, null, null, recipe::getFluidOutputChance),
                enums,
                false);
            if (recipe.isNBTSensitive) code.append("    .nbtSensitive()\n");
            boolean enumFormat = enums != null;
            code.append("    .eut(")
                .append(eut(recipe.mEUt, enumFormat))
                .append(")\n");
            code.append("    .duration(")
                .append(duration(recipe.mDuration, enumFormat))
                .append(")\n");
            // 特殊槽、mSpecialValue、research/heat/gravity 等 metadata 均不序列化。
            code.append("    .addTo(");
            return code.toString();
        }

        /** 一个 Builder 参数对应一个槽位，保留同槽替代品的首选顺序和整槽概率。 */
        private static final class RecipeSlot<T> {

            private final List<T> choices;
            private final int chance;
            private final boolean oreDictionary;

            private RecipeSlot(List<T> choices, int chance, boolean oreDictionary) {
                this.choices = choices;
                this.chance = chance;
                this.oreDictionary = oreDictionary;
            }

            private T first() {
                return choices.get(0);
            }

            private boolean hasAlternatives() {
                return choices.size() > 1;
            }

            private boolean isFixed() {
                return !hasAlternatives() && chance == 10000 && !oreDictionary;
            }
        }

        private static <T> List<RecipeSlot<T>> recipeSlots(T[] stacks, T[][] alternatives, int[] oreIds,
            IntUnaryOperator chance) {
            List<RecipeSlot<T>> slots = new ArrayList<>();
            for (int i = 0; i < stacks.length; i++) {
                List<T> choices = new ArrayList<>();
                if (alternatives != null && i < alternatives.length && alternatives[i] != null) {
                    for (T alternative : alternatives[i]) if (alternative != null) choices.add(alternative);
                }
                if (choices.isEmpty() && stacks[i] != null) choices.add(stacks[i]);
                if (choices.isEmpty()) continue;
                boolean oreDictionary = oreIds != null && i < oreIds.length && oreIds[i] >= 0;
                slots.add(new RecipeSlot<>(choices, chance.applyAsInt(i), oreDictionary));
            }
            return slots;
        }

        private static void appendItemSlots(StringBuilder code, List<RecipeSlot<ItemStack>> slots, EnumIndex enums,
            boolean inputs) throws IOException {
            Map<StackKey, Field> crystals = new LinkedHashMap<>();
            if (enums != null) {
                if (inputs) crystallizeAspects(code, slots, crystals);
                slots = sortAndMergeSlots(slots, RecipeSlot::hasAlternatives, slot -> {
                    StackKey key = itemKey(slot.first());
                    if (key == null) return slot.first()
                        .getUnlocalizedName();
                    return recipeSortName(crystals.getOrDefault(key, enums.items.get(key)), false, key.name);
                },
                    slot -> slot.isFixed() ? itemKey(slot.first()) : null,
                    slot -> slot.first().stackSize,
                    (slot, amount) -> {
                        ItemStack copy = slot.first()
                            .copy();
                        copy.stackSize = amount;
                        return new RecipeSlot<>(Collections.singletonList(copy), slot.chance, false);
                    });
            }
            List<String> values = new ArrayList<>();
            List<Integer> chances = new ArrayList<>();
            boolean alternatives = false;
            boolean large = false;
            for (RecipeSlot<ItemStack> slot : slots) {
                List<String> choices = new ArrayList<>();
                for (ItemStack stack : slot.choices) {
                    choices.add(item(stack, enums, crystals));
                    large |= stack.stackSize > 64;
                }
                boolean multiple = slot.hasAlternatives();
                alternatives |= multiple;
                values.add(multiple ? "new ItemStack[] { " + String.join(", ", choices) + " }" : choices.get(0));
                chances.add(slot.chance);
            }
            // 有轮播替代品时必须使用 Object[] 重载，即使同一配方也包含结晶。
            String method = inputs
                ? ((large || !crystals.isEmpty()) && !alternatives ? "itemInputsUnsafe" : "itemInputs")
                : "itemOutputs";
            appendInputs(code, method, values, alternatives);
            appendChances(code, inputs ? "inputChances" : "outputChances", chances);
        }

        /** 转换原生 GT 输入中的展示占位物。保留槽位的替代组和概率，排序及数量合并使用结晶身份。 */
        private static void crystallizeAspects(StringBuilder code, List<RecipeSlot<ItemStack>> slots,
            Map<StackKey, Field> crystals) {
            for (int i = 0; i < slots.size(); i++) {
                RecipeSlot<ItemStack> slot = slots.get(i);
                List<ItemStack> choices = new ArrayList<>(slot.choices);
                boolean converted = false;
                for (int j = 0; j < choices.size(); j++) {
                    ItemStack display = choices.get(j);
                    UniqueIdentifier id = GameRegistry.findUniqueIdentifierFor(display.getItem());
                    if (id == null || !ThaumcraftAspectInputs.isDisplay(id.modId, id.name)) continue;
                    NBTTagCompound tag = display.getTagCompound();
                    int amount = ThaumcraftAspectInputs.amount(display);
                    ThaumcraftAspectInputs.Crystal crystal = ThaumcraftAspectInputs.find(tag);
                    if (crystal == null) {
                        code.append("    // 未找到对应的结晶要素：")
                            .append(comment(ThaumcraftAspectInputs.aspectName(tag)))
                            .append("（原始 meta：")
                            .append(amount)
                            .append("）\n");
                        continue;
                    }
                    ItemStack input = crystal.copyWithAmount(amount);
                    crystals.put(itemKey(input), crystal.field);
                    choices.set(j, input);
                    converted = true;
                }
                if (converted) slots.set(i, new RecipeSlot<>(choices, slot.chance, slot.oreDictionary));
            }
        }

        private static void appendFluidSlots(StringBuilder code, List<RecipeSlot<FluidStack>> slots, EnumIndex enums,
            boolean inputs) throws IOException {
            if (enums != null) {
                slots = sortAndMergeSlots(slots, RecipeSlot::hasAlternatives, slot -> {
                    StackKey key = fluidKey(slot.first());
                    return key == null ? "" : recipeSortName(enums.fluids.get(key), true, key.name);
                },
                    slot -> slot.isFixed() ? fluidKey(slot.first()) : null,
                    slot -> slot.first().amount,
                    (slot, amount) -> {
                        FluidStack copy = slot.first()
                            .copy();
                        copy.amount = amount;
                        return new RecipeSlot<>(Collections.singletonList(copy), slot.chance, false);
                    });
            }
            List<String> values = new ArrayList<>();
            List<Integer> chances = new ArrayList<>();
            boolean alternatives = false;
            for (RecipeSlot<FluidStack> slot : slots) {
                List<String> choices = new ArrayList<>();
                for (FluidStack stack : slot.choices) choices.add(fluid(stack, enums));
                boolean multiple = slot.hasAlternatives();
                alternatives |= multiple;
                // GT 的流体 Object[] 重载以 SubstituteFluidStack 表示同槽替代品。
                String joined = String.join(", ", choices);
                values.add(
                    !multiple ? choices.get(0)
                        : enums != null ? "new SubstituteFluidStack(" + joined + ")"
                            : "new FluidStack[] { " + joined + " }");
                chances.add(slot.chance);
            }
            appendInputs(code, inputs ? "fluidInputs" : "fluidOutputs", values, alternatives);
            appendChances(code, inputs ? "fluidInputChances" : "fluidOutputChances", chances);
        }

        /** 替代组排在前面，组内顺序保持原样。排序键与用于合并的完整注册身份相互独立。 */
        static <S, K> List<S> sortAndMergeSlots(List<S> slots, Predicate<S> grouped, Function<S, String> name,
            Function<S, K> mergeKey, ToIntFunction<S> amount, BiFunction<S, Integer, S> withAmount) {
            List<S> ordered = new ArrayList<>(slots);
            ordered.sort(
                Comparator.comparing((S slot) -> !grouped.test(slot))
                    .thenComparing(name, String.CASE_INSENSITIVE_ORDER));
            List<S> result = new ArrayList<>(ordered.size());
            Map<K, Integer> mergePositions = new LinkedHashMap<>();
            for (S slot : ordered) {
                int quantity = amount.applyAsInt(slot);
                // 零数量通常表示工具，负数有特殊语义。两者均不参与数量求和。
                K key = quantity > 0 ? mergeKey.apply(slot) : null;
                Integer position = key == null ? null : mergePositions.get(key);
                if (position != null) {
                    S first = result.get(position);
                    long total = (long) amount.applyAsInt(first) + quantity;
                    if (total <= Integer.MAX_VALUE) {
                        result.set(position, withAmount.apply(first, (int) total));
                        continue;
                    }
                    // ItemStack 和 FluidStack 的数量字段都是 int。超出上限时另留一槽，保住总量。
                }
                if (key != null) mergePositions.put(key, result.size());
                result.add(slot);
            }
            return result;
        }

        static String recipeSortName(Field constant, boolean fluid, String registryName) {
            // 类名优先把 GTItemList、PlateList 等归在一起，再比较字段。包名与数量不参与排序。
            if (constant != null) return constant.getDeclaringClass()
                .getSimpleName() + "."
                + constant.getName();
            // 回退表达式按获取调用名和完整注册名排序，排序不依赖当前语言或包装方法。
            String lookup = fluid ? "FluidRegistry.getFluidStack" : "getModItem";
            return lookup + "(" + registryName + ")";
        }

        private static void appendInputs(StringBuilder code, String method, List<String> values, boolean alternatives) {
            if (values.isEmpty()) return;
            code.append("    .")
                .append(method)
                .append('(');
            // Object[] 强制选择支持替代原料的重载；单个 ItemStack[] 不能直接当 varargs 传递。
            if (alternatives) code.append("new Object[] {");
            code.append('\n');
            for (int i = 0; i < values.size(); i++) {
                code.append("        ")
                    .append(values.get(i));
                if (i + 1 < values.size()) code.append(',');
                code.append('\n');
            }
            code.append(alternatives ? "    })\n" : "    )\n");
        }

        private static void appendChances(StringBuilder code, String method, List<Integer> chances) {
            if (chances.isEmpty() || chances.stream()
                .allMatch(chance -> chance == 10000)) return;
            code.append("    .")
                .append(method)
                .append('(');
            for (int i = 0; i < chances.size(); i++) {
                if (i > 0) code.append(", ");
                code.append(chances.get(i));
            }
            code.append(")\n");
        }

        private static StackKey itemKey(ItemStack stack) {
            if (stack == null || stack.getItem() == null) return null;
            UniqueIdentifier id = GameRegistry.findUniqueIdentifierFor(stack.getItem());
            // 读取原始 meta，与 ExportTool 一致，避免物品子类的显示 meta 掩盖真实差异。
            return id == null ? null
                : new StackKey(id.modId + ":" + id.name, Items.feather.getDamage(stack), stack.getTagCompound());
        }

        private static StackKey fluidKey(FluidStack stack) {
            String name = stack == null || stack.getFluid() == null ? null
                : FluidRegistry.getFluidName(stack.getFluid());
            return name == null ? null : new StackKey(name, 0, stack.tag);
        }

        /** 数量不参与匹配，NBT 必须完全一致，避免引用带有不同附加数据的共享变量。 */
        private static final class StackKey {

            private final String name;
            private final int meta;
            private final NBTTagCompound tag;

            private StackKey(String name, int meta, NBTTagCompound tag) {
                this.name = name;
                this.meta = meta;
                this.tag = tag == null ? null : (NBTTagCompound) tag.copy();
            }

            @Override
            public boolean equals(Object other) {
                if (!(other instanceof StackKey)) return false;
                StackKey key = (StackKey) other;
                return meta == key.meta && name.equals(key.name) && Objects.equals(tag, key.tag);
            }

            @Override
            public int hashCode() {
                return Objects.hash(name, meta, tag);
            }
        }

        private static final class EnumIndex {

            private final Map<StackKey, Field> items = new LinkedHashMap<>();
            private final Map<StackKey, Field> fluids = new LinkedHashMap<>();
            private final Map<String, Integer> simpleNames = new LinkedHashMap<>();
            private final Set<String> imports = new TreeSet<>();
            private final List<String> notes = new ArrayList<>();
            private final String target;

            private EnumIndex(String target) {
                this.target = target;
            }

            private static EnumIndex load(String target) {
                EnumIndex result = new EnumIndex(target);
                Set<String> classes = new TreeSet<>();
                try {
                    // 从本 Mod 的实际 JAR 或开发环境的 classes 目录发现类，无需部署源码。
                    URL source = RecipeExport.class.getProtectionDomain()
                        .getCodeSource()
                        .getLocation();
                    result.notes.add("EnumList 扫描来源：" + source.toExternalForm());
                    if ("jar".equals(source.getProtocol())) {
                        // LaunchWrapper 的 CodeSource 可能是 jar:file:...!/Tools/RecipeExport.class。
                        // 直接 Paths.get(jarURI) 会要求预先挂载 ZipFS，导致游戏内索引始终为空。
                        JarURLConnection connection = (JarURLConnection) source.openConnection();
                        connection.setUseCaches(false);
                        try (JarFile jar = connection.getJarFile()) {
                            jar.stream()
                                .forEach(entry -> addClass(classes, entry.getName()));
                        }
                    } else {
                        Path location = Paths.get(source.toURI());
                        if (Files.isDirectory(location)) {
                            try (Stream<Path> files = Files.walk(location.resolve("EnumList"))) {
                                files.filter(Files::isRegularFile)
                                    .forEach(
                                        file -> addClass(
                                            classes,
                                            location.relativize(file)
                                                .toString()
                                                .replace('\\', '/')));
                            }
                        } else {
                            try (JarFile jar = new JarFile(location.toFile())) {
                                jar.stream()
                                    .forEach(entry -> addClass(classes, entry.getName()));
                            }
                        }
                    }
                    for (String name : classes) {
                        result.simpleNames.merge(name.substring(name.lastIndexOf('.') + 1), 1, Integer::sum);
                    }
                } catch (Exception e) {
                    result.notes.add("无法扫描 EnumList，保留原获取方式：" + e);
                    LOG.warn("Could not scan EnumList", e);
                }
                for (String name : classes) {
                    try {
                        Class<?> type = Class.forName(name, false, RecipeExport.class.getClassLoader());
                        if (!Modifier.isPublic(type.getModifiers())) continue;
                        Field[] fields = type.getDeclaredFields();
                        Arrays.sort(
                            fields,
                            (a, b) -> a.getName()
                                .compareTo(b.getName()));
                        for (Field field : fields) {
                            if (!Modifier.isPublic(field.getModifiers()) || !Modifier.isStatic(field.getModifiers()))
                                continue;
                            if (field.getType() == ItemStack.class) {
                                StackKey key = itemKey((ItemStack) field.get(null));
                                if (key != null) result.items.putIfAbsent(key, field);
                            } else if (field.getType() == FluidStack.class) {
                                StackKey key = fluidKey((FluidStack) field.get(null));
                                if (key != null) result.fluids.putIfAbsent(key, field);
                            }
                        }
                    } catch (ReflectiveOperationException | LinkageError | RuntimeException e) {
                        // 缺少可选 Mod 或类初始化失败只影响变量替换，不阻止原配方导出。
                        result.notes.add("无法读取 " + name + "，未匹配项保留原获取方式：" + e);
                        LOG.warn("Could not index " + name, e);
                    }
                }
                return result;
            }

            private static void addClass(Set<String> classes, String entry) {
                if (entry.startsWith("EnumList/") && entry.endsWith(".class") && !entry.contains("$")) {
                    classes.add(
                        entry.substring(0, entry.length() - 6)
                            .replace('/', '.'));
                }
            }

            private String reference(Field field) {
                if (field == null) return null;
                Class<?> owner = field.getDeclaringClass();
                String name = owner.getSimpleName();
                if (name.equals(target) || !validIdentifier(name) || simpleNames.getOrDefault(name, 0) > 1) {
                    name = owner.getName();
                } else {
                    imports.add(owner.getName());
                }
                return name + "." + field.getName();
            }
        }

        private static String item(ItemStack stack, EnumIndex enums, Map<StackKey, Field> crystals) throws IOException {
            UniqueIdentifier id = GameRegistry.findUniqueIdentifierFor(stack.getItem());
            if (id == null) throw new IllegalArgumentException("物品没有注册名：" + stack.getUnlocalizedName());
            if (enums != null) {
                StackKey key = itemKey(stack);
                String reference = enums.reference(crystals.getOrDefault(key, enums.items.get(key)));
                if (reference != null) return recipeItemAmount(reference + ".copy()", stack.stackSize);
            }
            int meta = enums == null ? stack.getItemDamage() : Items.feather.getDamage(stack);
            String base = "getModItem(" + modId(id.modId) + ", " + quote(id.name) + ", 1L, " + meta + ")";
            String expression = enums == null ? "setStackSize(" + base + ", " + stack.stackSize + ")"
                : recipeItemAmount(base, stack.stackSize);
            return stack.hasTagCompound() ? withNBT(expression, stack.getTagCompound()) : expression;
        }

        private static String fluid(FluidStack stack, EnumIndex enums) throws IOException {
            if (stack.getFluid() == null) throw new IllegalArgumentException("未注册的流体");
            if (enums != null) {
                Field constant = enums.fluids.get(fluidKey(stack));
                if (constant != null) {
                    // 按注册名和 NBT 命中后，直接传入共享常量。copyAmount 会复制流体及其标签，
                    // 并把导出的配方数量写到副本上，保持 EnumList 常量的默认数量不变。
                    return "GTUtility.copyAmount(" + indexedFluidAmount(stack.amount, constant)
                        + ", "
                        + enums.reference(constant)
                        + ")";
                }
            }
            String expression = "setStackSize(FluidRegistry.getFluidStack(" + quote(
                stack.getFluid()
                    .getName())
                + ", 1), "
                + fluidAmount(stack.amount)
                + ")";
            return stack.tag == null ? expression : withNBT(expression, stack.tag);
        }

        private static String modId(String id) {
            for (Mods mod : Mods.values()) {
                if (id.equals(mod.ID)) return "Mods." + mod.name() + ".ID";
            }
            return quote(id);
        }

        private static String withNBT(String expression, NBTTagCompound tag) throws IOException {
            ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            CompressedStreamTools.writeCompressed(tag, bytes);
            String base64 = Base64.getEncoder()
                .encodeToString(bytes.toByteArray());
            List<String> chunks = new ArrayList<>();
            for (int i = 0; i < base64.length(); i += 16000) {
                chunks.add(quote(base64.substring(i, Math.min(i + 16000, base64.length()))));
            }
            // String.join 防止 javac 将超长 NBT 折叠成超过 65535 字节的常量。
            return "withNBT(" + expression + ", String.join(\"\", new String[] { " + String.join(", ", chunks) + " }))";
        }

        /** 两个配方导出命令共用 TierEU 档位格式。 */
        static String eut(int value, boolean roundUp) {
            // 0 表示配方不消耗电力，按导出示例保留。正数取不低于原值的最小 TierEU 档位。
            if (roundUp && value <= 0) return Integer.toString(value);
            long closest = Long.MAX_VALUE;
            String tier = null;
            for (Field field : TierEU.class.getFields()) {
                if (Modifier.isStatic(field.getModifiers()) && field.getName()
                    .startsWith("RECIPE_")) {
                    try {
                        long threshold = field.getLong(null);
                        if (threshold == value) return field.getName();
                        if (roundUp && threshold > value && threshold < closest) {
                            closest = threshold;
                            tier = field.getName();
                        }
                    } catch (IllegalAccessException e) {
                        throw new IllegalStateException(e);
                    }
                }
            }
            // 超过 RECIPE_MAX 时没有向上的档位，保留原值以免降低耗电。
            return tier == null ? Integer.toString(value) : tier;
        }

        /** 两个配方导出命令共用耗时表达式。 */
        static String duration(int ticks, boolean truncateToSeconds) {
            // 用 floorDiv 明确向下取整，少于一秒的正常配方会显示为 0 * SECONDS。
            if (truncateToSeconds) return Math.floorDiv(ticks, 20) + " * SECONDS";
            return ticks > 0 && ticks % 20 == 0 ? ticks / 20 + " * SECONDS" : Integer.toString(ticks);
        }

        private static String fluidAmount(int amount) {
            return amount > 0 && amount % 144 == 0 ? "144 * " + amount / 144 : Integer.toString(amount);
        }

        /** 物品超过 64 时按整组与散件显示，例如 65 为 64 + 1，128 为 64 * 2。 */
        static String recipeItemCount(int amount) {
            if (amount <= 64) return Integer.toString(amount);
            int groups = amount / 64;
            int remainder = amount % 64;
            String count = groups == 1 ? "64" : "64 * " + groups;
            return remainder == 0 ? count : count + " + " + remainder;
        }

        static String recipeItemAmount(String stack, int amount) {
            // setStackSize 对负数不设值。先将副本设为一份，再用 GT 乘法保留原始负数量。
            if (amount < 0) return "GTUtility.mul(" + amount + ", setStackSize(" + stack + ", 1))";
            return "setStackSize(" + stack + ", " + recipeItemCount(amount) + ")";
        }

        /** 两个配方导出命令根据同一个流体常量字段格式化毫桶数量。 */
        static String indexedFluidAmount(int amount, Field constant) {
            // 按常量的声明类和字段名选单位，避免是否使用全限定引用影响数量格式。
            int unit;
            switch (constant.getDeclaringClass()
                .getName()) {
                case "EnumList.EnumFluidList.PlasmaList":
                case "EnumList.EnumFluidList.MoltenList":
                    unit = 144;
                    break;
                case "EnumList.EnumFluidList.FluidList":
                    // Mutated_Living_Solder 虽然在 FluidList 中，仍以 144 mB 为一份。
                    unit = "Mutated_Living_Solder".equals(constant.getName()) ? 144 : 1000;
                    break;
                case "EnumList.EnumFluidList.GasList":
                    unit = 1000;
                    break;
                default:
                    return fluidAmount(amount);
            }
            // 不足一份或刚好一份时直接写原数量。一份带余数时直接写单位容量加余数。
            if (amount <= unit) return Integer.toString(amount);
            int portions = amount / unit;
            int remainder = amount % unit;
            if (portions == 1) return unit + " + " + remainder;

            // 只有超过 64 整份才分组，毫桶余数写在括号外。
            String count;
            if (portions > 64) {
                int groups = portions / 64;
                int extraPortions = portions % 64;
                // 只有一组时直接写 64，例如 65 份写成 (64 + 1)。
                String grouped = groups == 1 ? "64" : "64 * " + groups;
                // 组内余份和外层毫桶余数分别判断，任一为零时省略该加项。
                if (extraPortions != 0) grouped += " + " + extraPortions;
                count = "(" + grouped + ")";
            } else {
                count = Integer.toString(portions);
            }
            String amountExpression = unit + " * " + count;
            return remainder == 0 ? amountExpression : amountExpression + " + " + remainder;
        }

        private static String outputName(GTRecipe recipe) {
            List<String> names = new ArrayList<>();
            for (ItemStack output : recipe.mOutputs) {
                if (output != null) names.add(output.getDisplayName());
            }
            for (FluidStack output : recipe.mFluidOutputs) {
                if (output != null) names.add(output.getLocalizedName());
            }
            return names.isEmpty() ? "No output" : String.join(", ", names);
        }

        private static String comment(String value) {
            // Java 在词法分析前处理 Unicode 转义，因此注释中的反斜杠也必须移除。
            return value.replace('\\', '/')
                .replace('\r', ' ')
                .replace('\n', ' ')
                .replace('\u2028', ' ')
                .replace('\u2029', ' ');
        }

        private static String quote(String value) {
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
                    case '\n':
                        result.append("\\n");
                        break;
                    case '\r':
                        result.append("\\r");
                        break;
                    case '\t':
                        result.append("\\t");
                        break;
                    default:
                        if (c < 32 || c == 127) result.append(String.format("\\%03o", (int) c));
                        else result.append(c);
                }
            }
            return result.append('"')
                .toString();
        }

        private static void writeSource(Path file, ItemStack held, String target, ExportData data) throws IOException {
            boolean useAssemblyLineMap = data.assemblyLine && (target.equals(machineRecipeName(held.getDisplayName()))
                || "AssemblyLineNormalRecipe".equals(target));
            try (BufferedWriter out = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
                out.write("package Recipes.Exported;\n\n");
                if (useAssemblyLineMap) {
                    out.write("import static Recipes.ChaosRecipes.ChaosRecipeMap.AssemblyLineNormalRecipe;\n");
                }
                for (Field field : TierEU.class.getFields()) {
                    String name = field.getName();
                    if (Modifier.isStatic(field.getModifiers()) && name.startsWith("RECIPE_")
                        && data.recipes.stream()
                            .anyMatch(code -> code.contains(".eut(" + name + ")"))) {
                        out.write("import static gregtech.api.enums.TierEU." + name + ";\n");
                    }
                }
                out.write(
                    "import static util.Utils.setStackSize;\n"
                        + "import static gregtech.api.util.GTModHandler.getModItem;\n"
                        + "import static gregtech.api.util.GTRecipeBuilder.SECONDS;\n\n"
                        + "import java.io.ByteArrayInputStream;\nimport java.io.IOException;\n"
                        + "import java.util.Base64;\nimport java.util.Collections;\n"
                        + "import net.minecraft.item.ItemStack;\nimport net.minecraft.nbt.CompressedStreamTools;\n"
                        + "import net.minecraft.nbt.NBTTagCompound;\nimport net.minecraftforge.fluids.FluidRegistry;\n"
                        + "import net.minecraftforge.fluids.FluidStack;\nimport gregtech.api.enums.GTValues;\n"
                        + "import gregtech.api.enums.Mods;\nimport gregtech.api.interfaces.IRecipeMap;\n"
                        + "import gregtech.api.recipe.RecipeMap;\nimport gregtech.api.util.GTRecipe;\n");
                if (!data.aspectDrafts.isEmpty()) out.write("import util.ItemUtils;\n");
                if (data.enums != null) {
                    // copyAmount 写在生成的配方源码中，因此导入也要写入该文件。
                    out.write("import gregtech.api.util.GTUtility;\n");
                    out.write("import gregtech.api.objects.SubstituteFluidStack;\n");
                    for (String type : data.enums.imports) out.write("import " + type + ";\n");
                }
                out.write(
                    "\n" + "// Machine: "
                        + comment(held.getDisplayName())
                        + "\n"
                        + "// Exported recipes: "
                        + data.recipes.size()
                        + (data.aspectDrafts.isEmpty() ? "" : "; Thaumcraft drafts: " + data.aspectDrafts.size())
                        + "; incomplete entries/pages: "
                        + data.problems.size()
                        + "\n"
                        + "// Register once, during normal recipe loading, into your ordinary RecipeMap.\n"
                        + "// Special slots and ALL condition metadata (heat, research, gravity, etc.) are omitted.\n"
                        + "public final class ExportedRecipes {\n\n"
                        + "    private ExportedRecipes() {}\n\n");
                if (useAssemblyLineMap) {
                    out.write(
                        "    // Call once from GT Not Hard's recipe-loading phase to use its existing map.\n"
                            + "    public static void loadRecipes() {\n"
                            + "        register(AssemblyLineNormalRecipe);\n"
                            + "    }\n\n");
                }
                if (data.enums != null) {
                    writeEnumRecipes(out, target, data.recipes, useAssemblyLineMap);
                } else {
                    writeBatchedRecipes(out, target, data.recipes);
                }
                if (!data.aspectDrafts.isEmpty()) {
                    // 通用 NEI 没有 GT 注册参数，草稿和 register 的运行路径分开。
                    out.write(
                        "\n    // 补充配方表、EU/t 和耗时后，将草稿移入配方注册流程。\n"
                            + "    private static void thaumcraftRecipeDrafts() {\n");
                    for (String draft : data.aspectDrafts) out.write(draft);
                    out.write("    }\n");
                }
                out.write(
                    "\n    private static NBTTagCompound readNBT(String encoded) {\n"
                        + "        try {\n            return CompressedStreamTools.readCompressed(\n"
                        + "                new ByteArrayInputStream(Base64.getDecoder().decode(encoded)));\n"
                        + "        } catch (IOException e) {\n            throw new IllegalArgumentException(\"Invalid exported NBT\", e);\n"
                        + "        }\n    }\n"
                        + "\n    private static ItemStack withNBT(ItemStack stack, String encoded) {\n"
                        + "        stack.setTagCompound(readNBT(encoded));\n        return stack;\n    }\n"
                        + "\n    private static FluidStack withNBT(FluidStack stack, String encoded) {\n"
                        + "        stack.tag = readNBT(encoded);\n        return stack;\n    }\n}\n");
            }
        }

        private static void writeEnumRecipes(BufferedWriter out, String target, List<String> recipes,
            boolean useAssemblyLineMap) throws IOException {
            // 命令参数只是 Java 变量名，可能指向仓库之外的配方表。将调用者传入的表限定在本次
            // register 调用内，让生成的 add 方法保持无参数，同时保留原有的通用注册入口。
            String method = "add" + target;
            out.write(
                "    private static final java.lang.ThreadLocal<RecipeMap<?>> REGISTRATION_TARGET = new java.lang.ThreadLocal<>();\n\n"
                    + "    public static void register(RecipeMap<?> targetMap) {\n"
                    + "        if (targetMap == null) throw new IllegalArgumentException(\"targetMap\");\n"
                    + "        RecipeMap<?> previous = REGISTRATION_TARGET.get();\n"
                    + "        REGISTRATION_TARGET.set(targetMap);\n"
                    + "        try {\n"
                    + "            "
                    + method
                    + "();\n"
                    + "        } finally {\n"
                    + "            if (previous == null) REGISTRATION_TARGET.remove();\n"
                    + "            else REGISTRATION_TARGET.set(previous);\n"
                    + "        }\n"
                    + "    }\n\n"
                    + "    public static void "
                    + method
                    + "() {\n");
            if (useAssemblyLineMap) {
                out.write(
                    "        RecipeMap<?> registeredMap = REGISTRATION_TARGET.get();\n"
                        + "        RecipeMap<?> targetMap = registeredMap == null ? AssemblyLineNormalRecipe : registeredMap;\n");
            } else {
                out.write(
                    "        RecipeMap<?> targetMap = REGISTRATION_TARGET.get();\n"
                        + "        if (targetMap == null) throw new IllegalStateException(\"Call register with your target RecipeMap\");\n");
            }
            writeRecipeMapAdapter(out, target);
            // 在同一个方法中按 NEI 导出的顺序写入所有配方。空行仅用于分隔相邻配方。
            for (String recipe : recipes) {
                out.write('\n');
                writeRecipe(out, recipe, target, "        ");
            }
            out.write("    }\n");
        }

        private static void writeBatchedRecipes(BufferedWriter out, String target, List<String> recipes)
            throws IOException {
            out.write(
                "    public static void register(RecipeMap<?> targetMap) {\n"
                    + "        if (targetMap == null) throw new IllegalArgumentException(\"targetMap\");\n");
            writeRecipeMapAdapter(out, target);
            int batches = (recipes.size() + RECIPES_PER_BATCH - 1) / RECIPES_PER_BATCH;
            for (int batch = 0; batch < batches; batch++) {
                out.write("        Batch" + batch + ".register(" + target + ");\n");
            }
            out.write("    }\n");
            for (int batch = 0; batch < batches; batch++) {
                int start = batch * RECIPES_PER_BATCH;
                int end = Math.min(start + RECIPES_PER_BATCH, recipes.size());
                out.write(
                    "\n    private static final class Batch" + batch
                        + " {\n        private static void register(IRecipeMap "
                        + target
                        + ") {\n");
                for (int i = start; i < end; i++) out.write("            recipe" + i + "(" + target + ");\n");
                out.write("        }\n");
                for (int i = start; i < end; i++) {
                    out.write("\n        private static void recipe" + i + "(IRecipeMap " + target + ") {\n");
                    writeRecipe(out, recipes.get(i), target, "            ");
                    out.write("        }\n");
                }
                out.write("    }\n");
            }
        }

        private static void writeRecipeMapAdapter(BufferedWriter out, String target) throws IOException {
            out.write(
                "        // Build WithAlt directly: ordinary builder.build() discards alternative inputs.\n"
                    + "        // compileRecipe via add() also avoids restoring source-map condition validators.\n"
                    + "        IRecipeMap "
                    + target
                    + " = builder -> {\n"
                    + "            GTRecipe recipe = builder.forceOreDictInput().buildWithAlt()\n"
                    + "                .orElseThrow(() -> new IllegalStateException(\"Invalid exported recipe\"));\n"
                    + "            targetMap.add(recipe);\n"
                    + "            return Collections.singletonList(recipe);\n"
                    + "        };\n");
        }

        private static void writeRecipe(BufferedWriter out, String code, String target, String indent)
            throws IOException {
            String recipe = code + target + ");\n";
            for (String line : recipe.split("\n")) out.write(indent + line + "\n");
        }

        private static void writeReport(Path file, ItemStack held, ExportData data) throws IOException {
            List<String> lines = new ArrayList<>();
            lines.add("机器：" + held.getDisplayName());
            lines.add("已导出：" + data.recipes.size() + " 条；匹配 NEI 页面：" + data.matchedHandlers);
            lines.add("指令：" + (data.enums == null ? "/ExportRecipe（原始获取方式）" : "/ExportRecipeEnum（优先引用 EnumList 变量）"));
            if (data.enums != null) {
                lines.add(
                    "EnumList 索引：" + data.enums.items.size() + " 个物品、" + data.enums.fluids.size() + " 个流体（同内容别名去重）。");
                lines.add("按注册名、元数据与 NBT 精确匹配，数量单独保留；未匹配项保持原获取方式。");
                lines.add("匹配的物品先 copy() 再设置数量，匹配的流体由 GTUtility.copyAmount 复制并设置数量。");
                lines.add(
                    "PlasmaList、MoltenList 和 FluidList.Mutated_Living_Solder 每份 144 mB；其余 FluidList 与 GasList 每份 1000 mB。");
                lines.add("超过 64 整份时按 64 份分组。");
                lines.add("四组输入输出将替代槽排在前面，再按常量类名和字段名排序；确定性的同项正数量槽位合并求和。");
                lines.add("替代槽、独立概率与零数量工具保留单独槽位。物品数量超过 64 时按每组 64 件书写。");
                lines.add("配方集中在一个 add<配方表名>() 方法。正 EU/t 向上取 TierEU 档，耗时按整秒向下取整。");
                if (data.enums.items.isEmpty() && data.enums.fluids.isEmpty()) {
                    lines.add("变量替换未完成：EnumList 索引为空，本次配方保留原获取方式。");
                }
                lines.addAll(data.enums.notes);
            }
            lines.add("范围：机器 catalyst 关联的 GT NEI 页面，包含普通及串行注册表，遵循 NEI 分类、隐藏和电压筛选。");
            if (data.enums != null) {
                lines.add(
                    "关联的通用 NEI 页另提取含神秘要素的条目。草稿数：" + data.aspectDrafts.size()
                        + "，见生成代码的 thaumcraftRecipeDrafts()（有草稿时生成）。");
                lines.add("草稿需手动填写配方表、EU/t 和耗时；按页查看全部通用配方可使用 /RecipeExport。" + "未匹配的要素在生成代码中注明。");
            }
            lines.add(
                "保留：输入输出的真实数量、零数量工具、替代原料/流体、概率、普通物品及流体 NBT。" + (data.enums == null ? "EU/t 与原始 tick 耗时也保持精确。" : ""));
            lines.add("省略：特殊槽、mSpecialValue、所有条件 metadata，包括炉温、研究闪存、重力、洁净室等。");
            lines.add("生成代码调用 Recipes.Exported.ExportedRecipes.register(普通RecipeMap)；该 Map 的容量应容纳所有输入输出。");
            lines.add("默认流水线导出还可调用 ExportedRecipes.loadRecipes()，直接写入 GT Not Hard 的 AssemblyLineNormalRecipe。");
            lines.add("这不会修改游戏现有配方，也不会改变原机器的硬编码运行校验。");
            lines.add("");
            lines.addAll(data.pages);
            lines.add("");
            lines.add(data.problems.isEmpty() ? "导出完整（上述范围内）。" : "以下内容未导出，请勿将本次结果视为完整导出：");
            lines.addAll(data.problems);
            Files.write(file, lines, StandardCharsets.UTF_8);
        }

        private static final class ExportData {

            private final EnumIndex enums;
            private final List<String> recipes = new ArrayList<>();
            private final List<String> aspectDrafts = new ArrayList<>();
            private final List<String> pages = new ArrayList<>();
            private final List<String> problems = new ArrayList<>();
            private int matchedHandlers;
            private boolean assemblyLine;

            private ExportData(EnumIndex enums) {
                this.enums = enums;
            }
        }
    }
}
