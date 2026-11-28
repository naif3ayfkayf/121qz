/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class761;

public class Class803
extends Class761 {
    static float field_0 = 0.0f;
    private static String field_1;

    @Override
    public boolean fire() {
        if ((field_0 += 1.0f) >= 100.0f) {
            field_0 = 0.0f;
        }
        if (field_0 > 0.0f) {
            this.a(true);
        }
        return this.d();
    }

    static {
        Class803.b("B8Tlub");
    }

    public static void b(String string) {
        field_1 = string;
    }

    public static String e() {
        return field_1;
    }
}

