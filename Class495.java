/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class495
extends Class489 {
    private final Class64 field_0;
    private final Class64 field_1 = this.b("renderer", false, Class15.field_216);
    private final Class64 field_2;
    private final Class64 field_3;
    private final Class64 field_4;

    public Class495() {
        super("net/minecraftforge/client/event/RenderLivingEvent");
        this.field_0 = this.b("entity", false, Class15.field_15);
        this.field_2 = this.b("x", false, Double.TYPE);
        this.field_3 = this.b("y", false, Double.TYPE);
        this.field_4 = this.b("z", false, Double.TYPE);
    }

    private Object method_0(Object object) {
        return this.field_0.f(object);
    }

    private Object method_1(Object object) {
        return this.field_1.f(object);
    }

    private double method_2(Object object) {
        return this.field_2.g(object);
    }

    private double method_3(Object object) {
        return this.field_3.g(object);
    }

    private double method_4(Object object) {
        return this.field_4.g(object);
    }

    static Object method_5(Class495 class495, Object object) {
        return class495.method_0(object);
    }

    static Object method_6(Class495 class495, Object object) {
        return class495.method_1(object);
    }

    static double method_7(Class495 class495, Object object) {
        return class495.method_2(object);
    }

    static double method_8(Class495 class495, Object object) {
        return class495.method_3(object);
    }

    static double method_9(Class495 class495, Object object) {
        return class495.method_4(object);
    }
}

