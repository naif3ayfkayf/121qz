/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.math.BigDecimal;
import java.math.RoundingMode;
import manthe.Class1117;
import manthe.Class1135;
import manthe.Class1217;
import manthe.Class1297;
import manthe.Class1334;
import manthe.Class136;
import manthe.Class1367;
import manthe.Class1394;
import manthe.Class148;
import manthe.Class250;
import manthe.Class274;
import manthe.Class590;
import manthe.Class859;
import manthe.Class867;
import manthe.Class917;
import manthe.Class970;
import manthe.Class984;
import org.lwjgl.input.Mouse;

public class Class1390
extends Class1367 {
    private double field_0;
    private double field_1;
    private double field_2;
    private double field_3;
    private double field_4 = 0.0;
    private Class590 field_5 = new Class590(0.0, 0.0, 0.0);
    protected Class590 field_6 = new Class590(0.15, 7.0, 8.0);
    private double field_7 = 0.75;
    private boolean field_8;
    private long field_9;
    private double field_10 = -1.0;
    private Class148 field_11 = new Class148(0.0, 0.0, 0.0, 0.0);
    private Color field_12;
    private Class136 field_13;
    private Double field_14;
    private Class1135 field_15;
    private Class1334 field_16;
    private Class1297 field_17;
    private final float field_18;
    private static int[] field_19;

    public Class1390(Class1135 class1135, Class136 class136, String string, double d3, double d4) {
        super(string);
        this.field_12 = Class1390.b.field_19;
        this.field_14 = -1.0;
        this.field_13 = class136;
        this.field_15 = class1135;
        this.field_1 = d3;
        this.field_2 = d4;
        this.field_3 = (d3 - this.field_0) / 100.0;
        if (class1135.equals((Object)Class1135.RAINBOW)) {
            this.a("Double click for rainbow");
        }
        this.field_18 = (float)(d3 / ((Class1117)class136.c()).C());
    }

    public Class1390(Class1135 class1135, Class136 class136) {
        this(class1135, class136, class136.H(), ((Class1117)class136.c()).C(), 1.0);
        this.a(class136);
        class136.a(new Class984(this));
        this.method_1();
    }

    public Class1390(Class1394 class1394) {
        this(Class1135.BLOCK_CHILD, class1394.R());
        this.field_16 = new Class1334("RESET");
        this.field_16.c(new Class274(this, class1394));
        this.a(new Class1297[]{this.field_16});
    }

    @Override
    public void a() {
        double d3;
        this.method_0();
        if (!this.I().equals(Color.WHITE)) {
            this.o();
        }
        double d4 = 0.0;
        switch (Class867.field_0[this.field_15.ordinal()]) {
            case 1: 
            case 2: {
                d4 = this.field_13.x() / this.field_1;
                break;
            }
            case 3: {
                d4 = this.field_13.I().a() / this.field_1;
                break;
            }
            case 4: {
                d4 = this.field_13.z().a() / this.field_1;
                break;
            }
        }
        if ((d4 *= (double)this.field_18) != this.field_14) {
            this.method_1();
        }
        Class859 class859 = this.e(this.field_7);
        String string = this.field_15.equals((Object)Class1135.RAINBOW) ? this.n() : this.field_15.a();
        double d5 = class859.a(string);
        this.field_4 = class859.b(this.n());
        double d6 = this.c() + 12.5 + d5;
        double d7 = this.e() - 10.0;
        double d8 = this.d() + this.field_5.o();
        if (this.field_15.equals((Object)Class1135.RAINBOW)) {
            class859.a(this.n(), this.d() + 5.0, this.c() + 5.0, this.field_12);
        } else {
            class859.a(this.field_15.a(), this.d() + 5.0, this.c() + 5.0, this.field_12);
        }
        if (this.field_16 != null) {
            d3 = class859.b(this.field_16.O());
            this.field_16.c(this.d() + this.e() - 5.0 - d3 - 2.0);
            this.field_16.a(this.c() + 2.0);
            this.field_16.d(10.0);
            this.field_16.b(d3);
            this.field_16.f(0.8);
        }
        this.field_11 = this.a(d8, d6 + 0.5, this.field_6.n() / 2.0);
        d3 = 5.0;
        double d10 = this.e() - d3 * 2.0;
        for (double d11 = 0.0; d11 < d10; d11 += 1.0) {
            Class970.c(this.d() + d11 + d3, d6, 1.0, 1.0, this.a(d11, d10));
        }
        Color color = this.I().equals(Color.WHITE) ? this.field_17.I() : this.I();
        double d12 = this.field_6.o();
        Class970.a((float)(this.field_11.a() + this.field_11.d() / 2.0 - d12 / 2.0), (float)(this.field_11.b() + this.field_11.c() / 2.0 - d12 / 2.0), (float)d12, 1.0f, Class1390.b.field_18, 12.0, color);
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
        if (this.field_8 && !this.x()) {
            this.field_6.c();
            this.field_8 = false;
        }
    }

    @Override
    public void a(Class1217 class1217) {
        Class148 class148;
        if ((this.field_15.equals((Object)Class1135.RAINBOW) || this.field_15.equals((Object)Class1135.BLOCK_CHILD)) && this.field_9 + 300L > System.currentTimeMillis()) {
            this.field_13.d(!this.field_13.J());
        }
        if ((class148 = new Class148(this.d(), this.field_11.b(), this.e(), this.field_11.c())).b(class1217.a(), class1217.b())) {
            this.A = Class917.b();
            this.z = true;
        }
        this.field_9 = System.currentTimeMillis();
    }

    private void method_0() {
        if (this.z) {
            if (!Mouse.isButtonDown((int)Class250.LEFT_CLICK.ordinal())) {
                this.z = false;
                return;
            }
            double d3 = this.e() - 10.0 - this.field_11.d();
            double d4 = (double)this.A.field_0 - this.d() + this.m() - 5.0 - this.field_11.d() / 2.0;
            double d5 = this.a(this.field_0, d3, this.field_2, this.field_3, d4);
            d5 = new BigDecimal("" + d5).setScale(3, RoundingMode.HALF_UP).doubleValue();
            if (this.field_13 != null) {
                switch (Class867.field_0[this.field_15.ordinal()]) {
                    case 1: 
                    case 2: {
                        if (this.field_13.u().a().equals(this.field_14)) {
                            return;
                        }
                        this.field_13.u().b(d5);
                        break;
                    }
                    case 3: {
                        if (this.field_13.I().a().equals(this.field_14)) {
                            return;
                        }
                        this.field_13.I().b(d5);
                        break;
                    }
                    case 4: {
                        if (this.field_13.u().a().equals(this.field_14)) {
                            return;
                        }
                        this.field_13.z().b(d5);
                        break;
                    }
                }
            }
        }
    }

    private void method_1() {
        double d3 = this.e() - 10.0;
        double d4 = 0.0;
        switch (Class867.field_0[this.field_15.ordinal()]) {
            case 1: 
            case 2: {
                d4 = this.field_13.x() / this.field_1;
                break;
            }
            case 3: {
                d4 = this.field_13.I().a() / this.field_1;
                break;
            }
            case 4: {
                d4 = this.field_13.z().a() / this.field_1;
                break;
            }
        }
        double d5 = (d3 - this.field_6.n()) * (d4 *= (double)this.field_18) + 5.0 + this.field_6.n() / 2.0;
        double d6 = this.field_5.o();
        double d7 = 0.05;
        if (this.field_15 == Class1135.BLOCK_CHILD || this.field_15 == Class1135.RAINBOW) {
            if (this.field_13.J() && d4 == 0.0) {
                d7 = 0.0;
            }
        } else if (this.field_13.J() && this.field_13.a()) {
            d7 = 1.0;
        }
        this.field_5 = new Class590(d7, d6, d5);
        this.field_10 = d4;
        this.field_5.g();
    }

    @Override
    public void i() {
        if (!this.field_8) {
            this.field_6.c();
        }
        this.field_8 = true;
    }

    public Color a(double d3, double d4) {
        switch (Class867.field_0[this.field_15.ordinal()]) {
            case 1: 
            case 2: {
                return new Color(Color.HSBtoRGB((float)(d3 / d4), 1.0f, 1.0f));
            }
            case 3: {
                return new Color(Color.HSBtoRGB(this.field_13.w(), (float)(d3 / d4), this.field_13.r()));
            }
            case 4: {
                return new Color(Color.HSBtoRGB(this.field_13.w(), this.field_13.v(), (float)(d3 / d4)));
            }
        }
        return new Color(0, 0, 0);
    }

    public double O() {
        return this.field_4;
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 25.0;
    }

    public double P() {
        return this.field_1;
    }

    public double K() {
        return this.field_0;
    }

    public double N() {
        return this.field_2;
    }

    public Class148 J() {
        return this.field_11;
    }

    public void g(double d3) {
        this.field_1 = d3;
    }

    public void h(double d3) {
        this.field_0 = d3;
    }

    public void f(double d3) {
        this.field_2 = d3;
    }

    public void a(Class1297 class1297) {
        this.field_17 = class1297;
    }

    static void method_2(Class1390 class1390) {
        class1390.method_1();
    }

    public static void b(int[] nArray) {
        field_19 = nArray;
    }

    public static int[] L() {
        return field_19;
    }

    static {
        if (Class1390.L() != null) {
            Class1390.b(new int[2]);
        }
    }
}

