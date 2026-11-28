/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class1405;
import manthe.Class1418;
import manthe.Class15;
import manthe.Class336;
import manthe.Class363;
import manthe.Class774;

public class Class1497
extends Class1405 {
    private boolean field_0;

    public Class1497() {
        super("PotionSaver", -256, Class106.field_4, "Saves your potion effect(s) duration when standing still");
    }

    @Override
    public boolean n() {
        return true;
    }

    @Override
    public void a(Class774 class774) {
        Class363 class363 = Class336.k();
        if (class363.d() && !class363.aJ().isEmpty() && !this.method_0(class363) && (class363.v() || class363.J())) {
            if (class774.getPacket().a(Class15.field_191)) {
                this.field_0 = true;
                class774.a(true);
            }
        } else {
            this.field_0 = false;
        }
    }

    private boolean method_0(Class363 class363) {
        return class363.k() != 0.0 || class363.u() != 0.0;
    }

    @Override
    public int y() {
        return this.field_0 ? -256 : Class1418.a(160);
    }
}

