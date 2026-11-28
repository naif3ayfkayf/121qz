/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class281;
import manthe.Class473;
import manthe.Class489;
import manthe.Class64;

public class Class551
extends Class489 {
    private final Class64 field_0;
    private final Class228 field_1 = this.b("getIdFromBlock", true, Integer.TYPE, new Class[]{Class15.field_40});
    private final Class228 field_2;
    private final Class228 field_3;
    private final Class228 field_4;
    private final Class228 field_5;
    private final Class228 field_6;
    public Class228 field_7;
    public Class228 field_8;
    public Class228 field_9;
    public Class228 field_10;
    public Class228 field_11;
    private Class228 field_12;
    private Class228 field_13;
    private Class228 field_14;
    private Class228 field_15;
    private Class228 field_16;
    private Class228 field_17;
    private Class228 field_18;
    private static String[] field_19;

    public Class551() {
        super(Class15.field_40);
        if (Class192.c() >= 23) {
            this.field_2 = this.a("getMaterial", true, Class15.field_55, new Class[]{Class15.field_171});
        } else {
            this.field_12 = this.a("getRenderType", true, Integer.TYPE, new Class[0]);
            this.field_2 = this.a("getMaterial", true, Class15.field_55, new Class[0]);
        }
        this.field_3 = this.b("getBlockFromName", true, Class15.field_40, new Class[]{String.class});
        if (Class192.c() == 13) {
            this.field_11 = this.a("getRenderBlockPass", true, Integer.TYPE, new Class[0]);
            this.field_14 = this.a("onEntityWalking", true, Void.TYPE, new Class[]{Class15.field_12, Integer.TYPE, Integer.TYPE, Integer.TYPE, Class15.field_2});
            this.field_4 = this.a("getCollisionBoundingBoxFromPool", true, Class15.field_182, new Class[]{Class15.field_12, Integer.TYPE, Integer.TYPE, Integer.TYPE});
            this.field_5 = this.a("canCollideCheck", true, Boolean.TYPE, new Class[]{Integer.TYPE, Boolean.TYPE});
        } else {
            this.field_9 = this.a("getBlockLayer", true, Class15.field_264, new Class[0]);
            this.field_15 = this.a("onLanded", true, Void.TYPE, new Class[]{Class15.field_12, Class15.field_2});
            this.field_5 = this.a("canCollideCheck", true, Boolean.TYPE, new Class[]{Class15.field_171, Boolean.TYPE});
            this.field_17 = this.a("getActualState", true, Class15.field_171, new Class[]{Class15.field_171, Class15.field_231, Class15.field_169});
            if (Class192.c() >= 23) {
                this.field_7 = this.a("canRenderInLayer", Class281.field_1, Boolean.TYPE, new Class[]{Class15.field_171, Class15.field_264});
                this.field_16 = this.a("onEntityCollidedWithBlock", true, Void.TYPE, new Class[]{Class15.field_12, Class15.field_169, Class15.field_171, Class15.field_2});
                this.field_4 = this.a("getCollisionBoundingBox", true, Class15.field_182, new Class[]{Class15.field_171, Class15.field_231, Class15.field_169});
                this.field_13 = this.a("isBlockNormalCube", true, Boolean.TYPE, new Class[]{Class15.field_171});
                this.field_18 = this.a("isNormalCube", true, Boolean.TYPE, new Class[]{Class15.field_171});
                this.field_10 = this.a("getAmbientOcclusionLightValue", true, Float.TYPE, new Class[]{Class15.field_171});
                this.field_8 = this.a("shouldSideBeRendered", true, Boolean.TYPE, new Class[]{Class15.field_171, Class15.field_231, Class15.field_169, Class15.field_170});
            } else {
                this.field_8 = this.a("shouldSideBeRendered", true, Boolean.TYPE, new Class[]{Class15.field_231, Class15.field_169, Class15.field_170});
                this.field_16 = this.a("onEntityCollidedWithBlock", true, Void.TYPE, new Class[]{Class15.field_12, Class15.field_169, Class15.field_2});
                this.field_4 = this.a("getCollisionBoundingBox", true, Class15.field_182, new Class[]{Class15.field_12, Class15.field_169, Class15.field_171});
                this.field_13 = this.a("isBlockNormalCube", true, Boolean.TYPE, new Class[0]);
                this.field_18 = this.a("isNormalCube", true, Boolean.TYPE, new Class[0]);
                this.field_10 = this.a("getAmbientOcclusionLightValue", true, Float.TYPE, new Class[0]);
            }
        }
        this.field_6 = Class192.c() <= 15 ? (Class192.c() == 13 ? this.a("getDamageValue", true, Integer.TYPE, new Class[]{Class15.field_12, Integer.TYPE, Integer.TYPE, Integer.TYPE}) : this.a("getDamageValue", true, Integer.TYPE, new Class[]{Class15.field_12, Class15.field_169})) : this.a("getMetaFromState", true, Integer.TYPE, new Class[]{Class15.field_171});
        this.field_0 = this.b("slipperiness", true, Float.TYPE);
    }

    private float method_0(Object object) {
        return this.field_0.b(object);
    }

    private int method_1(Object object, Object object2, int n, int n6, int n10) {
        return this.field_6.o(object, object2, n, n6, n10);
    }

    private int method_2(Object object, Object object2, Object object3) {
        return this.field_6.o(object, object2, object3);
    }

    private int method_3(Object object, Object object2) {
        return this.field_6.o(object, object2);
    }

    public boolean a(Object object, Object object2, boolean bl) {
        return this.field_5.h(object, object2, bl);
    }

    private boolean method_4(Object object, int n, boolean bl) {
        return this.field_5.h(object, n, bl);
    }

    public int b(Object object) {
        return this.field_1.o(null, object);
    }

    private int method_5(Object object) {
        return this.field_12.o(object, new Object[0]);
    }

    public Object a(String string) {
        return this.field_3.e(null, string);
    }

    private Object method_6(Object object) {
        return this.field_2.e(object, new Object[0]);
    }

    private Object method_7(Object object, Object object2) {
        return this.field_2.e(object, object2);
    }

    private void method_8(Object object, Object object2, int n, int n6, int n10, Object object3) {
        this.field_14.p(object, object2, n, n6, n10, object3);
    }

    private void method_9(Object object, Object object2, Object object3) {
        this.field_15.p(object, object2, object3);
    }

    private void method_10(Object object, Object object2, Object object3, Object object4) {
        this.field_16.p(object, object2, object3, object4);
    }

    private Object method_11(Object object, Object object2, int n, int n6, int n10) {
        if (Class192.c() == 13) {
            return this.field_4.e(object, object2, n, n6, n10);
        }
        return this.field_4.e(object, object2, Class473.a(n, n6, n10).a(), null);
    }

    public boolean e(Object object) {
        return this.field_13.h(object, new Object[0]);
    }

    public boolean a(Object object, Object object2) {
        return this.field_13.h(object, object2);
    }

    public boolean a(Object object) {
        return this.field_18.h(object, new Object[0]);
    }

    public boolean b(Object object, Object object2) {
        return this.field_18.h(object, object2);
    }

    public Object a(Object object, Object object2, Object object3, Object object4) {
        return this.field_17.e(object, object2, object3, object4);
    }

    static int method_12(Class551 class551, Object object) {
        return class551.method_5(object);
    }

    static Object method_13(Class551 class551, Object object, Object object2) {
        return class551.method_7(object, object2);
    }

    static Object method_14(Class551 class551, Object object) {
        return class551.method_6(object);
    }

    static void method_15(Class551 class551, Object object, Object object2, int n, int n6, int n10, Object object3) {
        class551.method_8(object, object2, n, n6, n10, object3);
    }

    static void method_16(Class551 class551, Object object, Object object2, Object object3) {
        class551.method_9(object, object2, object3);
    }

    static void method_17(Class551 class551, Object object, Object object2, Object object3, Object object4) {
        class551.method_10(object, object2, object3, object4);
    }

    static Object method_18(Class551 class551, Object object, Object object2, int n, int n6, int n10) {
        return class551.method_11(object, object2, n, n6, n10);
    }

    static boolean method_19(Class551 class551, Object object, int n, boolean bl) {
        return class551.method_4(object, n, bl);
    }

    static int method_20(Class551 class551, Object object, Object object2, int n, int n6, int n10) {
        return class551.method_1(object, object2, n, n6, n10);
    }

    static int method_21(Class551 class551, Object object, Object object2, Object object3) {
        return class551.method_2(object, object2, object3);
    }

    static int method_22(Class551 class551, Object object, Object object2) {
        return class551.method_3(object, object2);
    }

    static float method_23(Class551 class551, Object object) {
        return class551.method_0(object);
    }

    public static void b(String[] stringArray) {
        field_19 = stringArray;
    }

    public static String[] d() {
        return field_19;
    }

    static {
        if (Class551.d() != null) {
            Class551.b(new String[3]);
        }
    }
}

