/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class489;
import manthe.Class64;

public class Class651
extends Class489 {
    private final Class64 field_0 = this.b("damageReduceAmount", true, Integer.TYPE);
    private final Class64 field_1;
    private final Class64 field_2 = this.b("material", true, Class15.field_157);

    public Class651() {
        super(Class15.field_104);
        this.field_1 = Class192.c() >= 23 ? this.b("armorType", true, Class15.field_229) : this.b("armorType", true, Integer.TYPE);
    }

    private int method_0(Object object) {
        return this.field_0.c(object);
    }

    private int method_1(Object object) {
        return this.field_1.c(object);
    }

    private Object method_2(Object object) {
        return this.field_1.f(object);
    }

    private Object method_3(Object object) {
        return this.field_2.f(object);
    }

    static int method_4(Class651 class651, Object object) {
        return class651.method_0(object);
    }

    static Object method_5(Class651 class651, Object object) {
        return class651.method_2(object);
    }

    static int method_6(Class651 class651, Object object) {
        return class651.method_1(object);
    }

    static Object method_7(Class651 class651, Object object) {
        return class651.method_3(object);
    }
}

