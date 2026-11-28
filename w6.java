/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.CQ;
import manthe.d0_0;
import manthe.ds_2;
import manthe.on;
import manthe.wM;
import manthe.wy_0;
import manthe.wz_0;
import manthe.xb_0;
import manthe.y5;
import manthe.zu_0;

public class w6
extends wy_0 {
    public w6() {
        super(CQ.b);
        this.a(w6.b.u);
        this.W().e(false);
        this.W().b("wrap");
        this.P = false;
        this.a(new xb_0(this));
    }

    @Override
    public void V() {
        if (this.c() != 7.0) {
            this.aq();
        }
    }

    @Override
    public void K() {
    }

    @Override
    public void S() {
    }

    public void b(String string) {
        this.J();
        if (string == null || string.length() < 1) {
            return;
        }
        Iterator<y5> iterator = on.p.H().e().iterator();
        while (iterator.hasNext()) {
            y5 y52 = iterator.next();
            if (y52.Q().equals(CQ.b) || !y52.H().toLowerCase().contains(string.toLowerCase())) continue;
            wz_0 wz_02 = new wz_0(this, y52);
            this.a((wM)wz_02, new Object[0]);
            wz_02.R();
        }
        return;
    }

    public void aq() {
        d0_0 d0_02 = ds_2.p();
        this.a((double)d0_02.g() / 2.0 - this.e() / 2.0, 7.0);
    }

    @Override
    public void n() {
    }

    @Override
    public String ad() {
        return "ModuleSearch";
    }

    @Override
    public boolean b() {
        return zu_0.T.R.v().equals(zu_0.T.O);
    }
}

