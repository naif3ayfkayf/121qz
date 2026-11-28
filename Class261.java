/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import java.util.HashMap;
import java.util.Map;
import manthe.Class938;

public class Class261 {
    private final static Map<Class, String> field_0 = new HashMap<Class, String>();
    private static String field_1;

    public static String a(Class clazz, Class ... classArray) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        Class[] classArray2 = classArray;
        int n = classArray2.length;
        int n6 = 0;
        while (true) {
            if (n6 >= n) {
                stringBuilder.append(")");
                stringBuilder.append(Class261.a(clazz));
                return stringBuilder.toString();
            }
            Class clazz2 = classArray2[n6];
            stringBuilder.append(Class261.a(clazz2));
            ++n6;
        }
    }

    public static void c() {
        StackTraceElement[] stackTraceElementArray = Thread.currentThread().getStackTrace();
        int n = stackTraceElementArray.length;
        int n6 = 0;
        while (n6 < n) {
            StackTraceElement stackTraceElement = stackTraceElementArray[n6];
            Class938.a(stackTraceElement.toString());
            ++n6;
        }
        return;
    }

    public static String a(Class clazz) {
        if (field_0.containsKey(clazz)) {
            return field_0.get(clazz);
        }
        return Class1.gcs(clazz);
    }

    public static Class b(Class clazz) {
        String string = "[" + Class1.gcs(clazz);
        Class<?> clazz2 = Class1.gcj(string);
        return clazz2;
    }

    static {
        field_0.put(Boolean.TYPE, "Z");
        field_0.put(Byte.TYPE, "B");
        field_0.put(Character.TYPE, "C");
        field_0.put(Short.TYPE, "S");
        field_0.put(Integer.TYPE, "I");
        field_0.put(Long.TYPE, "J");
        field_0.put(Float.TYPE, "F");
        field_0.put(Double.TYPE, "D");
        field_0.put(Void.TYPE, "V");
        field_0.put(boolean[].class, "[Z");
        field_0.put(byte[].class, "[B");
        field_0.put(char[].class, "[C");
        Class261.b(null);
        field_0.put(short[].class, "[S");
        field_0.put(int[].class, "[I");
        field_0.put(long[].class, "[J");
        field_0.put(float[].class, "[F");
        field_0.put(double[].class, "[D");
    }

    public static void b(String string) {
        field_1 = string;
    }

    public static String b() {
        return field_1;
    }
}

