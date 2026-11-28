/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.DY;
import manthe.pc;
import manthe.xm_0;

class vO
implements pc {
    final DY b;
    final xm_0 a;

    vO(xm_0 xm_02, DY dY) {
        this.a = xm_02;
        this.b = dY;
    }

    @Override
    public void b() {
        this.b.r().e().a((Boolean)(this.b.r().e().u() == false ? 1 : 0));
    }
}

