/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class317;
import manthe.Class801;

public class Class1133
extends Class1129 {
    public Class1133() {
        super("net/minecraftforge/client/event/RenderPlayerEvent$Post", 0);
    }

    @Override
    public void a(Object object) {
        Class317 class317 = new Class317(object);
        new Class801(class317).fire();
    }
}

