/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.rF;
import manthe.ry_0;
import manthe.vK;

/*
 * Renamed from manthe.ch
 */
class ch_0
implements vK {
    final rF a;
    final ry_0 b;

    ch_0(ry_0 ry_02, rF rF2) {
        this.b = ry_02;
        this.a = rF2;
    }

    @Override
    public void a(int n, int n6, int n10) {
        if (n10 != 0) {
            return;
        }
        rF.a(this.a, this.b);
    }
}

