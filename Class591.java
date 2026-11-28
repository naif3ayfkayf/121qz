/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class591
extends Class489 {
    private final Class64 field_0 = this.b("healAmount", true, Integer.TYPE);
    private final Class64 field_1 = this.b("saturationModifier", true, Float.TYPE);

    public Class591() {
        super(Class15.field_42);
    }

    private int method_0(Object object) {
        return this.field_0.c(object);
    }

    private float method_1(Object object) {
        return this.field_1.b(object);
    }

    static int method_2(Class591 class591, Object object) {
        return class591.method_0(object);
    }

    static float method_3(Class591 class591, Object object) {
        return class591.method_1(object);
    }
}

