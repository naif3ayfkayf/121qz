/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import manthe.fE;
import manthe.fG;
import manthe.fQ;
import manthe.fh_0;
import manthe.zY;

/*
 * Renamed from manthe.cF
 */
class cf_0
implements Comparator<fQ> {
    final zY a;

    cf_0(zY zY2) {
        this.a = zY2;
    }

    public int a(fQ fQ2, fQ fQ3) {
        fG fG2 = fQ2.f();
        fG fG3 = fQ3.f();
        List<fE> list = new fh_0(fG2.k()).f(fG2);
        List<fE> list2 = new fh_0(fG3.k()).f(fG3);
        int n = 0;
        Iterator<fE> iterator = list.iterator();
        block0: while (iterator.hasNext()) {
            fE fE2 = iterator.next();
            int n6 = fE2.g();
            Iterator<fE> iterator2 = list2.iterator();
            while (true) {
                if (!iterator2.hasNext()) continue block0;
                fE fE3 = iterator2.next();
                int n10 = fE3.g();
                if (n6 != n10) continue;
                n += Integer.compare(fE2.h(), fE3.h());
            }
            break;
        }
        return n;
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((fQ)object, (fQ)object2);
    }
}

