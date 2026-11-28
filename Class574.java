/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class574
extends Class489 {
    private final Class field_0 = Class1.gc("net/minecraftforge/client/event/RenderGameOverlayEvent$ElementType");
    private final Class64 field_1 = new Class64(this.field_0, "ALL", false, true, this.field_0);
    private final Class64 field_2 = this.b("type", false, this.field_0);
    private final Class64 field_3 = this.b("partialTicks", false, Float.TYPE);

    public Class574() {
        super(Class15.field_255);
    }

    public Object d() {
        return this.field_1.f(null);
    }

    public Object a(Object object) {
        return this.field_2.f(object);
    }

    public float b(Object object) {
        return this.field_3.b(object);
    }
}

