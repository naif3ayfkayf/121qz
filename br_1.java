/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.C4;
import manthe.ds_0;
import manthe.v6;
import manthe.z8;

/*
 * Renamed from manthe.br
 */
class br_1
implements C4 {
    final z8 a;

    br_1(z8 z82) {
        this.a = z82;
    }

    @Override
    public void a(ds_0 ds_02) {
        Iterator iterator = z8.a(this.a).iterator();
        while (true) {
            if (!iterator.hasNext()) {
                z8.a(this.a).clear();
                return;
            }
            v6 v62 = (v6)iterator.next();
            v62.a();
        }
    }
}

