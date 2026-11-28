/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class638
extends Class489 {
    private final Class228 field_0;
    private final Class228 field_1 = this.a("<init>", false, Void.TYPE, new Class[]{Integer.TYPE, Integer.TYPE, Boolean.TYPE});
    private final Class228 field_2;
    private final Class228 field_3;
    private final Class228 field_4;
    private final Class228 field_5;
    private final Class228 field_6;
    private final Class228 field_7;
    private final Class64 field_8;

    public Class638() {
        super(Class15.field_51);
        this.field_0 = this.a("createBindFramebuffer", true, Void.TYPE, new Class[]{Integer.TYPE, Integer.TYPE});
        this.field_2 = this.a("bindFramebuffer", true, Void.TYPE, new Class[]{Boolean.TYPE});
        this.field_3 = this.a("unbindFramebuffer", true, Void.TYPE, new Class[0]);
        this.field_4 = this.a("bindFramebufferTexture", true, Void.TYPE, new Class[0]);
        this.field_5 = this.a("unbindFramebufferTexture", true, Void.TYPE, new Class[0]);
        this.field_6 = this.a("createFramebuffer", true, Void.TYPE, new Class[]{Integer.TYPE, Integer.TYPE});
        this.field_7 = this.a("deleteFramebuffer", true, Void.TYPE, new Class[0]);
        this.field_8 = this.b("depthBuffer", true, Integer.TYPE);
    }

    private Object method_0(int n, int n6, boolean bl) {
        return this.field_1.a(new Object[]{n, n6, bl});
    }

    private void method_1(Object object, int n, int n6) {
        this.field_0.p(object, n, n6);
    }

    private void method_2(Object object, int n, int n6) {
        this.field_6.p(object, n, n6);
    }

    private void method_3(Object object, boolean bl) {
        this.field_2.p(object, bl);
    }

    private void method_4(Object object) {
        this.field_3.p(object, new Object[0]);
    }

    private void method_5(Object object) {
        this.field_4.p(object, new Object[0]);
    }

    private void method_6(Object object) {
        this.field_5.p(object, new Object[0]);
    }

    private int method_7(Object object) {
        return this.field_8.c(object);
    }

    private void method_8(Object object, int n) {
        this.field_8.a(object, n);
    }

    private void method_9(Object object) {
        this.field_7.p(object, new Object[0]);
    }

    static Object method_10(Class638 class638, int n, int n6, boolean bl) {
        return class638.method_0(n, n6, bl);
    }

    static void method_11(Class638 class638, Object object, int n, int n6) {
        class638.method_1(object, n, n6);
    }

    static void method_12(Class638 class638, Object object, int n, int n6) {
        class638.method_2(object, n, n6);
    }

    static void method_13(Class638 class638, Object object, boolean bl) {
        class638.method_3(object, bl);
    }

    static void method_14(Class638 class638, Object object) {
        class638.method_4(object);
    }

    static void method_15(Class638 class638, Object object) {
        class638.method_5(object);
    }

    static void method_16(Class638 class638, Object object) {
        class638.method_6(object);
    }

    static int method_17(Class638 class638, Object object) {
        return class638.method_7(object);
    }

    static void method_18(Class638 class638, Object object, int n) {
        class638.method_8(object, n);
    }

    static void method_19(Class638 class638, Object object) {
        class638.method_9(object);
    }
}

