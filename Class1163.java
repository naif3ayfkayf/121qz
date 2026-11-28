/*
 * Decompiled with CFR 0.152.
 */
package manthe;

public class Class1163 {
    private static int[] field_0;

    public static void b(int[] nArray) {
        field_0 = nArray;
    }

    public static int[] b() {
        return field_0;
    }

    static {
        if (Class1163.b() != null) {
            Class1163.b(new int[2]);
        }
    }
}

