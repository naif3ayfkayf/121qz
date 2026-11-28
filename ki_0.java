/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.ak_0;
import manthe.kl_0;
import manthe.on;
import manthe.pf_0;
import manthe.y5;
import manthe.ya_0;
import manthe.z5;

/*
 * Renamed from manthe.ki
 */
public class ki_0
extends kl_0 {
    private final int e;
    private final boolean d;

    public ki_0(int n, boolean bl) {
        this.e = n;
        this.d = bl;
    }

    @Override
    public boolean fire() {
        int n = -100 + this.getButton();
        if (!this.getButtonState()) {
            return this.d();
        }
        if (!on.p.h()) {
            pf_0.a();
        }
        if (on.p.t().y.u().booleanValue() && this.getButton() == 2) {
            on.p.N().f();
        }
        for (ak_0 yt_02 : on.p.l().d()) {
            if (!yt_02.a(n)) continue;
            return this.d();
        }
        for (y5 y52 : on.p.H().e()) {
            if (!y52.c().isEmpty()) {
                y52.a(n);
            }
            if (!y52.N()) continue;
            y52.a(this);
        }
        if (this.getButtonState()) {
            ya_0 ya_02 = on.p.f().b(n);
            if (ya_02 == null) {
                return this.d();
            }
            on.p.H().b(z5.class).a(ya_02);
        }
        return this.d();
    }

    public boolean getButtonState() {
        return this.d;
    }

    public int getButton() {
        return this.e;
    }
}

