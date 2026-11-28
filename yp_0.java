/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.AO;
import manthe.CQ;
import manthe.DB;
import manthe.DF;
import manthe.DX;
import manthe.cb_0;
import manthe.ds_0;
import manthe.ds_2;
import manthe.eJ;
import manthe.fX;
import manthe.gl_0;
import manthe.km_0;
import manthe.ks_0;
import manthe.on;
import manthe.pb_0;
import manthe.y5;

/*
 * Renamed from manthe.yp
 */
public class yp_0
extends y5 {
    private final pb_0 v = new pb_0("AntiCheat");
    private final pb_0 E = new pb_0("Normal");
    private final DF z = DF.a(this, "Speed", "#.#", "", 0.1, 0.5, 5.0, 0.1, "Speed for Normal fly mode.");
    private final DF B = DF.a(this, "Vertical Speed", "#.#", "", 0.1, 0.2, 5.0, 0.1, "Speed for Normal vertical fly mode.");
    private final DF w = DF.a((Object)this, "Boost", "#.##", "x", 1.0, 1.25, 1.5, 0.01);
    private final DX u = DX.a((Object)this, "Mode", this.E, this.E);
    private final DB x = DB.a((Object)this, "Boost", false, "Increases fly speed\nYou will not be able to fly infinitely with this enabled.");
    private final AO C = new AO();
    private final double y;
    private int D;
    private int A;

    public yp_0() {
        super("Fly", 49630, CQ.f, "Makes you go zoom.");
        this.x.a(new ds_0[]{this.w});
        this.a(this.u, this.z, this.B, this.x, this.w);
        this.y = this.a(6969.0, -6969.0) / 2.0E15;
    }

    @Override
    public boolean n() {
        return true;
    }

    @Override
    public void s() {
        on.p.t().a(this);
        ds_2.O().a(1.0f);
        this.D = -1;
        if (this.x.u().booleanValue() && this.C.a(5000L)) {
            this.A = 30;
        }
    }

    @Override
    public void J() {
        ds_2.O().a(1.0f);
    }

    @Override
    public void a(km_0 km2) {
        if (km2.c()) {
            eJ eJ2 = ds_2.k();
            km_0.setOnGround(false);
            eJ2.e(false);
        }
    }

    @Override
    public void a(ks_0 ks2) {
        if (!ks2.c()) {
            return;
        }
        this.a(this.u.v().H());
        eJ eJ2 = ds_2.k();
        gl_0 gl2 = ds_2.O();
        double d3 = cb_0.h ? eJ2.s().l() : eJ2.l();
        double d22 = d3;
        if (this.u.v() == this.v) {
            ks2.setY(0.0);
            eJ2.l(0.0);
            this.a(ks2, this.S());
            if (this.x.u().booleanValue()) {
                --this.A;
                if (this.C.a(7000L)) {
                    this.C.d();
                }
                float f10 = this.w.a().floatValue();
                if (this.A > 0 && f10 > 1.0f && !this.C.a(7000L)) {
                    gl2.a(1.0f + f10);
                    if (this.A < 10) {
                        float f22 = this.A / 10;
                        if ((double)f22 > 0.5) {
                            f22 = 1.0f;
                        }
                        gl2.a(1.0f + f10 * f22);
                    }
                } else {
                    gl2.a(1.0f);
                }
            }
            ++this.D;
            if (this.D == 1) {
                eJ2.a(eJ2.z(), d3 + 9.6918752349782E-13 + this.y, eJ2.g(), eJ2.U(), eJ2.K());
            }
            if (this.D == 2) {
                eJ2.a(eJ2.z(), d3 - (9.6918752349782E-13 + this.y), eJ2.g(), eJ2.U(), eJ2.K());
                this.D = 0;
            }
        } else if (this.u.v() == this.E) {
            double d32 = ds_2.s().l().h() ? this.B.a() : (ds_2.s().u().h() ? -this.B.a().doubleValue() : 0.0);
            ks2.setY(d32);
            eJ2.l(d32);
            eJ2.a(eJ2.z(), d3, eJ2.g(), eJ2.U(), eJ2.K());
            this.a(ks2, Math.max(this.z.a(), this.S()));
        }
    }

    public double S() {
        double d3 = 0.2873;
        if (ds_2.k().a(fX.q())) {
            int n = ds_2.k().b(fX.q()).h();
            d3 *= 1.0 + 0.2 * (double)(n + 1);
        }
        return d3;
    }

    private void a(ks_0 ks2, double d3) {
        eJ eJ2 = ds_2.k();
        double d22 = eJ2.bg().j();
        double d32 = eJ2.bg().h();
        float f10 = eJ2.U();
        if (d22 == 0.0 && d32 == 0.0) {
            ks2.setX(0.0).setZ(0.0);
        } else {
            if (d22 != 0.0) {
                if (d32 > 0.0) {
                    f10 += (float)(d22 > 0.0 ? -45 : 45);
                } else if (d32 < 0.0) {
                    f10 += (float)(d22 > 0.0 ? 45 : -45);
                }
                d32 = 0.0;
                if (d22 > 0.0) {
                    d22 = 1.0;
                } else if (d22 < 0.0) {
                    d22 = -1.0;
                }
            }
            ks2.setX(d22 * d3 * Math.cos(Math.toRadians(f10 + 90.0f)) + d32 * d3 * Math.sin(Math.toRadians(f10 + 90.0f)));
            ks2.setZ(d22 * d3 * Math.sin(Math.toRadians(f10 + 90.0f)) - d32 * d3 * Math.cos(Math.toRadians(f10 + 90.0f)));
        }
    }

    private double a(double d3, double d22) {
        return Math.random() * (d3 - d22) + d22;
    }
}

