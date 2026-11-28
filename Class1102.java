/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class305;
import manthe.Class793;

public class Class1102
extends Class1129 {
    public Class1102() {
        super("net/minecraftforge/client/event/RenderPlayerEvent$Specials$Pre", 0);
    }

    @Override
    public void a(Object object) {
        Class305 class305 = new Class305(object);
        new Class793(class305, class305.h(), class305.k()).fire();
    }
}

