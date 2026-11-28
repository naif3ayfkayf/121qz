/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class280;
import manthe.Class808;

public class Class1124
extends Class1129 {
    public Class1124() {
        super("net/minecraftforge/client/event/MouseEvent", 0);
    }

    @Override
    public void a(Object object) {
        new Class808(new Class280(object)).fire();
    }
}

