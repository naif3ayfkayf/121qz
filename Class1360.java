/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1217;
import manthe.Class1297;
import manthe.Class1319;
import manthe.Class859;
import manthe.Class914;
import manthe.Class968;
import manthe.Class970;

public class Class1360
extends Class1297 {
    private Color field_0;
    private String field_1;
    private int field_2;
    private int field_3 = 5;
    private boolean field_4;
    private boolean field_5 = true;
    private Class1319 field_6 = new Class1319("newclose");
    private Class914 field_7;

    public Class1319 m() {
        return this.field_6;
    }

    public Class1360(Color color, String string, int n) {
        this.field_0 = color;
        this.field_1 = string;
        this.field_2 = n;
        this.a(this.field_6);
    }

    public Class1360(Color color, String string) {
        this(color, string, -1);
    }

    @Override
    public void a() {
        Class859 class859 = this.e(0.9);
        double d3 = class859.a(this.field_1);
        Color color = this.n() ? (this.field_4 ? Class1360.b.field_18 : Class1360.b.field_19) : (this.field_4 ? Class1360.b.field_19 : Class1360.b.field_20);
        Class970.a(this.d() + 5.0, this.c() + 1.0, this.e() - 10.0, this.f() - 2.0, Class1360.b.field_15);
        if (this.field_4) {
            Class970.a(this.d() + 5.0 + 0.5, this.c() + 1.5, this.e() - 10.0 - 1.0, this.f() - 3.0, Class1360.b.field_14);
        }
        if (this.n()) {
            Class970.b((double)((float)(this.d() + 10.0)), (double)((float)(this.c() + this.f() / 2.0 - (double)(this.field_3 / 2))), (double)this.field_3, 0.5, this.field_0);
        } else {
            Class970.a((float)(this.d() + 10.0), (float)(this.c() + this.f() / 2.0 - (double)(this.field_3 / 2)), (float)this.field_3, 1.0f, 0.5f, Class1360.b.field_9);
        }
        class859.a(this.field_1, this.d() + 15.0 + 8.0, this.c() + this.f() / 2.0 - 65.0, color);
        this.field_6.c(this.d() + this.e() - 10.0 - 8.0);
        this.field_6.a(this.c());
        this.field_6.d(this.f());
        if (this.field_2 > 0) {
            double d4 = class859.b("" + this.field_2) + 5.0;
            Class970.c(this.d() + this.e() - 25.0 - d4, this.c() + 1.0, d4 + 5.0, this.f() - 2.0, Class1360.b.field_16);
            class859.a("" + this.field_2, this.d() + this.e() - 22.5 - d4, this.c() + this.f() / 2.0 - 65.0, Class1360.b.field_19);
        }
    }

    public Class1360 a(Class968 class968) {
        this.field_6.c(class968);
        return this;
    }

    public void f(boolean bl) {
        this.field_5 = bl;
    }

    public Class1360 a(Class914 class914) {
        this.field_7 = class914;
        return this;
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
        if (this.field_4 && !this.x()) {
            this.field_4 = false;
        }
    }

    @Override
    public void a(Class1217 class1217) {
        boolean bl = this.field_5 = !this.field_5;
        if (this.field_7 != null) {
            this.field_7.F();
        }
    }

    @Override
    public void i() {
        this.field_4 = true;
    }

    public boolean n() {
        return this.field_7 != null ? this.field_7.G() : this.field_5;
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 17.5;
    }

    public void b(String string) {
        this.field_1 = string;
    }

    public boolean l() {
        return this.field_4;
    }
}

