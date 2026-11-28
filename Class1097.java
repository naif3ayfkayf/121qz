/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class310;
import manthe.Class763;

public class Class1097
extends Class1129 {
    public Class1097() {
        super("net/minecraftforge/event/entity/living/LivingEvent$LivingUpdateEvent", 0);
    }

    @Override
    public void a(Object object) {
        Class310 class310 = new Class310(object);
        new Class763(class310.h()).fire();
    }
}

