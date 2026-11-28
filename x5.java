/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.DE;
import manthe.pe_0;
import manthe.xd;
import manthe.xu_0;

class x5
extends xu_0 {
    final xd W;

    x5(xd xd2, String string, DE dE, Color[] colorArray) {
        this.W = xd2;
        super(string, dE, colorArray);
    }

    @Override
    protected void Q() {
        pe_0.a("teamdot", this.d() + (double)this.J().o().floatValue(), this.S.b() + this.S.c() / 2.0, this.S.d(), this.S.c(), this.P().q());
    }

    @Override
    public boolean U() {
        return false;
    }
}

