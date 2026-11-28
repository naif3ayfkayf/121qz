/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class515
extends Class489 {
    private final Class64 field_0 = this.b("red", false, Float.TYPE);
    private final Class64 field_1 = this.b("green", false, Float.TYPE);
    private final Class64 field_2 = this.b("blue", false, Float.TYPE);

    public Class515() {
        super(Class15.field_247);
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

    static float method_6(Class515 class515, Object object) {
        return class515.method_0(object);
    }

    static void method_7(Class515 class515, Object object, float f10) {
        class515.method_3(object, f10);
    }

    static float method_8(Class515 class515, Object object) {
        return class515.method_1(object);
    }

    static void method_9(Class515 class515, Object object, float f10) {
        class515.method_4(object, f10);
    }

    static float method_10(Class515 class515, Object object) {
        return class515.method_2(object);
    }

    static void method_11(Class515 class515, Object object, float f10) {
        class515.method_5(object, f10);
    }
}

