/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class326;
import manthe.Class790;

public class Class1113
extends Class1129 {
    public Class1113() {
        super("net/minecraftforge/client/event/RenderLivingEvent$Pre", 0);
    }

    @Override
    public void a(Object object) {
        Class326 class326 = new Class326(object);
        new Class790(class326).fire();
    }
}

