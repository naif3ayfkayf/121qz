/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class1405;
import manthe.Class336;
import manthe.Class337;
import manthe.Class424;
import manthe.Class751;
import manthe.Class938;

public class Class1089
extends Class1129 {
    public Class1089() {
        super("net/minecraftforge/event/entity/player/PlayerInteractEvent", 0);
    }

    @Override
    public void a(Object object) {
        Class337 class337 = new Class337(object);
        if (class337.m() == 0 && class337.i() == 0 && class337.k() == 0 && class337.j() == -1 && class337.n().equals("RIGHT_CLICK_AIR")) {
            Class424 class424 = Class336.k().aG();
            Class751 class751 = new Class751(class424);
            for (Class1405 class1405 : Class938.field_6.H().e()) {
                if (!class1405.N()) continue;
                class1405.a(class751);
            }
        }
    }
}

