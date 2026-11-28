/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Set;
import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class281;
import manthe.Class489;
import manthe.Class64;

public class Class581
extends Class489 {
    private final Class64 field_0;
    private final Class64 field_1;
    private final Class64 field_2;
    private final Class64 field_3;
    private final Class64 field_4;
    private final Class64 field_5;
    private final Class64 field_6;
    private final Class64 field_7;
    private final Class64 field_8;
    private final Class64 field_9;
    private final Class64 field_10;
    private final Class64 field_11;
    private final Class64 field_12;
    private final Class64 field_13;
    private final Class64 field_14;
    private final Class64 field_15 = Class192.c() == 13 ? this.a("field_147001_a", false, Class15.field_52) : this.a(Class192.c() >= 23 ? "INVENTORY_BACKGROUND" : "inventoryBackground", true, Class15.field_52);
    private final Class228 field_16;
    private final Class228 field_17;

    public Class581() {
        super(Class15.field_29);
        this.field_0 = this.b("inventorySlots", true, Class15.field_31);
        this.field_1 = this.b("field_146993_M", Class281.field_1, Boolean.TYPE);
        this.field_2 = this.b("field_146995_H", Class281.field_1, Boolean.TYPE);
        this.field_3 = this.b("guiLeft", true, Integer.TYPE);
        this.field_4 = this.b("guiTop", true, Integer.TYPE);
        this.field_5 = this.b("xSize", true, Integer.TYPE);
        this.field_6 = this.b("ySize", true, Integer.TYPE);
        this.field_7 = this.b("field_146994_N", Class281.field_1, Class15.field_26);
        this.field_8 = this.b("field_146998_K", Class281.field_1, Class15.field_30);
        this.field_9 = this.b("field_146997_J", Class281.field_1, Long.TYPE);
        this.field_10 = this.b("field_146992_L", Class281.field_1, Integer.TYPE);
        this.field_11 = this.b("field_147007_t", Class281.field_1, Boolean.TYPE);
        this.field_12 = this.b("field_146988_G", Class281.field_1, Integer.TYPE);
        this.field_13 = this.b("field_147008_s", Class281.field_1, Set.class);
        this.field_14 = this.b("field_146987_F", Class281.field_1, Integer.TYPE);
        this.field_16 = this.a("getSlotAtPosition", true, Class15.field_30, new Class[]{Integer.TYPE, Integer.TYPE});
        this.field_17 = Class192.c() >= 23 ? this.a("handleMouseClick", true, Void.TYPE, new Class[]{Class15.field_30, Integer.TYPE, Integer.TYPE, Class15.field_226}) : this.a("handleMouseClick", true, Void.TYPE, new Class[]{Class15.field_30, Integer.TYPE, Integer.TYPE, Integer.TYPE});
    }

    public Object d() {
        return this.field_15.f(null);
    }

    public Object g(Object object) {
        return this.field_0.f(object);
    }

    private Object method_0(Object object, int n, int n6) {
        return this.field_16.e(object, n, n6);
    }

    private void method_1(Object object, boolean bl) {
        this.field_1.a(object, bl);
    }

    private void method_2(Object object, boolean bl) {
        this.field_2.a(object, bl);
    }

    private int method_3(Object object) {
        return this.field_3.c(object);
    }

    private int method_4(Object object) {
        return this.field_4.c(object);
    }

    private int method_5(Object object) {
        return this.field_5.c(object);
    }

    private int method_6(Object object) {
        return this.field_6.c(object);
    }

    private Object method_7(Object object) {
        return this.field_7.f(object);
    }

    private void method_8(Object object, Object object2) {
        this.field_7.a(object, object2);
    }

    private void method_9(Object object, Object object2, int n, int n6, int n10) {
        this.field_17.p(object, object2, n, n6, n10);
    }

    private void method_10(Object object, Object object2, int n, int n6, Object object3) {
        this.field_17.p(object, object2, n, n6, object3);
    }

    private void method_11(Object object, Object object2) {
        this.field_8.a(object, object2);
    }

    private void method_12(Object object, long l) {
        this.field_9.a(object, l);
    }

    private void method_13(Object object, int n) {
        this.field_10.a(object, n);
    }

    private void method_14(Object object, boolean bl) {
        this.field_11.a(object, bl);
    }

    private void method_15(Object object, int n) {
        this.field_12.a(object, n);
    }

    private Set method_16(Object object) {
        return (Set)this.field_13.f(object);
    }

    private void method_17(Object object, int n) {
        this.field_14.a(object, n);
    }

    static Object method_18(Class581 class581, Object object, int n, int n6) {
        return class581.method_0(object, n, n6);
    }

    static void method_19(Class581 class581, Object object, boolean bl) {
        class581.method_1(object, bl);
    }

    static void method_20(Class581 class581, Object object, boolean bl) {
        class581.method_2(object, bl);
    }

    static int method_21(Class581 class581, Object object) {
        return class581.method_3(object);
    }

    static int method_22(Class581 class581, Object object) {
        return class581.method_4(object);
    }

    static int method_23(Class581 class581, Object object) {
        return class581.method_5(object);
    }

    static int method_24(Class581 class581, Object object) {
        return class581.method_6(object);
    }

    static Object method_25(Class581 class581, Object object) {
        return class581.method_7(object);
    }

    static void method_26(Class581 class581, Object object, Object object2) {
        class581.method_8(object, object2);
    }

    static void method_27(Class581 class581, Object object, Object object2, int n, int n6, int n10) {
        class581.method_9(object, object2, n, n6, n10);
    }

    static void method_28(Class581 class581, Object object, Object object2, int n, int n6, Object object3) {
        class581.method_10(object, object2, n, n6, object3);
    }

    static void method_29(Class581 class581, Object object, Object object2) {
        class581.method_11(object, object2);
    }

    static void method_30(Class581 class581, Object object, long l) {
        class581.method_12(object, l);
    }

    static void method_31(Class581 class581, Object object, int n) {
        class581.method_13(object, n);
    }

    static void method_32(Class581 class581, Object object, boolean bl) {
        class581.method_14(object, bl);
    }

    static void method_33(Class581 class581, Object object, int n) {
        class581.method_15(object, n);
    }

    static Set method_34(Class581 class581, Object object) {
        return class581.method_16(object);
    }

    static void method_35(Class581 class581, Object object, int n) {
        class581.method_17(object, n);
    }
}

