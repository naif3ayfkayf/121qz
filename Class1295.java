/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1234;
import manthe.Class1293;
import manthe.Class133;
import manthe.Class1418;
import manthe.Class145;
import manthe.Class471;
import manthe.Class526;
import manthe.Class590;
import manthe.Class725;
import manthe.Class859;
import manthe.Class991;

public class Class1295
extends Class1293 {
    protected String field_0;
    protected double field_1;
    private boolean field_2;
    private float field_3 = 6.0f;
    private float field_4 = 6.0f;
    private float field_5 = 4.0f;
    private float field_6 = 1.0f;
    private Class471 field_7;
    private Class526 field_8;
    private Class590 field_9;
    protected Color field_10;
    protected Color field_11;
    private Color field_12;
    private boolean field_13;
    private Class133 field_14;

    public Class1295(String string, double d3) {
        this.field_7 = new Class471(0.15, Class1295.b.field_11, Class1295.b.field_9);
        this.field_8 = new Class526(0.15, Class1295.b.field_9);
        this.field_9 = new Class590(0.15, 0.0, this.field_3 - this.field_6);
        this.field_10 = Class1295.b.field_19;
        this.field_11 = Class1295.b.field_20;
        this.field_12 = Class1295.b.field_13;
        this.field_13 = false;
        this.field_0 = string;
        this.field_1 = 130.0;
        this.c(new Class1234(this));
    }

    public Class1295(String string) {
        this(string, 0.9);
    }

    public Class1295(Class133 class133) {
        this(((Class991)class133.c()).z().E());
        this.field_14 = class133;
        this.a(class133);
    }

    @Override
    public void a() {
        Color color;
        this.o();
        double d3 = this.d() + this.e() - 10.0 - (double)this.field_3;
        if (this.g() != this.e()) {
            d3 = this.d() + this.e() - (double)(this.field_3 * 2.0f);
        }
        double d4 = this.c() + this.f() / 2.0 - (double)(this.field_4 / 2.0f);
        Color color2 = color = this.field_8.l() > 0.0 ? this.field_8.q() : this.field_7.q();
        if (this.field_2 && this.field_13 && this.field_8.l() > 0.0) {
            color = Class1418.a(color, 30.0);
        }
        this.method_0();
        if (this.field_14 != null && this.field_14.w()) {
            Class725.a(color, (float)d3 - 10.0f, (float)d4, "newblatant", this.field_3, this.field_4, false);
        }
        Class725.a(color, (float)d3, (float)d4, "togglebg", this.field_3, this.field_4, false);
        Class725.a(this.field_12, (float)d3 + this.field_6 + (float)this.field_9.o().doubleValue(), (float)d4 + this.field_6, "toggledot", this.field_5, this.field_5, false);
        if (this.D() != null && this.D() instanceof Class145 && ((Class145)this.D()).t().size() > 0 && ((Class145)this.D()).s() && this.F() != null) {
            Class725.a(Class1295.b.field_13, (float)(this.d() + this.e() / 8.0), (float)(this.c() + this.f() - 2.0), "dropdownnotch", 7.0f, 3.0f, false);
        }
    }

    protected void method_0() {
        Class859 class859 = this.e(this.field_1);
        double d3 = class859.a(this.field_0);
        double d4 = this.c() + this.f() / 2.0 - 65.0;
        class859.a(this.field_0, this.d() + 5.0, d4, this.field_14 != null && this.field_14.w() ? this.field_11 : this.field_10);
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
        if (this.field_2 && !this.x()) {
            this.field_7.c();
            this.field_2 = false;
        }
        this.method_1();
    }

    @Override
    public void i() {
        if (this.field_14 != null && this.field_14.w()) {
            return;
        }
        if (!this.field_2) {
            this.field_7.c();
        }
        this.field_2 = true;
    }

    protected void method_1() {
        if (this.field_14 != null && !this.field_14.u().equals(this.T()) && !this.P()) {
            this.N();
        }
    }

    @Override
    public double g() {
        return 110.0;
    }

    public void N() {
        if (this.field_14 != null && this.field_14.w()) {
            return;
        }
        if (this.field_14 != null) {
            if (this.field_14.u().equals(this.T())) {
                this.field_14.a((Boolean)(this.field_14.u() == false ? 1 : 0));
            }
            if (this.field_14.t().size() > 0 && this.F() != null) {
                this.F().M();
            }
        }
        this.field_8.c();
        this.field_9.c();
    }

    public void f(boolean bl) {
        if (this.field_14 != null) {
            this.field_14.a((Boolean)bl);
            if (this.field_14.t().size() > 0 && this.F() != null) {
                this.F().M();
            }
        }
        if (bl) {
            this.field_8.g();
            this.field_9.g();
        } else {
            this.field_8.b();
            this.field_9.b();
        }
    }

    public boolean T() {
        return this.field_9.k();
    }

    public boolean P() {
        return !this.field_9.o().equals(this.field_9.p()) && !this.field_9.o().equals(this.field_9.n());
    }

    public Class590 U() {
        return this.field_9;
    }

    @Override
    public double h() {
        return 15.0;
    }

    public String Q() {
        return this.field_0;
    }

    public Class133 O() {
        return this.field_14;
    }

    public void g(boolean bl) {
        this.field_13 = bl;
    }

    static Class133 method_2(Class1295 class1295) {
        return class1295.field_14;
    }
}

