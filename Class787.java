/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class761;

public class Class787
extends Class761 {
    protected Object field_0;
    private static String[] field_1;

    public Class787(Object object, int n) {
        this.a = n;
        this.field_0 = object;
    }

    public static void b(String[] stringArray) {
        field_1 = stringArray;
    }

    public static String[] e() {
        return field_1;
    }

    static {
        if (Class787.e() != null) {
            Class787.b(new String[3]);
        }
    }
}

