/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class489;
import manthe.Class64;

public class Class715
extends Class489 {
    private final Class64 field_0;
    private final Class64 field_1;
    private final Class64 field_2 = this.b("jump", true, Boolean.TYPE);
    private final Class64 field_3 = this.b("sneak", true, Boolean.TYPE);
    private Class64 field_4;
    private Class64 field_5;
    private Class64 field_6;
    private Class64 field_7;

    public Class715() {
        super(Class15.field_18);
        this.field_0 = this.b("moveStrafe", true, Float.TYPE);
        if (Class192.c() >= 23) {
            this.field_4 = this.b("forwardKeyDown", true, Boolean.TYPE);
            this.field_5 = this.b("backKeyDown", true, Boolean.TYPE);
            this.field_6 = this.b("leftKeyDown", true, Boolean.TYPE);
            this.field_7 = this.b("rightKeyDown", true, Boolean.TYPE);
            this.field_1 = this.b("field_192832_b", false, Float.TYPE);
        } else {
            this.field_1 = this.b("moveForward", true, Float.TYPE);
        }
    }

    private boolean method_0(Object object) {
        return this.field_4.d(object);
    }

    private void method_1(Object object, boolean bl) {
        this.field_4.a(object, bl);
    }

    private boolean method_2(Object object) {
        return this.field_5.d(object);
    }

    private void method_3(Object object, boolean bl) {
        this.field_5.a(object, bl);
    }

    private boolean method_4(Object object) {
        return this.field_6.d(object);
    }

    private void method_5(Object object, boolean bl) {
        this.field_6.a(object, bl);
    }

    private boolean method_6(Object object) {
        return this.field_4.d(object);
    }

    private void method_7(Object object, boolean bl) {
        this.field_7.a(object, bl);
    }

    private boolean method_8(Object object) {
        return this.field_2.d(object);
    }

    private boolean method_9(Object object) {
        return this.field_3.d(object);
    }

    private void method_10(Object object, boolean bl) {
        this.field_2.a(object, bl);
    }

    private void method_11(Object object, boolean bl) {
        this.field_3.a(object, bl);
    }

    private float method_12(Object object) {
        return this.field_0.b(object);
    }

    private float method_13(Object object) {
        return this.field_1.b(object);
    }

    private void method_14(Object object, float f10) {
        this.field_0.a(object, f10);
    }

    private void method_15(Object object, float f10) {
        this.field_1.a(object, f10);
    }

    static boolean method_16(Class715 class715, Object object) {
        return class715.method_0(object);
    }

    static void method_17(Class715 class715, Object object, boolean bl) {
        class715.method_1(object, bl);
    }

    static boolean method_18(Class715 class715, Object object) {
        return class715.method_2(object);
    }

    static void method_19(Class715 class715, Object object, boolean bl) {
        class715.method_3(object, bl);
    }

    static boolean method_20(Class715 class715, Object object) {
        return class715.method_4(object);
    }

    static void method_21(Class715 class715, Object object, boolean bl) {
        class715.method_5(object, bl);
    }

    static boolean method_22(Class715 class715, Object object) {
        return class715.method_6(object);
    }

    static void method_23(Class715 class715, Object object, boolean bl) {
        class715.method_7(object, bl);
    }

    static float method_24(Class715 class715, Object object) {
        return class715.method_12(object);
    }

    static void method_25(Class715 class715, Object object, float f10) {
        class715.method_14(object, f10);
    }

    static float method_26(Class715 class715, Object object) {
        return class715.method_13(object);
    }

    static void method_27(Class715 class715, Object object, float f10) {
        class715.method_15(object, f10);
    }

    static boolean method_28(Class715 class715, Object object) {
        return class715.method_8(object);
    }

    static void method_29(Class715 class715, Object object, boolean bl) {
        class715.method_10(object, bl);
    }

    static boolean method_30(Class715 class715, Object object) {
        return class715.method_9(object);
    }

    static void method_31(Class715 class715, Object object, boolean bl) {
        class715.method_11(object, bl);
    }
}

