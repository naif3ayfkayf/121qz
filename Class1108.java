/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class304;
import manthe.Class815;

public class Class1108
extends Class1129 {
    public Class1108() {
        super("net/minecraftforge/client/event/EntityViewRenderEvent$RenderFogEvent", 0);
    }

    @Override
    public void a(Object object) {
        Class304 class304 = new Class304(object);
        new Class815(class304, class304.h(), class304.g(), class304.j(), class304.i(), class304.k(), class304.l()).fire();
    }
}

