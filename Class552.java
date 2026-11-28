/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class228;
import manthe.Class261;
import manthe.Class281;
import manthe.Class489;
import manthe.Class64;

public class Class552
extends Class489 {
    private final Class64 field_0 = this.a("textureState", true, Class261.b(Class15.field_292));
    private final Class64 field_1 = this.a("activeTextureUnit", true, Integer.TYPE);
    private final Class64 field_2 = this.a("blendState", true, Class15.field_294);
    public Class228 field_3 = this.b("bindTexture", true, Void.TYPE, new Class[]{Integer.TYPE});
    private final Class228 field_4 = this.b("disableAlpha", true, Void.TYPE, new Class[0]);
    private final Class228 field_5 = this.b("enableLighting", true, Void.TYPE, new Class[0]);
    private final Class228 field_6 = this.b("disableLighting", true, Void.TYPE, new Class[0]);
    private final Class228 field_7 = this.b("depthMask", true, Void.TYPE, new Class[]{Boolean.TYPE});
    private final Class228 field_8 = this.b("disableDepth", true, Void.TYPE, new Class[0]);
    private final Class228 field_9 = this.b("enableBlend", true, Void.TYPE, new Class[0]);
    private final Class228 field_10 = this.b("tryBlendFuncSeparate", true, Void.TYPE, new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
    private final Class228 field_11 = this.b("enableTexture2D", true, Void.TYPE, new Class[0]);
    private final Class228 field_12;
    private final Class228 field_13;
    private final Class228 field_14;
    private final Class228 field_15 = this.b("disableTexture2D", true, Void.TYPE, new Class[0]);
    private final Class228 field_16;
    private final Class228 field_17;
    private final Class228 field_18;
    private final Class228 field_19;

    public Class552() {
        super(Class15.field_242);
        this.field_12 = this.b("enableDepth", true, Void.TYPE, new Class[0]);
        this.field_13 = this.b("disableBlend", true, Void.TYPE, new Class[0]);
        this.field_14 = this.b("func_179131_c", Class281.field_1, Void.TYPE, new Class[]{Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE});
        this.field_16 = this.b("enableAlpha", true, Void.TYPE, new Class[0]);
        this.field_17 = this.b("setActiveTexture", true, Void.TYPE, new Class[]{Integer.TYPE});
        this.field_18 = this.b("enableCull", true, Void.TYPE, new Class[0]);
        this.field_19 = this.b("disableCull", true, Void.TYPE, new Class[0]);
    }

    private void method_0(int n) {
        this.field_17.p(null, n);
    }

    private void method_1() {
        this.field_16.p(null, new Object[0]);
    }

    private void method_2(int n) {
        this.field_3.p(null, n);
    }

    private void method_3() {
        this.field_4.p(null, new Object[0]);
    }

    private void method_4() {
        this.field_5.p(null, new Object[0]);
    }

    private void method_5() {
        this.field_6.p(null, new Object[0]);
    }

    private void method_6(boolean bl) {
        this.field_7.p(null, bl);
    }

    private void method_7() {
        this.field_8.p(null, new Object[0]);
    }

    private void method_8() {
        this.field_9.p(null, new Object[0]);
    }

    private void method_9(int n, int n6, int n10, int n11) {
        this.field_10.p(null, n, n6, n10, n11);
    }

    private void method_10() {
        this.field_11.p(null, new Object[0]);
    }

    private void method_11() {
        this.field_15.p(null, new Object[0]);
    }

    private void method_12() {
        this.field_12.p(null, new Object[0]);
    }

    private void method_13() {
        this.field_13.p(null, new Object[0]);
    }

    private void method_14(float f10, float f11, float f12, float f13) {
        this.field_14.p(null, Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12), Float.valueOf(f13));
    }

    private void method_15() {
        this.field_18.p(null, new Object[0]);
    }

    private void method_16() {
        this.field_19.p(null, new Object[0]);
    }

    private Object[] method_17() {
        return this.field_0.e(null);
    }

    private int method_18() {
        return this.field_1.c(null);
    }

    private Object method_19() {
        return this.field_2.f(null);
    }

    static int method_20(Class552 class552) {
        return class552.method_18();
    }

    static void method_21(Class552 class552) {
        class552.method_3();
    }

    static void method_22(Class552 class552) {
        class552.method_4();
    }

    static void method_23(Class552 class552) {
        class552.method_5();
    }

    static void method_24(Class552 class552, boolean bl) {
        class552.method_6(bl);
    }

    static void method_25(Class552 class552) {
        class552.method_12();
    }

    static void method_26(Class552 class552) {
        class552.method_7();
    }

    static void method_27(Class552 class552, int n, int n6, int n10, int n11) {
        class552.method_9(n, n6, n10, n11);
    }

    static void method_28(Class552 class552) {
        class552.method_10();
    }

    static void method_29(Class552 class552) {
        class552.method_11();
    }

    static void method_30(Class552 class552, float f10, float f11, float f12, float f13) {
        class552.method_14(f10, f11, f12, f13);
    }

    static void method_31(Class552 class552) {
        class552.method_1();
    }

    static void method_32(Class552 class552, int n) {
        class552.method_0(n);
    }

    static void method_33(Class552 class552) {
        class552.method_15();
    }

    static void method_34(Class552 class552) {
        class552.method_16();
    }

    static Object[] method_35(Class552 class552) {
        return class552.method_17();
    }

    static Object method_36(Class552 class552) {
        return class552.method_19();
    }
}

