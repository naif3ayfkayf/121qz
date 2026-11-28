/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1293;
import manthe.Class1418;
import manthe.Class1452;
import manthe.Class725;
import manthe.Class859;
import manthe.Class907;
import manthe.Class927;
import manthe.Class936;
import manthe.Class970;

public class Class1279
extends Class1293 {
    private final Class936 field_0;
    private Class1452 field_1;
    private boolean field_2;
    private Color field_3 = new Color(255, 255, 255, 100);

    public Class1279(Class1452 class1452) {
        this.field_1 = class1452;
        this.c(new Class907(this));
        this.field_0 = new Class927(this, class1452, null);
    }

    @Override
    public void a() {
        Color color;
        float f10;
        String string = this.field_1.a();
        Class859 class859 = this.e(0.9);
        double d3 = class859.a(string);
        double d4 = class859.b(string);
        Color color2 = Class1418.a();
        Color color3 = this.field_2 ? Class1279.b.field_8 : (this.field_1.j() ? color2 : Class1279.b.field_20);
        this.getClass();
        float f11 = 4.0f;
        float f12 = f10 = this.e() != 10.0 ? (float)this.e() - 6.0f : f11;
        if (this.field_0.c()) {
            this.b(10.0);
            this.a("Click to remove bind");
        } else {
            this.a("Click to bind");
        }
        if (this.x() || this.field_0.c()) {
            Color color4 = new Color(255, 255, 255, this.field_1.j() ? 51 : 17);
            Class970.a(this.d(), this.c(), this.e(), this.f(), color4);
            Class725.a(this.field_1.j() ? color2 : Class1279.b.field_19, (float)this.d() + f10 / 2.0f, (float)this.c() + f11 / 2.0f, this.field_0.c() ? "newclose" : "newedit", f11 * 1.5f, f11 * 1.5f, false);
            return;
        }
        if (string == null || string.length() < 1) {
            Color color5 = new Color(255, 255, 255, this.field_1.j() ? 51 : 17);
            Class970.a(this.d(), this.c(), this.e(), this.f(), this.field_2 ? Class1279.b.field_7 : color5);
            Class725.a(this.field_2 ? Class1279.b.field_6 : (this.field_1.j() ? color2 : Class1279.b.field_20), (float)this.d() + f10 / 2.0f, (float)this.c() + f11 / 2.0f, "newbind", f11 * 1.5f, f11 * 1.5f, false);
            return;
        }
        Color color6 = this.field_2 ? Class1279.b.field_7 : (color = new Color(255, 255, 255, this.field_1.j() ? 51 : 17));
        if (string.length() == 1) {
            this.b(10.0);
            Class970.a(this.d(), this.c(), this.e(), this.f(), color);
        } else {
            this.b(d4 + 5.0);
            Class970.a(this.d(), this.c(), this.e(), this.f(), color);
        }
        class859.b(string, this.d() + this.e() / 2.0 + 0.25, this.c() + this.f() / 2.0 - d3 / 2.0, color3);
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
    }

    @Override
    public void i() {
    }

    @Override
    public double g() {
        return 10.0;
    }

    @Override
    public double h() {
        return 10.0;
    }

    public boolean N() {
        return this.field_0.c();
    }

    public Class936 O() {
        return this.field_0;
    }

    public void f(boolean bl) {
        this.field_2 = bl;
    }

    public boolean P() {
        return this.field_2;
    }

    static Class936 method_0(Class1279 class1279) {
        return class1279.field_0;
    }
}

