/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1014;
import manthe.Class1264;
import manthe.Class84;
import manthe.Class859;
import manthe.Class865;
import manthe.Class917;
import manthe.Class938;
import manthe.Class945;
import org.lwjgl.opengl.GL11;

public class Class1072
extends Class1014
implements Class1264 {
    private final String field_0;
    private final boolean field_1;
    private int field_2;
    private int field_3 = Class84.field_0;
    private String field_4;
    private double field_5;
    private boolean field_6 = false;
    private Class945 field_7 = this;

    public Class1072(String string, int n, double d3) {
        this.field_0 = string;
        this.field_4 = string;
        this.field_2 = n;
        this.field_5 = d3;
        this.b(Color.WHITE);
        this.field_1 = true;
    }

    public Class1072(String string, int n, double d3, boolean bl) {
        this.field_0 = string;
        this.field_4 = string;
        this.field_2 = n;
        this.field_5 = d3;
        this.b(Color.WHITE);
        this.field_1 = bl;
    }

    @Override
    public void c(boolean bl) {
        super.c(bl);
        if (this.e()) {
            Color color;
            GL11.glPushMatrix();
            Color color2 = color = this.field_1 ? this.f() : Color.white;
            if (this.F()) {
                String[] stringArray = this.E().split("\n");
                double d3 = 0.0;
                double d4 = 0.0;
                for (String string : stringArray) {
                    this.a(string, this.t() + d4, this.k() + d3, color);
                    d3 += this.r().a(string) + 1.0;
                }
            } else {
                this.a(this.field_4, this.t(), this.k(), color);
            }
            GL11.glPopMatrix();
        }
    }

    @Override
    public Class859 r() {
        return Class938.field_6.a(this.field_5);
    }

    public void a(String string, double d3, double d4, Color color) {
        Class917.a(color);
        Class859 class859 = this.r();
        if (!this.F()) {
            d4 += this.b() / 2.0;
            d4 -= class859.a(string) / 2.0;
        }
        if (this.field_2 == Class865.field_1) {
            if (this.field_3 == Class84.field_0) {
                class859.b(string, this.field_7.t() + this.field_7.q() / 2.0, d4, color);
            } else if (this.field_3 == Class84.field_1) {
                class859.d(string, this.field_7.t() + this.field_7.q() / 2.0, d4, color);
            }
        } else if (this.field_2 == Class865.field_0) {
            if (this.field_3 == Class84.field_0) {
                class859.a(string, 132.0, d4, color);
            } else if (this.field_3 == Class84.field_1) {
                class859.c(string, 132.0, d4, color);
            }
        } else if (this.field_3 == Class84.field_0) {
            class859.a(string, 130.0 + this.q() - class859.b(string), d4, color);
        } else if (this.field_3 == Class84.field_1) {
            class859.c(string, 130.0 + this.q() - class859.b(string), d4, color);
        }
    }

    @Override
    public double q() {
        if (!this.F()) {
            return super.q();
        }
        double d3 = 0.0;
        String[] stringArray = this.E().split("\n");
        int n = stringArray.length;
        int n6 = 0;
        while (n6 < n) {
            String string = stringArray[n6];
            double d4 = this.r().b(string);
            if (d4 > d3) {
                d3 = d4;
            }
            ++n6;
        }
        return d3;
    }

    public double H() {
        return this.r().b(this.field_4);
    }

    @Override
    public double b() {
        if (!this.F()) {
            return super.b();
        }
        String[] stringArray = this.E().split("\n");
        if (stringArray.length == 0) {
            return super.b();
        }
        double d3 = -1.0;
        String[] stringArray2 = stringArray;
        int n = stringArray2.length;
        int n6 = 0;
        while (n6 < n) {
            String string = stringArray2[n6];
            d3 += this.r().a(string);
            ++n6;
        }
        return 130.0 + (double)stringArray.length;
    }

    @Override
    public String D() {
        return this.field_0;
    }

    @Override
    public String E() {
        return this.field_4;
    }

    @Override
    public void a(String string) {
        this.field_4 = string;
    }

    public double V() {
        return this.field_5;
    }

    public void e(double d3) {
        this.field_5 = d3;
    }

    public int G() {
        return this.field_3;
    }

    public void a(int n) {
        this.field_3 = n;
    }

    public boolean F() {
        return this.field_6;
    }

    public void d(boolean bl) {
        this.field_6 = bl;
    }

    public void b(int n) {
        this.field_2 = n;
    }

    public void d(Class945 class945) {
        this.field_7 = class945;
    }

    @Override
    public Class945 l() {
        return super.T();
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.T();
    }
}

