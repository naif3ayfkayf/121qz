/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class484
extends Class489 {
    private final Class64 field_0 = this.b("fogMode", false, Integer.TYPE);
    private final Class64 field_1 = this.b("farPlaneDistance", false, Float.TYPE);

    public Class484() {
        super(Class15.field_246);
    }

    private int method_0(Object object) {
        return this.field_0.c(object);
    }

    private float method_1(Object object) {
        return this.field_1.b(object);
    }

    static int method_2(Class484 class484, Object object) {
        return class484.method_0(object);
    }

    static float method_3(Class484 class484, Object object) {
        return class484.method_1(object);
    }
}

