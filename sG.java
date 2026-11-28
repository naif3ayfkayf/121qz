/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.rq_0;
import manthe.sb_0;

class sG
extends sb_0 {
    final rq_0 S;

    sG(rq_0 rq_02, int n) {
        this.S = rq_02;
        super(n);
    }

    @Override
    public boolean a(char c2, int n) {
        if (this.y() && n == 28) {
            rq_0.a(this.S).a().a(0, 0, 0);
            return true;
        }
        return super.a(c2, n);
    }
}

