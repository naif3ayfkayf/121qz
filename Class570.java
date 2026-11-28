/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class570
extends Class489 {
    private final Class64 field_0 = this.b("partialRenderTick", false, Float.TYPE);
    private final Class64 field_1 = this.b("renderer", false, Class15.field_135);
    private final Class64 field_2 = this.b("x", false, Double.TYPE);
    private final Class64 field_3 = this.b("y", false, Double.TYPE);
    private final Class64 field_4 = this.b("z", false, Double.TYPE);

    public Class570() {
        super("net/minecraftforge/client/event/RenderPlayerEvent");
    }

    private float method_0(Object object) {
        return this.field_0.b(object);
    }

    private Object method_1(Object object) {
        return this.field_1.f(object);
    }

    public double b(Object object) {
        return this.field_2.g(object);
    }

    public double d(Object object) {
        return this.field_3.g(object);
    }

    public double c(Object object) {
        return this.field_4.g(object);
    }

    static Object method_2(Class570 class570, Object object) {
        return class570.method_1(object);
    }

    static float method_3(Class570 class570, Object object) {
        return class570.method_0(object);
    }
}

