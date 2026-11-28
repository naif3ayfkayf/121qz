/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class489;
import manthe.Class64;

public class Class644
extends Class489 {
    private final Class64 field_0;
    private final Class64 field_1;
    private final Class64 field_2;

    public Class644() {
        super(Class15.field_54);
        if (Class192.c() >= 23) {
            this.field_0 = this.a("LADDER", true, Class15.field_40);
            this.field_1 = this.a("STONE", true, Class15.field_40);
            this.field_2 = this.a("AIR", true, Class15.field_40);
        } else {
            this.field_0 = this.a("ladder", true, Class15.field_40);
            this.field_1 = this.a("stone", true, Class15.field_40);
            this.field_2 = this.a("air", true, Class15.field_40);
        }
    }

    private Object method_0() {
        return this.field_0.f(null);
    }

    private Object method_1() {
        return this.field_1.f(null);
    }

    private Object method_2() {
        return this.field_2.f(null);
    }

    static Object method_3(Class644 class644) {
        return class644.method_1();
    }

    static Object method_4(Class644 class644) {
        return class644.method_2();
    }

    static Object method_5(Class644 class644) {
        return class644.method_0();
    }
}

