/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1014;
import manthe.Class1072;
import manthe.Class1093;
import manthe.Class1247;
import manthe.Class130;
import manthe.Class238;
import manthe.Class865;
import manthe.Class917;
import manthe.Class926;
import manthe.Class94;
import manthe.Class969;
import org.lwjgl.opengl.GL11;

public class Class1067
extends Class1014
implements Class238,
Class1093 {
    private final Class1072 field_0 = new Class1072("", Class865.field_1, 1.0);
    private boolean field_1;
    private double field_2 = 0.0;
    private Class1247 field_3;

    public Class1067(String string, boolean bl) {
        this.field_1 = bl;
        this.a(new Class130(0.0, 0.0, 1, 1, new Class969(0, 0, 0, 0)));
        this.a(null, new Class926(this));
        this.field_0.a(string);
        this.b(this.field_0);
        this.field_0.j(false);
    }

    public Class1067(boolean bl) {
        this.field_1 = bl;
        this.a(new Class130(0.0, 0.0, 1, 1, new Class969(0, 0, 0, 0)));
        this.a(null, new Class94(this));
    }

    @Override
    public void c(double d3) {
        super.c(d3);
        this.field_0.c(this.q());
    }

    @Override
    public void b(double d3) {
        super.b(d3);
        this.field_0.b(this.b());
    }

    @Override
    public void c(boolean bl) {
        if (this.e()) {
            boolean bl2 = GL11.glIsEnabled(3042);
            if (!bl2) {
                GL11.glEnable(3042);
            }
            GL11.glDisable(3553);
            GL11.glBlendFunc(770, 771);
            if (this.field_1) {
                Class917.a(this.n(), this);
            }
            if (this.field_2 > 0.0) {
                Class917.a(this.P() != null ? this.P() : this.n(), this.field_2, this, 4);
            }
            if (this.g()) {
                Class917.a(new Color(0, 0, 0, 100), this.t() + this.field_2, this.k() + this.b() - this.field_2, this.t() + this.q() - this.field_2, this.k() + this.b() - this.field_2, this.t() + this.q() - this.field_2, this.k() + this.field_2, this.t() + this.field_2, this.k() + this.field_2);
            }
            if (this.d()) {
                Class917.a(new Color(0, 0, 0, 200), this.t() + this.field_2, this.k() + this.b() - this.field_2, this.t() + this.q() - this.field_2, this.k() + this.b() - this.field_2, this.t() + this.q() - this.field_2, this.k() + this.field_2, this.t() + this.field_2, this.k() + this.field_2);
            }
            GL11.glEnable(3553);
            if (!bl2) {
                GL11.glDisable(3042);
            }
        }
        super.c(bl);
    }

    @Override
    public Class1247 a() {
        return this.field_3;
    }

    @Override
    public void a(Class1247 class1247) {
        this.field_3 = class1247;
    }

    @Override
    public double A() {
        return this.field_2;
    }

    @Override
    public void e(double d3) {
        this.field_2 = d3;
    }

    public Class1072 z() {
        return this.field_0;
    }

    public boolean y() {
        return this.field_1;
    }

    public void e(boolean bl) {
        this.field_1 = bl;
    }

    static Class1247 method_0(Class1067 class1067) {
        return class1067.field_3;
    }
}

