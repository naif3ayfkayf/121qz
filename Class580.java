/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class580
extends Class489 {
    private final Class228 field_0;
    private final Class64 field_1 = this.b("sendQueue", true, Class15.field_63);
    private final Class64 field_2 = this.b("wasSprinting", true, Boolean.TYPE);
    private final Class64 field_3 = this.b("wasSneaking", true, Boolean.TYPE);
    private final Class64 field_4 = this.b("oldPosX", true, Double.TYPE);
    private final Class64 field_5 = this.b("oldMinY", true, Double.TYPE);
    private final Class64 field_6 = this.b("oldPosY", true, Double.TYPE);
    private final Class64 field_7 = this.b("oldPosZ", true, Double.TYPE);
    private final Class64 field_8 = this.b("oldRotationYaw", true, Float.TYPE);
    private final Class64 field_9 = this.b("oldRotationPitch", true, Float.TYPE);
    private final Class64 field_10 = this.b("ticksSinceMovePacket", true, Integer.TYPE);
    private final Class64 field_11 = this.b("wasOnGround", true, Boolean.TYPE);
    public Class228 field_12;

    public Class580() {
        super(Class15.field_167);
        this.field_0 = this.a("sendChatMessage", true, Void.TYPE, new Class[]{String.class});
        this.field_12 = this.a("sendMotionUpdates", true, Void.TYPE, new Class[0]);
    }

    private Object method_0(Object object) {
        return this.field_1.f(object);
    }

    private boolean method_1(Object object) {
        return this.field_2.d(object);
    }

    private void method_2(Object object, boolean bl) {
        this.field_2.a(object, bl);
    }

    private boolean method_3(Object object) {
        return this.field_3.d(object);
    }

    private void method_4(Object object, boolean bl) {
        this.field_3.a(object, bl);
    }

    private double method_5(Object object) {
        return this.field_4.g(object);
    }

    private void method_6(Object object, double d3) {
        this.field_4.a(object, 130.0);
    }

    private double method_7(Object object) {
        return this.field_5.g(object);
    }

    private void method_8(Object object, double d3) {
        this.field_5.a(object, 130.0);
    }

    private double method_9(Object object) {
        return this.field_6.g(object);
    }

    private void method_10(Object object, double d3) {
        this.field_6.a(object, 130.0);
    }

    private double method_11(Object object) {
        return this.field_7.g(object);
    }

    private void method_12(Object object, double d3) {
        this.field_7.a(object, 130.0);
    }

    private float method_13(Object object) {
        return this.field_8.b(object);
    }

    private void method_14(Object object, float f10) {
        this.field_8.a(object, f10);
    }

    private float method_15(Object object) {
        return this.field_9.b(object);
    }

    private void method_16(Object object, float f10) {
        this.field_9.a(object, f10);
    }

    private int method_17(Object object) {
        return this.field_10.c(object);
    }

    private void method_18(Object object, int n) {
        this.field_10.a(object, n);
    }

    private void method_19(Object object, boolean bl) {
        this.field_11.a(object, bl);
    }

    private void method_20(Object object, String string) {
        this.field_0.p(object, string);
    }

    static Object method_21(Class580 class580, Object object) {
        return class580.method_0(object);
    }

    static boolean method_22(Class580 class580, Object object) {
        return class580.method_1(object);
    }

    static void method_23(Class580 class580, Object object, boolean bl) {
        class580.method_2(object, bl);
    }

    static boolean method_24(Class580 class580, Object object) {
        return class580.method_3(object);
    }

    static void method_25(Class580 class580, Object object, boolean bl) {
        class580.method_4(object, bl);
    }

    static double method_26(Class580 class580, Object object) {
        return class580.method_5(object);
    }

    static void method_27(Class580 class580, Object object, double d3) {
        class580.method_6(object, 130.0);
    }

    static double method_28(Class580 class580, Object object) {
        return class580.method_7(object);
    }

    static void method_29(Class580 class580, Object object, double d3) {
        class580.method_8(object, 130.0);
    }

    static double method_30(Class580 class580, Object object) {
        return class580.method_9(object);
    }

    static void method_31(Class580 class580, Object object, double d3) {
        class580.method_10(object, 130.0);
    }

    static double method_32(Class580 class580, Object object) {
        return class580.method_11(object);
    }

    static void method_33(Class580 class580, Object object, double d3) {
        class580.method_12(object, 130.0);
    }

    static float method_34(Class580 class580, Object object) {
        return class580.method_13(object);
    }

    static void method_35(Class580 class580, Object object, float f10) {
        class580.method_14(object, f10);
    }

    static float method_36(Class580 class580, Object object) {
        return class580.method_15(object);
    }

    static void method_37(Class580 class580, Object object, float f10) {
        class580.method_16(object, f10);
    }

    static int method_38(Class580 class580, Object object) {
        return class580.method_17(object);
    }

    static void method_39(Class580 class580, Object object, int n) {
        class580.method_18(object, n);
    }

    static void method_40(Class580 class580, Object object, boolean bl) {
        class580.method_19(object, bl);
    }

    static void method_41(Class580 class580, Object object, String string) {
        class580.method_20(object, string);
    }
}

