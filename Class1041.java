/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1025;
import manthe.Class130;
import manthe.Class148;
import manthe.Class171;
import manthe.Class193;
import manthe.Class282;
import manthe.Class336;
import manthe.Class66;
import manthe.Class86;
import manthe.Class865;
import manthe.Class917;
import manthe.Class938;
import manthe.Class943;
import manthe.Class964;
import manthe.Class969;
import org.lwjgl.opengl.GL11;

public class Class1041
extends Class1025
implements Class943,
Class66 {
    private final Class148 field_0;
    private double field_1;
    private double field_2;

    public Class1041(String string, double d3, double d4) {
        super(string, true);
        this.aj().a(new Class130(0.0, 0.0, 5000, 1, new Class969(0, 0, 0, 0)));
        this.g(false);
        this.aj().g(false);
        this.c(130.0);
        this.b(d4);
        this.Z().c(0.0);
        this.Z().b(0.0);
        this.f(false);
        this.m(true);
        this.field_0 = new Class171(this, 0.0, 0.0, 0.0, 0.0);
        this.a(null, new Class964(this));
    }

    @Override
    public void c(boolean bl) {
        if (!bl) {
            GL11.glPushMatrix();
            GL11.glEnable(3042);
            GL11.glDisable(3553);
            GL11.glBlendFunc(770, 771);
            Class86 class86 = Class917.b();
            Class148 class148 = this.field_0;
            boolean bl2 = class148.a(class86) || this.x();
            int n = bl2 ? Class938.field_6.t().field_27.s() : -1275068416;
            Class917.a(this.t() - 1.0, this.k() - 1.0, this.t(), this.k() + this.b() + 1.0, n);
            Class917.a(this.t() + this.q(), this.k() - 1.0, this.t() + this.q() + 1.0, this.k() + this.b() + 1.0, n);
            Class917.a(this.t(), this.k() - 1.0, this.t() + this.q(), this.k(), n);
            Class917.a(this.t(), this.k() + this.b(), this.t() + this.q(), this.k() + this.b() + 1.0, n);
            Class917.b(this.t(), this.k(), this.t() + this.q(), this.k() + this.b(), 0.7, 0.7, 0.7, 0.15);
            GL11.glEnable(3553);
            double d3 = this.t() + this.q() / 2.0 - this.r().b(this.H()) / 2.0;
            double d4 = this.k() + this.b() / 2.0 - this.r().a(this.H()) / 2.0;
            this.r().a(this.H(), d3, d4, bl2 ? Class938.field_6.t().field_27.s() : -1258291201);
            GL11.glDisable(3042);
            GL11.glPopMatrix();
        }
    }

    @Override
    public void a(double d3) {
        if (this.method_0(d3, this.k())) {
            super.a(Class193.a(d3, 1.0, (double)Class336.p().g() - this.q() - 1.0));
        }
    }

    @Override
    public void d(double d3) {
        if (this.method_0(this.t(), d3)) {
            super.d(Class193.a(d3, 1.0, (double)Class336.p().h() - this.b() - 1.0));
        }
    }

    @Override
    public boolean ai() {
        return this.e();
    }

    private boolean method_0(double d3, double d4) {
        boolean bl = true;
        Iterator<Class1025> iterator = Class938.field_6.F().d().iterator();
        while (iterator.hasNext()) {
            Class1041 class1041;
            Class1025 class1025 = iterator.next();
            if (!(class1025 instanceof Class1041) || class1025.equals(this) || !(class1041 = (Class1041)class1025).e()) continue;
            double d5 = class1041.method_1().a();
            double d6 = d5 + class1041.method_1().d();
            double d7 = class1041.method_1().b();
            double d8 = d7 + class1041.method_1().c();
            if (d3 > d6 || d3 + this.q() < d5 || d4 > d8 || d4 + this.b() < d7) continue;
            bl = false;
        }
        return bl;
    }

    public int am() {
        Class282 class282 = Class336.p();
        double d3 = this.t() + this.q() / 2.0;
        double d4 = this.k() + this.b() / 2.0;
        double d5 = (double)class282.g() * 0.3;
        double d6 = (double)class282.g() * 0.6;
        double d7 = (double)class282.h() * 0.3;
        double d8 = (double)class282.h() * 0.6;
        int n = d3 < d5 ? (d4 < d7 ? Class865.field_3 : (d4 > d8 ? Class865.field_4 : Class865.field_0)) : (d3 > d6 ? (d4 < d7 ? Class865.field_5 : (d4 > d8 ? Class865.field_6 : Class865.field_2)) : (d4 < d7 ? Class865.field_7 : (d4 > d8 ? Class865.field_8 : Class865.field_1)));
        return n;
    }

    public double an() {
        return this.field_1;
    }

    public double ao() {
        return this.field_2;
    }

    private Class148 method_1() {
        return this.field_0;
    }
}

