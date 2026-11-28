/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.A5;
import manthe.AR;
import manthe.L;
import manthe.Y;
import manthe.ds_2;
import manthe.eC;
import manthe.eJ;
import manthe.ex_0;
import manthe.gO;
import manthe.mq;
import manthe.o7;
import manthe.on;
import manthe.pe_0;
import manthe.rj_0;
import manthe.uW;
import manthe.w2;
import manthe.wM;
import org.lwjgl.opengl.GL11;

/*
 * Renamed from manthe.xs
 */
public class xs_0
extends wM {
    private w2 z;

    public xs_0(w2 w22) {
        this.z = w22;
    }

    @Override
    public void a() {
        this.f(false);
    }

    @Override
    public void k() {
        this.f(true);
    }

    private void f(boolean bl) {
        block29: {
            Iterator iterator;
            int n;
            ArrayList arrayList;
            List<eC> list;
            rj_0 rj_02;
            eJ eJ2;
            double d3;
            double d4;
            mq mq2;
            block28: {
                boolean bl2;
                List list2;
                block27: {
                    mq2 = on.p.a(1.0);
                    d4 = this.d();
                    d3 = (float)((double)((float)this.c()) - (bl ? this.z.Y().f() : -2.0));
                    eJ2 = ds_2.k();
                    gO gO2 = ds_2.t();
                    if (gO2.e() || eJ2.e()) {
                        return;
                    }
                    list2 = gO2.j();
                    rj_02 = rj_0.al();
                    if (rj_02.aj.v() == rj_02.ak) break block27;
                    list = new ArrayList<eC>();
                    arrayList = new ArrayList();
                    n = rj_02.aA.a().intValue();
                    iterator = list2.iterator();
                    break block28;
                }
                boolean bl3 = GL11.glIsEnabled(3042);
                double d5 = rj_02.at.a();
                double d6 = d5 / 2.0;
                double d7 = rj_02.av.a();
                double d8 = rj_02.aw.a();
                boolean bl4 = bl2 = rj_02.au.v() == rj_02.ax;
                if (rj_02.al.u().booleanValue()) {
                    if (bl2) {
                        pe_0.a(d4, d3, d5, d5, new Color(-1877995504, true), false, 3.0f, 1.0f);
                    } else {
                        o7.a(d4, d3, 0.0, d5, 0.0, 0.0, 0.0, 0.5);
                    }
                }
                if (rj_02.af.u().booleanValue()) {
                    o7.a((d4 -= 0.5) + d5 / 2.0 - 0.5, (d3 -= 0.5) + 0.5, d4 + d5 / 2.0 + 0.5, d3 + d5 - 0.5, new Color(-10132123, true));
                    o7.a(d4 + 0.5, d3 + d5 / 2.0 - 0.5, d4 + d5 - 0.5, d3 + d5 / 2.0 + 0.5, new Color(-10132123, true));
                }
                if (rj_02.al.u().booleanValue() && bl2) {
                    pe_0.a(d4 + 1.0, d3 + 0.5, d5 - 2.0, 1.5, (Color)on.p.t().r.K(), false, 1.0f, 1.0f);
                    L l = new L(xs_0.b.u);
                    l.d(100);
                    pe_0.a(d4, d3, d5, d5, (Color)l, 3.0f, 1.0f, 1.0f);
                }
                for (Object e10 : list2) {
                    double d10;
                    double d11;
                    if (e10 == eJ2.a()) continue;
                    eC eC2 = new eC(e10);
                    double d12 = eJ2.T() + (eJ2.z() - eJ2.T()) * (double)ds_2.O().g();
                    double d13 = eJ2.X() + (eJ2.g() - eJ2.X()) * (double)ds_2.O().g();
                    double d14 = eC2.T() + (eC2.z() - eC2.T()) * (double)ds_2.O().g();
                    double d15 = eC2.X() + (eC2.g() - eC2.X()) * (double)ds_2.O().g();
                    double d16 = d14 - d12;
                    double d17 = d15 - d13;
                    double d18 = d4 + d6;
                    double d19 = d3 + d6;
                    float f10 = (float)Math.cos((double)eJ2.U() * (Math.PI / 180));
                    float f11 = (float)Math.sin((double)eJ2.U() * (Math.PI / 180));
                    double d20 = -(d16 * (double)f10 + d17 * (double)f11) * d7;
                    double d21 = -(d17 * (double)f10 - d16 * (double)f11) * d7;
                    if (bl2) {
                        d11 = d18 + (rj_02.aq.u() == false ? d20 : Y.a(d20, -d6 + d8 / 2.0, d6 - d8 / 2.0));
                        d10 = d19 + (rj_02.aq.u() == false ? d21 : Y.a(d21, -d6 + d8 / 2.0, d6 - d8 / 2.0));
                        d10 = Math.max(d10, d3 + 4.0);
                    } else {
                        if (rj_02.aq.u().booleanValue() && Math.sqrt(d20 * d20 + d21 * d21) > d6) {
                            float f12 = (float)Math.atan2(d21, d20);
                            d20 = (float)((d6 - 0.5) * Math.cos(f12));
                            d21 = (float)((d6 - 0.5) * Math.sin(f12));
                        }
                        d11 = d18 + d20;
                        d10 = d19 + d21;
                    }
                    Color color = Color.WHITE;
                    if (rj_02.aB.v() == rj_02.ag) {
                        color = rj_02.az.K();
                    } else if (rj_02.aB.v() == rj_02.aC) {
                        L l = on.p.t().a(eC2, true);
                        if (l != null) {
                            color = l;
                        }
                    } else if (rj_02.aB.v() == rj_02.am) {
                        Color color2 = color = on.p.t().a((ex_0)eC2) ? rj_02.ar.K() : rj_02.ap.K();
                    }
                    if (on.p.N().c(eC2.S()) && on.p.N().c.u().booleanValue()) {
                        color = on.p.N().e.K();
                    }
                    if (on.p.b().a(eC2.S()) && on.p.b().c.u().booleanValue()) {
                        color = on.p.b().e.K();
                    }
                    if (rj_02.an.v() == rj_02.ae) {
                        o7.a(d11 - d8 / 2.0, d10 - d8 / 2.0, d11 + d8 / 2.0, d10 + d8 / 2.0, 0.5, color, new Color(0x50000000, true));
                        continue;
                    }
                    double d22 = d8 / 2.0;
                    pe_0.b(d11 - d22, d10 - d22, d8, 0.5, color);
                    pe_0.a((float)(d11 - d22), (float)(d10 - d22), (float)d8, 1.0f, 0.75f, new Color(-16777216, true));
                }
                if (bl3 && !GL11.glIsEnabled(3042)) {
                    GL11.glEnable(3042);
                }
                break block29;
            }
            while (iterator.hasNext()) {
                Object e11 = iterator.next();
                if (!A5.cc.isAssignableFrom(e11.getClass()) || e11 == eJ2.a() || arrayList.contains(e11)) continue;
                eC eC3 = new eC(e11);
                if (n != 0 && !(eJ2.a(eC3) <= (float)n) || on.p.t().b((ex_0)eC3)) continue;
                list.add(eC3);
                arrayList.add(e11);
            }
            if (list.isEmpty()) {
                return;
            }
            list.sort(new AR(this, eJ2));
            int n6 = rj_02.ai.a().intValue();
            int n10 = 0;
            if (rj_02.ai.a() != 0.0 && list.size() > n6) {
                n10 = list.size() - n6;
                list = list.subList(0, n6);
            }
            int n11 = 0;
            for (eC eC4 : list) {
                int n12 = (int)eJ2.a(eC4);
                String string = n12 > 100 ? "a" : (n12 > 50 ? "e" : "c");
                String string2 = String.format("\u00a7%s%dm", string, n12);
                if (rj_02.al.u().booleanValue()) {
                    o7.a(d4, d3 + (double)n11, d4 + this.e(), d3 + (double)n11 + 10.0, new Color(20, 20, 20, 180));
                    o7.a(d4, d3 + (double)n11 + 9.5, d4 + this.e(), d3 + (double)n11 + 10.0, new Color(25, 25, 25, 65));
                }
                int n13 = on.p.N().a(eC4) ? on.p.N().e.s() : (on.p.b().a(eC4) ? on.p.b().e.s() : -1);
                mq2.a(eC4.S(), d4 + 1.0, d3 + 2.0 + (double)n11, n13);
                mq2.a(string2, d4 + this.e() - mq2.b(string2) - 1.0, d3 + 2.0 + (double)n11, -1);
                n11 += 10;
            }
            if (n10 > 0) {
                if (rj_02.al.u().booleanValue()) {
                    o7.a(d4, d3 + (double)n11, d4 + this.e(), d3 + (double)n11 + 10.0, new Color(20, 20, 20, 180));
                    o7.a(d4, d3 + (double)n11 + 9.5, d4 + this.e(), d3 + (double)n11 + 10.0, new Color(25, 25, 25, 65));
                }
                mq2.a(n10 + " more...", d4 + 1.0, d3 + 2.0 + (double)n11, -1);
            }
        }
    }

    @Override
    public void j() {
    }

    @Override
    public void a(uW uW2) {
    }

    @Override
    public void i() {
    }

    @Override
    public double g() {
        return 0.0;
    }

    @Override
    public double h() {
        return 0.0;
    }
}

