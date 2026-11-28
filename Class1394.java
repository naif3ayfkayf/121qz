/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.math.BigDecimal;
import java.math.RoundingMode;
import manthe.Class1217;
import manthe.Class136;
import manthe.Class1367;
import manthe.Class148;
import manthe.Class250;
import manthe.Class471;
import manthe.Class590;
import manthe.Class859;
import manthe.Class86;
import manthe.Class917;
import manthe.Class970;
import org.lwjgl.input.Mouse;

public class Class1394
extends Class1367 {
    private double field_0 = 0.0;
    private double field_1;
    private double field_2 = 1.0;
    private double field_3;
    private double field_4 = 0.0;
    protected Class590 field_5 = new Class590(0.15, 7.0, 8.0);
    private double field_6 = 0.75;
    private boolean field_7;
    private boolean field_8;
    private boolean field_9;
    protected Class148 field_10 = new Class148(0.0, 0.0, 0.0, 0.0);
    private Class590 field_11 = new Class590(0.0, 0.0, 0.0);
    private Class471 field_12 = new Class471(0.0, Color.BLACK, Color.BLACK);
    private Color field_13;
    private Class136 field_14;
    protected int field_15;
    private int field_16;
    private Color[] field_17;

    public Class1394(String string, Class136 class136, Color[] colorArray) {
        super(string);
        this.field_13 = Class1394.b.field_19;
        this.field_14 = class136;
        this.a(class136);
        this.field_17 = colorArray;
        this.field_1 = colorArray.length;
        this.field_3 = (this.field_1 - this.field_0) / 100.0;
        this.M();
    }

    @Override
    public void a() {
        double d3;
        this.method_1();
        Class859 class859 = this.e(this.field_6);
        double d4 = class859.a(this.n());
        this.field_4 = class859.b(this.n());
        double d5 = this.c() + 12.5 + d4;
        double d6 = this.e() - 10.0 - (double)this.field_17.length * 0.5;
        double d7 = 5.0;
        double d8 = d6 / (double)this.field_17.length;
        double d10 = this.K() - 1.0;
        class859.a(this.n(), this.d() + 5.0, this.c() + 5.0, this.field_13);
        if (!this.field_9) {
            for (d3 = 1.0; d3 < (double)(this.field_17.length + 1); d3 += 1.0) {
                Class970.c(this.d() + d7, d5, d8, 1.0, this.f(d3));
                d7 += d8 + 0.5;
            }
        } else {
            d8 = (d6 - 2.0) / (double)this.field_17.length;
            for (d3 = 1.0; d3 < (double)(this.field_17.length + 1); d3 += 1.0) {
                if (d3 - 1.0 == (double)this.h(this.field_11.o())) {
                    Class970.c(this.d() + d7 - 1.0, d5, d8 + 1.0, 1.0, this.I());
                    d7 += d8 + 2.5;
                    continue;
                }
                Class970.c(this.d() + d7, d5, d8, 1.0, this.f(d3));
                d7 += d8 + 0.5;
            }
        }
        d3 = 0.5;
        if (!this.U()) {
            d3 = this.field_14 != null ? (double)this.field_15 / d10 : 0.0;
        }
        d6 = this.e() - 10.0 + (double)(this.field_9 ? 2 : 0);
        double d11 = this.d() + 5.0 + d6 * d3;
        this.field_10 = this.a(d11 += (d3 - 0.5) * -1.0 * d8, d5 + 0.5, this.field_5.n() / 2.0);
        this.method_0();
    }

    protected void method_0() {
        if (this.U()) {
            Class970.a("newcustomtheme", this.d() + (double)this.field_11.o().floatValue() - 3.5, this.field_10.b() + this.field_10.c() / 2.0, this.field_10.d() - 2.0, this.field_10.c() - 2.0, Color.WHITE);
            Class970.a("toggledot", this.d() + (double)this.field_11.o().floatValue(), this.field_10.b() + this.field_10.c() / 2.0, this.field_10.d() - 4.0, this.field_10.c() - 4.0, Class1394.b.field_14);
            return;
        }
        Class970.a("newtheme", this.d() + (double)this.field_11.o().floatValue() - 3.5, this.field_10.b() + this.field_10.c() / 2.0, this.field_10.d() - 2.0, this.field_10.c() - 2.0, this.field_12.q());
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
        if (this.field_7 && !this.x()) {
            this.field_5.c();
            this.field_7 = false;
        }
        this.M();
    }

    @Override
    public void a(Class1217 class1217) {
        Class148 class148 = new Class148(this.d(), this.field_10.b(), this.e(), this.field_10.c());
        if (class148.b(class1217.a(), class1217.b())) {
            this.f(false);
            this.field_14.d(false);
            this.A = Class917.b();
            this.z = true;
        }
    }

    private void method_1() {
        if (this.z) {
            if (!Mouse.isButtonDown((int)Class250.LEFT_CLICK.ordinal())) {
                this.z = false;
                return;
            }
            double d3 = this.e() - 10.0;
            Class86 class86 = Class917.b();
            double d4 = (double)class86.field_0 - this.d() - 5.0;
            double d5 = this.a(this.field_0, d3, this.field_2, this.field_3, d4);
            d5 = new BigDecimal("" + d5).setScale(3, RoundingMode.HALF_UP).doubleValue();
            if (this.field_14 != null) {
                this.field_14.b(this.f(d5 + 1.0));
                this.M();
            }
        }
    }

    public void M() {
        if (!this.U()) {
            for (int i = 0; i < this.field_17.length; ++i) {
                if (!this.field_14.a(this.field_17[i])) continue;
                this.field_15 = i;
                if (this.field_15 != this.field_16) {
                    this.T();
                }
                this.field_16 = this.field_15;
            }
        }
    }

    public int h(double d3) {
        double d4 = this.e() - 10.0 - (double)this.field_17.length * 0.5;
        double d5 = 5.0;
        double d6 = d4 / (double)this.field_17.length;
        int n = 1;
        while (n < this.field_17.length + 1) {
            if (d3 >= d5 && d3 <= d5 + d6 + 0.5) {
                return n - 1;
            }
            d5 += d6 + 0.5;
            ++n;
        }
        return 0;
    }

    @Override
    public void i() {
        if (!this.field_7) {
            this.field_5.c();
        }
        this.field_7 = true;
    }

    public void L() {
        this.field_14.d(false);
        int n = Math.round(this.field_17.length / 2);
        this.field_14.b(this.field_17[n]);
        this.field_15 = n;
        this.T();
        this.f(false);
    }

    public void T() {
        double d3 = this.e() - 10.0 - (double)this.field_17.length * 0.5;
        double d4 = d3 / (double)this.field_17.length;
        double d5 = this.K() - 1.0;
        double d6 = (double)this.field_15 / d5;
        d3 = this.e() - 10.0 - (double)(this.field_9 ? 2 : 0);
        double d7 = 5.0 + d3 * d6;
        double d8 = this.field_11.o();
        this.field_11 = new Class590(0.15, d8, (d7 += (d6 - 0.5) * -1.0 * d4) + (this.field_9 ? 0.5 : 0.0));
        this.field_11.g();
        this.field_12 = new Class471(0.15, this.field_17[this.field_16], this.field_17[this.field_15]);
        this.field_12.g();
    }

    public Color f(double d3) {
        double d4 = (this.K() - this.V()) / (double)this.field_17.length;
        double d5 = this.V();
        Color color = Color.BLACK;
        boolean bl = false;
        for (int i = 0; i < this.field_17.length; ++i) {
            double d6 = d5 + (double)i * d4;
            int n = i + 1;
            double d7 = d5 + (double)n * d4;
            if (!(d3 > d6) || !(d3 <= d7)) continue;
            color = this.field_17[i];
            bl = true;
            break;
        }
        if (!bl) {
            color = this.field_17[this.field_17.length - 1];
        }
        return color;
    }

    public Color[] O() {
        return this.field_17;
    }

    public Class136 R() {
        return this.field_14;
    }

    public boolean U() {
        if (this.field_8) {
            return true;
        }
        Color[] colorArray = this.field_17;
        int n = colorArray.length;
        int n6 = 0;
        while (true) {
            if (n6 >= n) {
                this.field_15 = Math.round(this.field_17.length / 2);
                this.T();
                this.field_16 = this.field_15;
                this.field_8 = true;
                return true;
            }
            Color color = colorArray[n6];
            if (this.field_14.a(color)) {
                return false;
            }
            ++n6;
        }
    }

    public void a(int n) {
        Color color = this.field_17[n];
        this.field_14.b(color);
    }

    @Override
    public void a(boolean bl) {
        super.a(bl);
        this.field_8 = false;
    }

    public void f(boolean bl) {
        this.field_8 = bl;
    }

    public double N() {
        return this.field_4;
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 20.0;
    }

    public double K() {
        return this.field_1;
    }

    public double V() {
        return this.field_0;
    }

    public double S() {
        return this.field_2;
    }

    public int W() {
        return this.field_15;
    }

    public Class148 Y() {
        return this.field_10;
    }

    public Class590 J() {
        return this.field_11;
    }

    public Class471 P() {
        return this.field_12;
    }

    public void g(double d3) {
        this.field_1 = d3;
    }

    public void j(double d3) {
        this.field_0 = d3;
    }

    public void i(double d3) {
        this.field_2 = d3;
    }

    public void g(boolean bl) {
        this.field_9 = bl;
    }
}

