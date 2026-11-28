/*
 * Decompiled with CFR 0.152.
 */
package manthe;

public class Class969 {
    public int field_0;
    public int field_1;
    public int field_2;
    public int field_3;
    private static String[] field_4;

    public Class969(int n, int n6, int n10, int n11) {
        this.field_0 = n;
        this.field_1 = n6;
        this.field_2 = n10;
        this.field_3 = n11;
    }

    public void a(int n, int n6, int n10, int n11) {
        this.field_0 = n;
        this.field_1 = n6;
        this.field_2 = n10;
        this.field_3 = n11;
    }

    public boolean equals(Object object) {
        if (!(object instanceof Class969)) {
            return false;
        }
        Class969 class969 = (Class969)object;
        return this.field_0 == class969.field_0 && this.field_1 == class969.field_1 && this.field_2 == class969.field_2 && this.field_3 == class969.field_3;
    }

    public int hashCode() {
        int n = this.field_1 + this.field_2;
        int n6 = this.field_3 + this.field_0;
        int n10 = n * (n + 1) / 2 + this.field_1;
        int n11 = n6 * (n6 + 1) / 2 + this.field_0;
        int n12 = n10 + n11;
        return n12 * (n12 + 1) / 2 + n11;
    }

    public static void b(String[] stringArray) {
        field_4 = stringArray;
    }

    public static String[] b() {
        return field_4;
    }

    static {
        if (Class969.b() == null) {
            Class969.b(new String[2]);
        }
    }
}

