/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.List;
import manthe.U;
import manthe.on;
import manthe.rM;
import manthe.rg_0;
import manthe.ry_0;

class r3
extends rg_0 {
    final List J;
    final ry_0 K;

    r3(ry_0 ry_02, boolean bl, List list) {
        this.K = ry_02;
        this.J = list;
        super(bl);
    }

    @Override
    public void c(boolean bl) {
        U u;
        int n;
        super.c(bl);
        if (ry_0.b(this.K)) {
            this.a(g);
            this.e(1.0);
            this.c(new Color(65, 65, 65));
        } else {
            this.a(g);
            this.e(0.0);
        }
        boolean bl2 = true;
        for (n = 0; n < 9; ++n) {
            u = (U)this.J.get(n);
            if (u.c() == 0) continue;
            bl2 = false;
        }
        if (!bl2) {
            for (n = 0; n < 9; ++n) {
                u = (U)this.J.get(n);
                rM rM2 = new rM(u.c(), false);
                rM2.b(5.0);
                rM2.a(u);
                rM2.a(-2.0 + this.t() + (double)(n * 7));
                rM2.d(this.k() - 2.0);
                rM2.a(0.5f);
                rM2.c(false);
            }
        } else if (this.g()) {
            on.p.E().c("Click to configure", this.t() + 2.0, this.k() + 2.5, -1);
        }
    }
}

