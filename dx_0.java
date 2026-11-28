/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.U;
import manthe.pc;
import manthe.wE;
import manthe.x0;

/*
 * Renamed from manthe.Dx
 */
class dx_0
implements pc {
    final wE c;
    final int b;
    final x0 a;

    dx_0(x0 x02, wE wE2, int n) {
        this.a = x02;
        this.c = wE2;
        this.b = n;
    }

    @Override
    public void b() {
        this.c.a(this.b);
    }

    @Override
    public void a() {
        this.c.m().n().set(this.b, new U(0));
    }
}

