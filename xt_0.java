/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.ab_0;
import manthe.uW;
import manthe.xN;

/*
 * Renamed from manthe.xt
 */
public class xt_0
extends xN {
    private ab_0 H;

    public xt_0(ab_0 ab_02) {
        super(xt_0.b.i, ab_02.a());
        this.H = ab_02;
    }

    @Override
    public boolean n() {
        return this.H.c();
    }

    @Override
    public void a(uW uW2) {
        this.H.a(!this.H.c());
    }

    public ab_0 J() {
        return this.H;
    }

    @Override
    public void a() {
        String string = this.H.a();
        if (!this.H.b().equals(this.H.a()) && !this.l()) {
            string = "*" + this.H.e();
        }
        this.b(string);
        super.a();
    }
}

