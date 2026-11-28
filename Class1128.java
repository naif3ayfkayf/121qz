/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1072;
import manthe.Class1116;
import manthe.Class865;
import manthe.Class917;
import org.lwjgl.opengl.GL11;

public class Class1128
extends Class1116 {
    private final Class1072 field_0;
    private final Class1072 field_1;
    private final Class1072 field_2;
    private int field_3;
    private int field_4;
    private int field_5;
    private boolean field_6;
    private Color field_7 = new Color(101, 194, 152);
    private Color field_8 = new Color(208, 32, 38);

    public Class1128() {
        super(100.0, 0.0, null, null, null);
        this.b(true);
        this.field_0 = new Class1072("", Class865.field_2, 0.6);
        this.field_1 = new Class1072("", Class865.field_1, 0.6);
        this.field_2 = new Class1072("", Class865.field_0, 0.6);
        this.b(0, 0);
    }

    @Override
    public void c(boolean bl) {
        if (this.e() && !this.S && this.X) {
            boolean bl2 = GL11.glIsEnabled(3042);
            if (!bl2) {
                GL11.glEnable(3042);
            }
            GL11.glBlendFunc(770, 771);
            GL11.glDisable(3553);
            if (this.f() != null) {
                Class917.a(this.f(), this.t() - 2.0, this.k() + this.b(), this.t() + this.q() + 2.0, this.k() + this.b(), this.t() + this.q() + 2.0, this.k(), this.t() - 2.0, this.k());
            }
            double d3 = 7.0;
            double d4 = 2.0;
            Class917.a(e, this.t() + 0.5, this.k() + this.z() + this.A() + this.A() - d4 - 0.5, this.t() + this.q() - 0.25, this.k() + this.z() + this.A() + this.A() - d4 - 0.5, this.t() + this.q() - 0.25, this.k() + d3 + 0.5, this.t() + 0.5, this.k() + d3 + 0.5);
            Class917.a(this.field_6 ? this.field_7 : this.field_8, this.t() + this.A(), this.k() + this.A() + this.z() - d4, this.t() + this.q() - this.A(), this.k() + this.A() + this.z() - d4, this.t() + this.q() - this.A(), this.k() + this.A() + d3, this.t() + this.A(), this.k() + this.A() + d3);
            Class917.a(this.field_6 ? this.field_8 : this.field_7, this.t() + this.A(), this.k() + this.A() + this.z() - d4, this.t() + this.G() - this.A(), this.k() + this.A() + this.z() - d4, this.t() + this.G() - this.A(), this.k() + this.A() + d3, this.t() + this.A(), this.k() + this.A() + d3);
            if (this.X() != 0) {
                Class917.a((this.field_6 ? this.field_8 : this.field_7).darker().darker().darker(), this.t() + this.G() + this.A() - 2.25, this.k() + this.A() + this.z() - d4, this.t() + this.G() + this.A() - 1.5, this.k() + this.A() + this.z() - d4, this.t() + this.G() + this.A() - 1.5, this.k() + this.A() + d3, this.t() + this.G() + this.A() - 2.25, this.k() + this.A() + d3);
            }
            double d5 = this.q() / 2.0 + 1.0;
            Class917.a(c, this.t() + d5 + this.A() - 0.5 - 2.0, this.k() + this.A() + this.z() - d4 + 1.5, this.t() + d5 + this.A() + 0.5 - 2.0, this.k() + this.A() + this.z() - d4 + 1.5, this.t() + d5 + this.A() + 0.5 - 2.0, this.k() + this.A() + d3 - 1.5, this.t() + d5 + this.A() - 0.5 - 2.0, this.k() + this.A() + d3 - 1.5);
            GL11.glEnable(3553);
            this.field_0.c(10.0);
            this.field_0.b(10.0);
            this.field_0.a(this.t() + d5 - 16.0);
            this.field_0.d(this.k() - 1.0);
            this.field_0.c(false);
            this.field_1.c(10.0);
            this.field_1.b(10.0);
            this.field_1.a(this.t() - 3.0);
            this.field_1.d(this.k() - 1.0);
            this.field_1.c(false);
            if (this.H() > this.Z()) {
                this.field_1.b(this.field_6 ? this.field_8 : this.field_7);
            } else if (this.Z() > this.H()) {
                this.field_1.b(this.field_6 ? this.field_7 : this.field_8);
            } else {
                this.field_1.b(Color.WHITE);
            }
            this.field_2.c(10.0);
            this.field_2.b(10.0);
            this.field_2.a(this.t() + d5 + 3.0);
            this.field_2.d(this.k() - 1.0);
            this.field_2.c(false);
            if (!bl2) {
                GL11.glDisable(3042);
            }
        }
    }

    public void b(int n, int n6) {
        double d3;
        this.field_3 = n;
        this.field_0.a(this.field_3 + "");
        this.field_4 = n6;
        this.field_2.a(this.field_4 + "");
        this.field_5 = this.field_6 ? this.field_4 - this.field_3 : this.field_3 - this.field_4;
        this.field_1.a(this.field_5 + "");
        if (this.field_5 > 0) {
            this.field_1.a("+" + this.field_5);
        }
        if ((d3 = (double)(this.field_3 + this.field_4)) == 0.0) {
            this.f(50.0);
            return;
        }
        double d4 = (double)(d3 > 0.0 ? n : n6) / d3;
        this.f(100.0 * d4);
    }

    public int H() {
        return this.field_3;
    }

    public int Z() {
        return this.field_4;
    }

    public int X() {
        return this.field_5;
    }

    public Color V() {
        return this.field_7;
    }

    public void e(Color color) {
        this.field_7 = color;
    }

    public Color W() {
        return this.field_8;
    }

    public void d(Color color) {
        this.field_8 = color;
    }

    public boolean Y() {
        return this.field_6;
    }

    public void f(boolean bl) {
        this.field_6 = bl;
    }
}

