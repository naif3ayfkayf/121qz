/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class281;
import manthe.Class489;
import manthe.Class64;

public class Class710
extends Class489 {
    private final Class64 field_0 = this.b("field_149152_f", Class281.field_1, Float.TYPE);
    private final Class64 field_1 = this.b("field_149153_g", Class281.field_1, Float.TYPE);
    private final Class64 field_2 = this.b("field_149159_h", Class281.field_1, Float.TYPE);

    public Class710() {
        super(Class15.field_206);
    }

    private float method_0(Object object) {
        return this.field_0.b(object);
    }

    private float method_1(Object object) {
        return this.field_1.b(object);
    }

    private float method_2(Object object) {
        return this.field_2.b(object);
    }

    private void method_3(Object object, float f10) {
        this.field_0.a(object, f10);
    }

    private void method_4(Object object, float f10) {
        this.field_1.a(object, f10);
    }

    private void method_5(Object object, float f10) {
        this.field_2.a(object, f10);
    }

    static float method_6(Class710 class710, Object object) {
        return class710.method_0(object);
    }

    static void method_7(Class710 class710, Object object, float f10) {
        class710.method_3(object, f10);
    }

    static float method_8(Class710 class710, Object object) {
        return class710.method_1(object);
    }

    static void method_9(Class710 class710, Object object, float f10) {
        class710.method_4(object, f10);
    }

    static float method_10(Class710 class710, Object object) {
        return class710.method_2(object);
    }

    static void method_11(Class710 class710, Object object, float f10) {
        class710.method_5(object, f10);
    }
}

