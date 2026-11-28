/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class317;
import manthe.Class797;

public class Class1118
extends Class1129 {
    public Class1118() {
        super("net/minecraftforge/client/event/RenderPlayerEvent$Pre", 0);
    }

    @Override
    public void a(Object object) {
        Class317 class317 = new Class317(object);
        Class797 class797 = new Class797(class317);
        if (class797.fire()) {
            class797.getForgeEvent().a(true);
        }
    }
}

