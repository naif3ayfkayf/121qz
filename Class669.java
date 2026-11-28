/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class669
extends Class489 {
    private final Class64 field_0 = this.b("deltaX", true, Integer.TYPE);
    private final Class64 field_1 = this.b("deltaY", true, Integer.TYPE);

    public Class669() {
        super(Class15.field_126);
    }

    private int method_0(Object object) {
        return this.field_0.c(object);
    }

    private int method_1(Object object) {
        return this.field_1.c(object);
    }

    static int method_2(Class669 class669, Object object) {
        return class669.method_0(object);
    }

    static int method_3(Class669 class669, Object object) {
        return class669.method_1(object);
    }
}

