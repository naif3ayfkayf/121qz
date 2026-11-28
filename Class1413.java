/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class133;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class336;
import manthe.Class363;
import manthe.Class444;
import manthe.Class455;
import manthe.Class769;

public class Class1413
extends Class1405 {
    private final Class133 field_0 = Class133.a((Object)this, "Fast Bow", false, "Makes you shoot your bow faster.");
    private final Class137 field_1 = Class137.a(this, "Ticks", "#", "", 1.0, 14.0, 40.0, 1.0, "The amount of ticks you have to use an item to consume.");

    public Class1413() {
        super("FastConsume", -256, Class106.field_4, "Use/Consume items quicker.");
        this.a(this.field_1, this.field_0);
    }

    @Override
    public void b(Class769 class769) {
        Class363 class363 = Class336.k();
        if ((double)class363.be() == this.field_1.a() && this.method_0(class363.a_().k())) {
            for (int i = 0; i < 30; ++i) {
                class363.bp().a(Class444.a(true));
            }
            Class336.K().a(class363);
        }
    }

    private boolean method_0(Class455 class455) {
        return !class455.a(Class15.field_43) && (this.field_0.u() != false || !class455.a(Class15.field_115));
    }
}

