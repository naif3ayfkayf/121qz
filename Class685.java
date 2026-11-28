/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class281;
import manthe.Class489;
import manthe.Class64;

public class Class685
extends Class489 {
    private final Class64 field_0 = this.a("ATTACK", Class281.field_1, Class15.field_197);
    private final Class64 field_1 = Class192.c() == 13 ? this.a("INTERACT", Class281.field_1, Class15.field_197) : this.a("INTERACT_AT", Class281.field_1, Class15.field_197);

    public Class685() {
        super(Class15.field_197);
    }

    private Object method_0() {
        return this.field_0.f(null);
    }

    private Object method_1() {
        return this.field_1.f(null);
    }

    static Object method_2(Class685 class685) {
        return class685.method_0();
    }

    static Object method_3(Class685 class685) {
        return class685.method_1();
    }
}

