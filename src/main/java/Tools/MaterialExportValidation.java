package Tools;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.command.ICommandSender;
import net.minecraft.world.WorldSettings;
import net.minecraftforge.client.ClientCommandHandler;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent.ClientTickEvent;
import cpw.mods.fml.common.gameevent.TickEvent.Phase;

@Mod(
    modid = "materialexportvalidation",
    name = "Material Export Validation",
    version = "1",
    dependencies = "after:gtnothard;after:neicustomdiagram",
    acceptableRemoteVersions = "*")
public final class MaterialExportValidation {

    private final Path output = Paths.get(System.getProperty("material.export.test.output"));
    private boolean launched;
    private boolean failed;
    private long playerSince;
    private int commands;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        FMLCommonHandler.instance()
            .bus()
            .register(this);
    }

    @SubscribeEvent
    public void tick(ClientTickEvent event) {
        if (failed || event.phase != Phase.END) {
            return;
        }
        try {
            Object mc = method(Minecraft.class, "getMinecraft", "func_71410_x").invoke(null);
            Object player = field(Minecraft.class, "thePlayer", "field_71439_g").get(mc);
            Object screen = field(Minecraft.class, "currentScreen", "field_71462_r").get(mc);
            if (!launched && player == null
                && screen != null
                && (screen instanceof GuiMainMenu || screen.getClass()
                    .getName()
                    .equals("lumien.custommainmenu.gui.GuiCustom"))) {
                launched = true;
                System.out.println("Material export validation is loading its isolated test world");
                method(
                    Minecraft.class,
                    "launchIntegratedServer",
                    "func_71371_a",
                    String.class,
                    String.class,
                    WorldSettings.class).invoke(mc, "New World", "New World", null);
            }
            if (player == null) {
                return;
            }
            long now = System.currentTimeMillis();
            if (playerSince == 0L) {
                playerSince = now;
            }
            if (now - playerSince < 6000) {
                return;
            }
            if (commands == 0) {
                command((ICommandSender) player, "MaterialPartsExport");
            } else if (commands == 1 && Files.isRegularFile(output.resolve("MaterialPartsExport.txt"))) {
                command((ICommandSender) player, "MateriaToolsExport");
            } else if (commands == 2 && Files.isRegularFile(output.resolve("MateriaToolsExport.txt"))) {
                commands++;
                System.out.println("Material export validation received both files");
                method(Minecraft.class, "shutdown", "func_71400_g").invoke(mc);
            } else if (now - playerSince > 160000) {
                throw new IllegalStateException("Timed out waiting for material exports");
            }
        } catch (ReflectiveOperationException | IllegalStateException e) {
            failed = true;
            e.printStackTrace();
        }
    }

    private void command(ICommandSender sender, String command) throws ReflectiveOperationException {
        Method execute = method(
            ClientCommandHandler.class,
            "executeCommand",
            "func_71556_a",
            ICommandSender.class,
            String.class);
        Object result = execute.invoke(ClientCommandHandler.instance, sender, "/" + command + " " + output);
        commands++;
        System.out.println("Material export validation dispatched " + command + ": " + result);
    }

    private static Method method(Class<?> owner, String mcp, String srg, Class<?>... parameters)
        throws NoSuchMethodException {
        try {
            return owner.getMethod(mcp, parameters);
        } catch (NoSuchMethodException e) {
            return owner.getMethod(srg, parameters);
        }
    }

    private static Field field(Class<?> owner, String mcp, String srg) throws NoSuchFieldException {
        try {
            return owner.getField(mcp);
        } catch (NoSuchFieldException e) {
            return owner.getField(srg);
        }
    }
}
