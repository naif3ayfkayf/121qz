/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import manthe.DB;
import manthe.DE;
import manthe.DF;
import manthe.DP;
import manthe.DU;
import manthe.DX;
import manthe.DY;
import manthe.Dv;
import manthe.bo_0;
import manthe.c2_0;
import manthe.ce_0;
import manthe.dc_0;
import manthe.ds_0;
import manthe.dy_0;
import manthe.i_0;
import manthe.k9;
import manthe.mq;
import manthe.nq_0;
import manthe.o7;
import manthe.on;
import manthe.pe_0;
import manthe.qG;
import manthe.qi;
import manthe.uR;
import manthe.uS;
import manthe.w0;
import manthe.w1;
import manthe.w3;
import manthe.w4;
import manthe.w5;
import manthe.wI;
import manthe.wK;
import manthe.wM;
import manthe.wQ;
import manthe.wV;
import manthe.wh_0;
import manthe.wo_0;
import manthe.wy_0;
import manthe.xA;
import manthe.xc_0;
import manthe.xx_0;
import manthe.xy_0;
import manthe.y5;
import manthe.zE;
import manthe.zu_0;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

/*
 * Renamed from manthe.wz
 */
public class wz_0
extends wI {
    private wy_0 X;
    private double P;
    private y5 E;
    private boolean I;
    private boolean W;
    private boolean S;
    private boolean O;
    private double M;
    private double U;
    private int F = -1;
    private String Z = null;
    private int V = 0;
    private final long L = 2000L;
    private long T = 0L;
    private List<wM> Y = new ArrayList<wM>();
    private wh_0 Q = new wh_0("newclose", 1.5);
    private wh_0 N = new wh_0("newrearrange", 1.5);
    private i_0 G = new i_0(0.15, 0.0, 1.0);
    private wV J = new wV("settingdots");
    private wV R = new wV("newstar");
    private DU H;
    private wK D;
    private w4 K;

    public wz_0(wy_0 wy2, y5 y52, double d3) {
        this.X = wy2;
        this.E = y52;
        this.P = d3;
        this.K = new w4(y52);
        this.D = new w1(this, "NOT WORKING !", 0.75);
        this.D.a(wz_0.b.d);
        this.D.a(false);
        this.D.c(new qG(this));
        this.a(wz_0.b.k);
        if (y52.M() != null) {
            this.a(y52.M());
        }
        wz_0 wz2 = this;
        if (wy2 instanceof w0) {
            this.S = true;
        }
        this.Q.c(new qi(this, y52, wy2));
        this.Q.a("Remove module from favorites");
        this.N.c(new dc_0(this, wz2));
        this.J.c(new uS(this, wy2));
        this.R.c(new ce_0(this, y52));
        this.R.a("Add module to favorites");
        this.c(new nq_0(this, y52));
        this.a(this.D, this.K, this.Q, this.N, this.J, this.R);
    }

    public wz_0(wy_0 wy2, y5 y52) {
        this(wy2, y52, 0.9);
    }

    private void a(double d3, double d22, Color color) {
        o7.a(this.d(), this.c(), this.e(), this.f());
        mq mq2 = this.e(0.75);
        pe_0.c(this.d(), this.c(), mq2.b(this.Z) + 10.0, this.f(), wz_0.b.u);
        int n = 7;
        double d32 = this.d() + mq2.b(this.Z) + 10.0 - 1.0;
        double d4 = this.c() + this.f();
        double d5 = d32;
        double d6 = this.c() - 4.0;
        double d7 = d32 + (double)n;
        double d8 = d4;
        pe_0.a(d32 + 1.0, d4, d5 + 1.0, d6 - 20.0, d7 + 1.0, d8, new Color(16, 16, 16, 255));
        pe_0.a(d32, d4, d5, d6, d7, d8, wz_0.b.u);
        mq2.a(this.Z, d3, d22, color);
        GL11.glDisable(3089);
    }

    @Override
    public void a() {
        if (this.O) {
            this.O();
            this.P();
        }
        if (this.D.b()) {
            this.D.c(this.d());
            this.D.a(this.c());
            this.D.b(this.e() - this.J.e() + 2.5);
            this.D.d(this.f());
            this.K.a(false);
            this.J.a(false);
            this.a(0.0, 0.0, wz_0.b.d);
            return;
        }
        mq mq2 = this.e(this.P);
        double d3 = mq2.a(this.E.H());
        double d22 = this.c() + this.f() / 2.0 - d3 / 2.0;
        double d32 = this.c() + this.f() / 2.0 - 4.0;
        double d4 = this.d() + 5.0;
        Color color = this.I();
        Color color2 = wz_0.b.r;
        if (this.E.N()) {
            color = b.e();
            color2 = b.c();
        } else if (this.I || this.W || this.Z != null) {
            color = wz_0.b.m;
            color2 = wz_0.b.c;
        }
        double d5 = this.d() + this.e() - 10.0 - 8.0;
        if ((this.Z != null && this.Z.startsWith("MUST") || this.E.f() || this.I || this.K.O().c() || this.W) && !zu_0.E) {
            this.K.c(d5 -= this.K.e());
            this.K.a(this.c() + 5.0);
            this.K.a(true);
            d5 -= 5.0;
        } else {
            this.K.a(false);
        }
        if (this.W && !this.S) {
            this.R.a(true);
            this.R.d(this.E.L() ? wz_0.b.w : (this.E.N() ? color2 : null));
            this.R.c(d5 -= this.R.e());
            this.R.a(this.c());
            this.R.d(this.f());
            d5 -= 5.0;
        } else {
            this.R.a(false);
        }
        pe_0.c(this.d(), this.c(), this.e(), this.f(), color);
        if (zu_0.E) {
            if (this.W) {
                this.W = false;
                this.X.a((y5)null);
                this.N();
                return;
            }
            double d6 = this.S ? 38.0 : 20.0;
            d4 += d6;
            pe_0.c(this.d(), this.c(), d6, this.f(), wz_0.b.u);
            this.R.a(false);
            this.J.a(false);
            if (this.S) {
                this.Q.a(true);
                this.Q.c(this.d() + 5.0);
                this.Q.a(this.c());
                this.Q.d(this.f());
                this.N.a(true);
                this.N.c(this.d() + 10.0 + 8.0 * this.Q.H);
                this.N.a(this.c());
                this.N.d(this.f());
            } else {
                this.H = new DU(this.d(), this.c(), d6, this.f());
                double d7 = 7.0;
                double d8 = 0.5;
                double d92 = d8 + 0.5;
                if (this.E.x()) {
                    pe_0.c(this.d() + d7, this.c() + d7, d6 - d7 * 2.0, this.f() - d7 * 2.0, b.e());
                    pe_0.c(this.d() + d7 + d8, this.c() + d7 + d8, d6 - (d7 + d8) * 2.0, this.f() - (d7 + d8) * 2.0, wz_0.b.u);
                    pe_0.c(this.d() + d7 + d92, this.c() + d7 + d92, d6 - (d7 + d92) * 2.0, this.f() - (d7 + d92) * 2.0, b.e());
                } else {
                    pe_0.c(this.d() + d7, this.c() + d7, d6 - d7 * 2.0, this.f() - d7 * 2.0, wz_0.b.y);
                    pe_0.c(this.d() + d7 + d8, this.c() + d7 + d8, d6 - (d7 + d8) * 2.0, this.f() - (d7 + d8) * 2.0, wz_0.b.u);
                }
            }
        } else {
            this.Q.a(false);
            this.N.a(false);
            this.J.a(true);
            this.J.d(this.E.N() ? color2 : null);
            this.J.c(this.d() + this.e() - 5.0 - 8.0);
            this.J.a(this.c());
            this.J.d(this.f());
        }
        boolean bl = !on.C && this.E.n() && !this.E.N() && !this.W && !zu_0.E && !this.K.N();
        boolean bl2 = bl;
        if (bl) {
            float f22 = 0.87f;
            k9.a(wz_0.b.s.darker(), (float)(d5 -= (double)(8.0f * f22)), (float)d32, "newblatant", 8.0f * f22, 8.0f * f22, false);
        }
        if (this.Z != null) {
            this.J.a(false);
            this.a(d4, d22, color2);
        } else {
            mq2.a(this.E.H(), d4, d22, this.E.x() ? color2 : wz_0.b.s);
        }
        if (this.E.N()) {
            double d10 = zu_0.E ? 20.0 : 0.0;
            pe_0.c(this.d() + d10, this.c() + this.f() - 0.5, this.e() - d10, 0.5, wz_0.b.y);
        }
    }

    private void O() {
        bo_0 bo = o7.b();
        double d3 = (double)bo.b - this.M;
        this.a(this.c() + d3);
        if (this.c() < this.X.c() + this.X.Y().f()) {
            if (this.X.U()) {
                this.X.f(this.X.P() + 1.0);
            }
            this.a(this.X.c() + this.X.Y().f());
        } else if (this.X.U() && this.c() > this.X.c() + this.X.L() - this.f()) {
            this.X.f(this.X.P() - 1.0);
            this.a(this.X.c() + this.X.L() - this.f());
        } else if (this.c() > this.X.c() + this.X.f() - this.f()) {
            this.a(this.X.c() + this.X.f() - this.f());
        } else {
            this.M = bo.b;
        }
    }

    public void R() {
        for (ds_0 ds : this.E.r()) {
            wM wM2 = null;
            if (ds instanceof DB) {
                wM2 = new wK((DB)ds);
            } else if (ds instanceof DX) {
                wM2 = new w5((DX)ds);
            } else if (ds instanceof DF) {
                wM2 = new xx_0((DF)ds);
            } else if (ds instanceof dy_0) {
                wM2 = new xc_0((dy_0)ds);
            } else if (ds instanceof DE) {
                wM2 = new xA((DE)ds);
            } else if (ds instanceof DP) {
                wM2 = new w3((DP)ds);
            } else if (ds instanceof Dv) {
                wM2 = new xy_0((Dv)ds);
            } else if (ds instanceof DY) {
                wM2 = new wo_0((DY)ds);
            } else {
                on.a(" - Unknown value type: " + ds.getClass().getSimpleName());
            }
            if (wM2 == null) continue;
            if (ds.o() != null) {
                wM2.a(wz_0.b.u);
            } else {
                wM2.a(wz_0.b.k);
            }
            wM2.a(false);
            this.X.a(wM2, new Object[0]);
            this.Y.add(wM2);
        }
        if (this.E instanceof zE) {
            wQ wQ2 = new wQ();
            wQ2.a(wz_0.b.k);
            wQ2.a(false);
            this.X.a((wM)wQ2, new Object[0]);
            this.Y.add(wQ2);
        }
    }

    public void Q() {
        this.W = true;
        for (wM wM2 : this.X.w()) {
            if (!(wM2 instanceof wz_0) || wM2.equals(this)) continue;
            wM2.a(false);
        }
        Iterator<wM> iterator = this.Y.iterator();
        while (iterator.hasNext()) {
            wM wM2;
            wM2 = iterator.next();
            this.X.w().get(this.X.w().indexOf(wM2)).a(true);
        }
        return;
    }

    public void N() {
        this.W = false;
        zu_0.a(this.X.an());
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
        if (this.K.N() && (this.Z == null || !this.Z.toLowerCase(Locale.ROOT).startsWith("press"))) {
            this.b("press a key to bind");
        }
        if (this.V != 0 && System.currentTimeMillis() > this.T + 2000L) {
            this.Z = null;
            this.D.a(false);
            this.K.f(false);
            this.V = 0;
        } else if (this.Z != null && this.Z.toLowerCase(Locale.ROOT).startsWith("press") && !this.K.N()) {
            this.b(1);
            if (this.E.a().length() > 0) {
                this.b("bound to " + this.E.a());
            } else {
                this.b("bind removed");
            }
        }
        if (this.I && !this.x()) {
            this.I = false;
            if (this.D.b()) {
                this.b(2);
            } else if (this.V == 0 && this.Z != null && !this.Z.toLowerCase(Locale.ROOT).startsWith("press") && System.currentTimeMillis() > this.T + 2000L) {
                this.b((String)null);
            }
        }
    }

    private void P() {
        if (!Mouse.isButtonDown((int)c2_0.LEFT_CLICK.ordinal())) {
            this.O = false;
            zu_0.W = null;
            if (this.F != -1) {
                on.p.A().b().remove(this.E);
                on.p.A().b().add(this.F, this.E);
            }
            w0.ar();
            this.F = -1;
            return;
        }
        int n = -1;
        int n22 = -1;
        double d3 = this.f() * this.e();
        ArrayList<wz_0> arrayList = new ArrayList<wz_0>();
        for (wM wM2 : this.X.w()) {
            if (!(wM2 instanceof wz_0)) continue;
            arrayList.add((wz_0)wM2);
        }
        arrayList.sort(new uR(this));
        for (wz_0 wz2 : arrayList) {
            double d22;
            ++n22;
            if (wz2.equals(this) || !((d22 = wz2.q().b(this.q())) >= d3 / 2.0)) continue;
            n = n22;
            break;
        }
        if (n == -1) {
            return;
        }
        if (this.F != n) {
            this.a(n);
        }
        this.F = n;
    }

    private void a(int n) {
        double d3 = this.X.Y().c() + this.X.Y().f();
        ArrayList<wz_0> arrayList = new ArrayList<wz_0>();
        for (wM wM2 : this.X.w()) {
            if (!(wM2 instanceof wz_0)) continue;
            arrayList.add((wz_0)wM2);
        }
        arrayList.remove(this);
        arrayList.add(n, this);
        double d22 = 0.0;
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            wz_0 wz2 = (wz_0)iterator.next();
            if (wz2.c() < d3) continue;
            if (wz2.S().equals(this.S())) {
                d22 += wz2.f();
                continue;
            }
            wz2.a(d3 + d22);
            d22 += wz2.f();
        }
        return;
    }

    public void b(String string) {
        if (string == null) {
            this.b(1);
            return;
        }
        this.Z = string.toUpperCase();
    }

    public void b(int n) {
        this.V = n;
        this.T = System.currentTimeMillis();
    }

    public y5 S() {
        return this.E;
    }

    @Override
    public void i() {
        if (!zu_0.E) {
            this.I = true;
        }
    }

    public void f(boolean bl) {
        this.W = bl;
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 20.0;
    }

    static double a(wz_0 wz2, double d3) {
        wz2.M = d3;
        return wz2.M;
    }

    static double b(wz_0 wz2, double d3) {
        wz2.U = d3;
        return wz2.U;
    }

    static boolean b(wz_0 wz2, boolean bl) {
        wz2.O = bl;
        return wz2.O;
    }

    static boolean a(wz_0 wz2, boolean bl) {
        wz2.W = bl;
        return wz2.W;
    }

    static boolean d(wz_0 wz2) {
        return wz2.W;
    }

    static boolean f(wz_0 wz2) {
        return wz2.S;
    }

    static DU a(wz_0 wz2) {
        return wz2.H;
    }

    static w4 b(wz_0 wz2) {
        return wz2.K;
    }

    static wK c(wz_0 wz2) {
        return wz2.D;
    }

    static wV e(wz_0 wz2) {
        return wz2.J;
    }
}

