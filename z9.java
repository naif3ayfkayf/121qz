/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import manthe.A5;
import manthe.AO;
import manthe.CQ;
import manthe.DB;
import manthe.DD;
import manthe.DF;
import manthe.DX;
import manthe.V;
import manthe.Y;
import manthe.bh_1;
import manthe.d0_0;
import manthe.da_0;
import manthe.dj_0;
import manthe.dl_1;
import manthe.dr_1;
import manthe.ds_0;
import manthe.ds_2;
import manthe.dx_2;
import manthe.dy_0;
import manthe.eJ;
import manthe.ei_0;
import manthe.ej_0;
import manthe.en_0;
import manthe.fG;
import manthe.fP;
import manthe.fk_0;
import manthe.fq_0;
import manthe.g1;
import manthe.gK;
import manthe.gO;
import manthe.gg_0;
import manthe.gh_0;
import manthe.kf_0;
import manthe.km_0;
import manthe.kn_0;
import manthe.ks_0;
import manthe.mD;
import manthe.on;
import manthe.pb_0;
import manthe.rh_0;
import manthe.y5;
import org.lwjgl.util.vector.Vector2f;

public class z9
extends y5 {
    private final pb_0 w = new pb_0("Legit");
    private final pb_0 J = new pb_0("Blatant");
    private final DB N = DB.a((Object)this, "", false, "");
    private final DB Q = DB.a((Object)this, "", false, "");
    private final DB C = DB.a((Object)this, "", false, "");
    private final DB x = DB.a((Object)this, "", false, "");
    private final DB K = DB.a((Object)this, "", false, "");
    private final DB z = DB.a((Object)this, "", true, "");
    private final DF D = DF.a(this, "Delay", "#", "ms", 0.0, 100.0, 500.0, 50.0, "Blatant scaffold place delay.");
    private final dy_0 H = dy_0.a((Object)this, "Sneak delay", "#", "", 0.0, 100.0, 200.0, 500.0, 1.0, "Delay until standing after sneaking");
    private final DD P = DD.a((Object)this, "scaffold-allowedblocks", "Held whitelist", DD.m, new mD("blocks"));
    private final DD M = DD.a((Object)this, "scaffold-blacklist", "Block blacklist", DD.n, new mD[0]);
    private final DX F = DX.a((Object)this, "Mode", "Legit - Automatically shifts at edge of block when backwards (fastbridge)\n Blatant - Automatically place blocks under you", this.w, this.w, this.J);
    private final AO y = new AO();
    private final AO R = new AO();
    private final AO E = new AO();
    private final List<Integer> v = Arrays.asList(0, 6, 8, 9, 10, 11, 26, 27, 28, 31, 32, 37, 38, 39, 40, 51, 65, 66, 83, 92, 96, 120, 111, 131, 132, 171, 78, 146, 147, 148, 149, 150, 151, 154, 54, 50, 71, 64, 63, 69, 75, 76, 77, 143);
    private final List<Integer> u = Arrays.asList(23, 25, 30, 46, 52, 116, 85, 84, 103, 137, 145, 102, 160, 101, 79, 174, 145, 152, 14, 15, 16, 21, 73, 74, 163, 72, 70, 138);
    private boolean A;
    private long L;
    private boolean I;
    private Vector2f B = new Vector2f(-1337.0f, -1337.0f);
    private float G;
    private int O = -1;

    public z9() {
        super("Nofall (Safe)", 49630, CQ.f, "Helps you to stop and shif at the edges after explotion");
        this.J.a(true);
        this.F.a(this.D, this.H);
        this.F.a((ds_0)this.D, this.J);
        this.F.a((ds_0)this.H, this.w);
        this.a(this.H, this.D, this.Q);
        ((rh_0)this.P.c()).b("");
        Iterator<Integer> iterator = this.u.iterator();
        while (iterator.hasNext()) {
            int n = iterator.next();
            this.M.b(new mD(n));
        }
        return;
    }

    public boolean V() {
        return this.N() && this.x.u() != false && this.F.v() == this.J;
    }

    public boolean U() {
        return this.F.v().equals(this.w);
    }

    @Override
    public void t() {
        Object object;
        if (!this.Q.u().booleanValue()) {
            return;
        }
        d0_0 d02 = d0_0.a(new ds_2(), ds_2.F(), ds_2.H());
        float f10 = d02.g();
        float f22 = d02.h();
        dr_1 dR2 = ds_2.m();
        int n = 0;
        int n22 = new Color(255, 0, 0).getRGB();
        if (this.F.v().equals(this.J)) {
            n = this.S();
            if (n >= 128) {
                n22 = new Color(9, 255, 198).getRGB();
            } else if (n >= 64) {
                n22 = new Color(255, 249, 18).getRGB();
            }
        } else {
            fk_0 fk2;
            object = ds_2.k();
            fG fG2 = ((ej_0)object).aG();
            if (fG2.d() && (fk2 = fG2.k()).d() && fk2.a(A5.av)) {
                n = fG2.n();
            }
            if (n >= 48) {
                n22 = new Color(9, 255, 198).getRGB();
            } else if (n >= 24) {
                n22 = new Color(255, 249, 18).getRGB();
            }
        }
        object = String.valueOf(n);
        dR2.d((String)object, (double)(f10 / 2.0f - (float)dR2.c((String)object) / 2.0f), (double)(f22 / 2.0f - 20.0f), n22);
    }

    @Override
    public void s() {
        on.p.t().a(this);
        this.B = new Vector2f(-1337.0f, -1337.0f);
        this.y.d();
        this.L = (long)this.H.t();
        eJ eJ2 = ds_2.k();
        if (eJ2.e() || !this.F.v().equals(this.J)) {
            this.O = -1;
            return;
        }
        this.O = eJ2.aU().i();
        if (this.V() && eJ2.C()) {
            eJ2.l(false);
            if (ds_2.s().o().h()) {
                ei_0.a(ds_2.s().o().i(), false);
                ei_0.a(ds_2.s().o().i());
            }
        }
    }

    @Override
    public void J() {
        eJ eJ2 = ds_2.k();
        if (eJ2.e() || !this.F.v().equals(this.J)) {
            this.O = -1;
            return;
        }
        if (this.O != -1) {
            eJ2.aU().a(this.O);
            ds_2.K().h();
            this.O = -1;
        }
    }

    @Override
    public void a(kn_0 kn2) {
        if (!this.U()) {
            return;
        }
        if (ds_2.x().d()) {
            return;
        }
        if (!this.T()) {
            return;
        }
        if (!kn2.getEntity().equals(ds_2.k())) {
            return;
        }
        if (!Thread.currentThread().getName().equals("Client thread")) {
            return;
        }
        eJ eJ2 = ds_2.k();
        gh_0 gh2 = eJ2.bg();
        en_0 en2 = ds_2.s();
        ei_0 ei2 = en2.u();
        if (eJ2.aQ()) {
            return;
        }
        this.A = ei2.f();
        boolean bl2 = false;
        boolean bl = gh2.j() <= 0.0f;
        boolean bl3 = bl;
        if (bl) {
            fP fP2;
            fP fP3;
            if (V.c() >= 15) {
                fP3 = eJ2.s();
            } else {
                fP2 = eJ2.s();
                fP3 = fP2.k();
            }
            fP2 = fP3.d(-0.2, 0.0, -0.2).c(eJ2.k(), -1.0, eJ2.u());
            int n = ds_2.t().b(eJ2, fP2).size();
            if (n == 0) {
                bl2 = true;
            }
        }
        boolean bl4 = false;
        if (!bl2 && !this.E.a(this.L) && this.L > 30L) {
            bl2 = true;
            bl4 = true;
        }
        if (bl2 && eJ2.v()) {
            if (!eJ2.af()) {
                this.L = (long)this.H.t();
            }
            ei_0.a(ei2.i(), true);
            ei_0.a(ei2.i());
            if (!bl4) {
                this.E.d();
            }
        } else if (!this.A) {
            ei_0.a(ei2.i(), false);
            ei_0.a(ei2.i());
        }
    }

    @Override
    public void a(kf_0 kf2) {
        if (!this.U()) {
            return;
        }
        if (kf2.a() != da_0.a) {
            return;
        }
        if (ds_2.x().d()) {
            return;
        }
        if (!this.T()) {
            return;
        }
        eJ eJ2 = ds_2.k();
        if (eJ2.aQ()) {
            return;
        }
        en_0 en2 = ds_2.s();
        ei_0 ei2 = en2.u();
        ei_0.a(ei2.i(), this.A);
        ei_0.a(ei2.i());
    }

    @Override
    public void a(ks_0 ks2) {
        if (!this.T()) {
            return;
        }
        if (this.U()) {
            return;
        }
        eJ eJ2 = ds_2.k();
        if (ks2.c()) {
            fP fP2;
            this.I = eJ2.bg().g();
            fP fP3 = fP2 = V.c() >= 15 ? eJ2.s() : eJ2.s().k();
            if (eJ2.i().b(eJ2, fP2.d(-0.05, 0.0, -0.05).c(eJ2.k(), -1.0, eJ2.u())).isEmpty()) {
                eJ2.bg().e(true);
            }
        } else {
            eJ2.bg().e(this.I);
        }
    }

    @Override
    public void a(km_0 km2) {
        block16: {
            eJ eJ2;
            block17: {
                bh_1 bH2;
                en_0 en2;
                block15: {
                    this.a(this.F.v().H());
                    if (!this.F.v().equals(this.J)) {
                        return;
                    }
                    eJ2 = ds_2.k();
                    en2 = ds_2.s();
                    bH2 = new bh_1(eJ2.z(), eJ2.l() - 1.0, eJ2.g());
                    if (!km2.c()) break block15;
                    if (this.V() && eJ2.C()) {
                        ei_0.a(ds_2.s().o().i(), false);
                        eJ2.l(false);
                    }
                    gK gK2 = this.c(bH2);
                    if (this.B.x == -1337.0f) {
                        float f10 = Y.a(eJ2.U());
                        this.B.x = eJ2.U();
                        this.G = eJ2.U() + (float)(f10 > 0.0f ? 180 : -180);
                        km_0.setRotationYaw(this.G);
                        this.B.y = 70.0f;
                        km_0.setRotationPitch(70.0f);
                    }
                    int n = this.W();
                    if (gK2 != null && this.e(bH2).f() && n != -1) {
                        float[] fArray = this.a(gK2);
                        this.G = fArray[0];
                        this.B.y = Math.min(fArray[1], ds_2.s().l().h() ? 90.0f : 70.0f);
                        km_0.setRotationPitch(this.B.y);
                        this.B.y = km_0.getRotationPitch();
                    }
                    if (this.B.x != -1337.0f) {
                        float f11 = 35.0f + (float)(10.0 * Math.random());
                        this.B.x += Y.a(Y.a(this.G - this.B.x), -f11, f11);
                        km_0.setRotationYaw(this.B.x);
                        km_0.setRotationPitch(this.B.y);
                    }
                    if (!this.X()) break block16;
                    break block17;
                }
                boolean bl = eJ2.bg().j() == 0.0f && eJ2.bg().h() == 0.0f;
                boolean bl2 = bl;
                if (en2.l().h() && this.S() > 0 && this.N.u().booleanValue() && this.C.u().booleanValue()) {
                    eJ2.h(eJ2.z());
                    eJ2.e(eJ2.g());
                    eJ2.b(eJ2.z());
                    eJ2.f(eJ2.g());
                    eJ2.k(0.0);
                    eJ2.d(0.0);
                }
                if (!bl) {
                    this.y.d();
                }
                if (!this.e(bH2).f()) {
                    return;
                }
                int n = this.W();
                if (n == -1) {
                    return;
                }
                int n22 = eJ2.aU().i();
                eJ2.aU().a(n);
                if (en2.l().h() && this.N.x().booleanValue() && this.S() > 0) {
                    if (this.C.u().booleanValue()) {
                        eJ2.k(0.0);
                        eJ2.d(0.0);
                    }
                    if (eJ2.l() != (double)(bH2.c() + 1) && !eJ2.i().a((double)bH2.d(), (double)bH2.c() - 0.5, (double)bH2.a()).h().equals(dj_0.i()) && bl) {
                        eJ2.l((double)0.42f);
                        eJ2.k(0.0);
                        eJ2.d(0.0);
                        if (this.y.a(1000L)) {
                            eJ2.l(-0.28);
                            this.y.d();
                        }
                    }
                }
                if (!eJ2.aU().b(n).k().a(A5.av) || this.a(eJ2.aU().b(n).k()) || !this.R.a(this.D.a().longValue()) || eJ2.i().b(bH2.d(), bH2.c(), bH2.a()).a(A5.bK)) break block16;
                if (!(this.a(bH2) || this.a(bH2.a(1, 0, 0)) || this.a(bH2.a(0, 0, 1)) || this.a(bH2.a(-1, 0, 0)))) {
                    this.a(bH2.a(0, 0, -1));
                }
                this.R.d();
                break block16;
            }
            for (int i = 9; i < 36; ++i) {
                fG fG2;
                if (!eJ2.aY().a(i).h() || !this.a(fG2 = eJ2.aY().a(i).f()) || !fG2.k().a(A5.av) || this.a(fG2.k())) continue;
                this.e(i);
                break;
            }
        }
    }

    private void e(int n) {
        eJ eJ2 = ds_2.k();
        ds_2.K().a(eJ2.aY().g(), n, 7, 2, eJ2);
    }

    private int W() {
        if (this.T()) {
            for (int i = 0; i < 9; ++i) {
                fG fG2 = ds_2.k().aU().b(i);
                if (!this.a(fG2) || !this.b(fG2) || !fG2.k().a(A5.av) || this.a(fG2.k())) continue;
                return i;
            }
        }
        return -1;
    }

    private boolean X() {
        eJ eJ2 = ds_2.k();
        int i = 36;
        while (i < 45) {
            if (eJ2.aY().a(i).h()) {
                fG fG2 = eJ2.aY().a(i).f();
                fk_0 fk2 = fG2.k();
                if (this.a(fG2) && fk2.a(A5.av) && !this.a(fk2)) {
                    return false;
                }
            }
            ++i;
        }
        return true;
    }

    private boolean a(bh_1 bH2) {
        eJ eJ2 = ds_2.k();
        gO gO2 = ds_2.t();
        gK gK2 = gK.b(eJ2.z(), eJ2.l() + (double)eJ2.am(), eJ2.g());
        gg_0[] ggArray = gg_0.f();
        if (V.c() > 13) {
            g1 g12 = g1.a(bH2.d(), bH2.c(), bH2.a());
            for (gg_0 gg2 : ggArray) {
                gK gK3;
                g1 g13 = g12.a(gg2);
                gg_0 gg3 = gg2.g();
                if (!(gK2.b(gK.b(g12.h(), g12.f(), g12.g()).a(0.5, 0.5, 0.5)) < gK2.b(gK.b(g13.h(), g13.f(), g13.g()).a(0.5, 0.5, 0.5))) || !this.d(new bh_1(g13.h(), g13.f(), g13.g())).a(this.a(g13), false).booleanValue() || !(gK2.b(gK3 = gK.b(g13.h(), g13.f(), g13.g()).a(0.5, 0.5, 0.5).c(gK.b(gg3.l().h(), gg3.l().f(), gg3.l().g()).a(0.5))) <= 18.0)) continue;
                if (ds_2.K().a(eJ2, gO2, eJ2.a_(), bh_1.a(g13), gg3, gK3)) {
                    eJ2.bp().a(fq_0.g());
                    this.R.d();
                }
                return true;
            }
        } else {
            for (gg_0 gg4 : ggArray) {
                gK gK4;
                double d3;
                bh_1 bH3 = bH2.a(gg4);
                gg_0 gg5 = gg4.g();
                double d22 = gK2.b(gK.b(bH2.d(), bH2.c(), bH2.a()).a(0.5, 0.5, 0.5));
                double d4 = gK2.b(gK.b(bH3.d(), bH3.c(), bH3.a()).a(0.5, 0.5, 0.5));
                if (!(d22 < d3) || !(gK2.b(gK4 = gK.b(bH3.d(), bH3.c(), bH3.a()).a(0.5, 0.5, 0.5).c(gK.b(gg5.i(), gg5.j(), gg5.k()).a(0.5))) <= 18.0)) continue;
                if (ds_2.K().a(eJ2, gO2, eJ2.a_(), bH3, gg5, gK4)) {
                    eJ2.bp().a(fq_0.g());
                    this.R.d();
                }
                return true;
            }
        }
        return false;
    }

    private gK b(bh_1 bH2) {
        eJ eJ2 = ds_2.k();
        gK gK2 = gK.b(eJ2.z(), eJ2.l() + (double)eJ2.am(), eJ2.g());
        gg_0[] ggArray = gg_0.f();
        if (V.c() > 13) {
            g1 g12 = g1.a(bH2.d(), bH2.c(), bH2.a());
            for (gg_0 gg2 : ggArray) {
                gK gK3;
                g1 g13 = g12.a(gg2);
                gg_0 gg3 = gg2.g();
                if (!(gK2.b(gK.b(g12.h(), g12.f(), g12.g()).a(0.5, 0.5, 0.5)) < gK2.b(gK.b(g13.h(), g13.f(), g13.g()).a(0.5, 0.5, 0.5))) || !this.d(new bh_1(g13.h(), g13.f(), g13.g())).a(this.a(g13), false).booleanValue() || !(gK2.b(gK3 = gK.b(g13.h(), g13.f(), g13.g()).a(0.5, 0.5, 0.5).c(gK.b(gg3.l().h(), gg3.l().f(), gg3.l().g()))) <= 18.0)) continue;
                return gK3;
            }
        } else {
            for (gg_0 gg4 : ggArray) {
                gK gK4;
                double d3;
                bh_1 bH3 = bH2.a(gg4);
                gg_0 gg5 = gg4.g();
                double d22 = gK2.b(gK.b(bH2.d(), bH2.c(), bH2.a()).a(0.5, 0.5, 0.5));
                double d4 = gK2.b(gK.b(bH3.d(), bH3.c(), bH3.a()).a(0.5, 0.5, 0.5));
                if (!(d22 < d3) || !(gK2.b(gK4 = gK.b(bH3.d(), bH3.c(), bH3.a()).a(0.5, 0.5, 0.5).c(gK.b(gg5.i(), gg5.j(), gg5.k()))) <= 18.0)) continue;
                return gK4;
            }
        }
        return null;
    }

    private gK c(bh_1 bH2) {
        gK gK2 = this.b(bH2);
        if (gK2 == null && (gK2 = this.b(bH2.a(1, 0, 0))) == null && (gK2 = this.b(bH2.a(0, 0, 1))) == null && (gK2 = this.b(bH2.a(-1, 0, 0))) == null) {
            gK2 = this.b(bH2.a(0, 0, -1));
        }
        return gK2;
    }

    private float[] a(gK gK2) {
        eJ eJ2 = ds_2.k();
        double d3 = gK2.g() - eJ2.z();
        double d22 = gK2.h() - (eJ2.l() + (double)eJ2.am());
        double d32 = gK2.f() - eJ2.g();
        double d4 = Y.e(d3 * d3 + d32 * d32);
        float f10 = (float)Math.toDegrees(Math.atan2(d32, d3)) - 90.0f;
        float f22 = (float)(-Math.toDegrees(Math.atan2(d22, d4)));
        float f32 = this.B.x + Y.a(f10 - this.B.x);
        float f42 = this.B.y + Y.a(f22 - this.B.y);
        return new float[]{f32, f42};
    }

    private boolean T() {
        return this.K.u() == false || ds_2.k().aG().d() && this.P.a(ds_2.k().aG());
    }

    private boolean b(fG fG2) {
        if (fG2.e() || fG2.k().e()) {
            return false;
        }
        if (fG2.g().equalsIgnoreCase("tile.cactus")) {
            return false;
        }
        return fG2.k().a(A5.av);
    }

    private dl_1 a(g1 g12) {
        return ds_2.t().a(g12);
    }

    private dx_2 d(bh_1 bH2) {
        return ds_2.t().b(bH2.d(), bH2.c(), bH2.a());
    }

    public dj_0 e(bh_1 bH2) {
        return this.d(bH2).h();
    }

    private boolean a(fG fG2) {
        return fG2.d();
    }

    private int S() {
        eJ eJ2 = ds_2.k();
        int n = 0;
        int i = 0;
        while (i < 45) {
            if (eJ2.aY().a(i).h()) {
                fG fG2 = eJ2.aY().a(i).f();
                fk_0 fk2 = fG2.k();
                if (fG2.k().a(A5.av) && !this.a(fk2)) {
                    n += fG2.n();
                }
            }
            ++i;
        }
        return n;
    }

    private boolean a(fk_0 fk2) {
        if (!this.z.u().booleanValue()) {
            return false;
        }
        return this.M.c(String.valueOf(fk2.h())) || this.v.contains(fk2.h());
    }
}

