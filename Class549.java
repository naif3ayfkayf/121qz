/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class489;
import manthe.Class64;

public class Class549
extends Class489 {
    private final Class64 field_0 = this.b("result", true, Integer.TYPE);

    public Class549() {
        super("net/minecraftforge/client/event/RenderPlayerEvent$SetArmorModel");
    }

    private void method_0(Object object, int n) {
        this.field_0.a(object, n);
    }

    private int method_1(Object object) {
        return this.field_0.c(object);
    }

    static int method_2(Class549 class549, Object object) {
        return class549.method_1(object);
    }

    static void method_3(Class549 class549, Object object, int n) {
        class549.method_0(object, n);
    }
}

