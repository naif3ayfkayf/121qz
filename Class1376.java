/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.math.BigDecimal;
import java.math.RoundingMode;
import manthe.Class1131;
import manthe.Class1217;
import manthe.Class134;
import manthe.Class1365;
import manthe.Class1367;
import manthe.Class148;
import manthe.Class175;
import manthe.Class250;
import manthe.Class590;
import manthe.Class63;
import manthe.Class725;
import manthe.Class859;
import manthe.Class86;
import manthe.Class917;
import manthe.Class970;
import org.lwjgl.input.Mouse;

public class Class1376
extends Class1367 {
    private double field_0;
    private double field_1;
    private double field_2;
    private double field_3;
    private double field_4;
    private double field_5;
    private double field_6;
    private int field_7;
    private int field_8;
    private double field_9 = 0.75;
    private Class175 field_10;
    private Class1365 field_11;
    private Class1365 field_12;
    private Class590 field_13 = new Class590(0.0, 0.0, 0.0);
    private Class590 field_14 = new Class590(0.0, 0.0, 0.0);
    private Class590 field_15 = new Class590(0.15, 8.0, 9.0);
    private Class590 field_16 = new Class590(0.15, 8.0, 9.0);
    private double field_17 = -1.0;
    private double field_18 = -1.0;
    private Class148 field_19 = new Class148(0.0, 0.0, 0.0, 0.0);
    private Class148 field_20 = new Class148(0.0, 0.0, 0.0, 0.0);
    private Color field_21;

    public Class1376(String string, double d3, double d4, double d5, double d6, double d7) {
        super(string);
        this.field_21 = Class1376.b.field_19;
        this.field_0 = 130.0;
        this.field_1 = d4;
        this.field_4 = d5;
        this.field_5 = (d4 - 130.0) / 100.0;
        this.field_6 = (double)(string.split("\n").length - 1) * this.s().a(string) + 5.0;
        if (d6 == 1.0 && d7 == 1.0) {
            this.method_0();
        } else {
            this.field_2 = d6;
            this.field_3 = d7;
        }
        this.field_11 = new Class1365(this, Class134.MINIMUM);
        this.field_12 = new Class1365(this, Class134.MAXIMUM);
        this.a(this.field_11, this.field_12);
    }

    public Class1376(String string, double d3, double d4, double d5) {
        this(string, 130.0, d4, d5, 1.0, 1.0);
    }

    public Class1376(Class175 class175) {
        this(class175.H(), ((Class1131)class175.c()).E(), ((Class1131)class175.c()).W(), ((Class1131)class175.c()).X(), class175.s(), class175.w());
        this.field_10 = class175;
        this.a(class175);
        class175.a(new Class63(this));
        this.method_1();
    }

    private void method_0() {
        double d3;
        double d4 = (this.field_1 + this.field_0) / 2.0;
        this.field_2 = d4 - this.field_0;
        this.field_3 = d4 + this.field_0;
        double d5 = this.field_2 % this.field_4;
        if (d5 != 0.0) {
            this.field_2 -= d5;
        }
        if ((d3 = this.field_3 % this.field_4) != 0.0) {
            this.field_3 -= d3;
        }
    }

    @Override
    public void a() {
        double d3;
        this.method_2();
        this.o();
        Class859 class859 = this.e(this.field_9);
        double d4 = class859.a(this.n());
        double d5 = this.c() + 12.5 + (double)((float)d4);
        double d6 = this.c() + 5.0;
        double d7 = this.c() + 5.0;
        for (String string : this.n().split("\n")) {
            class859.a(string, this.d() + 5.0, d7, this.field_21);
            d7 += class859.a(string) + 3.0;
        }
        double d8 = (double)(this.n().split("\n").length - 1) * (class859.a(this.n()) + 3.0);
        d5 += d8;
        this.field_12.c(this.d() + this.e() - 5.0 - this.field_12.e());
        this.field_12.a(d6 += d8);
        Class725.a(Class1376.b.field_11, (float)(this.d() + this.e() - 10.0 - this.field_12.e() - 8.0), (float)d6, "newrangeindicator", 0.1f, false);
        this.field_11.c(this.d() + this.e() - 15.0 - this.field_11.e() - this.field_12.e() - 8.0);
        this.field_11.a(d6);
        this.field_19 = this.a(this.d() + this.field_13.o(), d5 + 0.5, this.field_15.o() / 2.0);
        this.field_20 = this.a(this.d() + this.field_14.o(), d5 + 0.5, this.field_16.o() / 2.0);
        this.field_19.c(this.field_19.d() / 2.0);
        this.field_20.c(this.field_20.d() / 2.0);
        this.field_20.a(this.field_20.a() + this.field_20.d());
        double d10 = this.field_19.a() - this.d() - 5.0;
        double d11 = this.field_20.a() - this.field_19.a();
        double d12 = this.d() + this.e() - this.field_20.a() - 5.0;
        if (d10 > 0.0) {
            Class970.a(this.d() + 5.0, d5 + 0.5, d10 - 1.5, 0.5, Class1376.b.field_16, false, 0.5f, 1.0f);
        }
        if (d11 > 0.0) {
            d3 = (this.field_15.o() - this.field_15.p()) / 2.0;
            Class970.a(this.field_19.a() + 6.0 + d3, d5 + 0.5, d11 - 1.5 - 6.0 - d3, 0.5, b.e(), false, 0.5f, 1.0f);
        }
        if (d12 > 0.0) {
            d3 = (this.field_16.o() - this.field_16.p()) / 2.0;
            Class970.a(this.field_20.a() + 6.0 + d3, d5 + 0.5, d12 - 6.0 - d3, 0.5, Class1376.b.field_16, false, 0.5f, 1.0f);
        }
        Class970.a("rangemin", this.field_19.a() + this.field_19.d(), d5 + 0.5, (double)this.field_15.o(), this.field_15.o(), b.e());
        Class970.a("rangemax", this.field_20.a() + this.field_20.d(), d5 + 0.5, (double)this.field_16.o(), this.field_16.o(), b.e());
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
        switch (this.field_8) {
            case 1: {
                Class86 class86 = Class917.b();
                if (this.field_19.a(class86)) break;
                this.field_8 = 0;
                this.field_15.c();
                break;
            }
            case 2: {
                Class86 class86 = Class917.b();
                if (this.field_20.a(class86)) break;
                this.field_8 = 0;
                this.field_16.c();
                break;
            }
        }
    }

    @Override
    public void a(Class1217 class1217) {
        double d3 = this.field_20.a() - this.field_19.a();
        double d4 = this.field_19.a() - this.d() + 65.0;
        Class148 class148 = new Class148(this.d(), this.field_19.b(), d4, this.field_19.c());
        Class148 class1482 = new Class148(this.field_20.a() - 65.0, this.field_20.b(), this.e() - d4, this.field_20.c());
        if (class148.b(class1217.a(), class1217.b())) {
            this.field_7 = 1;
        } else if (class1482.b(class1217.a(), class1217.b())) {
            this.field_7 = 2;
        }
        if (this.field_7 != 0) {
            this.A = Class917.b();
        }
    }

    private void method_1() {
        float f10 = (float)this.field_15.n();
        double d3 = this.e() - 10.0;
        double d4 = (this.field_10.s() - this.field_0) / (this.field_1 - this.field_0);
        double d5 = 1.0 - (this.field_10.w() - this.field_0) / (this.field_1 - this.field_0);
        if (d4 > 1.0) {
            d4 = 1.0;
        } else if (d4 < 0.0) {
            d4 = 0.0;
        }
        if (d5 > 1.0) {
            d5 = 1.0;
        } else if (d5 < 0.0) {
            d5 = 0.0;
        }
        double d6 = 1.0 - (d4 + d5);
        double d7 = d4 * (130.0 - (double)f10 - 5.0) + 5.0 + (double)(f10 / 2.0f);
        double d8 = d7 + 5.0 + d6 * (130.0 - (double)f10 - 5.0);
        double d10 = this.field_13.o();
        double d11 = this.field_14.o();
        this.field_13 = new Class590(0.05, d10, d7);
        this.field_13.g();
        this.field_14 = new Class590(0.05, d11, d8);
        this.field_14.g();
    }

    private void method_2() {
        if (this.field_7 != 0) {
            if (!Mouse.isButtonDown((int)Class250.LEFT_CLICK.ordinal())) {
                this.field_7 = 0;
                return;
            }
            double d3 = this.e() - 15.0 - this.field_19.d() - this.field_20.d();
            double d4 = (double)this.A.field_0 - this.d() + this.m() - 5.0;
            if (this.field_7 == 2) {
                d4 -= 12.0;
            }
            double d5 = this.a(this.field_0, d3, this.field_4, this.field_5, d4);
            d5 = new BigDecimal("" + d5).setScale(1, RoundingMode.HALF_UP).doubleValue();
            if (this.field_7 == 1) {
                if (d5 == this.field_17) {
                    return;
                }
                ((Class1131)this.field_10.c()).h(d5);
            } else {
                if (d5 == this.field_18) {
                    return;
                }
                ((Class1131)this.field_10.c()).f(d5);
            }
            this.field_17 = this.field_10.s();
            this.field_18 = this.field_10.w();
        }
    }

    @Override
    public void i() {
        Class86 class86 = Class917.b();
        if (this.field_19.a(class86) && this.field_8 != 1) {
            if (this.field_8 == 2) {
                this.field_16.c();
            }
            this.field_8 = 1;
            this.field_15.c();
        } else if (this.field_20.a(class86) && this.field_8 != 2) {
            if (this.field_8 == 1) {
                this.field_15.c();
            }
            this.field_8 = 2;
            this.field_16.c();
        }
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 20.0 + this.field_6;
    }

    public double O() {
        return this.field_4;
    }

    public double M() {
        return this.field_0;
    }

    public double P() {
        return this.field_1;
    }

    public double N() {
        return this.field_3;
    }

    public double R() {
        return this.field_2;
    }

    public Class175 K() {
        return this.field_10;
    }

    public void g(double d3) {
        this.field_4 = d3;
    }

    public void f(double d3) {
        this.field_0 = d3;
    }

    public void i(double d3) {
        this.field_1 = d3;
    }

    public void j(double d3) {
        this.field_3 = d3;
    }

    public void h(double d3) {
        this.field_2 = d3;
    }

    static void method_3(Class1376 class1376) {
        class1376.method_1();
    }
}

