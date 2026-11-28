/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import manthe.U;
import manthe.fG;
import manthe.pc;
import manthe.wA;

class ga
implements pc {
    final List b;
    final int a;
    final wA c;

    ga(wA wA2, List list, int n) {
        this.c = wA2;
        this.b = list;
        this.a = n;
    }

    @Override
    public void b() {
        U u = U.a((fG)this.b.get(this.a));
        wA.a(this.c).m().n().set(wA.a(this.c).ak(), u);
    }
}

