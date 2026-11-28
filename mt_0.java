/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.sI;
import manthe.vK;

/*
 * Renamed from manthe.mt
 */
class mt_0
implements vK {
    final sI a;

    mt_0(sI sI2) {
        this.a = sI2;
    }

    @Override
    public void a(int n, int n6, int n10) {
        if (n10 == 0) {
            this.a.F();
        } else if (n10 == 1 && sI.a(this.a).e()) {
            sI.a(this.a).a().a(n, n6, 0);
        }
    }
}

