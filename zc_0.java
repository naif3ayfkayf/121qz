/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.CQ;
import manthe.kJ;
import manthe.on;
import manthe.r1;
import manthe.rr_0;
import manthe.y5;

/*
 * Renamed from manthe.zc
 */
public class zc_0
extends y5 {
    public zc_0() {
        super("TargetInfo", 0, 0, CQ.b, null);
    }

    @Override
    public void k() {
        this.z();
    }

    public rr_0 S() {
        r1 r12;
        Iterator<r1> iterator = on.p.F().d().iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!((r12 = iterator.next()) instanceof rr_0));
        return (rr_0)r12;
    }

    @Override
    public void a(kJ kJ2) {
        rr_0 rr_02 = this.S();
        if (rr_02 == null) {
            return;
        }
        rr_02.a(kJ2);
    }
}

