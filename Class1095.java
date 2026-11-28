/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class314;
import manthe.Class770;

public class Class1095
extends Class1129 {
    public Class1095() {
        super("net/minecraftforge/client/event/RenderHandEvent", 0);
    }

    @Override
    public void a(Object object) {
        Class314 class314 = new Class314(object);
        new Class770(class314.g()).fire();
    }
}

