/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class637
extends Class489 {
    private final Class64 field_0;
    private Class228 field_1;
    private Class228 field_2;
    private Class228 field_3;
    private Class228 field_4;
    private Class228 field_5;

    public Class637() {
        super(Class15.field_196);
        if (Class192.c() == 13) {
            this.field_1 = this.b("getInstance", false, Class15.field_196, new Class[0]);
            this.field_2 = this.a("renderItemIntoGUI", true, Void.TYPE, new Class[]{Class15.field_17, Class15.field_49, Class15.field_26, Integer.TYPE, Integer.TYPE});
            this.field_3 = this.a("renderItemOverlayIntoGUI", true, Void.TYPE, new Class[]{Class15.field_17, Class15.field_49, Class15.field_26, Integer.TYPE, Integer.TYPE});
        } else {
            this.field_4 = this.a("renderItemIntoGUI", true, Void.TYPE, new Class[]{Class15.field_26, Integer.TYPE, Integer.TYPE});
            this.field_5 = this.a("renderItemOverlays", true, Void.TYPE, new Class[]{Class15.field_17, Class15.field_26, Integer.TYPE, Integer.TYPE});
        }
        this.field_0 = this.b("zLevel", true, Float.TYPE);
    }

    private Object method_0() {
        return this.field_1.e(null, new Object[0]);
    }

    private void method_1(Object object, Object object2, Object object3, Object object4, int n, int n6) {
        this.field_2.p(object, object2, object3, object4, n, n6);
    }

    private void method_2(Object object, Object object2, int n, int n6) {
        this.field_4.p(object, object2, n, n6);
    }

    private void method_3(Object object, Object object2, Object object3, Object object4, int n, int n6) {
        this.field_3.p(object, object2, object3, object4, n, n6);
    }

    private void method_4(Object object, Object object2, Object object3, int n, int n6) {
        this.field_5.p(object, object2, object3, n, n6);
    }

    private float method_5(Object object) {
        return this.field_0.b(object);
    }

    private void method_6(Object object, float f10) {
        this.field_0.a(object, f10);
    }

    static Object method_7(Class637 class637) {
        return class637.method_0();
    }

    static void method_8(Class637 class637, Object object, Object object2, Object object3, Object object4, int n, int n6) {
        class637.method_1(object, object2, object3, object4, n, n6);
    }

    static void method_9(Class637 class637, Object object, Object object2, int n, int n6) {
        class637.method_2(object, object2, n, n6);
    }

    static void method_10(Class637 class637, Object object, Object object2, Object object3, Object object4, int n, int n6) {
        class637.method_3(object, object2, object3, object4, n, n6);
    }

    static void method_11(Class637 class637, Object object, Object object2, Object object3, int n, int n6) {
        class637.method_4(object, object2, object3, n, n6);
    }

    static float method_12(Class637 class637, Object object) {
        return class637.method_5(object);
    }

    static void method_13(Class637 class637, Object object, float f10) {
        class637.method_6(object, f10);
    }
}

