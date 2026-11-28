/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.BI;
import manthe.CQ;
import manthe.ds_0;
import manthe.on;
import manthe.r_;
import manthe.vK;
import manthe.y5;
import manthe.yt_0;
import manthe.zE;

class pS
implements vK {
    final r_ a;

    pS(r_ r_2) {
        this.a = r_2;
    }

    @Override
    public void a(int n, int n6, int n10) {
        BI bI;
        Iterator<BI> iterator = on.p.H().e().iterator();
        block0: while (true) {
            if (iterator.hasNext()) {
                bI = iterator.next();
                if ((((y5)bI).Q() != CQ.b || bI instanceof zE) && ((y5)bI).N()) {
                    ((y5)bI).d(false);
                }
                ((yt_0)((Object)bI)).c().clear();
                if (((y5)bI).P() != 0) {
                    ((yt_0)((Object)bI)).c().add(((y5)bI).P());
                }
                if (((y5)bI).l() != null && ((y5)bI).l().Y() != null) {
                    ((y5)bI).l().Y().g(((y5)bI).v());
                }
            } else {
                iterator = on.p.o().a().iterator();
                break;
            }
            Iterator<ds_0> iterator2 = ((y5)bI).r().iterator();
            while (true) {
                if (!iterator2.hasNext()) continue block0;
                ds_0 ds_02 = iterator2.next();
                if (ds_02.b() == null) continue;
                ds_02.q();
            }
            break;
        }
        while (iterator.hasNext()) {
            bI = (ds_0)iterator.next();
            if (((ds_0)bI).b() == null) continue;
            ((ds_0)bI).q();
        }
        return;
    }
}

