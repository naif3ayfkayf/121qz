/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1072;
import manthe.Class1116;
import manthe.Class130;
import manthe.Class136;
import manthe.Class184;
import manthe.Class865;
import manthe.Class917;
import manthe.Class969;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class Class1117
extends Class1116 {
    private final boolean field_0 = false;
    private int field_1 = 0;
    private long field_2 = 0L;

    public Class1117(double d3, double d4, String string, String string2, String string3) {
        super(d3, d4, string, string2, string3);
        this.X = false;
        if (string3 != null && !string3.isEmpty()) {
            this.v().clear();
            this.S = true;
            this.M = new Class1072(string3, Class865.field_1, 0.75, false);
            this.M.b(this.r().a(string3) * 0.75);
            this.F = new Class1117(d3, d4, string, string2, null);
            this.a(new Class130(0.0, 0.0, 2, 1, new Class969(0, 0, 0, 0)));
            this.b(this.M);
            this.b(this.F);
        }
    }

    @Override
    public void c(boolean bl) {
        super.c(bl);
        if (this.S) {
            this.M.b(this.r().a(this.W) + 2.0);
        }
        if (this.e() && !this.S) {
            GL11.glEnable(3042);
            GL11.glDisable(2884);
            GL11.glDisable(3553);
            Class917.a(this.y() ? this.f().darker().darker().darker() : this.n(), this.A(), this, 4);
            float f10 = 0.0f;
            float f11 = this.W();
            Class136 class136 = (Class136)this.p();
            double d3 = this.A() + this.t() + 0.1;
            double d4 = this.k() + this.b() - this.A();
            double d5 = this.t() + this.A();
            double d6 = this.k() + this.b() - this.A();
            double d7 = this.t() + this.A();
            double d8 = this.k() + this.A();
            double d10 = this.A() + this.t() + 0.1;
            double d11 = this.k() + this.A();
            while (f10 < f11) {
                Color color = Color.WHITE;
                if (this.field_1 == 0) {
                    color = new Color(Color.HSBtoRGB(f10 / f11, class136.v(), class136.r()));
                } else if (this.field_1 == 1) {
                    color = new Color(Color.HSBtoRGB(class136.w(), class136.v(), f10 / f11));
                } else if (this.field_1 == 2) {
                    color = new Color(Color.HSBtoRGB(class136.w(), f10 / f11, class136.r()));
                }
                Class917.a(color, d3 + (double)f10, d4, d5 + (double)f10, d6, d7 + (double)f10, d8, d10 + (double)f10, d11);
                f10 = (float)((double)f10 + 0.1);
            }
            GL11.glEnable(3042);
            double d12 = -2.5;
            double d13 = -1.0;
            if (this.G() <= 1.0) {
                d13 = -d12 - 1.0;
                d12 = 0.0;
            } else if (this.G() >= 1.0 && this.G() <= 3.0) {
                d13 = -d12 - 1.5;
                d12 = -0.5;
            } else if (this.G() >= 3.0 && this.G() <= 5.0) {
                d13 = -d12 - 2.0;
                d12 = -1.0;
            } else if (this.G() >= 5.0 && this.G() <= 7.0) {
                d13 = -d12 - 2.5;
                d12 = -1.5;
            }
            Class917.a(this.f().darker().darker().darker(), this.t() + this.G() + this.A() + d12, this.k() + this.A() + this.z(), this.t() + this.G() + this.A() + d13, this.k() + this.A() + this.z(), this.t() + this.G() + this.A() + d13, this.k() + this.A(), this.t() + this.G() + this.A() + d12, this.k() + this.A());
            GL11.glEnable(3553);
            GL11.glEnable(2884);
            GL11.glDisable(3042);
        }
    }

    public float W() {
        return (float)(this.q() - this.A() * 2.0);
    }

    public Class184 X() {
        return new Class184(Color.HSBtoRGB(this.B().floatValue() / (float)this.I, ((Class136)this.p()).v(), ((Class136)this.p()).r()));
    }

    public boolean V() {
        if (this.S) {
            return ((Class1117)this.F).V();
        }
        return ((Class136)this.p()).J();
    }

    public void f(boolean bl) {
        ((Class136)this.p()).d(bl);
    }

    @Override
    public boolean a(int n, int n6, int n10) {
        if (!this.S && this.g()) {
            if (Keyboard.isKeyDown(42)) {
                if (this.field_1++ > 1) {
                    this.field_1 = 0;
                }
                this.f(this.B());
                return true;
            }
            if (System.currentTimeMillis() - this.field_2 < 300L) {
                this.f(!this.V());
            }
            this.field_2 = System.currentTimeMillis();
        }
        return super.a(n, n6, n10);
    }

    @Override
    public Double B() {
        if (this.field_1 == 0) {
            return ((Class136)this.p()).u().a();
        }
        if (this.field_1 == 1) {
            return ((Class136)this.p()).z().a();
        }
        if (this.field_1 == 2) {
            return ((Class136)this.p()).I().a();
        }
        return super.B();
    }

    @Override
    public void f(double d3) {
        if (this.field_1 == 0) {
            ((Class136)this.p()).u().b(d3);
        } else if (this.field_1 == 1) {
            ((Class136)this.p()).z().b(d3);
        } else if (this.field_1 == 2) {
            ((Class136)this.p()).I().b(d3);
        }
        super.f(d3);
    }

    public int H() {
        return this.field_1;
    }
}

