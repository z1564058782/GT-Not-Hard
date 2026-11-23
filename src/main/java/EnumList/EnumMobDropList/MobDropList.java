package EnumList.EnumMobDropList;

import java.io.IOException;
import java.net.JarURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.CodeSource;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.jar.JarFile;
import java.util.stream.Stream;

import net.minecraft.item.ItemStack;

/** 批量加载同包中由 Mob Info 导出的怪物类。 */
public final class MobDropList {

    private static final String PACKAGE_NAME = MobDropList.class.getPackage().getName();
    private static final String PACKAGE_PATH = PACKAGE_NAME.replace('.', '/') + "/";
    private static final String CLASS_SUFFIX = "_Drop.class";

    private MobDropList() {}

    /**
     * 物品注册完成后调用一次并保留结果。键为导出的怪物类名去掉 _Drop 后缀。
     * 每次调用会为各怪物创建新的实例和物品数组。
     */
    public static Map<String, Entry> loadAll() {
        Set<String> classNames;
        try {
            classNames = findClassNames();
        } catch (IOException | URISyntaxException e) {
            throw new IllegalStateException("无法枚举怪物掉落类", e);
        }

        Map<String, Entry> entries = new LinkedHashMap<>();
        for (String name : classNames) {
            String className = PACKAGE_NAME + "." + name + "_Drop";
            try {
                Class<?> type = Class.forName(className, false, MobDropList.class.getClassLoader());
                Object instance = type.getDeclaredConstructor().newInstance();
                // 生成类的字段具有包可见性，批量读取入口与它们同包。
                ItemStack[] mob = (ItemStack[]) type.getDeclaredField("Mob").get(instance);
                ItemStack[] drop = (ItemStack[]) type.getDeclaredField("Drop").get(instance);
                entries.put(name, new Entry(mob, drop));
            } catch (ReflectiveOperationException | LinkageError e) {
                throw new IllegalStateException("无法加载怪物掉落类 " + className, e);
            }
        }
        return Collections.unmodifiableMap(entries);
    }

    private static Set<String> findClassNames() throws IOException, URISyntaxException {
        CodeSource source = MobDropList.class.getProtectionDomain().getCodeSource();
        if (source == null || source.getLocation() == null) {
            throw new IOException("找不到 MobDropList 的编译输出位置");
        }

        // 从同一个编译输出位置扫描。开发时是 classes 目录，游戏中通常是 Mod JAR。
        URL root = source.getLocation();
        Set<String> names = new TreeSet<>();
        if ("jar".equals(root.getProtocol())) {
            // LaunchWrapper 可能返回 jar:file:...!/path/MobDropList.class。
            JarURLConnection connection = (JarURLConnection) root.openConnection();
            connection.setUseCaches(false);
            try (JarFile jar = connection.getJarFile()) {
                collectJarClasses(jar, names);
            }
        } else if ("file".equals(root.getProtocol())) {
            Path path = Paths.get(root.toURI());
            if (Files.isDirectory(path)) {
                try (Stream<Path> files = Files.list(path.resolve(PACKAGE_PATH))) {
                    files.filter(Files::isRegularFile)
                        .forEach(file -> addClassName(names, file.getFileName().toString()));
                }
            } else {
                try (JarFile jar = new JarFile(path.toFile())) {
                    collectJarClasses(jar, names);
                }
            }
        } else {
            throw new IOException("无法读取编译输出 " + root);
        }
        return names;
    }

    private static void collectJarClasses(JarFile jar, Set<String> names) {
        jar.stream()
            .filter(entry -> !entry.isDirectory() && entry.getName().startsWith(PACKAGE_PATH))
            .forEach(entry -> addClassName(names, entry.getName().substring(PACKAGE_PATH.length())));
    }

    private static void addClassName(Set<String> names, String fileName) {
        // 只纳入当前包中的顶层 _Drop 类。
        if (fileName.endsWith(CLASS_SUFFIX) && fileName.indexOf('/') == -1 && fileName.indexOf('$') == -1) {
            names.add(fileName.substring(0, fileName.length() - CLASS_SUFFIX.length()));
        }
    }

    public static final class Entry {

        public final ItemStack[] Mob;
        public final ItemStack[] Drop;

        private Entry(ItemStack[] mob, ItemStack[] drop) {
            this.Mob = mob;
            this.Drop = drop;
        }
    }
}
