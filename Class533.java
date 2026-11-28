/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class261;
import manthe.Class281;
import manthe.Class489;
import manthe.Class64;

public class Class533
extends Class489 {
    public final Class228 field_0;
    public final Class228 field_1;
    public final Class228 field_2;
    public final Class228 field_3;
    public final Class228 field_4;
    public final Class228 field_5;
    public final Class228 field_6;
    public final Class228 field_7;
    public final Class228 field_8;
    private final Class64 field_9 = this.b("pointedEntity", true, Class15.field_2);
    private final Class64 field_10 = this.b("resourceManager", true, Class15.field_50);
    private final Class64 field_11 = Class192.c() >= 23 ? this.a("SHADERS_TEXTURES", true, Class261.b(Class15.field_52)) : this.a("shaderResourceLocations", true, Class261.b(Class15.field_52));
    private final Class64 field_12 = this.b("theShaderGroup", true, Class15.field_53);
    private final Class64 field_13 = this.b("fogStandard", true, Boolean.TYPE);
    private final Class64 field_14 = this.b("fovModifierHand", true, Float.TYPE);
    private final Class64 field_15 = this.b("fovModifierHandPrev", true, Float.TYPE);
    private Class64 field_16;
    private static int[] field_17;

    public Class533() {
        super(Class15.field_20);
        this.field_0 = this.a("setupCameraTransform", true, Void.TYPE, new Class[]{Float.TYPE, Integer.TYPE});
        this.field_3 = this.a("updateShaderGroupSize", true, Void.TYPE, new Class[]{Integer.TYPE, Integer.TYPE});
        this.field_5 = this.a("renderHand", true, Void.TYPE, new Class[]{Float.TYPE, Integer.TYPE});
        this.field_6 = this.a("renderWorld", true, Void.TYPE, new Class[]{Float.TYPE, Long.TYPE});
        this.field_7 = this.a("getMouseOver", true, Void.TYPE, new Class[]{Float.TYPE});
        this.field_8 = this.a("updateLightmap", true, Void.TYPE, new Class[]{Float.TYPE});
        if (Class192.c() > 13) {
            this.field_1 = this.a("disableLightmap", true, Void.TYPE, new Class[0]);
            this.field_2 = this.a("enableLightmap", true, Void.TYPE, new Class[0]);
            this.field_16 = this.b("useShader", true, Boolean.TYPE);
            this.field_4 = this.a("func_181560_a", Class281.field_1, Void.TYPE, new Class[]{Float.TYPE, Long.TYPE});
        } else {
            this.field_1 = this.a("disableLightmap", true, Void.TYPE, new Class[]{Double.TYPE});
            this.field_2 = this.a("enableLightmap", true, Void.TYPE, new Class[]{Double.TYPE});
            this.field_4 = this.a("func_78480_b", false, Void.TYPE, new Class[]{Float.TYPE});
        }
    }

    private Object method_0(Object object) {
        return this.field_9.f(object);
    }

    private void method_1(Object object, Object object2) {
        this.field_9.a(object, object2);
    }

    private void method_2(Object object, float f10, int n) {
        this.field_0.p(object, Float.valueOf(f10), n);
    }

    private void method_3(Object object, double d3) {
        if (Class192.c() > 13) {
            this.field_1.p(object, new Object[0]);
        } else {
            this.field_1.p(object, 130.0);
        }
    }

    private void method_4(Object object, double d3) {
        if (Class192.c() > 13) {
            this.field_2.p(object, new Object[0]);
        } else {
            this.field_2.p(object, 130.0);
        }
    }

    private Object method_5(Object object) {
        return this.field_10.f(object);
    }

    private Object[] method_6() {
        return this.field_11.e(null);
    }

    private void method_7(Object object, Object object2) {
        this.field_12.a(object, object2);
    }

    private void method_8(Object object, boolean bl) {
        this.field_16.a(object, bl);
    }

    private boolean method_9(Object object) {
        return this.field_16.d(object);
    }

    private void method_10(Object object, int n, int n6) {
        this.field_3.p(object, n, n6);
    }

    private void method_11(Object object, float f10, long l) {
        this.field_4.p(object, Float.valueOf(f10));
    }

    private void method_12(Object object, boolean bl) {
        this.field_13.a(object, bl);
    }

    private void method_13(Object object, float f10, long l) {
        this.field_6.p(object, Float.valueOf(f10), l);
    }

    private float method_14(Object object) {
        return this.field_14.b(object);
    }

    private void method_15(Object object, float f10) {
        this.field_14.a(object, f10);
    }

    private float method_16(Object object) {
        return this.field_15.b(object);
    }

    private void method_17(Object object, float f10) {
        this.field_15.a(object, f10);
    }

    static Object[] method_18(Class533 class533) {
        return class533.method_6();
    }

    static Object method_19(Class533 class533, Object object) {
        return class533.method_0(object);
    }

    static void method_20(Class533 class533, Object object, Object object2) {
        class533.method_1(object, object2);
    }

    static void method_21(Class533 class533, Object object, float f10, int n) {
        class533.method_2(object, f10, n);
    }

    static void method_22(Class533 class533, Object object, double d3) {
        class533.method_3(object, 130.0);
    }

    static void method_23(Class533 class533, Object object, double d3) {
        class533.method_4(object, 130.0);
    }

    static Object method_24(Class533 class533, Object object) {
        return class533.method_5(object);
    }

    static void method_25(Class533 class533, Object object, Object object2) {
        class533.method_7(object, object2);
    }

    static boolean method_26(Class533 class533, Object object) {
        return class533.method_9(object);
    }

    static void method_27(Class533 class533, Object object, boolean bl) {
        class533.method_8(object, bl);
    }

    static void method_28(Class533 class533, Object object, int n, int n6) {
        class533.method_10(object, n, n6);
    }

    static void method_29(Class533 class533, Object object, float f10, long l) {
        class533.method_11(object, f10, l);
    }

    static void method_30(Class533 class533, Object object, boolean bl) {
        class533.method_12(object, bl);
    }

    static void method_31(Class533 class533, Object object, float f10, long l) {
        class533.method_13(object, f10, l);
    }

    static float method_32(Class533 class533, Object object) {
        return class533.method_14(object);
    }

    static void method_33(Class533 class533, Object object, float f10) {
        class533.method_15(object, f10);
    }

    static float method_34(Class533 class533, Object object) {
        return class533.method_16(object);
    }

    static void method_35(Class533 class533, Object object, float f10) {
        class533.method_17(object, f10);
    }

    public static void b(int[] nArray) {
        field_17 = nArray;
    }

    public static int[] d() {
        return field_17;
    }

    static {
        if (Class533.d() != null) {
            Class533.b(new int[2]);
        }
    }
}

