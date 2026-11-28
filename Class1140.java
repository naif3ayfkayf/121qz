/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class325;
import manthe.Class835;

public class Class1140
extends Class1129 {
    public Class1140() {
        super("net/minecraftforge/client/event/EntityViewRenderEvent$FogDensity", 0);
    }

    @Override
    public void a(Object object) {
        Class325 class325 = new Class325(object);
        Class835 class835 = new Class835(class325, class325.h(), class325.g(), class325.j(), class325.i(), class325.k());
        class835.fire();
        class325.a(class835.getDensity());
    }
}

