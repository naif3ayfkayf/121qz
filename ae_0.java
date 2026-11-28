/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.R;
import manthe.on;
import manthe.p1;
import manthe.rz_0;
import manthe.zu_0;

/*
 * Renamed from manthe.Ae
 */
class ae_0
implements R {
    final zu_0 a;

    ae_0(zu_0 zu_02) {
        this.a = zu_02;
    }

    public void a(p1 p12) {
        if (((rz_0)this.a.aj.c()).g()) {
            if (!zu_0.a(this.a)) {
                on.p.l().d(on.p.l().a());
                zu_0.a(this.a, true);
            }
        } else if (zu_0.a(this.a)) {
            zu_0.a(this.a, false);
        }
    }
}

