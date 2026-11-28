/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class286;
import manthe.Class823;

public class Class1098
extends Class1129 {
    public Class1098() {
        super("net/minecraftforge/client/event/RenderLivingEvent$Specials$Pre", 0);
    }

    @Override
    public void a(Object object) {
        Class286 class286 = new Class286(object);
        new Class823(class286).fire();
    }
}

