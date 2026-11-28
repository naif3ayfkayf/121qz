/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class291;
import manthe.Class773;

public class Class1087
extends Class1129 {
    public Class1087() {
        super("net/minecraftforge/client/event/RenderWorldLastEvent", 0);
    }

    @Override
    public void a(Object object) {
        Class291 class291 = new Class291(object);
        new Class773(class291.g()).fire();
    }
}

