/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class281;
import manthe.Class489;
import manthe.Class64;

public class Class601
extends Class489 {
    private final Class228 field_0 = this.a("<init>", false, Void.TYPE, new Class[]{Class15.field_12, Class15.field_88});
    private final Class64 field_1 = this.b("inventory", true, Class15.field_25);
    private final Class64 field_2 = this.b("inventoryContainer", true, Class15.field_31);
    private final Class64 field_3 = this.b("capabilities", true, Class15.field_103);
    private final Class64 field_4 = this.b("openContainer", true, Class15.field_31);
    private final Class64 field_5 = this.b("fishEntity", true, Class15.field_139);
    private final Class64 field_6 = this.b("sleeping", true, Boolean.TYPE);
    private final Class64 field_7 = this.b("field_71094_bP", true, Double.TYPE);
    private final Class64 field_8 = this.b("field_71095_bQ", true, Double.TYPE);
    private final Class64 field_9 = this.b("field_71085_bR", true, Double.TYPE);
    private final Class64 field_10 = this.b("field_71091_bM", true, Double.TYPE);
    private final Class64 field_11 = this.b("field_71096_bN", true, Double.TYPE);
    private final Class64 field_12 = this.b("field_71097_bO", true, Double.TYPE);
    private final Class228 field_13;
    private final Class228 field_14;
    private final Class228 field_15;
    private final Class228 field_16;
    private final Class228 field_17;
    private final Class228 field_18;
    private final Class228 field_19;
    private final Class228 field_20;
    private final Class228 field_21;
    private final Class228 field_22;
    private final Class228 field_23;
    private Class228 field_24;
    private Class228 field_25;
    private Class228 field_26;
    private Class228 field_27;
    private Class228 field_28;

    public Class601() {
        super(Class15.field_3);
        if (Class192.c() >= 23) {
            this.field_28 = this.a("resetCooldown", true, Void.TYPE, new Class[0]);
            this.field_27 = this.a("getCooledAttackStrength", true, Float.TYPE, new Class[]{Float.TYPE});
            this.field_16 = this.a(Class15.field_15, "getHeldItemMainhand", true, Class15.field_26, new Class[0]);
            this.field_19 = this.a(Class15.field_15, "isActiveItemStackBlocking", true, Boolean.TYPE, new Class[0]);
            this.field_20 = this.a(Class15.field_15, "getItemInUseCount", true, Integer.TYPE, new Class[0]);
            this.field_21 = this.a(Class15.field_4, "isHandActive", true, Boolean.TYPE, new Class[0]);
            this.field_22 = this.a(Class15.field_15, "getItemInUseMaxCount", true, Integer.TYPE, new Class[0]);
        } else {
            this.field_16 = this.a("getCurrentEquippedItem", true, Class15.field_26, new Class[0]);
            this.field_19 = this.a("isBlocking", true, Boolean.TYPE, new Class[0]);
            this.field_20 = this.a("getItemInUseCount", true, Integer.TYPE, new Class[0]);
            this.field_21 = this.a("isUsingItem", true, Boolean.TYPE, new Class[0]);
            this.field_25 = this.a("setItemInUse", true, Void.TYPE, new Class[]{Class15.field_26, Integer.TYPE});
            this.field_22 = this.a("getItemInUseDuration", true, Integer.TYPE, new Class[0]);
        }
        this.field_23 = this.a("getAIMoveSpeed", true, Float.TYPE, new Class[0]);
        this.field_13 = this.a("closeScreen", true, Void.TYPE, new Class[0]);
        this.field_14 = this.a("attackTargetEntityWithCurrentItem", true, Void.TYPE, new Class[]{Class15.field_2});
        this.field_15 = this.a("getFoodStats", true, Class15.field_76, new Class[0]);
        this.field_17 = this.a("getTeam", true, Class15.field_83, new Class[0]);
        this.field_18 = this.a("getGameProfile", true, Class15.field_88, new Class[0]);
        if (!Class281.field_1) {
            this.field_24 = this.a("refreshDisplayName", false, Void.TYPE, new Class[0]);
        }
    }

    private Object method_0(Object object, Object object2) {
        return this.field_0.a(new Object[]{object, object2});
    }

    private float method_1(Object object) {
        return this.field_23.f(object, new Object[0]);
    }

    private boolean method_2(Object object) {
        return this.field_6.d(object);
    }

    private void method_3(Object object) {
        this.field_13.p(object, new Object[0]);
    }

    private void method_4(Object object, Object object2, int n) {
        this.field_25.p(object, object2, n);
    }

    private void method_5(Object object) {
    }

    public Object f(Object object) {
        return this.field_1.f(object);
    }

    private Object method_6(Object object) {
        return this.field_2.f(object);
    }

    private void method_7(Object object, Object object2) {
        this.field_14.p(object, object2);
    }

    private Object method_8(Object object) {
        return this.field_5.f(object);
    }

    private int method_9(Object object) {
        return this.field_22.o(object, new Object[0]);
    }

    private Object method_10(Object object) {
        return this.field_15.e(object, new Object[0]);
    }

    private Object method_11(Object object) {
        return this.field_16.e(object, new Object[0]);
    }

    private float method_12(Object object, float f10) {
        return this.field_27.f(object, Float.valueOf(f10));
    }

    private void method_13(Object object) {
        this.field_28.p(object, new Object[0]);
    }

    private Object method_14(Object object) {
        return this.field_17.e(object, new Object[0]);
    }

    private Object method_15(Object object) {
        return this.field_18.e(object, new Object[0]);
    }

    private Object method_16(Object object) {
        return this.field_3.f(object);
    }

    private Object method_17(Object object) {
        return this.field_4.f(object);
    }

    private boolean method_18(Object object) {
        return this.field_19.h(object, new Object[0]);
    }

    private void method_19(Object object) {
        this.field_24.p(object, new Object[0]);
    }

    private int method_20(Object object) {
        return this.field_20.o(object, new Object[0]);
    }

    private boolean method_21(Object object) {
        return this.field_21.h(object, new Object[0]);
    }

    private double method_22(Object object) {
        return this.field_7.g(object);
    }

    private double method_23(Object object) {
        return this.field_8.g(object);
    }

    private double method_24(Object object) {
        return this.field_9.g(object);
    }

    private double method_25(Object object) {
        return this.field_10.g(object);
    }

    private double method_26(Object object) {
        return this.field_11.g(object);
    }

    private double method_27(Object object) {
        return this.field_12.g(object);
    }

    private void method_28(Object object, double d3) {
        this.field_7.a(object, 130.0);
    }

    private void method_29(Object object, double d3) {
        this.field_8.a(object, 130.0);
    }

    private void method_30(Object object, double d3) {
        this.field_9.a(object, 130.0);
    }

    private void method_31(Object object, double d3) {
        this.field_10.a(object, 130.0);
    }

    private void method_32(Object object, double d3) {
        this.field_11.a(object, 130.0);
    }

    private void method_33(Object object, double d3) {
        this.field_12.a(object, 130.0);
    }

    static Object method_34(Class601 class601, Object object, Object object2) {
        return class601.method_0(object, object2);
    }

    static float method_35(Class601 class601, Object object) {
        return class601.method_1(object);
    }

    static boolean method_36(Class601 class601, Object object) {
        return class601.method_2(object);
    }

    static void method_37(Class601 class601, Object object) {
        class601.method_3(object);
    }

    static void method_38(Class601 class601, Object object, Object object2, int n) {
        class601.method_4(object, object2, n);
    }

    static int method_39(Class601 class601, Object object) {
        return class601.method_9(object);
    }

    static Object method_40(Class601 class601, Object object) {
        return class601.method_6(object);
    }

    static void method_41(Class601 class601, Object object, Object object2) {
        class601.method_7(object, object2);
    }

    static Object method_42(Class601 class601, Object object) {
        return class601.method_8(object);
    }

    static Object method_43(Class601 class601, Object object) {
        return class601.method_10(object);
    }

    static Object method_44(Class601 class601, Object object) {
        return class601.method_11(object);
    }

    static Object method_45(Class601 class601, Object object) {
        return class601.method_15(object);
    }

    static Object method_46(Class601 class601, Object object) {
        return class601.method_14(object);
    }

    static Object method_47(Class601 class601, Object object) {
        return class601.method_16(object);
    }

    static Object method_48(Class601 class601, Object object) {
        return class601.method_17(object);
    }

    static float method_49(Class601 class601, Object object, float f10) {
        return class601.method_12(object, f10);
    }

    static void method_50(Class601 class601, Object object) {
        class601.method_13(object);
    }

    static boolean method_51(Class601 class601, Object object) {
        return class601.method_18(object);
    }

    static boolean method_52(Class601 class601, Object object) {
        return class601.method_21(object);
    }

    static void method_53(Class601 class601, Object object) {
        class601.method_19(object);
    }

    static int method_54(Class601 class601, Object object) {
        return class601.method_20(object);
    }

    static double method_55(Class601 class601, Object object) {
        return class601.method_22(object);
    }

    static void method_56(Class601 class601, Object object, double d3) {
        class601.method_28(object, 130.0);
    }

    static double method_57(Class601 class601, Object object) {
        return class601.method_23(object);
    }

    static void method_58(Class601 class601, Object object, double d3) {
        class601.method_29(object, 130.0);
    }

    static double method_59(Class601 class601, Object object) {
        return class601.method_24(object);
    }

    static void method_60(Class601 class601, Object object, double d3) {
        class601.method_30(object, 130.0);
    }

    static double method_61(Class601 class601, Object object) {
        return class601.method_25(object);
    }

    static void method_62(Class601 class601, Object object, double d3) {
        class601.method_31(object, 130.0);
    }

    static double method_63(Class601 class601, Object object) {
        return class601.method_26(object);
    }

    static void method_64(Class601 class601, Object object, double d3) {
        class601.method_32(object, 130.0);
    }

    static double method_65(Class601 class601, Object object) {
        return class601.method_27(object);
    }

    static void method_66(Class601 class601, Object object, double d3) {
        class601.method_33(object, 130.0);
    }
}

