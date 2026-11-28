/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class336;
import manthe.Class363;
import manthe.Class444;
import manthe.Class769;

public class Class1463
extends Class1405 {
    private final Class137 field_0 = Class137.a(this, "Health", "#.#", "", 0.5, 8.0, 10.0, 0.5, "Minimum health to regen at\nMay not bypass Anti-Cheats");

    public Class1463() {
        super("Regen", 8919359, Class106.field_4, "Regenerates health quicker.");
    }

    @Override
    public boolean n() {
        return true;
    }

    @Override
    public void b(Class769 class769) {
        Class363 class363 = Class336.k();
        if ((double)class363.aD() < this.field_0.a() * 2.0 && class363.a2().f() > 16 && !class363.bd() && class363.J() && class363.v() && !Class336.s().l().h() && !class363.H() && class363.ad() % 5 == 1 && !class363.j()) {
            Class444 class444 = Class444.a(false);
            for (int i = 0; i < 40; ++i) {
                class363.bp().a(class444);
            }
        }
    }
}

