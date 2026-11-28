/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.DY;
import manthe.pc;
import manthe.xm_0;

/*
 * Renamed from manthe.yn
 */
class yn_0
implements pc {
    final DY a;
    final xm_0 b;

    yn_0(xm_0 xm_02, DY dY) {
        this.b = xm_02;
        this.a = dY;
    }

    @Override
    public void b() {
        this.a.r().b().a((Boolean)(this.a.r().b().u() == false ? 1 : 0));
    }
}

