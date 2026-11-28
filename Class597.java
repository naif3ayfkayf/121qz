/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class281;
import manthe.Class489;
import manthe.Class64;

public class Class597
extends Class489 {
    private final Class64 field_0 = this.b("stackSize", true, Integer.TYPE);
    private final Class64 field_1 = this.b("stackTagCompound", true, Class15.field_111);
    private final Class228 field_2 = this.a("getItem", true, Class15.field_27, new Class[0]);
    private final Class228 field_3;
    private final Class228 field_4;
    private final Class228 field_5;
    private final Class228 field_6;
    private final Class228 field_7;
    private final Class228 field_8;
    private final Class228 field_9;
    private final Class228 field_10;
    private final Class228 field_11;
    private final Class228 field_12 = this.a("getMaxStackSize", true, Integer.TYPE, new Class[0]);

    public Class597() {
        super(Class15.field_26);
        this.field_3 = this.a("<init>", false, Void.TYPE, new Class[]{Class15.field_27});
        this.field_5 = this.a("getUnlocalizedName", true, String.class, new Class[0]);
        this.field_6 = this.a("getDisplayName", true, String.class, new Class[0]);
        this.field_7 = this.a("getItemDamage", true, Integer.TYPE, new Class[0]);
        this.field_8 = this.a("setItemDamage", true, Void.TYPE, new Class[]{Integer.TYPE});
        this.field_4 = this.a("isItemEqual", true, Boolean.TYPE, new Class[]{Class15.field_26});
        this.field_9 = this.a("getEnchantmentTagList", true, Class15.field_110, new Class[0]);
        if (Class192.c() >= 23) {
            this.field_11 = this.a("func_150997_a", Class281.field_1, Float.TYPE, new Class[]{Class15.field_171});
            this.field_10 = this.a("getAttributeModifiers", true, Class15.field_281, new Class[]{Class15.field_229});
        } else {
            this.field_11 = this.a("func_150997_a", Class281.field_1, Float.TYPE, new Class[]{Class15.field_40});
            this.field_10 = this.a("getAttributeModifiers", true, Class15.field_281, new Class[0]);
        }
    }

    public boolean b(Object object, Object object2) {
        return this.field_4.h(object, object2);
    }

    public void d(Object object, Object object2) {
        this.field_1.a(object, object2);
    }

    public Object h(Object object) {
        return this.field_1.f(object);
    }

    public void b(Object object, int n) {
        this.field_0.a(object, n);
    }

    public int e(Object object) {
        return this.field_0.c(object);
    }

    private int method_0(Object object) {
        return this.field_12.o(object, new Object[0]);
    }

    public Object j(Object object) {
        return this.field_2.e(object, new Object[0]);
    }

    public Object f(Object object) {
        return this.field_3.a(object);
    }

    public String g(Object object) {
        return this.field_5.e(object, new Object[0]).toString();
    }

    private String method_1(Object object) {
        return (String)this.field_6.e(object, new Object[0]);
    }

    private int method_2(Object object) {
        return this.field_7.o(object, new Object[0]);
    }

    private void method_3(Object object, int n) {
        this.field_8.p(object, n);
    }

    private Object method_4(Object object) {
        return this.field_9.e(object, new Object[0]);
    }

    private Object method_5(Object object) {
        return this.field_10.e(object, new Object[0]);
    }

    private Object method_6(Object object, Object object2) {
        return this.field_10.e(object, object2);
    }

    private float method_7(Object object, Object object2) {
        return this.field_11.f(object, object2);
    }

    static String method_8(Class597 class597, Object object) {
        return class597.method_1(object);
    }

    static int method_9(Class597 class597, Object object) {
        return class597.method_2(object);
    }

    static void method_10(Class597 class597, Object object, int n) {
        class597.method_3(object, n);
    }

    static Object method_11(Class597 class597, Object object) {
        return class597.method_4(object);
    }

    static Object method_12(Class597 class597, Object object, Object object2) {
        return class597.method_6(object, object2);
    }

    static Object method_13(Class597 class597, Object object) {
        return class597.method_5(object);
    }

    static float method_14(Class597 class597, Object object, Object object2) {
        return class597.method_7(object, object2);
    }

    static int method_15(Class597 class597, Object object) {
        return class597.method_0(object);
    }
}

