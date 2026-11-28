/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class576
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
    private final Class64 field_9;
    private final Class64 field_10;
    private static boolean field_11;

    public Class576() {
        super(Class15.field_19);
        if (Class192.c() >= 23) {
            this.field_9 = this.b("connection", true, Class15.field_63);
            this.field_2 = this.a("windowClick", true, Class15.field_26, new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Class15.field_226, Class15.field_3});
            this.field_6 = this.a("processRightClick", true, Class15.field_227, new Class[]{Class15.field_3, Class15.field_12, Class15.field_224});
        } else {
            this.field_9 = this.b("netClientHandler", true, Class15.field_63);
            this.field_2 = this.a("windowClick", true, Class15.field_26, new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Class15.field_3});
            this.field_6 = this.a("sendUseItem", true, Boolean.TYPE, new Class[]{Class15.field_3, Class15.field_12, Class15.field_26});
        }
        this.field_10 = this.b("isHittingBlock", true, Boolean.TYPE);
        this.field_0 = this.a("getBlockReachDistance", true, Float.TYPE, new Class[0]);
        this.field_1 = this.a("extendedReach", true, Boolean.TYPE, new Class[0]);
        this.field_3 = this.a("attackEntity", true, Void.TYPE, new Class[]{Class15.field_3, Class15.field_2});
        this.field_4 = this.a("syncCurrentPlayItem", true, Void.TYPE, new Class[0]);
        this.field_7 = this.a("updateController", true, Void.TYPE, new Class[0]);
        this.field_8 = this.a("onStoppedUsingItem", true, Void.TYPE, new Class[]{Class15.field_3});
        this.field_5 = Class192.c() > 13 ? (Class192.c() >= 23 ? this.a("processRightClickBlock", true, Class15.field_227, new Class[]{Class15.field_4, Class15.field_14, Class15.field_169, Class15.field_170, Class15.field_181, Class15.field_224}) : this.a("onPlayerRightClick", true, Boolean.TYPE, new Class[]{Class15.field_4, Class15.field_14, Class15.field_26, Class15.field_169, Class15.field_170, Class15.field_181})) : this.a("onPlayerRightClick", true, Boolean.TYPE, new Class[]{Class15.field_3, Class15.field_12, Class15.field_26, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Class15.field_181});
    }

    public void c(Object object) {
        this.field_7.p(object, new Object[0]);
    }

    public boolean a(Object object, Object object2, Object object3, Object object4) {
        return this.field_6.h(object, object2, object3, object4);
    }

    public Object b(Object object, Object object2, Object object3, Object object4) {
        return this.field_6.e(object, object2, object3, object4);
    }

    public void a(Object object, Object object2) {
        this.field_8.p(object, object2);
    }

    public boolean a(Object object, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
        return this.field_5.h(object, object2, object3, object4, object5, object6, object7);
    }

    public boolean a(Object object, Object object2, Object object3, Object object4, int n, int n6, int n10, int n11, Object object5) {
        return this.field_5.h(object, object2, object3, object4, n, n6, n10, n11, object5);
    }

    public boolean b(Object object, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
        return this.field_5.h(object, object2, object3, object4, object5, object6, object7);
    }

    public float a(Object object) {
        return this.field_0.f(object, new Object[0]);
    }

    public boolean b(Object object) {
        return this.field_1.h(object, new Object[0]);
    }

    public Object a(Object object, int n, int n6, int n10, int n11, Object object2) {
        return this.field_2.e(object, n, n6, n10, n11, object2);
    }

    public Object a(Object object, int n, int n6, int n10, Object object2, Object object3) {
        return this.field_2.e(object, n, n6, n10, object2, object3);
    }

    private void method_0(Object object, Object object2, Object object3) {
        this.field_3.p(object, object2, object3);
    }

    private void method_1(Object object) {
        this.field_4.p(object, new Object[0]);
    }

    private Object method_2(Object object) {
        return this.field_9.f(object);
    }

    private boolean method_3(Object object) {
        return this.field_10.d(object);
    }

    static void method_4(Class576 class576, Object object, Object object2, Object object3) {
        class576.method_0(object, object2, object3);
    }

    static void method_5(Class576 class576, Object object) {
        class576.method_1(object);
    }

    static Object method_6(Class576 class576, Object object) {
        return class576.method_2(object);
    }

    static boolean method_7(Class576 class576, Object object) {
        return class576.method_3(object);
    }

    public static void b(boolean bl) {
        field_11 = bl;
    }

    public static boolean f() {
        return field_11;
    }

    public static boolean e() {
        boolean bl = Class576.f();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_8(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (!Class576.e()) {
            Class576.b(true);
        }
    }
}

