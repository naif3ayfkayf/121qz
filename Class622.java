/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class622
extends Class489 {
    private final Class64 field_0;
    private final Class64 field_1;
    private final Class64 field_2;
    private final Class64 field_3;
    private final Class64 field_4;
    private final Class64 field_5;
    private final Class64 field_6;
    private final Class64 field_7;
    private final Class228 field_8;
    public final Class228 field_9;
    private Class64 field_10;

    public Class622() {
        super(Class15.field_33);
        if (Class192.c() > 13) {
            this.field_0 = this.b("renderPosX", true, Double.TYPE);
            this.field_1 = this.b("renderPosY", true, Double.TYPE);
            this.field_2 = this.b("renderPosZ", true, Double.TYPE);
        } else {
            this.field_0 = this.a("renderPosX", true, Double.TYPE);
            this.field_1 = this.a("renderPosY", true, Double.TYPE);
            this.field_2 = this.a("renderPosZ", true, Double.TYPE);
            this.field_10 = this.a("instance", true, Class15.field_33);
        }
        this.field_3 = this.b("playerViewX", true, Float.TYPE);
        this.field_4 = this.b("playerViewY", true, Float.TYPE);
        this.field_5 = this.b("viewerPosX", true, Double.TYPE);
        this.field_6 = this.b("viewerPosY", true, Double.TYPE);
        this.field_7 = this.b("viewerPosZ", true, Double.TYPE);
        this.field_8 = this.a("getEntityRenderObject", true, Class15.field_132, new Class[]{Class15.field_2});
        this.field_9 = this.a("doRenderEntity", true, Boolean.TYPE, new Class[]{Class15.field_2, Double.TYPE, Double.TYPE, Double.TYPE, Float.TYPE, Float.TYPE, Boolean.TYPE});
    }

    private double method_0(Object object) {
        return this.field_0.g(object);
    }

    private double method_1(Object object) {
        return this.field_1.g(object);
    }

    private double method_2(Object object) {
        return this.field_2.g(object);
    }

    private Object method_3() {
        return this.field_10.f(null);
    }

    private float method_4(Object object) {
        return this.field_3.b(object);
    }

    private float method_5(Object object) {
        return this.field_4.b(object);
    }

    private double method_6(Object object) {
        return this.field_5.g(object);
    }

    private double method_7(Object object) {
        return this.field_6.g(object);
    }

    private double method_8(Object object) {
        return this.field_7.g(object);
    }

    private Object method_9(Object object, Object object2) {
        return this.field_8.e(object, object2);
    }

    static Object method_10(Class622 class622) {
        return class622.method_3();
    }

    static float method_11(Class622 class622, Object object) {
        return class622.method_4(object);
    }

    static float method_12(Class622 class622, Object object) {
        return class622.method_5(object);
    }

    static double method_13(Class622 class622, Object object) {
        return class622.method_6(object);
    }

    static double method_14(Class622 class622, Object object) {
        return class622.method_7(object);
    }

    static double method_15(Class622 class622, Object object) {
        return class622.method_8(object);
    }

    static Object method_16(Class622 class622, Object object, Object object2) {
        return class622.method_9(object, object2);
    }
}

