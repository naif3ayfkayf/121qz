/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class568
extends Class489 {
    private final Class228 field_0;
    private final Class64 field_1 = this.b("movementInput", true, Class15.field_18);
    public Class228 field_2;
    public Class228 field_3;
    public Class228 field_4;
    private Class64 field_5;
    private Class64 field_6;
    private Class64 field_7;
    private Class64 field_8;
    private Class64 field_9;
    private Class64 field_10;
    private Class64 field_11;
    private Class64 field_12;
    private Class64 field_13;
    private Class64 field_14;
    private static String field_15;

    public Class568() {
        super(Class15.field_4);
        if (Class192.c() > 13) {
            if (Class192.c() >= 23) {
                this.field_5 = this.b("field_191988_bg", false, Float.TYPE);
                this.field_6 = this.b("connection", true, Class15.field_63);
            } else {
                this.field_6 = this.b("sendQueue", true, Class15.field_63);
            }
            this.field_7 = this.b("lastReportedPosX", true, Double.TYPE);
            this.field_8 = this.b("lastReportedPosY", true, Double.TYPE);
            this.field_9 = this.b("lastReportedPosZ", true, Double.TYPE);
            this.field_10 = this.b("lastReportedYaw", true, Float.TYPE);
            this.field_11 = this.b("lastReportedPitch", true, Float.TYPE);
            this.field_12 = this.b("serverSneakState", true, Boolean.TYPE);
            this.field_13 = this.b("serverSprintState", true, Boolean.TYPE);
            this.field_14 = this.b("positionUpdateTicks", true, Integer.TYPE);
            this.field_2 = this.a("sendChatMessage", true, Void.TYPE, new Class[]{String.class});
            this.field_3 = this.a("onUpdateWalkingPlayer", true, Void.TYPE, new Class[0]);
        }
        this.field_0 = this.a("setSprinting", true, Void.TYPE, new Class[]{Boolean.TYPE});
        this.field_4 = this.a("playSound", true, Void.TYPE, new Class[]{String.class, Float.TYPE, Float.TYPE});
    }

    public float c(Object object) {
        return this.field_5.b(object);
    }

    public void c(Object object, float f10) {
        this.field_5.a(object, f10);
    }

    public Object b(Object object) {
        return this.field_1.f(object);
    }

    private Object method_0(Object object) {
        return this.field_6.f(object);
    }

    private double method_1(Object object) {
        return this.field_7.g(object);
    }

    private double method_2(Object object) {
        return this.field_8.g(object);
    }

    private double method_3(Object object) {
        return this.field_9.g(object);
    }

    private float method_4(Object object) {
        return this.field_10.b(object);
    }

    private float method_5(Object object) {
        return this.field_11.b(object);
    }

    private boolean method_6(Object object) {
        return this.field_12.d(object);
    }

    private boolean method_7(Object object) {
        return this.field_13.d(object);
    }

    private void method_8(Object object, double d3) {
        this.field_7.a(object, 130.0);
    }

    private void method_9(Object object, double d3) {
        this.field_8.a(object, 130.0);
    }

    private void method_10(Object object, double d3) {
        this.field_9.a(object, 130.0);
    }

    private void method_11(Object object, float f10) {
        this.field_10.a(object, f10);
    }

    private void method_12(Object object, float f10) {
        this.field_11.a(object, f10);
    }

    private void method_13(Object object, boolean bl) {
        this.field_12.a(object, bl);
    }

    private void method_14(Object object, boolean bl) {
        this.field_13.a(object, bl);
    }

    private int method_15(Object object) {
        return this.field_14.c(object);
    }

    private void method_16(Object object, int n) {
        this.field_14.a(object, n);
    }

    private void method_17(Object object, boolean bl) {
        this.field_0.p(object, bl);
    }

    private void method_18(Object object, String string) {
        this.field_2.p(object, string);
    }

    static Object method_19(Class568 class568, Object object) {
        return class568.method_0(object);
    }

    static double method_20(Class568 class568, Object object) {
        return class568.method_1(object);
    }

    static void method_21(Class568 class568, Object object, double d3) {
        class568.method_8(object, 130.0);
    }

    static double method_22(Class568 class568, Object object) {
        return class568.method_2(object);
    }

    static void method_23(Class568 class568, Object object, double d3) {
        class568.method_9(object, 130.0);
    }

    static double method_24(Class568 class568, Object object) {
        return class568.method_3(object);
    }

    static void method_25(Class568 class568, Object object, double d3) {
        class568.method_10(object, 130.0);
    }

    static float method_26(Class568 class568, Object object) {
        return class568.method_4(object);
    }

    static void method_27(Class568 class568, Object object, float f10) {
        class568.method_11(object, f10);
    }

    static float method_28(Class568 class568, Object object) {
        return class568.method_5(object);
    }

    static void method_29(Class568 class568, Object object, float f10) {
        class568.method_12(object, f10);
    }

    static boolean method_30(Class568 class568, Object object) {
        return class568.method_6(object);
    }

    static void method_31(Class568 class568, Object object, boolean bl) {
        class568.method_13(object, bl);
    }

    static boolean method_32(Class568 class568, Object object) {
        return class568.method_7(object);
    }

    static void method_33(Class568 class568, Object object, boolean bl) {
        class568.method_14(object, bl);
    }

    static int method_34(Class568 class568, Object object) {
        return class568.method_15(object);
    }

    static void method_35(Class568 class568, Object object, int n) {
        class568.method_16(object, n);
    }

    static void method_36(Class568 class568, Object object, boolean bl) {
        class568.method_17(object, bl);
    }

    static void method_37(Class568 class568, Object object, String string) {
        class568.method_18(object, string);
    }

    public static void b(String string) {
        field_15 = string;
    }

    public static String d() {
        return field_15;
    }

    static {
        if (Class568.d() == null) {
            Class568.b("gUzzvb");
        }
    }
}

