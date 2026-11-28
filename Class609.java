/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class609
extends Class489 {
    private Class64 field_0;
    private final Class64 field_1 = Class192.c() >= 23 ? this.a("INSTANCE", true, Class15.field_44) : this.a("instance", true, Class15.field_44);
    private final Class228 field_2;
    private Class64 field_3;
    private Class228 field_4;
    private Class228 field_5;
    private Class228 field_6;
    private Class228 field_7;
    private Class228 field_8;

    public Class609() {
        super(Class15.field_44);
        if (Class192.c() > 13) {
            this.field_3 = this.b("worldRenderer", true, Class15.field_203);
            this.field_2 = this.a("draw", true, Void.TYPE, new Class[0]);
        } else {
            this.field_0 = this.b("renderingChunk", true, Boolean.TYPE);
            this.field_8 = this.a("setColorRGBA", true, Void.TYPE, new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
            this.field_4 = this.a("startDrawingQuads", true, Void.TYPE, new Class[0]);
            this.field_5 = this.a("addVertex", true, Void.TYPE, new Class[]{Double.TYPE, Double.TYPE, Double.TYPE});
            this.field_2 = this.a("draw", true, Integer.TYPE, new Class[0]);
            this.field_6 = this.a("startDrawing", true, Void.TYPE, new Class[]{Integer.TYPE});
            this.field_7 = this.a("addVertexWithUV", true, Void.TYPE, new Class[]{Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE});
        }
    }

    private Object method_0() {
        return this.field_1.f(null);
    }

    private Object method_1(Object object) {
        return this.field_3.f(object);
    }

    private void method_2(Object object) {
        this.field_2.p(object, new Object[0]);
    }

    private void method_3(Object object) {
        this.field_4.p(object, new Object[0]);
    }

    private void method_4(Object object, double d3, double d4, double d5) {
        this.field_5.p(object, 130.0, d4, d5);
    }

    private void method_5(Object object, double d3, double d4, double d5, double d6, double d7) {
        this.field_7.p(object, 130.0, d4, d5, d6, d7);
    }

    private void method_6(Object object, int n) {
        this.field_6.p(object, n);
    }

    public boolean a(Object object) {
        return this.field_0.d(object);
    }

    public void a(Object object, int n, int n6, int n10, int n11) {
        this.field_8.p(object, n, n6, n10, n11);
    }

    static Object method_7(Class609 class609) {
        return class609.method_0();
    }

    static Object method_8(Class609 class609, Object object) {
        return class609.method_1(object);
    }

    static void method_9(Class609 class609, Object object) {
        class609.method_2(object);
    }

    static void method_10(Class609 class609, Object object) {
        class609.method_3(object);
    }

    static void method_11(Class609 class609, Object object, double d3, double d4, double d5) {
        class609.method_4(object, 130.0, d4, d5);
    }

    static void method_12(Class609 class609, Object object, int n) {
        class609.method_6(object, n);
    }

    static void method_13(Class609 class609, Object object, double d3, double d4, double d5, double d6, double d7) {
        class609.method_5(object, 130.0, d4, d5, d6, d7);
    }
}

