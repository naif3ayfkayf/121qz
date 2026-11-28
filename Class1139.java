/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class324;
import manthe.Class404;
import manthe.Class744;

public class Class1139
extends Class1129 {
    public Class1139() {
        super("net/minecraftforge/event/entity/EntityJoinWorldEvent", 0);
    }

    @Override
    public void a(Object object) {
        Class324 class324 = new Class324(object);
        Class744 class744 = new Class744(new Class404(class324.g()));
        class744.fire();
    }
}

