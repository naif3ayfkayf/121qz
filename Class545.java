/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class489;
import manthe.Class64;

public class Class545
extends Class489 {
    private final Class64 field_0 = this.b("renderHelmet", true, Boolean.TYPE);
    private final Class64 field_1 = this.b("renderCape", true, Boolean.TYPE);
    private final Class64 field_2 = this.b("renderItem", true, Boolean.TYPE);

    public Class545() {
        super("net/minecraftforge/client/event/RenderPlayerEvent$Specials$Pre");
    }

    private void method_0(Object object, boolean bl) {
        this.field_0.a(object, bl);
    }

    private void method_1(Object object, boolean bl) {
        this.field_1.a(object, bl);
    }

    private void method_2(Object object, boolean bl) {
        this.field_2.a(object, bl);
    }

    static void method_3(Class545 class545, Object object, boolean bl) {
        class545.method_0(object, bl);
    }

    static void method_4(Class545 class545, Object object, boolean bl) {
        class545.method_1(object, bl);
    }

    static void method_5(Class545 class545, Object object, boolean bl) {
        class545.method_2(object, bl);
    }
}

