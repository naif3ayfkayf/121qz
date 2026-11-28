/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class133;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class150;
import manthe.Class169;
import manthe.Class255;
import manthe.Class28;
import manthe.Class336;
import manthe.Class363;
import manthe.Class441;
import manthe.Class514;
import manthe.Class762;
import manthe.Class768;
import manthe.Class938;
import manthe.Class967;

public class Class1448
extends Class1405 {
    private final Class967 field_0 = new Class967("AntiCheat");
    private final Class967 field_1 = new Class967("Normal");
    private final Class137 field_2 = Class137.a(this, "Speed", "#.#", "", 0.1, 0.5, 5.0, 0.1, "Speed for Normal fly mode.");
    private final Class137 field_3 = Class137.a(this, "Vertical Speed", "#.#", "", 0.1, 0.2, 5.0, 0.1, "Speed for Normal vertical fly mode.");
    private final Class137 field_4 = Class137.a((Object)this, "Boost", "#.##", "x", 1.0, 1.25, 1.5, 0.01);
    private final Class150 field_5 = Class150.a((Object)this, "Mode", this.field_1, this.field_1);
    private final Class133 field_6 = Class133.a((Object)this, "Boost", false, "Increases fly speed\nYou will not be able to fly infinitely with this enabled.");
    private final Class28 field_7 = new Class28();
    private final double field_8;
    private int field_9;
    private int field_10;

    public Class1448() {
        super("Fly", 49630, Class106.field_4, "Makes you go zoom.");
        this.field_6.a(new Class169[]{this.field_4});
        this.a(this.field_5, this.field_2, this.field_3, this.field_6, this.field_4);
        this.field_8 = this.method_1(6969.0, -6969.0) / 2.0E15;
    }

    @Override
    public boolean n() {
        return true;
    }

    @Override
    public void s() {
        Class938.field_6.t().a(this);
        Class336.O().a(1.0f);
        this.field_9 = -1;
        if (this.field_6.u().booleanValue() && this.field_7.a(5000L)) {
            this.field_10 = 30;
        }
    }

    @Override
    public void J() {
        Class336.O().a(1.0f);
    }

    @Override
    public void a(Class762 km2) {
        if (km2.c()) {
            Class363 eJ2 = Class336.k();
            Class762.setOnGround(false);
            eJ2.e(false);
        }
    }

    @Override
    public void a(Class768 ks2) {
        if (!ks2.c()) {
            return;
        }
        this.a(this.field_5.v().H());
        Class363 eJ2 = Class336.k();
        Class514 gl2 = Class336.O();
        double d3 = Class255.field_1 ? eJ2.s().l() : eJ2.l();
        double d22 = d3;
        if (this.field_5.v() == this.field_0) {
            ks2.setY(0.0);
            eJ2.l(0.0);
            this.method_0(ks2, this.S());
            if (this.field_6.u().booleanValue()) {
                --this.field_10;
                if (this.field_7.a(7000L)) {
                    this.field_7.d();
                }
                float f10 = this.field_4.a().floatValue();
                if (this.field_10 > 0 && f10 > 1.0f && !this.field_7.a(7000L)) {
                    gl2.a(1.0f + f10);
                    if (this.field_10 < 10) {
                        float f22 = this.field_10 / 10;
                        if ((double)f22 > 0.5) {
                            f22 = 1.0f;
                        }
                        gl2.a(1.0f + f10 * f22);
                    }
                } else {
                    gl2.a(1.0f);
                }
            }
            ++this.field_9;
            if (this.field_9 == 1) {
                eJ2.a(eJ2.z(), d3 + 9.6918752349782E-13 + this.field_8, eJ2.g(), eJ2.U(), eJ2.K());
            }
            if (this.field_9 == 2) {
                eJ2.a(eJ2.z(), d3 - (9.6918752349782E-13 + this.field_8), eJ2.g(), eJ2.U(), eJ2.K());
                this.field_9 = 0;
            }
        } else if (this.field_5.v() == this.field_1) {
            double d32 = Class336.s().l().h() ? this.field_3.a() : (Class336.s().u().h() ? -this.field_3.a().doubleValue() : 0.0);
            ks2.setY(d32);
            eJ2.l(d32);
            eJ2.a(eJ2.z(), d3, eJ2.g(), eJ2.U(), eJ2.K());
            this.method_0(ks2, Math.max(this.field_2.a(), this.S()));
        }
    }

    public double S() {
        double d3 = 0.2873;
        if (Class336.k().a(Class441.q())) {
            int n = Class336.k().b(Class441.q()).h();
            d3 *= 1.0 + 0.2 * (double)(n + 1);
        }
        return d3;
    }

    private void method_0(Class768 ks2, double d3) {
        Class363 eJ2 = Class336.k();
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

    private double method_1(double d3, double d22) {
        return Math.random() * (d3 - d22) + d22;
    }
}

