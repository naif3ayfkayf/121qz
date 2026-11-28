/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class489;
import manthe.Class64;

public class Class481
extends Class489 {
    private final Class64 field_0 = this.b("renderer", false, Class15.field_20);
    private final Class64 field_1 = this.b("entity", false, Class15.field_2);
    private final Class64 field_2;
    private final Class64 field_3 = this.b("renderPartialTicks", false, Double.TYPE);

    public Class481() {
        super(Class15.field_244);
        this.field_2 = Class192.c() >= 23 ? this.b("state", false, Class15.field_171) : this.b("block", false, Class15.field_40);
    }

    private Object method_0(Object object) {
        return this.field_0.f(object);
    }

    private Object method_1(Object object) {
        return this.field_1.f(object);
    }

    private Object method_2(Object object) {
        return this.field_2.f(object);
    }

    private double method_3(Object object) {
        return this.field_3.b(object);
    }

    static Object method_4(Class481 class481, Object object) {
        return class481.method_0(object);
    }

    static Object method_5(Class481 class481, Object object) {
        return class481.method_1(object);
    }

    static Object method_6(Class481 class481, Object object) {
        return class481.method_2(object);
    }

    static double method_7(Class481 class481, Object object) {
        return class481.method_3(object);
    }
}

