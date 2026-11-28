/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.CQ;
import manthe.D7;
import manthe.ds_0;
import manthe.no_0;
import manthe.p1;
import manthe.pd;
import manthe.r1;
import manthe.r6;
import manthe.rg_0;
import manthe.s7;
import manthe.y5;
import manthe.zE;

public class rA
extends r1 {
    private final CQ ah;
    private final r6 ae;
    private final List<y5> ai = new ArrayList<y5>();
    private final rg_0 ag = new rg_0("test", true);
    private double af;

    public rA(CQ cQ) {
        super(cQ.H(), false);
        this.ah = cQ;
        this.ae = new r6(false);
        this.ae.b(250.0);
        this.aj().b(this.ae);
        this.ag.b(5.0);
        this.ag.z().e(0.5);
        this.ag.a(new no_0(this));
        this.aj().b(this.ag);
        this.aj().a(new D7(0.0, 0.0, 5000, 1, new pd(0, 0, 0, 0)));
        this.c(82.0);
        this.b(20.0);
        this.X().b(cQ.d());
    }

    @Override
    public void c(boolean bl) {
        super.c(bl);
        if (this.ae.z()) {
            this.c(this.af + 5.0);
        } else {
            this.c(this.af);
        }
        int n = 0;
        for (y5 y52 : this.ai) {
            if (y52.x()) continue;
            ++n;
            if (!y52.N()) continue;
            y52.d(false);
        }
        if (n == 0) {
            this.ag.a(false);
        } else {
            this.ag.a(true);
            this.ag.z().a(n + " hidden modules");
        }
        this.ag.c(this.q() - 3.0);
    }

    public CQ am() {
        return this.ah;
    }

    public void a(y5 y52) {
        this.ai.add(y52);
    }

    public void al() {
        double d3 = this.q();
        double d4 = 0.0;
        Iterator<y5> iterator = this.ai.iterator();
        while (true) {
            Iterator<ds_0> iterator2;
            s7 s72;
            y5 y52;
            if (iterator.hasNext()) {
                y52 = iterator.next();
                s72 = new s7(y52);
                y52.a(s72);
                s72.m(y52.v());
                s72.k(true);
                s72.b(14.0);
                double d5 = s72.q();
                if (d5 > d4) {
                    d4 = d5;
                }
                iterator2 = y52.r().iterator();
            } else {
                if (d4 > d3) {
                    d3 = d4;
                }
                d3 += 2.0;
                iterator = this.ai.iterator();
                while (true) {
                    if (!iterator.hasNext()) {
                        this.c(d3);
                        this.af = this.q();
                        return;
                    }
                    y52 = iterator.next();
                    y52.l().c(d3 - 4.0);
                }
            }
            while (iterator2.hasNext()) {
                ds_0 ds_02 = iterator2.next();
                if (ds_02.c() == null) continue;
                s72.d((p1)ds_02.c());
            }
            if (y52.getClass().equals(zE.class)) continue;
            this.ae.d(s72);
        }
    }
}

