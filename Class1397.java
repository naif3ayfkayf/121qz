/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.math.BigDecimal;
import java.math.RoundingMode;
import manthe.Class1116;
import manthe.Class1217;
import manthe.Class1271;
import manthe.Class1361;
import manthe.Class1367;
import manthe.Class137;
import manthe.Class148;
import manthe.Class250;
import manthe.Class590;
import manthe.Class859;
import manthe.Class917;
import manthe.Class970;
import org.lwjgl.input.Mouse;

public class Class1397
extends Class1367 {
    private double field_0;
    private double field_1;
    private double field_2;
    private double field_3;
    private String field_4 = "";
    private double field_5 = 0.75;
    private int field_6 = 1;
    private boolean field_7;
    private Class148 field_8 = new Class148(0.0, 0.0, 0.0, 0.0);
    private Class590 field_9 = new Class590(0.0, 0.0, 0.0);
    protected Class590 field_10 = new Class590(0.15, 7.0, 8.0);
    private Color field_11;
    private Class1361 field_12;
    private Class137 field_13;
    private Double field_14;

    public Class1397(String string, double d3, double d4, double d5) {
        super(string);
        this.field_11 = Class1397.b.field_19;
        this.field_14 = -1.0;
        this.field_0 = 130.0;
        this.field_1 = d4;
        this.field_2 = d5;
        this.field_3 = (double)((int)(d4 * 100.0) - 13000) / 10000.0;
        this.field_12 = new Class1361(this);
        this.a(this.field_12);
        if (d5 <= 0.01) {
            this.field_6 = 10;
        }
    }

    public Class1397(Class137 class137) {
        this(class137.H(), ((Class1116)class137.c()).D(), ((Class1116)class137.c()).C(), class137.r());
        this.field_4 = ((Class1116)class137.c()).F();
        this.field_13 = class137;
        this.a(class137);
        class137.a(new Class1271(this));
        this.method_1();
    }

    @Override
    public void a() {
        this.method_0();
        this.o();
        Class859 class859 = this.e(this.field_5);
        double d3 = class859.a(this.n());
        double d4 = this.field_10.o();
        double d5 = this.c() + 12.5 + 130.0;
        double d6 = this.d() + this.field_9.o();
        class859.a(this.n(), this.d() + 5.0, this.c() + 5.0, this.field_11);
        this.field_12.c(this.d() + this.e() - 5.0 - this.field_12.e());
        this.field_12.a(this.c() + 5.0);
        this.field_8 = this.a(d6, d5 + 0.5, this.field_10.n() / 2.0);
        double d7 = this.field_8.a() - this.d() - 5.0;
        double d8 = this.d() + this.e() - this.field_8.a() - 5.0;
        if (d7 > 0.0) {
            Class970.a(this.d() + 5.0, d5 + 0.5, d7 - 1.5, 0.5, b.e(), false, 0.5f, 1.0f);
        }
        if (d8 > 0.0) {
            Class970.a(this.field_8.a() + 9.5, d5 + 0.5, d8 - 9.5, 0.5, Class1397.b.field_16, false, 0.5f, 1.0f);
        }
        Class970.a((float)(d6 - d4 / 2.0), (float)(d5 + 0.5 - d4 / 2.0), (float)d4, 1.0f, b.e(), 0.0, this.I());
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
        if (this.field_7 && !this.x()) {
            this.field_10.c();
            this.field_7 = false;
        }
    }

    @Override
    public void a(Class1217 class1217) {
        Class148 class148 = new Class148(this.d(), this.field_8.b(), this.e(), this.field_8.c());
        if (class148.b(class1217.a(), class1217.b())) {
            this.A = Class917.b();
            this.z = true;
        }
    }

    private void method_0() {
        if (this.z) {
            if (!Mouse.isButtonDown((int)Class250.LEFT_CLICK.ordinal())) {
                this.z = false;
                return;
            }
            double d3 = this.e() - 10.0 - this.field_8.d();
            double d4 = (double)this.A.field_0 - this.d() + this.m() - 5.0 - this.field_8.d() / 2.0;
            double d5 = this.a(this.field_0, d3, this.field_2, this.field_3, d4);
            double d6 = d4 / d3 * 100.0;
            if (d6 >= 100.0 && this.field_6 == 10) {
                d5 = this.field_1;
            }
            d5 = new BigDecimal("" + d5).setScale(this.field_6, RoundingMode.HALF_UP).doubleValue();
            if (this.field_13 != null) {
                if (this.field_13.a().equals(this.field_14)) {
                    return;
                }
                this.field_13.b(d5);
            }
        }
    }

    private void method_1() {
        double d3;
        double d4 = this.e() - 10.0;
        double d5 = d3 = this.field_13 != null ? (this.field_13.a() - this.field_0) / (this.field_1 - this.field_0) : 0.0;
        if (d3 > 1.0) {
            d3 = 1.0;
        } else if (d3 < 0.0) {
            d3 = 0.0;
        }
        double d6 = (d4 - this.field_10.n()) * d3 + 5.0 + this.field_10.n() / 2.0;
        double d7 = this.field_9.o();
        this.field_9 = new Class590(0.05, d7, d6);
        this.field_9.g();
    }

    @Override
    public void i() {
        if (!this.field_7) {
            this.field_10.c();
        }
        this.field_7 = true;
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 25.0;
    }

    public double M() {
        return this.field_1;
    }

    public double J() {
        return this.field_0;
    }

    public double L() {
        return this.field_2;
    }

    public Class137 O() {
        return this.field_13;
    }

    public String P() {
        return this.field_4;
    }

    public void g(double d3) {
        this.field_1 = d3;
    }

    public void f(double d3) {
        this.field_0 = d3;
    }

    public void h(double d3) {
        this.field_2 = d3;
    }

    static void method_2(Class1397 class1397) {
        class1397.method_1();
    }
}

