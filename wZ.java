/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.DB;
import manthe.on;
import manthe.wK;
import manthe.wp_0;

class wZ
extends wK {
    final wp_0 S;

    wZ(wp_0 wp_02, DB dB) {
        this.S = wp_02;
        super(dB);
    }

    @Override
    public void N() {
        if (on.C) {
            return;
        }
        on.p.S();
        super.N();
    }

    @Override
    public void j() {
        if (on.C != this.T()) {
            super.N();
        }
        super.j();
    }
}

