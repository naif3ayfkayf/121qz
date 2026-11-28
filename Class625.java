/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class625
extends Class489 {
    private final Class228 field_0;
    private final Class64 field_1;

    public Class625() {
        super(Class15.field_43);
        if (Class192.c() >= 15) {
            this.field_0 = this.a("getDamageVsEntity", true, Float.TYPE, new Class[0]);
            this.field_1 = this.b("material", true, Class15.field_156);
        } else {
            this.field_0 = this.a("func_150931_i", false, Float.TYPE, new Class[0]);
            this.field_1 = this.b("field_150933_b", false, Class15.field_156);
        }
    }

    private float method_0(Object object) {
        return this.field_0.f(object, new Object[0]);
    }

    private Object method_1(Object object) {
        return this.field_1.f(object);
    }

    static float method_2(Class625 class625, Object object) {
        return class625.method_0(object);
    }

    static Object method_3(Class625 class625, Object object) {
        return class625.method_1(object);
    }
}

