/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class626
extends Class489 {
    private final Class228 field_0;
    private Class64 field_1;
    private Class64 field_2;
    private Class64 field_3;
    private Class64 field_4;
    private Class64 field_5;
    private Class64 field_6;
    private Class64 field_7;
    private Class64 field_8;
    private Class64 field_9;
    private Class64 field_10;
    private Class64 field_11;
    private Class64 field_12;
    private Class64 field_13;
    private Class64 field_14;
    private Class64 field_15;
    private Class64 field_16;
    private Class228 field_17;
    private Class228 field_18;

    public Class626() {
        super(Class15.field_108);
        if (Class192.c() >= 23) {
            this.field_16 = this.a("REGISTRY", true, Class15.field_217);
            this.field_17 = this.b("getEnchantmentByID", true, Class15.field_108, new Class[]{Integer.TYPE});
            this.field_18 = this.b("getEnchantmentID", true, Integer.TYPE, new Class[]{Class15.field_108});
        } else {
            this.field_1 = this.b("effectId", true, Integer.TYPE);
            this.field_15 = this.b("enchantmentsList", true, "[L" + Class15.field_108.getName().replace(".", "/") + ";");
        }
        this.field_0 = this.a("getTranslatedName", true, String.class, new Class[]{Integer.TYPE});
    }

    private int method_0(Object object) {
        return this.field_1.c(object);
    }

    private int method_1(Object object) {
        return this.field_18.o(null, object);
    }

    private Object[] method_2() {
        return this.field_15.e(null);
    }

    private String method_3(Object object, int n) {
        return (String)this.field_0.e(object, n);
    }

    private Object method_4(int n) {
        return this.field_17.e(null, n);
    }

    private Object method_5() {
        return this.field_16.f(null);
    }

    static Object method_6(Class626 class626) {
        return class626.method_5();
    }

    static Object[] method_7(Class626 class626) {
        return class626.method_2();
    }

    static Object method_8(Class626 class626, int n) {
        return class626.method_4(n);
    }

    static String method_9(Class626 class626, Object object, int n) {
        return class626.method_3(object, n);
    }

    static int method_10(Class626 class626, Object object) {
        return class626.method_1(object);
    }

    static int method_11(Class626 class626, Object object) {
        return class626.method_0(object);
    }
}

