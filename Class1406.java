/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class731;
import manthe.Class774;

public class Class1406
extends Class1405 {
    public Class1406() {
        super("Anti-FML", 8919359, Class106.field_4, "Some servers prevent Forge from connecting\nthis will bypass that.\nYou must reconnect to the server inorder for this to work.");
    }

    @Override
    public boolean n() {
        return true;
    }

    @Override
    public void a(Class731 class731) {
    }

    @Override
    public void a(Class774 class774) {
        if (class774.getPacket().a().getClass().getName().toLowerCase().contains(Class15.field_280)) {
            class774.a(true);
        }
    }
}

