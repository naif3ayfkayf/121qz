/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class489;
import manthe.Class64;

public class Class714
extends Class489 {
    private final Class64 field_0 = this.b("lidAngle", true, Float.TYPE);
    private final Class64 field_1 = this.b("numPlayersUsing", true, Integer.TYPE);
    private final Class64 field_2 = Class192.c() >= 23 ? this.b("cachedChestType", true, Class15.field_276) : this.b("cachedChestType", true, Integer.TYPE);
    private static String field_3;

    public Class714() {
        super(Class15.field_92);
    }

    public float a(Object object) {
        return this.field_0.b(object);
    }

    public int c(Object object) {
        return this.field_1.c(object);
    }

    public int b(Object object) {
        return this.field_2.c(object);
    }

    public Object d(Object object) {
        return this.field_2.f(object);
    }

    public static void b(String string) {
        field_3 = string;
    }

    public static String d() {
        return field_3;
    }

    static {
        if (Class714.d() == null) {
            Class714.b("zbWKfb");
        }
    }
}

