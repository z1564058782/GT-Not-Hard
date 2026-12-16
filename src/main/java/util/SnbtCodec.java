package util;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagByteArray;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagString;

/** 完整读写 Minecraft 1.7.10 的 NBT 类型，包括标准 SNBT 的 [B;...] 和 [I;...]。 */
public final class SnbtCodec {

    private SnbtCodec() {}

    /** 生成键有序的 SNBT。复制一次整个标签，以便通过公开 API 读取任意元素类型的列表。 */
    public static String format(NBTTagCompound tag) {
        StringBuilder text = new StringBuilder();
        appendTag(text, tag.copy());
        return text.toString();
    }

    /** 只接受一个完整的复合标签，保证解析时不会忽略参数中剩余的数据。 */
    static NBTTagCompound parse(String text) {
        Reader reader = new Reader(text);
        NBTTagCompound result = reader.readCompound(0);
        reader.peek();
        if (reader.cursor != text.length()) throw reader.error("复合标签后还有数据");
        return result;
    }

    /** 按原 NBT 类型写出值，普通数值标签的小数精度和类型后缀由原版实现提供。 */
    private static void appendTag(StringBuilder text, NBTBase tag) {
        if (tag instanceof NBTTagCompound) {
            NBTTagCompound compound = (NBTTagCompound) tag;
            text.append('{');
            boolean first = true;
            // 以固定顺序输出所有键。带引号的根键也是 ItemUtils 区分新旧语法的依据。
            for (String key : new TreeSet<>(compound.func_150296_c())) {
                if (!first) text.append(',');
                first = false;
                appendQuoted(text, key);
                text.append(':');
                appendTag(text, compound.getTag(key));
            }
            text.append('}');
        } else if (tag instanceof NBTTagList) {
            NBTTagList list = (NBTTagList) tag;
            NBTBase[] children = new NBTBase[list.tagCount()];
            // 从末尾移出副本中的元素，避免反复移动列表数据，同时保持原顺序。
            for (int i = children.length - 1; i >= 0; i--) children[i] = list.removeTag(i);
            text.append('[');
            for (int i = 0; i < children.length; i++) {
                if (i > 0) text.append(',');
                appendTag(text, children[i]);
            }
            text.append(']');
        } else if (tag instanceof NBTTagByteArray) {
            byte[] bytes = ((NBTTagByteArray) tag).func_150292_c();
            text.append("[B;");
            for (int i = 0; i < bytes.length; i++) {
                if (i > 0) text.append(',');
                text.append(bytes[i])
                    .append('b');
            }
            text.append(']');
        } else if (tag instanceof NBTTagIntArray) {
            int[] numbers = ((NBTTagIntArray) tag).func_150302_c();
            text.append("[I;");
            for (int i = 0; i < numbers.length; i++) {
                if (i > 0) text.append(',');
                text.append(numbers[i]);
            }
            text.append(']');
        } else if (tag instanceof NBTTagString) {
            appendQuoted(text, ((NBTTagString) tag).func_150285_a_());
        } else {
            text.append(tag);
        }
    }

    /** SNBT 层转义键和值的引号与反斜线。写成 Java 字面量时由导出工具再转义一次。 */
    private static void appendQuoted(StringBuilder text, String value) {
        text.append('"');
        for (int i = 0; i < value.length(); i++) {
            char ch = value.charAt(i);
            if (ch == '"' || ch == '\\') text.append('\\');
            text.append(ch);
        }
        text.append('"');
    }

    /** 递归读取复合标签、同类型列表、类型化数组和标量，错误时给出字符串位置。 */
    private static final class Reader {

        private final String text; // 用户传入 ItemUtils 的完整标签。
        private int cursor; // 下一项前的读取位置。

        private Reader(String text) {
            this.text = text;
        }

        private NBTTagCompound readCompound(int depth) {
            expect('{');
            NBTTagCompound compound = new NBTTagCompound();
            if (consume('}')) return compound;
            do {
                String key = readName();
                expect(':');
                compound.setTag(key, readTag(depth + 1));
            } while (consume(','));
            expect('}');
            return compound;
        }

        private NBTBase readTag(int depth) {
            // 与原版 NBT 的嵌套深度上限一致。
            if (depth > 512) throw error("NBT 嵌套深度超过 512");
            char next = peek();
            switch (next) {
                case '{':
                    return readCompound(depth);
                case '[':
                    return readList(depth);
                case '"':
                case '\'':
                    return new NBTTagString(readQuoted());
                default:
                    return readScalar(readToken());
            }
        }

        private NBTBase readList(int depth) {
            expect('[');
            char first = peek();
            if ((first == 'B' || first == 'b' || first == 'I' || first == 'i') && cursor + 1 < text.length()
                && text.charAt(cursor + 1) == ';') {
                cursor += 2;
                return readArray(Character.toUpperCase(first));
            }
            NBTTagList list = new NBTTagList();
            if (consume(']')) return list;
            do {
                NBTBase value = readTag(depth + 1);
                if (list.tagCount() != 0 && list.func_150303_d() != value.getId()) {
                    throw error("同一个 NBT 列表中的元素需要相同类型");
                }
                list.appendTag(value);
            } while (consume(','));
            expect(']');
            return list;
        }

        private NBTBase readArray(char type) {
            List<Integer> values = new ArrayList<>();
            if (!consume(']')) {
                do {
                    NBTBase value = readScalar(readToken());
                    if (type == 'B' && value instanceof NBTTagByte) {
                        values.add((int) ((NBTTagByte) value).func_150290_f());
                    } else if (type == 'I' && value instanceof NBTTagInt) {
                        values.add(((NBTTagInt) value).func_150287_d());
                    } else {
                        throw error("类型化数组中的元素类型不一致");
                    }
                } while (consume(','));
                expect(']');
            }
            if (type == 'B') {
                byte[] bytes = new byte[values.size()];
                for (int i = 0; i < bytes.length; i++) bytes[i] = values.get(i)
                    .byteValue();
                return new NBTTagByteArray(bytes);
            }
            int[] ints = new int[values.size()];
            for (int i = 0; i < ints.length; i++) ints[i] = values.get(i);
            return new NBTTagIntArray(ints);
        }

        /** 用后缀区分整数、浮点数及 1.7.10 原版允许的浮点特殊值。 */
        private NBTBase readScalar(String token) {
            char suffix = Character.toLowerCase(token.charAt(token.length() - 1));
            String number = token.substring(0, token.length() - 1);
            try {
                switch (suffix) {
                    case 'b':
                        return new NBTTagByte(Byte.parseByte(number));
                    case 's':
                        return new NBTTagShort(Short.parseShort(number));
                    case 'l':
                        return new NBTTagLong(Long.parseLong(number));
                    case 'f':
                        return new NBTTagFloat(Float.parseFloat(number));
                    case 'd':
                        return new NBTTagDouble(Double.parseDouble(number));
                    default:
                        return new NBTTagInt(Integer.parseInt(token));
                }
            } catch (NumberFormatException ignored) {
                String lower = token.toLowerCase(Locale.ROOT);
                if (lower.equals("true")) return new NBTTagByte((byte) 1);
                if (lower.equals("false")) return new NBTTagByte((byte) 0);
                if (lower.matches("[+-]?(?:[0-9]+(?:\\.[0-9]*)?|\\.[0-9]+)(?:e[+-]?[0-9]+)?")
                    && (lower.indexOf('.') >= 0 || lower.indexOf('e') >= 0)) {
                    return new NBTTagDouble(Double.parseDouble(token));
                }
                return new NBTTagString(token);
            }
        }

        private String readName() {
            char next = peek();
            return next == '"' || next == '\'' ? readQuoted() : readToken();
        }

        private String readQuoted() {
            char quote = text.charAt(cursor++);
            StringBuilder value = new StringBuilder();
            while (cursor < text.length()) {
                char ch = text.charAt(cursor++);
                if (ch == quote) return value.toString();
                if (ch == '\\') {
                    if (cursor == text.length()) throw error("字符串转义缺少字符");
                    ch = text.charAt(cursor++);
                    if (ch != quote && ch != '\\') throw error("无效的字符串转义");
                }
                value.append(ch);
            }
            throw error("字符串缺少结束引号");
        }

        private String readToken() {
            peek(); // 先移动到实际标记的开头。
            int start = cursor;
            while (cursor < text.length()) {
                char ch = text.charAt(cursor);
                if (!Character.isLetterOrDigit(ch) && ch != '_' && ch != '.' && ch != '+' && ch != '-') break;
                cursor++;
            }
            if (start == cursor) throw error("缺少 SNBT 值");
            return text.substring(start, cursor);
        }

        private char peek() {
            while (cursor < text.length() && Character.isWhitespace(text.charAt(cursor))) cursor++;
            return cursor < text.length() ? text.charAt(cursor) : '\0';
        }

        private boolean consume(char expected) {
            if (peek() != expected) return false;
            cursor++;
            return true;
        }

        private void expect(char expected) {
            if (!consume(expected)) throw error("缺少 '" + expected + "'");
        }

        private IllegalArgumentException error(String message) {
            return new IllegalArgumentException(message + "，字符位置 " + cursor);
        }
    }
}
