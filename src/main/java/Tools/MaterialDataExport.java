package Tools;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;

import javax.lang.model.SourceVersion;

import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ChatComponentText;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.fluids.FluidRegistry;

import com.github.dcysteine.neicustomdiagram.api.diagram.Diagram;
import com.github.dcysteine.neicustomdiagram.api.diagram.DiagramGroup;
import com.github.dcysteine.neicustomdiagram.api.diagram.component.DisplayComponent;
import com.github.dcysteine.neicustomdiagram.api.diagram.component.FluidComponent;
import com.github.dcysteine.neicustomdiagram.api.diagram.component.ItemComponent;
import com.github.dcysteine.neicustomdiagram.api.diagram.interactable.CustomInteractable;
import com.github.dcysteine.neicustomdiagram.api.diagram.interactable.Interactable;
import com.github.dcysteine.neicustomdiagram.api.diagram.interactable.InteractiveComponentGroup;
import com.github.dcysteine.neicustomdiagram.api.diagram.tooltip.Tooltip;
import com.github.dcysteine.neicustomdiagram.api.diagram.tooltip.TooltipElement;
import com.github.dcysteine.neicustomdiagram.api.diagram.tooltip.TooltipLine;
import com.github.dcysteine.neicustomdiagram.main.Lang;
import com.github.dcysteine.neicustomdiagram.util.gregtech5.GregTechFluidDictUtil;
import com.github.dcysteine.neicustomdiagram.util.gregtech5.GregTechFormatting;
import com.github.dcysteine.neicustomdiagram.util.gregtech5.GregTechOreDictUtil;
import com.mofoga.gtnothard.MyMod;

import codechicken.nei.recipe.GuiCraftingRecipe;
import codechicken.nei.recipe.ICraftingHandler;
import codechicken.nei.util.NBTHelper;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.common.registry.GameRegistry.UniqueIdentifier;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import detrav.enums.IDDetraveMetaGeneratedTool01;
import detrav.items.DetravMetaGeneratedTool01;
import gregtech.api.enums.Materials;
import gregtech.api.enums.Mods;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.interfaces.IOreMaterial;
import gregtech.common.items.IDMetaTool01;
import gregtech.common.items.MetaGeneratedTool01;
import gtPlusPlus.core.material.Material;
import gtPlusPlus.xmod.gregtech.common.items.MetaGeneratedGregtechTools;

/** Exports the material diagrams already registered with NEI by NEI Custom Diagram 1.8.36. */
@SideOnly(Side.CLIENT)
public final class MaterialDataExport extends CommandBase {

    private static final String PARTS_COMMAND = "MaterialPartsExport";
    private static final String TOOLS_COMMAND = "MateriaToolsExport";
    private static final String GROUP_PREFIX = "neicustomdiagram.diagramgroup.gregtech.";
    private static final String RELATED_MATERIALS = "RelatedMaterials";
    private static final AtomicBoolean EXPORTING = new AtomicBoolean();
    // The prefix list also defines the fields kept when a material is missing a form.
    private static final OrePrefixes[] PART_PREFIXES = { OrePrefixes.gemChipped, OrePrefixes.gemFlawed, OrePrefixes.gem,
        OrePrefixes.gemFlawless, OrePrefixes.gemExquisite, OrePrefixes.lens, OrePrefixes.nanite, OrePrefixes.dust,
        OrePrefixes.dustSmall, OrePrefixes.dustTiny, OrePrefixes.ingotHot, OrePrefixes.ingot, OrePrefixes.nugget,
        OrePrefixes.block, OrePrefixes.plateAlloy, OrePrefixes.plate, OrePrefixes.foil, OrePrefixes.plateDense,
        OrePrefixes.plateDouble, OrePrefixes.plateTriple, OrePrefixes.plateQuadruple, OrePrefixes.plateQuintuple,
        OrePrefixes.plateSuperdense, OrePrefixes.stick, OrePrefixes.stickLong, OrePrefixes.bolt, OrePrefixes.screw,
        OrePrefixes.ring, OrePrefixes.round, OrePrefixes.spring, OrePrefixes.springSmall, OrePrefixes.gearGt,
        OrePrefixes.gearGtSmall, OrePrefixes.rotor, OrePrefixes.itemCasing, OrePrefixes.bars, OrePrefixes.frameGt,
        OrePrefixes.sheetmetal, OrePrefixes.blockCasing, OrePrefixes.blockCasingAdvanced, OrePrefixes.wireGt01,
        OrePrefixes.wireGt02, OrePrefixes.wireGt04, OrePrefixes.wireGt08, OrePrefixes.wireGt12, OrePrefixes.wireGt16,
        OrePrefixes.wireFine, OrePrefixes.cableGt01, OrePrefixes.cableGt02, OrePrefixes.cableGt04,
        OrePrefixes.cableGt08, OrePrefixes.cableGt12, OrePrefixes.cableGt16, OrePrefixes.pipeTiny,
        OrePrefixes.pipeSmall, OrePrefixes.pipeMedium, OrePrefixes.pipeLarge, OrePrefixes.pipeHuge,
        OrePrefixes.pipeQuadruple, OrePrefixes.pipeNonuple, OrePrefixes.pipeRestrictiveTiny,
        OrePrefixes.pipeRestrictiveSmall, OrePrefixes.pipeRestrictiveMedium, OrePrefixes.pipeRestrictiveLarge,
        OrePrefixes.pipeRestrictiveHuge };
    private static final OrePrefixes[] TOOL_PREFIXES = { OrePrefixes.toolHeadSaw, OrePrefixes.toolHeadHammer,
        OrePrefixes.toolHeadFile, OrePrefixes.toolHeadDrill, OrePrefixes.toolHeadChainsaw, OrePrefixes.toolHeadWrench,
        OrePrefixes.toolHeadBuzzSaw, OrePrefixes.turbineBlade };
    private static final String[] FLUID_FORMS = { "Fluid", "Gas", "Solid", "Molten", "Plasma", "LightlyHydroCracked",
        "ModeratelyHydroCracked", "SeverelyHydroCracked", "LightlySteamCracked", "ModeratelySteamCracked",
        "SeverelySteamCracked" };

    private final boolean tools;
    private final String commandName;
    private final String groupId;

    private MaterialDataExport(boolean tools) {
        this.tools = tools;
        commandName = tools ? TOOLS_COMMAND : PARTS_COMMAND;
        groupId = GROUP_PREFIX + (tools ? "materialtools" : "materialparts");
    }

    public static void registerCommands() {
        ClientCommandHandler.instance.registerCommand(new MaterialDataExport(false));
        ClientCommandHandler.instance.registerCommand(new MaterialDataExport(true));
    }

    @Override
    public String getCommandName() {
        return commandName;
    }

    @Override
    public List<String> getCommandAliases() {
        return Collections.singletonList(commandName.toLowerCase(Locale.ROOT));
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/" + commandName + " [输出目录]";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {
        if (!EXPORTING.compareAndSet(false, true)) {
            message(sender, "材料导出正在运行。");
            return;
        }

        Minecraft minecraft = Minecraft.getMinecraft();
        try {
            Path directory = args.length == 0 ? minecraft.mcDataDir.toPath()
                .resolve("MaterialExport") : Paths.get(String.join(" ", args));
            Path file = directory.toAbsolutePath()
                .normalize()
                .resolve(commandName + ".txt");
            DiagramGroup handler = findHandler();
            DiagramGroup visible = (DiagramGroup) handler.getRecipeHandler(groupId);
            Collection<Diagram> diagrams = handler.matcher.all();

            // Snapshot the material order used by the generators before passing their immutable diagrams to the worker.
            List<IOreMaterial> materials = new ArrayList<>(Materials.getAll());
            if (!tools) {
                materials.addAll(Material.mMaterialMap);
            }

            Thread worker = new Thread(() -> {
                String result;
                try {
                    int exported = writeExport(handler, visible.diagrams, diagrams, materials, file);
                    result = "已导出 " + exported + " 种材料至 " + file;
                } catch (IOException | RuntimeException | LinkageError e) {
                    MyMod.LOG.error("Material export failed for " + groupId, e);
                    result = "材料导出失败：" + e.getMessage();
                } finally {
                    EXPORTING.set(false);
                }
                String completionMessage = result;
                minecraft.func_152344_a(() -> message(sender, completionMessage));
            }, "GTNotHard-MaterialExport");
            worker.setDaemon(true);
            worker.start();
            message(sender, "正在导出 " + handler.getRecipeName() + "。");
        } catch (RuntimeException | LinkageError e) {
            EXPORTING.set(false);
            MyMod.LOG.error("Could not start material export for " + groupId, e);
            message(sender, "无法开始材料导出：" + e.getMessage());
        }
    }

    private DiagramGroup findHandler() {
        for (List<ICraftingHandler> handlers : Arrays
            .asList(GuiCraftingRecipe.craftinghandlers, GuiCraftingRecipe.serialCraftingHandlers)) {
            synchronized (handlers) {
                for (ICraftingHandler handler : handlers) {
                    if (handler instanceof DiagramGroup && groupId.equals(handler.getHandlerId())) {
                        return (DiagramGroup) handler;
                    }
                }
            }
        }
        throw new IllegalStateException("NEI 页面尚未生成或已在 NEI Custom Diagram 配置中关闭。");
    }

    private int writeExport(DiagramGroup handler, List<Diagram> visible, Collection<Diagram> diagrams,
        List<IOreMaterial> materials, Path file) throws IOException {
        if (diagrams.size() != materials.size()) {
            throw new IllegalStateException("NEI 页面与材料列表的数量不一致。");
        }
        Set<Diagram> visiblePages = Collections.newSetFromMap(new IdentityHashMap<>());
        visiblePages.addAll(visible);
        Map<String, Map<String, List<String>>> rows = new TreeMap<>();
        Map<IOreMaterial, String> classNames = materialClassNames(materials);
        Map<String, Field> fields = new LinkedHashMap<>();
        Map<String, String> modNames = new LinkedHashMap<>();
        for (Mods mod : Mods.values()) {
            modNames.putIfAbsent(mod.ID, mod.name());
        }
        Lang lang = tools ? Lang.GREGTECH_5_MATERIAL_TOOLS : Lang.GREGTECH_5_MATERIAL_PARTS;
        Map<String, List<OrePrefixes>> prefixesByLabel = new LinkedHashMap<>();
        for (OrePrefixes prefix : tools ? TOOL_PREFIXES : PART_PREFIXES) {
            String label = lang.transf("prefixlabel", prefix.getDefaultLocalName());
            prefixesByLabel.computeIfAbsent(label, key -> new ArrayList<>())
                .add(prefix);
            fields.put(prefixField(prefix), new Field("ItemStack", false));
        }

        Map<String, String> fluidFields = new LinkedHashMap<>();
        if (tools) {
            fields.put("Handle", new Field("ItemStack", false));
            for (IDMetaTool01 tool : IDMetaTool01.values()) {
                fields.put(pascalCase(tool.name()), new Field("ItemStack", false));
            }
            for (IDDetraveMetaGeneratedTool01 tool : IDDetraveMetaGeneratedTool01.values()) {
                fields.put(tool.name(), new Field("ItemStack", false));
            }
            fields.put("AngleGrinder", new Field("ItemStack", false));
            fields.put("ElectricSnips", new Field("ItemStack", false));
        } else {
            for (String form : FLUID_FORMS) {
                String label = lang.transf("fluidtypelabel", lang.trans("fluidtype" + form.toLowerCase(Locale.ROOT)));
                fluidFields.put(label, form);
                fields.put(form, new Field("FluidStack", false));
            }
            fields.put(RELATED_MATERIALS, new Field("ItemStack", true));
        }

        Iterator<IOreMaterial> materialIterator = materials.iterator();
        for (Diagram diagram : diagrams) {
            IOreMaterial material = materialIterator.next();
            if (!visiblePages.contains(diagram)) {
                continue;
            }
            Iterable<Interactable> contents = diagram.interactables(handler.diagramState);
            // In both generators the material information button is the first interactable.
            // Verify the page title before using the generator's material iteration order.
            Interactable info = contents.iterator()
                .next();
            if (!(info instanceof CustomInteractable) || !GregTechFormatting.getMaterialDescription(material)
                .equals(firstText(((CustomInteractable) info).tooltip()))) {
                throw new IllegalStateException("无法匹配 NEI 材料页：" + material.getInternalName());
            }

            Map<String, List<String>> values = new LinkedHashMap<>();
            rows.put(classNames.get(material), values);
            for (Interactable interactable : contents) {
                if (!(interactable instanceof InteractiveComponentGroup)) {
                    continue;
                }
                InteractiveComponentGroup slot = (InteractiveComponentGroup) interactable;
                boolean related = !tools && lang.trans("relatedmaterialsslot")
                    .equals(firstText(slot.slotTooltip));
                for (DisplayComponent display : slot.components) {
                    String label = firstText(display.additionalTooltip());
                    String fieldName = fluidFields.get(label);
                    String initializer;
                    if (fieldName != null && !related) {
                        FluidComponent fluid = GregTechFluidDictUtil.getFluidContents(display.component())
                            .orElseThrow(
                                () -> new IllegalStateException(
                                    "无法读取 " + material.getInternalName() + " 的流体槽位：" + label));
                        initializer = formatFluid(fluid);
                    } else {
                        ItemStack stack = (ItemStack) display.stack();
                        int damage = ((ItemComponent) display.component()).damage();
                        fieldName = related ? RELATED_MATERIALS
                            : itemFieldName(display, stack, damage, label, material, lang, prefixesByLabel);
                        initializer = formatItem(stack, damage, modNames);
                    }
                    Field field = fields.computeIfAbsent(fieldName, key -> new Field("ItemStack", false));
                    List<String> variants = values.computeIfAbsent(fieldName, key -> new ArrayList<>());
                    variants.add(initializer);
                    field.array |= variants.size() > 1;
                }
            }
        }

        writeFile(file, fields, rows);
        return rows.size();
    }

    private String itemFieldName(DisplayComponent display, ItemStack stack, int damage, String label,
        IOreMaterial material, Lang lang, Map<String, List<OrePrefixes>> prefixesByLabel) {
        List<OrePrefixes> prefixes = prefixesByLabel.get(label);
        if (prefixes != null) {
            if (prefixes.size() == 1) {
                return prefixField(prefixes.get(0));
            }
            // Two ore prefixes can have the same translated label.
            for (OrePrefixes prefix : prefixes) {
                if (GregTechOreDictUtil.getComponent(prefix, material)
                    .filter(display.component()::equals)
                    .isPresent()) {
                    return prefixField(prefix);
                }
            }
        }
        if (tools && lang.trans("handlelabel")
            .equals(label)) {
            return "Handle";
        }
        if (tools) {
            return toolField(stack, damage);
        }
        throw new IllegalStateException("无法识别 " + material.getInternalName() + " 的 NEI 槽位：" + label);
    }

    private static String toolField(ItemStack stack, int damage) {
        if (stack.getItem() == MetaGeneratedTool01.INSTANCE) {
            for (IDMetaTool01 tool : IDMetaTool01.values()) {
                if (tool.ID == damage) {
                    return pascalCase(tool.name());
                }
            }
        } else if (stack.getItem() == DetravMetaGeneratedTool01.INSTANCE) {
            for (IDDetraveMetaGeneratedTool01 tool : IDDetraveMetaGeneratedTool01.values()) {
                if (tool.ID == damage) {
                    return tool.name();
                }
            }
        } else if (stack.getItem() == MetaGeneratedGregtechTools.INSTANCE) {
            if (damage == MetaGeneratedGregtechTools.ANGLE_GRINDER) {
                return "AngleGrinder";
            }
            if (damage == MetaGeneratedGregtechTools.ELECTRIC_SNIPS) {
                return "ElectricSnips";
            }
        }
        return identifier(registryName(stack).toString() + "_" + damage);
    }

    private static String firstText(Tooltip tooltip) {
        for (TooltipLine line : tooltip.lines()) {
            for (TooltipElement element : line.elements()) {
                if (element.type() == TooltipElement.ElementType.TEXT) {
                    return element.text();
                }
            }
        }
        return "";
    }

    private static String prefixField(OrePrefixes prefix) {
        switch (prefix.name()) {
            case "nanite":
                return "Nanites";
            case "dustSmall":
                return "SmallDust";
            case "dustTiny":
                return "TinyDust";
            case "stick":
                return "Rod";
            case "stickLong":
                return "LongRod";
            default:
                return upperFirst(prefix.name());
        }
    }

    private static String upperFirst(String word) {
        return Character.toUpperCase(word.charAt(0)) + word.substring(1);
    }

    private static String pascalCase(String constant) {
        StringBuilder field = new StringBuilder();
        for (String word : constant.split("_")) {
            field.append(word.matches("LV|MV|HV") ? word : upperFirst(word.toLowerCase(Locale.ROOT)));
        }
        return field.toString();
    }

    private static Map<IOreMaterial, String> materialClassNames(List<IOreMaterial> materials) {
        List<IOreMaterial> sorted = new ArrayList<>(materials);
        // Resolve name collisions the same way in both exports, regardless of which pages are visible.
        sorted.sort(
            Comparator.comparing((IOreMaterial material) -> material instanceof Material)
                .thenComparing(IOreMaterial::getInternalName));
        Map<IOreMaterial, String> names = new IdentityHashMap<>();
        Set<String> reserved = new HashSet<>();
        for (IOreMaterial material : sorted) {
            String base = identifier(material.getDefaultLocalName());
            if (base.isEmpty()) {
                base = identifier(material.getInternalName());
            }
            names.put(material, base);
            reserved.add(base);
        }

        Set<String> used = new HashSet<>();
        for (IOreMaterial material : sorted) {
            String base = names.get(material);
            if (used.add(base)) {
                continue;
            }
            String suffix = material instanceof Material ? "GTPlusPlus" : "GregTech";
            String candidate = base + "_" + suffix;
            for (int serial = 2; reserved.contains(candidate) || !used.add(candidate); serial++) {
                candidate = base + "_" + suffix + "_" + serial;
            }
            names.put(material, candidate);
        }
        return names;
    }

    private static String identifier(String name) {
        String safe = name.replaceAll("(?<=[A-Za-z])['’](?=[sS]\\b)", "")
            .replaceAll("[^A-Za-z0-9]+", "_")
            .replaceAll("^_|_$", "");
        if (safe.isEmpty()) {
            return "";
        }
        String[] words = safe.split("_");
        int firstWord = 0;
        while (firstWord < words.length && Character.isDigit(words[firstWord].charAt(0))) {
            firstWord++;
        }
        if (firstWord == words.length) {
            return "Material_" + safe;
        }
        if (firstWord > 0) {
            safe = String.join("_", Arrays.copyOfRange(words, firstWord, words.length)) + "_"
                + String.join("_", Arrays.copyOf(words, firstWord));
        }
        return SourceVersion.isKeyword(safe) ? "Material_" + safe : safe;
    }

    private static UniqueIdentifier registryName(ItemStack stack) {
        UniqueIdentifier id = GameRegistry.findUniqueIdentifierFor(stack.getItem());
        if (id == null) {
            throw new IllegalStateException("NEI 物品缺少注册名：" + stack);
        }
        return id;
    }

    private static String formatItem(ItemStack stack, int damage, Map<String, String> modNames) {
        UniqueIdentifier id = registryName(stack);
        String mod = modNames.get(id.modId);
        String modId = mod == null ? quote(id.modId) : mod + ".ID";
        String item = "getModItem(" + modId + ", " + quote(id.name) + ", 1L" + (damage == 0 ? "" : ", " + damage) + ")";
        NBTTagCompound tag = stack.getTagCompound();
        return tag == null ? item
            : "ItemUtils.getItemStack(" + item + ", " + quote(NBTHelper.toString(tag)) + ", null)";
    }

    private static String formatFluid(FluidComponent fluid) {
        return "FluidRegistry.getFluidStack(" + quote(FluidRegistry.getFluidName(fluid.fluid())) + ", 1)";
    }

    private static String quote(String value) {
        return "\"" + value.replace("\\", "\\\\")
            .replace("\"", "\\\"")
            .replace("\r", "\\r")
            .replace("\n", "\\n")
            .replace("\t", "\\t") + "\"";
    }

    private static void writeFile(Path file, Map<String, Field> fields, Map<String, Map<String, List<String>>> rows)
        throws IOException {
        Files.createDirectories(file.getParent());
        Path temporary = Files.createTempFile(
            file.getParent(),
            file.getFileName()
                .toString(),
            ".tmp");
        try {
            try (BufferedWriter writer = Files.newBufferedWriter(temporary, StandardCharsets.UTF_8)) {
                writer.write(
                    "import static gregtech.api.enums.Mods.*;\n"
                        + "import static gregtech.api.util.GTModHandler.getModItem;\n\n"
                        + "import net.minecraft.item.ItemStack;\n"
                        + "import net.minecraftforge.fluids.FluidRegistry;\n"
                        + "import net.minecraftforge.fluids.FluidStack;\n"
                        + "import util.ItemUtils;\n\n");
                for (Map.Entry<String, Map<String, List<String>>> row : rows.entrySet()) {
                    writer.write("class " + row.getKey() + " {\n");
                    for (Map.Entry<String, Field> column : fields.entrySet()) {
                        Field field = column.getValue();
                        List<String> values = row.getValue()
                            .get(column.getKey());
                        String value = values == null ? "null"
                            : field.array ? "{ " + String.join(", ", values) + " }" : values.get(0);
                        writer.write(
                            "    public static final " + field.type
                                + (field.array ? "[] " : " ")
                                + column.getKey()
                                + " = "
                                + value
                                + ";\n");
                    }
                    writer.write("}\n\n");
                }
            }
            try {
                Files.move(temporary, file, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporary);
        }
    }

    private static void message(ICommandSender sender, String message) {
        sender.addChatMessage(new ChatComponentText(message));
    }

    private static final class Field {

        private final String type;
        private boolean array;

        private Field(String type, boolean array) {
            this.type = type;
            this.array = array;
        }
    }
}
