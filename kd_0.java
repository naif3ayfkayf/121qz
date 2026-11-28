/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.da_0;
import manthe.ex_0;
import manthe.kl_0;
import manthe.on;
import manthe.y5;

/*
 * Renamed from manthe.kd
 */
public class kd_0
extends kl_0 {
    private static float e;
    private final ex_0 d;

    public kd_0(int n, Object object) {
        this.d = new ex_0(object);
        this.a = n;
        if (n == da_0.b) {
            e = this.d.x();
        }
    }

    @Override
    public boolean fire() {
        Iterator<y5> iterator = on.p.H().e().iterator();
        while (iterator.hasNext()) {
            y5 y52 = iterator.next();
            if (!y52.N()) continue;
            y52.a(this);
        }
        return this.d();
    }

    public double getStepHeight() {
        return this.d.x();
    }

    public void setStepHeight(double d3) {
        this.d.c((float)d3);
    }

    public double getRealHeight() {
        return e;
    }

    static float access$000() {
        return e;
    }
}

