/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.CQ;
import manthe.kS;
import manthe.k_;
import manthe.ka_0;
import manthe.on;
import manthe.r1;
import manthe.rU;
import manthe.wC;
import manthe.y5;
import manthe.zu_0;

/*
 * Renamed from manthe.za
 */
public class za_0
extends y5 {
    public za_0() {
        super("DuelInfo", 0, 0, CQ.b, null);
    }

    @Override
    public void k() {
        this.z();
    }

    public rU S() {
        r1 r12;
        Iterator<r1> iterator = on.p.F().d().iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!((r12 = iterator.next()) instanceof rU));
        return (rU)r12;
    }

    @Override
    public void a(kS kS2) {
        rU rU2 = this.S();
        if (rU2 == null) {
            return;
        }
        rU2.a(kS2);
        if (zu_0.b(wC.class) != null) {
            zu_0.b(wC.class).a(kS2);
        }
    }

    @Override
    public void a(k_ k_2) {
        rU rU2 = this.S();
        if (rU2 == null) {
            return;
        }
        rU2.a(k_2);
        if (zu_0.b(wC.class) != null) {
            zu_0.b(wC.class).a(k_2);
        }
    }

    @Override
    public void a(ka_0 ka_02) {
        rU rU2 = this.S();
        if (rU2 == null) {
            return;
        }
        rU2.a(ka_02);
        if (zu_0.b(wC.class) != null) {
            zu_0.b(wC.class).a(ka_02);
        }
    }
}

