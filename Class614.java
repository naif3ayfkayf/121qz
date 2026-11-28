/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class614
extends Class489 {
    private final Class64 field_0 = this.b("damageModifier", true, Integer.TYPE);
    private final Class64 field_1 = this.b("source", true, Class15.field_114);
    private static String field_2;

    public Class614() {
        super(Class15.field_107);
    }

    public Object b(Object object) {
        return this.field_1.f(object);
    }

    public void a(Object object, Object object2) {
        this.field_1.a(object, object2);
    }

    public int a(Object object) {
        return this.field_0.c(object);
    }

    public void a(Object object, int n) {
        this.field_0.a(object, n);
    }

    public static void b(String string) {
        field_2 = string;
    }

    public static String d() {
        return field_2;
    }

    static {
        if (Class614.d() == null) {
            Class614.b("EaoLac");
        }
    }
}

