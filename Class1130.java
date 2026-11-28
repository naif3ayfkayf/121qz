/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class319;
import manthe.Class739;

public class Class1130
extends Class1129 {
    public Class1130() {
        super("net/minecraftforge/event/entity/player/PlayerEvent$NameFormat", 0);
    }

    @Override
    public void a(Object object) {
        Class319 class319 = new Class319(object);
        Class739 class739 = new Class739(class319.g(), class319.h());
        class739.fire();
        class319.a(class739.getDisplayName());
    }
}

