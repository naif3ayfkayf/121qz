/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.DB;
import manthe.qD;
import manthe.vK;

class uy
implements vK {
    final qD a;

    uy(qD qD2) {
        this.a = qD2;
    }

    @Override
    public void a(int n, int n6, int n10) {
        if (n10 != 0) {
            return;
        }
        DB dB = (DB)this.a.p();
        if (dB != null) {
            dB.e(!dB.y());
        }
    }
}

