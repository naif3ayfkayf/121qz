/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.a;
import manthe.qp;
import manthe.rl_0;
import manthe.s7;

class rK
extends rl_0 {
    final qp N;

    rK(qp qp2, String string, int n, double d3) {
        this.N = qp2;
        super(string, n, d3);
    }

    @Override
    public String E() {
        boolean bl = a.ib();
        if (this.N instanceof s7) {
            s7 s72 = (s7)this.N;
            if (s72.ad() != null && s72.ad().n() && !bl) {
                return "not Working";
            }
            if (s72.ad() != null && s72.ad().p() && s72.ad().c().isEmpty()) {
                return "Do not touch";
            }
        }
        if (this.N.N() && !bl) {
            return "Not Working";
        }
        return super.E();
    }
}

