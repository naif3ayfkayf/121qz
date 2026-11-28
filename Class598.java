/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.nio.IntBuffer;
import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class598
extends Class489 {
    public final Class228 field_0;
    public final Class228 field_1;
    public final Class228 field_2;
    public final Class228 field_3;
    public final Class228 field_4;
    public final Class228 field_5;
    public Class64 field_6 = this.b("rawIntBuffer", true, IntBuffer.class);
    private Class228 field_7;
    private Class228 field_8;
    private Class228 field_9;

    public Class598() {
        super(Class15.field_203);
        this.field_0 = this.a("begin", true, Void.TYPE, new Class[]{Integer.TYPE, Class15.field_177});
        this.field_1 = this.a("pos", true, Class15.field_203, new Class[]{Double.TYPE, Double.TYPE, Double.TYPE});
        this.field_2 = this.a("color", true, Class15.field_203, new Class[]{Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE});
        this.field_3 = this.a("endVertex", true, Void.TYPE, new Class[0]);
        this.field_4 = this.a("putColorMultiplier", true, Void.TYPE, new Class[]{Float.TYPE, Float.TYPE, Float.TYPE, Integer.TYPE});
        this.field_5 = this.a("getColorIndex", true, Integer.TYPE, new Class[]{Integer.TYPE});
        this.field_9 = this.a("putColor4", true, Void.TYPE, new Class[]{Integer.TYPE});
        if (Class192.c() > 13) {
            // empty if block
        }
    }

    private void method_0(Object object, int n) {
        this.field_9.p(object, n);
    }

    private void method_1(Object object, float f10, float f11, float f12, int n) {
        this.field_4.p(object, Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12), n);
    }

    private void method_2(Object object, int n, Object object2) {
        this.field_0.p(object, n, object2);
    }

    private Object method_3(Object object, double d3, double d4, double d5) {
        return this.field_1.e(object, 130.0, d4, d5);
    }

    private Object method_4(Object object, float f10, float f11, float f12, float f13) {
        return this.field_2.e(object, Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12), Float.valueOf(f13));
    }

    private void method_5(Object object) {
        this.field_3.p(object, new Object[0]);
    }

    private int method_6(Object object, int n) {
        return this.field_5.o(object, n);
    }

    private Object method_7(Object object) {
        return this.field_6.f(object);
    }

    static void method_8(Class598 class598, Object object, int n, Object object2) {
        class598.method_2(object, n, object2);
    }

    static Object method_9(Class598 class598, Object object, double d3, double d4, double d5) {
        return class598.method_3(object, 130.0, d4, d5);
    }

    static Object method_10(Class598 class598, Object object, float f10, float f11, float f12, float f13) {
        return class598.method_4(object, f10, f11, f12, f13);
    }

    static void method_11(Class598 class598, Object object) {
        class598.method_5(object);
    }

    static int method_12(Class598 class598, Object object, int n) {
        return class598.method_6(object, n);
    }

    static Object method_13(Class598 class598, Object object) {
        return class598.method_7(object);
    }

    static void method_14(Class598 class598, Object object, float f10, float f11, float f12, int n) {
        class598.method_1(object, f10, f11, f12, n);
    }

    static void method_15(Class598 class598, Object object, int n) {
        class598.method_0(object, n);
    }
}

