/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1293;
import manthe.Class859;

public class Class1334
extends Class1293 {
    protected String field_0;
    protected double field_1;
    protected boolean field_2;

    public Class1334(String string, double d3) {
        this.field_0 = string;
        this.field_1 = 130.0;
    }

    public Class1334(String string) {
        this(string, 0.9);
    }

    @Override
    public void a() {
        Class859 class859 = this.e(this.field_1);
        double d3 = class859.a(this.field_0);
        double d4 = this.c() + this.f() / 2.0 - 65.0;
        class859.a(this.field_0.toUpperCase(), this.d(), d4, this.field_2 ? Class1334.b.field_18 : Class1334.b.field_19);
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
        if (this.field_2 && !this.x()) {
            this.f(false);
        }
        if (this.e() < 0.0) {
            this.b(this.N());
        }
    }

    @Override
    public void i() {
        this.f(true);
    }

    @Override
    public double g() {
        return 0.0;
    }

    @Override
    public double h() {
        return 0.0;
    }

    public double N() {
        Class859 class859 = this.e(this.field_1);
        return class859.b(this.field_0);
    }

    public String O() {
        return this.field_0;
    }

    public void f(boolean bl) {
        this.field_2 = bl;
    }

    public void b(String string) {
        this.field_0 = string;
        this.b(this.N());
    }

    public void f(double d3) {
        this.field_1 = d3;
    }
}

