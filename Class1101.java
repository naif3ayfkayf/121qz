/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class332;
import manthe.Class821;

public class Class1101
extends Class1129 {
    public Class1101() {
        super("net/minecraftforge/client/event/RenderPlayerEvent$SetArmorModel", 0);
    }

    @Override
    public void a(Object object) {
        Class332 class332 = new Class332(object);
        new Class821(class332, class332.g()).fire();
    }
}

