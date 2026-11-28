/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.DE;
import manthe.cb_0;
import manthe.wp_0;
import manthe.xd;

/*
 * Renamed from manthe.xj
 */
class xj_0
extends xd {
    final cb_0 G;
    final wp_0 F;

    xj_0(wp_0 wp_02, DE dE, cb_0 cb_02) {
        this.F = wp_02;
        this.G = cb_02;
        super(dE);
    }

    @Override
    public boolean b() {
        return this.G.t.u();
    }

    @Override
    public Color I() {
        return xj_0.b.u;
    }
}

