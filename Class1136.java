/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class300;
import manthe.Class315;
import manthe.Class832;

public class Class1136
extends Class1129 {
    public Class1136() {
        super("net/minecraftforge/client/event/GuiOpenEvent", 0);
    }

    @Override
    public void a(Object object) {
        Class300 class300 = new Class300(object);
        Class832 class832 = new Class832(class300, class300.g());
        class832.fire();
        Class315 class315 = class832.getGui();
        class300.a(class315);
    }
}

