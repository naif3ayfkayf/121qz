/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class489;
import manthe.Class64;

public class Class652
extends Class489 {
    private final Class64 field_0 = this.b("keyBindAttack", true, Class15.field_11);
    private final Class64 field_1 = this.b("keyBindUseItem", true, Class15.field_11);
    private final Class64 field_2 = this.b("guiScale", true, Integer.TYPE);
    private final Class64 field_3 = this.b("keyBindInventory", true, Class15.field_11);
    private final Class64 field_4 = this.b("viewBobbing", true, Boolean.TYPE);
    private final Class64 field_5;
    private final Class64 field_6;
    private final Class64 field_7;
    private final Class64 field_8;
    private final Class64 field_9;
    private final Class64 field_10;
    private final Class64 field_11;
    private final Class64 field_12;
    private final Class64 field_13;
    private final Class64 field_14;
    private final Class64 field_15;
    private final Class64 field_16;
    private final Class64 field_17;
    private final Class64 field_18;
    private final Class64 field_19 = this.b("ofFastRender", false, Boolean.TYPE);
    private final Class64 field_20;
    private final Class64 field_21;

    public Class652() {
        super(Class15.field_10);
        this.field_12 = this.b("gammaSetting", true, Float.TYPE);
        this.field_21 = this.b("ofAaLevel", true, Integer.TYPE);
        this.field_17 = this.b("fboEnable", true, Boolean.TYPE);
        this.field_5 = this.b("keyBindForward", true, Class15.field_11);
        this.field_6 = this.b("keyBindBack", true, Class15.field_11);
        this.field_7 = this.b("keyBindLeft", true, Class15.field_11);
        this.field_8 = this.b("keyBindRight", true, Class15.field_11);
        this.field_9 = this.b("keyBindJump", true, Class15.field_11);
        this.field_10 = this.b("keyBindSneak", true, Class15.field_11);
        this.field_13 = this.b("keyBindSprint", true, Class15.field_11);
        this.field_14 = this.b("keyBindDrop", true, Class15.field_11);
        this.field_16 = this.b("hideGUI", true, Boolean.TYPE);
        this.field_20 = this.b("thirdPersonView", true, Integer.TYPE);
        this.field_15 = this.b("mouseSensitivity", true, Float.TYPE);
        this.field_18 = this.b("fovSetting", true, Float.TYPE);
        this.field_11 = Class192.c() > 13 ? this.b("clouds", true, Integer.TYPE) : this.b("clouds", true, Boolean.TYPE);
    }

    private Object method_0(Object object) {
        return this.field_0.f(object);
    }

    private Object method_1(Object object) {
        return this.field_1.f(object);
    }

    private Object method_2(Object object) {
        return this.field_5.f(object);
    }

    private Object method_3(Object object) {
        return this.field_6.f(object);
    }

    private Object method_4(Object object) {
        return this.field_7.f(object);
    }

    private Object method_5(Object object) {
        return this.field_8.f(object);
    }

    private Object method_6(Object object) {
        return this.field_9.f(object);
    }

    private Object method_7(Object object) {
        return this.field_10.f(object);
    }

    private Object method_8(Object object) {
        return this.field_13.f(object);
    }

    private Object method_9(Object object) {
        return this.field_14.f(object);
    }

    private int method_10(Object object) {
        return this.field_2.c(object);
    }

    private void method_11(Object object, int n) {
        this.field_2.a(object, n);
    }

    private Object method_12(Object object) {
        return this.field_3.f(object);
    }

    private boolean method_13(Object object) {
        return this.field_4.d(object);
    }

    private void method_14(Object object, boolean bl) {
        this.field_4.a(object, bl);
    }

    private boolean method_15(Object object) {
        if (this.field_19.d()) {
            return false;
        }
        return this.field_19.d(object);
    }

    private void method_16(Object object, boolean bl) {
        if (this.field_19.d()) {
            return;
        }
        this.field_19.a(object, bl);
    }

    private int method_17(Object object) {
        if (this.field_21.d()) {
            return 0;
        }
        return this.field_21.c(object);
    }

    private void method_18(Object object, boolean bl) {
        this.field_11.a(object, bl);
    }

    private boolean method_19(Object object) {
        return this.field_11.d(object);
    }

    private void method_20(Object object, int n) {
        this.field_11.a(object, n);
    }

    private int method_21(Object object) {
        return this.field_11.c(object);
    }

    private float method_22(Object object) {
        return this.field_12.b(object);
    }

    private void method_23(Object object, float f10) {
        this.field_12.a(object, f10);
    }

    private boolean method_24(Object object) {
        return this.field_16.d(object);
    }

    private void method_25(Object object, boolean bl) {
        this.field_16.a(object, bl);
    }

    private int method_26(Object object) {
        return this.field_20.c(object);
    }

    private void method_27(Object object, int n) {
        this.field_20.a(object, n);
    }

    private float method_28(Object object) {
        return this.field_15.b(object);
    }

    private boolean method_29(Object object) {
        return this.field_17.d(object);
    }

    private float method_30(Object object) {
        return this.field_18.b(object);
    }

    private void method_31(Object object, float f10) {
        this.field_18.a(object, f10);
    }

    static Object method_32(Class652 class652, Object object) {
        return class652.method_0(object);
    }

    static Object method_33(Class652 class652, Object object) {
        return class652.method_1(object);
    }

    static Object method_34(Class652 class652, Object object) {
        return class652.method_12(object);
    }

    static Object method_35(Class652 class652, Object object) {
        return class652.method_2(object);
    }

    static Object method_36(Class652 class652, Object object) {
        return class652.method_3(object);
    }

    static Object method_37(Class652 class652, Object object) {
        return class652.method_4(object);
    }

    static Object method_38(Class652 class652, Object object) {
        return class652.method_5(object);
    }

    static Object method_39(Class652 class652, Object object) {
        return class652.method_6(object);
    }

    static Object method_40(Class652 class652, Object object) {
        return class652.method_7(object);
    }

    static int method_41(Class652 class652, Object object) {
        return class652.method_10(object);
    }

    static void method_42(Class652 class652, Object object, int n) {
        class652.method_11(object, n);
    }

    static boolean method_43(Class652 class652, Object object) {
        return class652.method_13(object);
    }

    static void method_44(Class652 class652, Object object, boolean bl) {
        class652.method_14(object, bl);
    }

    static boolean method_45(Class652 class652, Object object) {
        return class652.method_15(object);
    }

    static void method_46(Class652 class652, Object object, boolean bl) {
        class652.method_16(object, bl);
    }

    static int method_47(Class652 class652, Object object) {
        return class652.method_21(object);
    }

    static boolean method_48(Class652 class652, Object object) {
        return class652.method_19(object);
    }

    static void method_49(Class652 class652, Object object, int n) {
        class652.method_20(object, n);
    }

    static void method_50(Class652 class652, Object object, boolean bl) {
        class652.method_18(object, bl);
    }

    static float method_51(Class652 class652, Object object) {
        return class652.method_22(object);
    }

    static void method_52(Class652 class652, Object object, float f10) {
        class652.method_23(object, f10);
    }

    static Object method_53(Class652 class652, Object object) {
        return class652.method_8(object);
    }

    static Object method_54(Class652 class652, Object object) {
        return class652.method_9(object);
    }

    static boolean method_55(Class652 class652, Object object) {
        return class652.method_24(object);
    }

    static void method_56(Class652 class652, Object object, boolean bl) {
        class652.method_25(object, bl);
    }

    static int method_57(Class652 class652, Object object) {
        return class652.method_26(object);
    }

    static void method_58(Class652 class652, Object object, int n) {
        class652.method_27(object, n);
    }

    static float method_59(Class652 class652, Object object) {
        return class652.method_28(object);
    }

    static int method_60(Class652 class652, Object object) {
        return class652.method_17(object);
    }

    static boolean method_61(Class652 class652, Object object) {
        return class652.method_29(object);
    }

    static float method_62(Class652 class652, Object object) {
        return class652.method_30(object);
    }

    static void method_63(Class652 class652, Object object, float f10) {
        class652.method_31(object, f10);
    }
}

