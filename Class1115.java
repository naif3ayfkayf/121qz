/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class256;
import manthe.Class789;

public class Class1115
extends Class1129 {
    public Class1115() {
        super("net/minecraftforge/client/event/EntityViewRenderEvent$FogColors", 0);
    }

    @Override
    public void a(Object object) {
        Class256 class256 = new Class256(object);
        Class789 class789 = new Class789(class256, class256.h(), class256.g(), class256.j(), class256.i(), class256.m(), class256.l(), class256.k());
        class789.fire();
        class256.a(class789.getRed());
        class256.b(class789.getGreen());
        class256.c(class789.getBlue());
    }
}

