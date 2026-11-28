/*
 * Decompiled with CFR 0.152.
 */
package manthe;

public class Class940 {
    private static String[] field_0;

    public static void b(String[] stringArray) {
        field_0 = stringArray;
    }

    public static String[] b() {
        return field_0;
    }

    static {
        if (Class940.b() != null) {
            Class940.b(new String[4]);
        }
    }
}

