/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.on;
import manthe.pc;
import manthe.wy_0;
import manthe.wz_0;
import manthe.y5;

class qi
implements pc {
    final y5 b;
    final wy_0 a;
    final wz_0 c;

    qi(wz_0 wz_02, y5 y52, wy_0 wy_02) {
        this.c = wz_02;
        this.b = y52;
        this.a = wy_02;
    }

    @Override
    public void b() {
        on.p.A().c(this.b);
        this.a.M();
    }
}

