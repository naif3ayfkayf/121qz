/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class281;
import manthe.Class489;

public class Class704
extends Class489 {
    private final Class228 field_0 = this.a("func_149065_a", Class281.field_1, Class15.field_2, new Class[]{Class15.field_12});
    private final Class228 field_1;
    private final Class228 field_2;
    private final Class228 field_3;
    private final Class228 field_4;
    private final Class228 field_5;
    private final Class228 field_6;

    public Class704() {
        super(Class15.field_209);
        if (Class192.c() >= 23) {
            this.field_1 = this.a("getX", true, Integer.TYPE, new Class[0]);
            this.field_2 = this.a("getY", true, Integer.TYPE, new Class[0]);
            this.field_3 = this.a("getZ", true, Integer.TYPE, new Class[0]);
        } else {
            this.field_1 = this.a("func_149062_c", Class281.field_1, Byte.TYPE, new Class[0]);
            this.field_2 = this.a("func_149061_d", Class281.field_1, Byte.TYPE, new Class[0]);
            this.field_3 = this.a("func_149064_e", Class281.field_1, Byte.TYPE, new Class[0]);
        }
        this.field_4 = this.a("func_149066_f", Class281.field_1, Byte.TYPE, new Class[0]);
        this.field_5 = this.a("func_149063_g", Class281.field_1, Byte.TYPE, new Class[0]);
        this.field_6 = this.a("func_149060_h", Class281.field_1, Boolean.TYPE, new Class[0]);
    }

    private Object method_0(Object object, Object object2) {
        return this.field_0.e(object, object2);
    }

    private int method_1(Object object) {
        return this.field_1.k(object, new Object[0]);
    }

    private int method_2(Object object) {
        return this.field_2.k(object, new Object[0]);
    }

    private int method_3(Object object) {
        return this.field_3.k(object, new Object[0]);
    }

    private byte method_4(Object object) {
        return this.field_4.k(object, new Object[0]);
    }

    private byte method_5(Object object) {
        return this.field_5.k(object, new Object[0]);
    }

    private boolean method_6(Object object) {
        return this.field_6.h(object, new Object[0]);
    }

    static Object method_7(Class704 class704, Object object, Object object2) {
        return class704.method_0(object, object2);
    }

    static int method_8(Class704 class704, Object object) {
        return class704.method_1(object);
    }

    static int method_9(Class704 class704, Object object) {
        return class704.method_2(object);
    }

    static int method_10(Class704 class704, Object object) {
        return class704.method_3(object);
    }

    static byte method_11(Class704 class704, Object object) {
        return class704.method_4(object);
    }

    static byte method_12(Class704 class704, Object object) {
        return class704.method_5(object);
    }

    static boolean method_13(Class704 class704, Object object) {
        return class704.method_6(object);
    }
}

