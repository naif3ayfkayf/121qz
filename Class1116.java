/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1014;
import manthe.Class1072;
import manthe.Class1093;
import manthe.Class130;
import manthe.Class1418;
import manthe.Class169;
import manthe.Class193;
import manthe.Class58;
import manthe.Class725;
import manthe.Class81;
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

public class Class1116
extends Class1014
implements Class943,
Class1093,
Class81 {
    protected final static double field_0 = 0.75;
    protected final double field_1;
    protected final double field_2;
    protected final double field_3;
    protected final String field_4;
    protected final String field_5;
    protected final String field_6;
    protected Class1116 field_7;
    protected boolean field_8;
    protected Class1072 field_9;
    protected double field_10 = 0.5;
    protected double field_11 = 0.0;
    protected boolean field_12 = false;
    protected boolean field_13 = true;
    private boolean field_14 = false;
    private Class998 field_15;
    private double field_16 = 0.0;
    private double field_17;
    private double field_18;

    public Class1116(double d3, double d4, double d5, String string, String string2, String string3) {
        this.field_1 = d3;
        this.field_2 = d4;
        this.field_3 = d5;
        this.field_4 = string2;
        this.field_6 = string3;
        this.field_5 = string;
        if (string != null) {
            this.field_15 = new Class998(string);
        }
        if (string3 == null) {
            this.field_7 = this;
            this.field_8 = false;
        } else {
            this.field_8 = true;
            this.field_9 = new Class1072(string3, Class865.field_0, 0.75, false);
            this.field_9.b(this.r().a(string3) * 0.75);
            this.field_7 = new Class1116(d3, d4, d5, string, string2, null);
            this.a(new Class130(0.0, 0.0, 2, 1, new Class969(0, 0, 0, 0)));
            this.b(this.field_9);
            this.b(this.field_7);
        }
        this.a(null, new Class58(this));
        this.b(this.f());
        this.a(new Color(110, 110, 110, 70));
    }

    public Class1116(double d3, double d4, String string, String string2, String string3) {
        this(d3, d4, 0.1, string, string2, string3);
    }

    @Override
    public void b(Color color) {
        super.b(color);
        if (this.field_8) {
            this.field_7.b(color);
        }
    }

    @Override
    public void c(boolean bl) {
        if (this.x() && !Mouse.isButtonDown(0)) {
            this.d(false);
        }
        if (this.field_8) {
            this.field_9.b(this.r().a(this.field_6) + 2.0);
        }
        if (this.e() && !this.field_8 && this.field_13) {
            Object object;
            GL11.glEnable(3042);
            GL11.glBlendFunc(770, 771);
            GL11.glEnable(3008);
            GL11.glDisable(3553);
            double d3 = this.q() - 3.0;
            double d4 = 3.0;
            double d5 = 1.0;
            double d6 = this.t() - 0.5;
            double d7 = this.t() + 130.0 - d5;
            double d8 = this.k() + 2.0;
            Color color = Color.BLACK.brighter();
            Class725.a(color, (float)d6, (float)d8, "circle", 2.0f, 3.0f, false);
            Class725.a(color, (float)d7, (float)d8, "togglefront", (float)d5 * 2.0f, (float)d4, false);
            double d10 = d6 + d5;
            Class917.a(color, d10, d8 + d4, d10 + 130.0 - d5, d8 + d4, d10 + 130.0 - d5, d8, d10, d8);
            double d11 = -2.5;
            if (this.method_1() <= 1.0) {
                d11 = 0.0;
            } else if (this.method_1() >= 1.0 && this.method_1() <= 3.0) {
                d11 = -0.5;
            } else if (this.method_1() >= 3.0 && this.method_1() <= 5.0) {
                d11 = -1.0;
            } else if (this.method_1() >= 5.0 && this.method_1() <= 7.0) {
                d11 = -1.5;
            }
            Class917.a(this.f(), d10, d8 + d4, d10 + this.method_1() - d5, d8 + d4, d10 + this.method_1() - d5, d8, d10, d8);
            Color color2 = this.f();
            Color color3 = new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), 255);
            Class725.a(color3, (float)d6, (float)d8, "circle", 2.0f, 3.0f, false);
            d7 = this.t() + this.method_1() + this.A() + d11 - 1.0;
            Class725.a(this.f(), (float)d7, (float)d8, "togglefront", (float)d5 * 2.0f, (float)d4, false);
            if (this.y()) {
                object = new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), 150);
                Class725.a((Color)object, (float)d7 - 1.5f, (float)d8 - 2.0f, "circle", 7.0f, 7.0f, false);
            }
            Class725.a(Class1418.a(this.f(), 80, 240), (float)d7 - 1.0f, (float)d8 - 1.5f, "circle", 6.0f, 6.0f, false);
            GL11.glEnable(3553);
            object = "";
            if (this.field_15 != null) {
                object = this.field_5.isEmpty() ? (int)this.field_11 + "" : this.field_15.b(this.field_11);
                object = (String)object + this.field_4;
            }
            Class859 class859 = Class938.field_6.a(0.75);
            class859.c((String)object, this.t() + (this.q() - class859.b((String)object)) - 2.0, this.k() - this.method_0() + 1.0, -1);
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
        if (this.x() && !this.field_8) {
            boolean bl;
            Class86 class86 = Class917.b();
            double d3 = this.t() - this.A();
            double d4 = this.q() - this.A() * 2.0;
            double d5 = (double)class86.field_0 - 130.0;
            double d6 = d5 / d4;
            double d7 = Math.abs(this.k() - (double)class86.field_1);
            double d8 = this.field_1 - this.field_2;
            double d10 = Class193.a(d6 * d8 + this.field_2, this.field_3);
            boolean bl2 = bl = this.field_18 == 0.0;
            if (d7 < 3.0) {
                d7 = 0.0;
                this.field_16 = d5;
                this.field_17 = 0.0;
                this.field_18 = d10;
            }
            if (d7 != 0.0 && !bl) {
                double d11 = (50.0 - d7) / 50.0;
                if (d11 < 0.0) {
                    d11 = 0.01;
                }
                d6 = this.field_16 / d4;
                double d12 = Class193.a(d6 * d8 + this.field_2, this.field_3);
                double d13 = d10 - this.field_18;
                if (d13 != 0.0) {
                    this.field_17 += d13 * d11;
                }
                this.field_18 = d10;
                d10 = this.field_17 + d12;
            }
            if (d10 > this.field_1) {
                this.f(this.field_1);
            } else if (d10 < this.field_2) {
                this.f(this.field_2);
            } else {
                this.f(d10);
            }
        } else {
            this.field_16 = 0.0;
            this.field_17 = 0.0;
            this.field_18 = 0.0;
        }
    }

    @Override
    public void c(double d3) {
        super.c(d3);
        if (this.field_8) {
            this.field_9.c(d3);
            this.field_7.c(d3);
        }
    }

    @Override
    public void b(double d3) {
        super.b(d3);
        if (this.field_8) {
            this.field_7.b(d3);
        }
    }

    @Override
    public boolean a(int n, int n6, int n10) {
        if (!this.g()) {
            this.e(false);
        }
        return super.a(n, n6, n10);
    }

    public Double B() {
        if (this.field_8) {
            return this.field_7.B();
        }
        return this.field_11;
    }

    public void f(double d3) {
        d3 = Class193.a(d3, this.field_3);
        if (this.field_8) {
            this.field_7.f(d3);
        } else {
            if (d3 > this.field_1) {
                d3 = this.field_1;
            } else if (d3 < this.field_2) {
                d3 = this.field_2;
            }
            this.field_11 = d3;
        }
        this.R();
    }

    public void g(double d3) {
        d3 = Class193.a(d3, this.field_3);
        if (this.field_8) {
            this.field_7.g(d3);
        } else {
            this.field_11 = d3;
        }
    }

    @Override
    public boolean x() {
        return this.field_12 && !this.d();
    }

    @Override
    public void d(boolean bl) {
        this.field_12 = bl;
    }

    @Override
    public double A() {
        return this.field_10;
    }

    @Override
    public void e(double d3) {
        this.field_10 = d3;
    }

    protected double method_0() {
        return this.b() - this.A() * 2.0;
    }

    protected double method_1() {
        return (this.field_11 - this.field_2) / (this.field_1 - this.field_2) * this.q();
    }

    public double C() {
        return this.field_1;
    }

    public double D() {
        return this.field_2;
    }

    @Override
    public boolean y() {
        if (this.d()) {
            return false;
        }
        if (this.field_8) {
            return this.field_7.y();
        }
        return this.field_14;
    }

    @Override
    public void e(boolean bl) {
        if (this.field_8) {
            this.field_7.e(bl);
        } else {
            this.field_14 = bl;
        }
    }

    @Override
    public boolean a(char c2, int n) {
        double d3 = 1.0;
        if (this.field_15 != null && this.field_15.a() == 2) {
            d3 = 0.1;
        }
        double d4 = 10.0 * d3;
        double d5 = 1.0 * d3;
        double d6 = 0.1 * d3;
        if (this.y()) {
            if (n == 203) {
                this.f(this.B() - (Keyboard.isKeyDown(29) ? d4 : (Keyboard.isKeyDown(42) ? d6 : d5)));
                return true;
            }
            if (n == 205) {
                this.f(this.B() + (Keyboard.isKeyDown(29) ? d4 : (Keyboard.isKeyDown(42) ? d6 : d5)));
                return true;
            }
        }
        return super.a(c2, n);
    }

    public String F() {
        return this.field_4;
    }

    public String E() {
        return this.field_5;
    }

    @Override
    public void a(Class169 class169) {
        super.a(class169);
        if (this.field_8) {
            this.field_7.a(class169);
        }
    }

    @Override
    public void b(boolean bl) {
        super.b(bl);
        if (this.field_8) {
            this.field_7.b(bl);
        }
    }
}

