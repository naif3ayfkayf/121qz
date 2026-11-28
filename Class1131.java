/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1014;
import manthe.Class1072;
import manthe.Class1093;
import manthe.Class1265;
import manthe.Class128;
import manthe.Class130;
import manthe.Class1418;
import manthe.Class167;
import manthe.Class169;
import manthe.Class175;
import manthe.Class193;
import manthe.Class725;
import manthe.Class81;
import manthe.Class851;
import manthe.Class859;
import manthe.Class86;
import manthe.Class865;
import manthe.Class917;
import manthe.Class938;
import manthe.Class943;
import manthe.Class969;
import manthe.Class998;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public class Class1131
extends Class1014
implements Class943,
Class1093,
Class81 {
    private final static double field_0 = 0.8;
    private final Class1131 field_1;
    private final Class998 field_2;
    private final double field_3;
    private final double field_4;
    private final String field_5;
    private final String field_6;
    private final boolean field_7;
    private final String field_8;
    private final double field_9;
    private Class1072 field_10;
    private double field_11 = 1.0;
    private double field_12 = 0.0;
    private double field_13 = 0.0;
    private boolean field_14 = false;
    private int field_15 = 0;
    private boolean field_16 = false;
    private double field_17 = 0.0;
    private double field_18 = 0.0;
    private double field_19;
    private double field_20;

    public Class1131(double d3, double d4, double d5, String string, String string2, String string3) {
        this.field_3 = d3;
        this.field_4 = d4;
        this.field_9 = d5;
        this.field_5 = string2;
        this.field_6 = string;
        this.field_8 = string3;
        this.field_2 = new Class998(string);
        if (string3 == null) {
            this.field_1 = this;
            this.field_7 = false;
        } else {
            this.field_7 = true;
            this.field_10 = new Class1072(string3, Class865.field_1, 0.8, false);
            this.field_10.b(this.r().a(string3) * 0.8);
            this.field_1 = new Class1131(d3, d4, d5, string, string2, null);
            this.a(new Class130(0.0, 0.0, 2, 1, new Class969(0, 0, 0, 0)));
            this.b(this.field_10);
            this.b(this.field_1);
        }
        this.a(new Class128(this, 0.0, 0.0, 0.0, 100.0), new Class1265(this));
        this.a(new Class167(this, 0.0, 0.0, 0.0, 100.0), new Class851(this));
        this.e(0.5);
        this.b(Color.green);
        this.a(new Color(110, 110, 110, 70));
    }

    @Override
    public void b(Color color) {
        super.b(color);
        if (this.field_7) {
            this.field_1.b(color);
        }
    }

    @Override
    public void c(boolean bl) {
        if (this.x() && !Mouse.isButtonDown(0)) {
            this.d(false);
        }
        Class859 class859 = Class938.field_6.a(0.6f);
        if (this.field_7) {
            this.field_10.b(class859.a(this.field_8) + this.A() + 3.0);
        }
        if (this.e() && !this.field_7) {
            GL11.glEnable(3042);
            GL11.glBlendFunc(770, 771);
            GL11.glDisable(3553);
            double d3 = this.q() - 3.0;
            double d4 = 3.0;
            double d5 = 1.0;
            double d6 = this.t() - 0.5;
            double d7 = this.t() + d3 - d5;
            double d8 = this.k() + 2.0;
            Color color = Color.BLACK.brighter();
            Class725.a(color, (float)d6, (float)d8, "togglefront", (float)d5 * 2.0f, (float)d4, false);
            Class725.a(color, (float)d7, (float)d8, "togglefront", (float)d5 * 2.0f, (float)d4, false);
            double d10 = d6 + d5;
            Class917.a(color, d10, d8 + d4, d10 + d3 - d5, d8 + d4, d10 + d3 - d5, d8, d10, d8);
            Class917.a(this.f(), this.t() + this.method_1() + d5, d8 + d4, d10 + this.method_2() - d5, d8 + d4, d10 + this.method_2() - d5, d8, this.t() + this.method_1() + d5, d8);
            double d11 = -2.5;
            double d12 = -1.0;
            Class917.a(Class1418.a(this.f(), 80, 150), this.t() + this.method_2() + this.A() + d11, this.k() + this.A() + this.method_0(), this.t() + this.method_2() + this.A() + d12, this.k() + this.A() + this.method_0(), this.t() + this.method_2() + this.A() + d12, this.k() + this.A(), this.t() + this.method_2() + this.A() + d11, this.k() + this.A());
            double d13 = 0.0;
            double d14 = 1.5;
            Class917.a(Class1418.a(this.f(), 80, 150), this.t() + this.method_1() + this.A() + d13, this.k() + this.A() + this.method_0(), this.t() + this.method_1() + this.A() + d14, this.k() + this.A() + this.method_0(), this.t() + this.method_1() + this.A() + d14, this.k() + this.A(), this.t() + this.method_1() + this.A() + d13, this.k() + this.A());
            GL11.glEnable(3553);
            String string = this.field_2.b(this.field_12);
            class859.c(string, this.t(), this.k() - this.method_0() / 2.0 - 1.0, -1);
            String string2 = this.field_2.b(this.field_13);
            class859.c(string2, this.t() + (this.q() - class859.b(string2)) - 2.0, this.k() - this.method_0() / 2.0 - 1.0, -1);
            GL11.glDisable(3042);
        }
        super.c(bl);
    }

    @Override
    public Class859 r() {
        return Class938.field_6.E();
    }

    @Override
    public void c() {
        super.c();
        if (!this.field_7) {
            Object object;
            if (this.x()) {
                object = Class917.b();
                double d3 = this.t() - this.A();
                double d4 = this.q() - this.A() * 2.0;
                if (this.field_15 == 1) {
                    boolean bl;
                    double d5 = (double)(((Class86)object).field_0 - 1) - 130.0;
                    double d6 = d5 / d4;
                    double d7 = this.field_3 - this.field_4;
                    double d8 = d6 * d7 + this.field_4;
                    double d10 = Math.abs(this.k() - (double)((Class86)object).field_1);
                    boolean bl2 = bl = this.field_20 == 0.0;
                    if (d10 < 3.0) {
                        d10 = 0.0;
                        this.field_18 = d5;
                        this.field_19 = 0.0;
                        this.field_20 = d8;
                    }
                    if (d10 != 0.0 && !bl) {
                        double d11 = (50.0 - d10) / 50.0;
                        if (d11 < 0.0) {
                            d11 = 0.01;
                        }
                        d6 = this.field_18 / d4;
                        double d12 = d6 * d7 + this.field_4;
                        double d13 = d8 - this.field_20;
                        if (d13 != 0.0) {
                            this.field_19 += d13 * d11;
                        }
                        this.field_20 = d8;
                        d8 = this.field_19 + d12;
                    }
                    if (d8 > this.W()) {
                        this.h(this.W());
                    } else if (d8 < this.E()) {
                        this.h(this.E());
                    } else {
                        this.h(d8);
                    }
                } else if (this.field_15 == 2) {
                    boolean bl;
                    double d14 = (double)(((Class86)object).field_0 - 1) - 130.0;
                    double d15 = d14 / d4;
                    double d16 = this.field_3 - this.field_4;
                    double d17 = d15 * d16 + this.field_4;
                    double d18 = Math.abs(this.k() - (double)((Class86)object).field_1);
                    boolean bl3 = bl = this.field_20 == 0.0;
                    if (d18 < 3.0) {
                        d18 = 0.0;
                        this.field_18 = d14;
                        this.field_19 = 0.0;
                        this.field_20 = d17;
                    }
                    if (d18 != 0.0 && !bl) {
                        double d19 = (50.0 - d18) / 50.0;
                        if (d19 < 0.0) {
                            d19 = 0.01;
                        }
                        d15 = this.field_18 / d4;
                        double d20 = d15 * d16 + this.field_4;
                        double d21 = d17 - this.field_20;
                        if (d21 != 0.0) {
                            this.field_19 += d21 * d19;
                        }
                        this.field_20 = d17;
                        d17 = this.field_19 + d20;
                    }
                    if (d17 > this.W()) {
                        this.f(this.W());
                    } else if (d17 < this.E()) {
                        this.f(this.E());
                    } else {
                        this.f(d17);
                    }
                }
            } else {
                this.field_18 = 0.0;
                this.field_19 = 0.0;
                this.field_20 = 0.0;
            }
            object = (Class175)this.p();
            if (((Class175)object).r().equals(((Class175)object).u())) {
                if (this.field_15 == 2) {
                    this.f(this.z() + this.field_9);
                } else {
                    this.h(this.F() - this.field_9);
                }
            }
            this.field_17 = (this.method_1() + this.method_2()) / 2.0;
        }
    }

    @Override
    public void c(double d3) {
        super.c(d3);
        if (this.field_7) {
            this.field_10.c(d3);
            this.field_1.c(d3);
        }
    }

    @Override
    public void b(double d3) {
        super.b(d3);
        if (this.field_7) {
            this.field_1.b(d3);
        }
    }

    @Override
    public boolean a(int n, int n6, int n10) {
        if (!this.g()) {
            this.e(false);
        }
        return super.a(n, n6, n10);
    }

    @Override
    public boolean a(char c2, int n) {
        if (this.y()) {
            double d3 = this.field_9;
            double d4 = 10.0 * d3;
            double d5 = 1.0 * d3;
            double d6 = 0.1 * d3;
            if (n == 203) {
                if (this.field_15 == 1) {
                    this.h(this.F() - (Keyboard.isKeyDown(29) ? d4 : (Keyboard.isKeyDown(42) ? 1.0 : d5)));
                } else {
                    this.f(this.z() - (Keyboard.isKeyDown(29) ? d4 : (Keyboard.isKeyDown(42) ? 1.0 : d5)));
                }
                return true;
            }
            if (n == 205) {
                if (this.field_15 == 1) {
                    this.h(this.F() + (Keyboard.isKeyDown(29) ? d4 : (Keyboard.isKeyDown(42) ? 1.0 : d5)));
                } else {
                    this.f(this.z() + (Keyboard.isKeyDown(29) ? d4 : (Keyboard.isKeyDown(42) ? 1.0 : d5)));
                }
                return true;
            }
        }
        return super.a(c2, n);
    }

    public Double F() {
        if (this.field_7) {
            return this.field_1.F();
        }
        return this.field_12;
    }

    public void h(double d3) {
        if (this.field_7) {
            this.field_1.h(Class193.a(d3, this.field_9));
        } else {
            if (d3 > this.method_4()) {
                d3 = this.method_4() - this.field_9;
            } else if (d3 > this.field_3) {
                d3 = this.field_3;
            } else if (d3 < this.field_4) {
                d3 = this.field_4;
            }
            this.field_12 = Class193.a(d3, this.field_9);
            this.R();
        }
    }

    public void g(double d3) {
        d3 = Class193.a(d3, this.field_9);
        if (this.field_7) {
            this.field_1.g(d3);
        } else {
            this.field_12 = d3;
        }
        this.R();
    }

    public Double z() {
        if (this.field_7) {
            return this.field_1.z();
        }
        return this.field_13;
    }

    public void f(double d3) {
        if (this.field_7) {
            this.field_1.f(Class193.a(d3, this.field_9));
        } else {
            if (d3 < this.method_3()) {
                d3 = this.method_3() + this.field_9;
            } else if (d3 > this.field_3) {
                d3 = this.field_3;
            } else if (d3 < this.field_4) {
                d3 = this.field_4;
            }
            this.field_13 = Class193.a(d3, this.field_9);
        }
        this.R();
    }

    public void i(double d3) {
        d3 = Class193.a(d3, this.field_9);
        if (this.field_7) {
            this.field_1.i(d3);
        } else {
            this.field_13 = d3;
        }
        this.R();
    }

    public double E() {
        return this.field_4;
    }

    public double W() {
        return this.field_3;
    }

    @Override
    public boolean x() {
        return this.field_14 && !this.d();
    }

    @Override
    public void d(boolean bl) {
        this.field_14 = bl;
    }

    @Override
    public double A() {
        return this.field_11;
    }

    @Override
    public void e(double d3) {
        this.field_11 = d3;
    }

    @Override
    public boolean y() {
        return this.field_16;
    }

    @Override
    public void e(boolean bl) {
        if (this.d()) {
            return;
        }
        this.field_16 = bl;
    }

    private double method_0() {
        return this.b() - this.A() * 2.0;
    }

    private double method_1() {
        return (this.field_12 - this.field_4) / (this.field_3 - this.field_4) * this.q();
    }

    private double method_2() {
        return (this.field_13 - this.field_4) / (this.field_3 - this.field_4) * this.q();
    }

    private double method_3() {
        return this.field_12;
    }

    private double method_4() {
        return this.field_13;
    }

    public Class998 B() {
        return this.field_2;
    }

    public Double[] H() {
        return new Double[]{this.F(), this.z()};
    }

    @Override
    public void a(Class169 class169) {
        if (this.field_7) {
            this.field_1.a(class169);
        }
        super.a(class169);
    }

    @Override
    public void b(boolean bl) {
        super.b(bl);
        if (this.field_7) {
            this.field_1.b(bl);
        }
    }

    public double X() {
        return this.field_9;
    }

    static double method_5(Class1131 class1131) {
        return class1131.field_17;
    }

    static int method_6(Class1131 class1131, int n) {
        class1131.field_15 = n;
        return class1131.field_15;
    }
}

