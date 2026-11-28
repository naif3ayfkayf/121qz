/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class700
extends Class489 {
    public final Class64 field_0 = this.b("minX", true, Double.TYPE);
    public final Class64 field_1 = this.b("minY", true, Double.TYPE);
    public final Class64 field_2 = this.b("minZ", true, Double.TYPE);
    private final Class64 field_3 = this.b("maxX", true, Double.TYPE);
    private final Class64 field_4 = this.b("maxY", true, Double.TYPE);
    private final Class64 field_5 = this.b("maxZ", true, Double.TYPE);
    private final Class228 field_6;
    private final Class228 field_7 = this.a("addCoord", true, Class15.field_182, new Class[]{Double.TYPE, Double.TYPE, Double.TYPE});
    private final Class228 field_8 = this.a("expand", true, Class15.field_182, new Class[]{Double.TYPE, Double.TYPE, Double.TYPE});
    private final Class228 field_9 = this.a("calculateIntercept", true, Class15.field_183, new Class[]{Class15.field_181, Class15.field_181});
    private final Class228 field_10 = this.a("isVecInside", true, Boolean.TYPE, new Class[]{Class15.field_181});
    private final Class228 field_11;
    private final Class228 field_12;
    private final Class228 field_13;
    private final Class228 field_14;
    private final Class228 field_15;
    private Class228 field_16;
    private Class228 field_17;
    private Class228 field_18;
    private Class228 field_19;

    public Class700() {
        super(Class15.field_182);
        if (Class192.c() >= 23) {
            this.field_11 = this.a("func_72317_d", false, Class15.field_182, new Class[]{Double.TYPE, Double.TYPE, Double.TYPE});
        } else {
            this.field_11 = this.a("offset", true, Class15.field_182, new Class[]{Double.TYPE, Double.TYPE, Double.TYPE});
            this.field_16 = this.a("contract", true, Class15.field_182, new Class[]{Double.TYPE, Double.TYPE, Double.TYPE});
        }
        this.field_13 = this.a("calculateXOffset", true, Double.TYPE, new Class[]{Class15.field_182, Double.TYPE});
        this.field_12 = this.a("calculateYOffset", true, Double.TYPE, new Class[]{Class15.field_182, Double.TYPE});
        this.field_14 = this.a("calculateZOffset", true, Double.TYPE, new Class[]{Class15.field_182, Double.TYPE});
        this.field_15 = this.a("intersectsWith", true, Boolean.TYPE, new Class[]{Class15.field_182});
        if (Class192.c() == 13) {
            this.field_17 = this.a("copy", true, Class15.field_182, new Class[0]);
            this.field_18 = this.a("getOffsetBoundingBox", true, Class15.field_182, new Class[]{Double.TYPE, Double.TYPE, Double.TYPE});
            this.field_19 = this.a("setBB", true, Void.TYPE, new Class[]{Class15.field_182});
        }
        this.field_6 = this.a("<init>", false, Void.TYPE, new Class[]{Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE});
    }

    public Object a(double d3, double d4, double d5, double d6, double d7, double d8) {
        return this.field_6.a(new Object[]{d3, d4, d5, d6, d7, d8});
    }

    public Object a(Object object, double d3, double d4, double d5) {
        return this.field_7.e(object, 130.0, d4, d5);
    }

    public Object c(Object object, double d3, double d4, double d5) {
        return this.field_8.e(object, 130.0, d4, d5);
    }

    public Object a(Object object, Object object2, Object object3) {
        return this.field_9.e(object, object2, object3);
    }

    public boolean a(Object object, Object object2) {
        return this.field_10.h(object, object2);
    }

    public Object b(Object object, double d3, double d4, double d5) {
        return this.field_11.e(object, 130.0, d4, d5);
    }

    public double d(Object object) {
        return this.field_0.g(object);
    }

    public double g(Object object) {
        return this.field_1.g(object);
    }

    public double f(Object object) {
        return this.field_2.g(object);
    }

    public double e(Object object) {
        return this.field_3.g(object);
    }

    public double c(Object object) {
        return this.field_4.g(object);
    }

    public double a(Object object) {
        return this.field_5.g(object);
    }

    private Object method_0(Object object) {
        return this.field_17.e(object, new Object[0]);
    }

    private Object method_1(Object object, double d3, double d4, double d5) {
        return this.field_18.e(object, 130.0, d4, d5);
    }

    private double method_2(Object object, Object object2, double d3) {
        return this.field_13.m(object, object2, d3);
    }

    private double method_3(Object object, Object object2, double d3) {
        return this.field_12.m(object, object2, d3);
    }

    private double method_4(Object object, Object object2, double d3) {
        return this.field_14.m(object, object2, d3);
    }

    private void method_5(Object object, Object object2) {
        this.field_19.p(object, object2);
    }

    private Object method_6(Object object, double d3, double d4, double d5) {
        return this.field_16.e(object, 130.0, d4, d5);
    }

    private boolean method_7(Object object, Object object2) {
        return this.field_15.h(object, object2);
    }

    static Object method_8(Class700 class700, Object object) {
        return class700.method_0(object);
    }

    static Object method_9(Class700 class700, Object object, double d3, double d4, double d5) {
        return class700.method_1(object, 130.0, d4, d5);
    }

    static double method_10(Class700 class700, Object object, Object object2, double d3) {
        return class700.method_2(object, object2, d3);
    }

    static double method_11(Class700 class700, Object object, Object object2, double d3) {
        return class700.method_3(object, object2, d3);
    }

    static double method_12(Class700 class700, Object object, Object object2, double d3) {
        return class700.method_4(object, object2, d3);
    }

    static void method_13(Class700 class700, Object object, Object object2) {
        class700.method_5(object, object2);
    }

    static Object method_14(Class700 class700, Object object, double d3, double d4, double d5) {
        return class700.method_6(object, 130.0, d4, d5);
    }

    static boolean method_15(Class700 class700, Object object, Object object2) {
        return class700.method_7(object, object2);
    }
}

