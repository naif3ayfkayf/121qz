/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class326;
import manthe.Class777;

public class Class1138
extends Class1129 {
    public Class1138() {
        super("net/minecraftforge/client/event/RenderLivingEvent$Post", 0);
    }

    @Override
    public void a(Object object) {
        Class326 class326 = new Class326(object);
        new Class777(class326).fire();
    }
}

