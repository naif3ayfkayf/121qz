/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class489;
import manthe.Class64;

public class Class706
extends Class489 {
    private final Class64 field_0;
    private final Class64 field_1;
    private Class64 field_2;

    public Class706() {
        super(Class15.field_75);
        if (Class192.c() >= 23) {
            this.field_1 = this.b("field_194148_c", false, Float.TYPE);
        } else {
            this.field_2 = this.b("timerSpeed", true, Float.TYPE);
            this.field_1 = this.b("elapsedPartialTicks", true, Float.TYPE);
        }
        this.field_0 = this.b("renderPartialTicks", true, Float.TYPE);
    }

    private void method_0(Object object, float f10) {
        this.field_2.a(object, f10);
    }

    private float method_1(Object object) {
        return this.field_0.b(object);
    }

    private float method_2(Object object) {
        return this.field_1.b(object);
    }

    static void method_3(Class706 class706, Object object, float f10) {
        class706.method_0(object, f10);
    }

    static float method_4(Class706 class706, Object object) {
        return class706.method_1(object);
    }

    static float method_5(Class706 class706, Object object) {
        return class706.method_2(object);
    }
}

