/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class559
extends Class489 {
    private final Class64 field_0;
    private final Class64 field_1;

    public Class559() {
        super(Class15.field_163);
        this.field_0 = this.a("START", false, this.c);
        this.field_1 = this.a("END", false, this.c);
    }

    private Object method_0() {
        return this.field_0.f(null);
    }

    private Object method_1() {
        return this.field_1.f(null);
    }

    static Object method_2(Class559 class559) {
        return class559.method_0();
    }

    static Object method_3(Class559 class559) {
        return class559.method_1();
    }
}

