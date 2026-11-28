/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.a;
import manthe.R;
import manthe.cb_0;
import manthe.on;
import manthe.p1;
import manthe.qD;

class uz
implements R {
    final cb_0 a;

    uz(cb_0 cb_02) {
        this.a = cb_02;
    }

    public void a(p1 p12) {
        if (a.a.ib()) {
            if (!((qD)this.a.x.c()).G()) {
                ((qD)this.a.x.c()).g(true);
            }
        } else if (((qD)this.a.x.c()).G() && on.C()) {
            ((qD)this.a.x.c()).g(true);
            a.a.sb();
            ((qD)this.a.x.c()).g(true);
        }
    }
}

