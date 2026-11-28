/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1334;
import manthe.Class471;
import manthe.Class859;
import manthe.Class970;

public class Class1323
extends Class1334 {
    private Class471 field_0;

    public Class1323(String string, double d3, Color color) {
        super(string, 130.0);
        this.field_0 = new Class471(0.15, this.I(), color);
    }

    public Class1323(String string, Color color) {
        super(string);
        this.field_0 = new Class471(0.15, this.I(), color);
    }

    @Override
    public void a() {
        Class970.a(this.d(), this.c(), this.e(), this.f(), Class1323.b.field_16);
        Class970.a(this.d() + 0.5, this.c() + 0.5, this.e() - 1.0, this.f() - 1.0, this.D ? this.field_0.q() : this.I());
        Class859 class859 = this.e(this.E);
        double d3 = class859.a(this.F);
        double d4 = this.c() + this.f() / 2.0 - 65.0;
        class859.b(this.F.toUpperCase(), this.d() + this.e() / 2.0, d4, this.D ? Class1323.b.field_18 : Class1323.b.field_19);
    }

    @Override
    public double g() {
        return 0.0;
    }

    @Override
    public double h() {
        return 0.0;
    }

    @Override
    public void f(boolean bl) {
        if (this.D != bl) {
            this.field_0.c();
        }
        super.f(bl);
    }
}

