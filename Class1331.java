/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1293;
import manthe.Class424;
import manthe.Class455;
import manthe.Class970;

public class Class1331
extends Class1293 {
    private double field_0 = 27.5;
    private Color field_1;
    private Color field_2;
    private int field_3;
    private Class424 field_4;
    private boolean field_5;

    public Class1331(Color color, Color color2, int n) {
        this.field_1 = color;
        this.field_2 = color2;
        this.a(n);
    }

    public Class1331(Color color, Color color2, Class424 class424) {
        this.field_1 = color;
        this.field_2 = color2;
        if (class424 != null && class424.d()) {
            this.field_4 = class424;
            this.field_3 = class424.k().h();
            this.a(class424.j());
        }
    }

    @Override
    public void a() {
        double d3 = this.f() / 2.0;
        if (this.field_5) {
            Class970.a(this.d() + 1.0, this.c() + 1.0, this.field_0 - 1.0, this.field_0 - 1.0, Class1331.b.field_17, 2.0f, 1.0f, 2.0f);
        }
        Class970.a(this.d() + 1.0, this.c() + 1.0, this.field_0 - 2.0, this.field_0 - 2.0, this.x() ? this.field_2 : this.field_1);
        if (this.field_4 != null && this.field_4.d()) {
            double d4 = 1.0;
            double d5 = 8.0 * d4;
            Class970.a(this.field_4, d4, this.d() + d3 - d5, this.c() + d3 - d5);
        }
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
        return this.field_0;
    }

    @Override
    public double h() {
        return this.field_0;
    }

    public void a(int n) {
        this.field_3 = n;
        Class455 class455 = Class455.a(n);
        if (class455.d()) {
            this.field_4 = Class424.a(class455);
            this.a(this.field_4.j());
        }
    }

    public void a(Class424 class424) {
        this.field_4 = class424;
        if (class424 != null && class424.d()) {
            this.a(class424.j());
        }
    }

    public void f(boolean bl) {
        this.field_5 = bl;
    }
}

