/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class261;
import manthe.Class489;
import manthe.Class64;

public class Class684
extends Class489 {
    private final Class64 field_0;
    private final Class228 field_1 = this.a("removeAttributesModifiersFromEntity", true, Void.TYPE, new Class[]{Class15.field_15, Class15.field_198, Integer.TYPE});
    private final Class228 field_2;
    private final Class228 field_3;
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
    private Class228 field_16;
    private Class228 field_17;

    public Class684() {
        super(Class15.field_65);
        if (Class192.c() >= 23) {
            this.field_15 = this.a("REGISTRY", true, Class15.field_217);
            this.field_16 = this.b("getPotionById", true, Class15.field_65, new Class[]{Integer.TYPE});
            this.field_17 = this.b("getIdFromPotion", true, Integer.TYPE, new Class[]{Class15.field_65});
        } else {
            this.field_10 = this.a("fireResistance", true, Class15.field_65);
            this.field_8 = this.a("regeneration", true, Class15.field_65);
            this.field_9 = this.a("resistance", true, Class15.field_65);
            this.field_14 = this.a("damageBoost", true, Class15.field_65);
            this.field_4 = this.a("moveSpeed", true, Class15.field_65);
            this.field_12 = this.a("blindness", true, Class15.field_65);
            this.field_5 = this.a("moveSlowdown", true, Class15.field_65);
            this.field_11 = this.a("jump", true, Class15.field_65);
            this.field_7 = this.a("heal", true, Class15.field_65);
            this.field_6 = this.a("potionTypes", true, Class261.b(Class15.field_65));
            this.field_13 = this.b("id", true, Integer.TYPE);
        }
        this.field_2 = this.a("hasStatusIcon", true, Boolean.TYPE, new Class[0]);
        this.field_3 = this.a("getStatusIconIndex", true, Integer.TYPE, new Class[0]);
        this.field_0 = this.b("isBadEffect", true, Boolean.TYPE);
    }

    private boolean method_0(Object object) {
        return this.field_2.h(object, new Object[0]);
    }

    private int method_1(Object object) {
        return this.field_3.o(object, new Object[0]);
    }

    private Object method_2() {
        return this.field_4.f(null);
    }

    private Object method_3() {
        return this.field_5.f(null);
    }

    private void method_4(Object object, Object object2, Object object3, int n) {
        this.field_1.p(object, object2, object3, n);
    }

    private Object[] method_5() {
        return this.field_6.e(null);
    }

    private boolean method_6(Object object) {
        return this.field_0.d(object);
    }

    private Object method_7() {
        return this.field_7.f(null);
    }

    private Object method_8() {
        return this.field_8.f(null);
    }

    private Object method_9() {
        return this.field_10.f(null);
    }

    private Object method_10() {
        return this.field_9.f(null);
    }

    private Object method_11() {
        return this.field_11.f(null);
    }

    private Object method_12() {
        return this.field_12.f(null);
    }

    private int method_13(Object object) {
        return this.field_13.c(object);
    }

    private Object method_14(int n) {
        return this.field_16.e(null, n);
    }

    private Object method_15() {
        return this.field_15.f(null);
    }

    private int method_16(Object object) {
        return this.field_17.o(null, object);
    }

    public Object d() {
        return this.field_14.f(null);
    }

    static Object method_17(Class684 class684, int n) {
        return class684.method_14(n);
    }

    static Object method_18(Class684 class684) {
        return class684.method_2();
    }

    static Object method_19(Class684 class684) {
        return class684.method_3();
    }

    static Object method_20(Class684 class684) {
        return class684.method_7();
    }

    static Object method_21(Class684 class684) {
        return class684.method_8();
    }

    static Object method_22(Class684 class684) {
        return class684.method_10();
    }

    static Object method_23(Class684 class684) {
        return class684.method_9();
    }

    static Object method_24(Class684 class684) {
        return class684.method_11();
    }

    static Object method_25(Class684 class684) {
        return class684.method_12();
    }

    static Object method_26(Class684 class684) {
        return class684.method_15();
    }

    static Object[] method_27(Class684 class684) {
        return class684.method_5();
    }

    static boolean method_28(Class684 class684, Object object) {
        return class684.method_0(object);
    }

    static int method_29(Class684 class684, Object object) {
        return class684.method_1(object);
    }

    static boolean method_30(Class684 class684, Object object) {
        return class684.method_6(object);
    }

    static int method_31(Class684 class684, Object object) {
        return class684.method_16(object);
    }

    static int method_32(Class684 class684, Object object) {
        return class684.method_13(object);
    }

    static void method_33(Class684 class684, Object object, Object object2, Object object3, int n) {
        class684.method_4(object, object2, object3, n);
    }
}

