/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.DB;
import manthe.wK;
import manthe.wp_0;
import manthe.zu_0;

class wH
extends wK {
    final zu_0 T;
    final wp_0 S;

    wH(wp_0 wp_02, DB dB, zu_0 zu_02) {
        this.S = wp_02;
        this.T = zu_02;
        super(dB);
    }

    @Override
    public boolean b() {
        return this.T.F.u();
    }

    @Override
    public Color I() {
        return wH.b.u;
    }
}

