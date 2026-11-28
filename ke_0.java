/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.da_0;
import manthe.kl_0;
import manthe.on;
import manthe.xR;
import manthe.y5;
import manthe.zu_0;

/*
 * Renamed from manthe.ke
 */
public class ke_0
extends kl_0 {
    private final float d;

    public ke_0(int n, float f10) {
        this.a = n;
        this.d = f10;
    }

    @Override
    public boolean fire() {
        for (y5 y52 : on.p.H().e()) {
            if (y52 instanceof zu_0 && this.a() == da_0.b) {
                ((zu_0)y52).c(this);
            }
            if (!y52.N()) continue;
            if (this.a() == da_0.b) {
                y52.b(this);
                continue;
            }
            y52.a(this);
        }
        if (this.a() == da_0.b && xR.A != null) {
            xR.A.m();
        }
        return this.d();
    }

    public float getTicks() {
        return this.d;
    }
}

