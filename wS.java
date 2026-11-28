/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.DB;
import manthe.cb_0;
import manthe.wK;
import manthe.wp_0;

class wS
extends wK {
    final cb_0 T;
    final wp_0 S;

    wS(wp_0 wp_02, DB dB, cb_0 cb_02) {
        this.S = wp_02;
        this.T = cb_02;
        super(dB);
    }

    @Override
    public boolean b() {
        return this.T.t.u();
    }

    @Override
    public Color I() {
        return wS.b.u;
    }
}

