/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.A5;
import manthe.da_0;
import manthe.eC;
import manthe.kl_0;
import manthe.on;
import manthe.y5;

/*
 * Renamed from manthe.kt
 */
public class kt_0
extends kl_0 {
    private final eC d;

    public kt_0(eC eC2, int n) {
        this.d = eC2;
        this.a = n;
    }

    @Override
    public boolean fire() {
        if (!this.getPlayer().a(A5.u)) {
            return false;
        }
        Iterator<y5> iterator = on.p.H().e().iterator();
        while (iterator.hasNext()) {
            y5 y52 = iterator.next();
            if (!y52.N()) continue;
            if (this.a() == da_0.b) {
                y52.b(this);
                continue;
            }
            y52.a(this);
        }
        return this.d();
    }

    public eC getPlayer() {
        return this.d;
    }
}

