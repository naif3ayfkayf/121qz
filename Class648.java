/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class648
extends Class489 {
    private final Class64 field_0 = this.b("toolMaterial", true, Class15.field_156);
    private final Class64 field_1;
    private final Class64 field_2 = this.b("efficiencyOnProperMaterial", true, Float.TYPE);

    public Class648() {
        super(Class15.field_116);
        this.field_1 = this.b("damageVsEntity", true, Float.TYPE);
    }

    private float method_0(Object object) {
        return this.field_2.b(object);
    }

    private Object method_1(Object object) {
        return this.field_0.f(object);
    }

    private float method_2(Object object) {
        return this.field_1.b(object);
    }

    static Object method_3(Class648 class648, Object object) {
        return class648.method_1(object);
    }

    static float method_4(Class648 class648, Object object) {
        return class648.method_2(object);
    }

    static float method_5(Class648 class648, Object object) {
        return class648.method_0(object);
    }
}

