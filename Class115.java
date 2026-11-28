/*
 * Decompiled with CFR 0.152.
 */
package manthe;

public class Class115 {
    private final String field_0;
    private final String field_1;
    private final boolean field_2;
    private static int[] field_3;

    public Class115(String string, String string2) {
        this.field_0 = string;
        this.field_1 = string2;
        this.field_2 = false;
    }

    public Class115(String string) {
        this.field_0 = string;
        this.field_1 = "password";
        this.field_2 = true;
    }

    public String c() {
        return this.field_0;
    }

    public String b() {
        return this.field_1;
    }

    public boolean a() {
        return this.field_2;
    }

    public static void b(int[] nArray) {
        field_3 = nArray;
    }

    public static int[] d() {
        return field_3;
    }

    static {
        if (Class115.d() == null) {
            Class115.b(new int[1]);
        }
    }
}

