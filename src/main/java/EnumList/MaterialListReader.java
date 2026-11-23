package EnumList;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.JarURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.CodeSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.UnaryOperator;
import java.util.jar.JarFile;
import java.util.stream.Stream;

/** Shared discovery and field reader for the material catalogs. */
public final class MaterialListReader {

    private final ClassLoader loader;
    private final List<String> classNames;
    private final String suffix;

    public MaterialListReader(Class<?> catalog, String suffix) {
        this.loader = catalog.getClassLoader();
        this.classNames = findClasses(catalog, suffix);
        this.suffix = suffix;
    }

    @FunctionalInterface
    public interface EntryConsumer<T> {

        /** Receives the material name without the class suffix, the field name, and one stack. */
        void accept(String material, String form, T stack);
    }

    public <T> void forEach(Class<T> stackType, UnaryOperator<T> copy, EntryConsumer<T> consumer) {
        visit(null, stackType, copy, Objects.requireNonNull(consumer, "consumer"));
    }

    public <T> void forEachForm(String form, Class<T> stackType, UnaryOperator<T> copy,
        BiConsumer<String, T> consumer) {
        Objects.requireNonNull(consumer, "consumer");
        visit(Objects.requireNonNull(form, "form"), stackType, copy,
            (material, fieldName, stack) -> consumer.accept(material, stack));
    }

    private <T> void visit(String form, Class<T> stackType, UnaryOperator<T> copy,
        EntryConsumer<T> consumer) {
        for (String className : classNames) {
            Class<?> type;
            try {
                type = Class.forName(className, false, loader);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Cannot load material class " + className, e);
            }
            String simpleName = type.getSimpleName();
            String material = simpleName.substring(0, simpleName.length() - suffix.length());
            if (form == null) {
                for (Field field : type.getDeclaredFields()) {
                    visitField(material, field, stackType, copy, consumer);
                }
            } else {
                try {
                    visitField(material, type.getDeclaredField(form), stackType, copy, consumer);
                } catch (NoSuchFieldException ignored) {
                    // A material class may omit the requested form.
                }
            }
        }
    }

    private static <T> void visitField(String material, Field field, Class<T> stackType, UnaryOperator<T> copy,
        EntryConsumer<T> consumer) {
        int modifiers = field.getModifiers();
        Class<?> fieldType = field.getType();
        boolean array = fieldType.getComponentType() == stackType;
        if (!Modifier.isPublic(modifiers) || !Modifier.isStatic(modifiers) || (fieldType != stackType && !array)) {
            return;
        }

        Object value;
        try {
            value = field.get(null);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Cannot read " + field, e);
        }
        if (value == null) {
            return;
        }
        if (array) {
            for (Object stack : (Object[]) value) {
                if (stack != null) {
                    consumer.accept(material, field.getName(), copy.apply(stackType.cast(stack)));
                }
            }
        } else {
            consumer.accept(material, field.getName(), copy.apply(stackType.cast(value)));
        }
    }

    private static List<String> findClasses(Class<?> catalog, String suffix) {
        String packageName = catalog.getPackage().getName();
        String packagePath = packageName.replace('.', '/') + "/";
        List<String> classes = new ArrayList<>();
        try {
            CodeSource codeSource = catalog.getProtectionDomain().getCodeSource();
            if (codeSource == null) {
                throw new IllegalStateException("Cannot locate the mod's classes");
            }
            URL location = codeSource.getLocation();
            if ("jar".equals(location.getProtocol())) {
                JarURLConnection connection = (JarURLConnection) location.openConnection();
                location = connection.getJarFileURL();
            }

            Path root = Paths.get(location.toURI());
            if (Files.isDirectory(root)) {
                try (Stream<Path> files = Files.list(root.resolve(packagePath))) {
                    files.filter(Files::isRegularFile)
                        .forEach(file -> addClass(classes, packageName, suffix, file.getFileName().toString()));
                }
            } else {
                try (JarFile jar = new JarFile(root.toFile())) {
                    jar.stream()
                        .map(entry -> entry.getName())
                        .filter(name -> name.startsWith(packagePath))
                        .forEach(name -> addClass(classes, packageName, suffix, name.substring(packagePath.length())));
                }
            }
        } catch (IOException | URISyntaxException e) {
            throw new IllegalStateException("Cannot scan material package " + packageName, e);
        }
        if (classes.isEmpty()) {
            throw new IllegalStateException("No material classes found in " + packageName);
        }
        Collections.sort(classes);
        return classes;
    }

    private static void addClass(List<String> classes, String packageName, String suffix, String fileName) {
        if (fileName.endsWith(suffix + ".class") && fileName.indexOf('/') < 0 && fileName.indexOf('$') < 0) {
            classes.add(packageName + "." + fileName.substring(0, fileName.length() - ".class".length()));
        }
    }
}
