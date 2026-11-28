/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.CQ;
import manthe.ds_2;
import manthe.ki_0;
import manthe.on;
import manthe.r1;
import manthe.rO;
import manthe.y5;

public class z_
extends y5 {
    public z_() {
        super("CPSMod", 0, 0, CQ.b, null);
    }

    @Override
    public void k() {
    }

    public rO S() {
        r1 r12;
        Iterator<r1> iterator = on.p.F().d().iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!((r12 = iterator.next()) instanceof rO));
        return (rO)r12;
    }

    @Override
    public void a(ki_0 ki_02) {
        rO rO2 = this.S();
        if (rO2 == null) {
            return;
        }
        int n = ds_2.s().m().i();
        if (ki_02.getButtonState() && ki_02.getButton() == n + 100) {
            rO2.a(System.currentTimeMillis());
        }
    }
}

