/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class502
extends Class489 {
    private final Class64 field_0 = this.b("density", false, Float.TYPE);

    public Class502() {
        super(Class15.field_245);
    }

    private float method_0(Object object) {
        return this.field_0.b(object);
    }

    private void method_1(Object object, float f10) {
        this.field_0.a(object, f10);
    }

    static float method_2(Class502 class502, Object object) {
        return class502.method_0(object);
    }

    static void method_3(Class502 class502, Object object, float f10) {
        class502.method_1(object, f10);
    }
}

