/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class761;

public class Class829
extends Class761 {
    static int field_0 = 0;
    private static int[] field_1;

    @Override
    public boolean fire() {
        if (field_0 > 0) {
            this.a(true);
        }
        if (++field_0 > 100) {
            field_0 = 0;
        }
        return this.d();
    }

    static {
        Class829.b(null);
    }

    public static void b(int[] nArray) {
        field_1 = nArray;
    }

    public static int[] e() {
        return field_1;
    }
}

