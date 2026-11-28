/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1217;
import manthe.Class1367;
import manthe.Class859;
import manthe.Class970;

public class Class1378
extends Class1367 {
    private int field_0;
    private int field_1;

    public Class1378(String string) {
        super(string);
    }

    @Override
    public void a() {
        this.method_0();
    }

    @Override
    public void k() {
        this.method_0();
    }

    private void method_0() {
        Class859 class859 = this.e(0.85);
        int n = this.field_0 - this.field_1;
        int n6 = Math.abs(n);
        boolean bl = n < 0;
        boolean bl2 = n > 0;
        String string = (bl2 ? "+" : (bl ? "-" : "")) + n6;
        double d3 = class859.b(string) + 5.0;
        if (d3 < 10.0) {
            d3 = 10.0;
        }
        Class970.a(this.d() + 5.0, this.c() + 5.0, d3, 10.0, Class1378.b.field_16);
        double d4 = this.c() + 5.0 + 2.0;
        class859.b(string, this.d() + 5.0 + d3 / 2.0, d4, bl2 ? Class1378.b.field_0 : (bl ? Class1378.b.field_2 : Class1378.b.field_19));
        class859.a(this.n(), this.d() + 10.0 + d3, d4, Class1378.b.field_19);
        String string2 = this.field_0 > 9 ? "" + this.field_0 : "0" + this.field_0;
        String string3 = this.field_1 > 9 ? "" + this.field_1 : "0" + this.field_1;
        double d5 = class859.b(string2);
        double d6 = class859.b(string2);
        double d7 = class859.b("/");
        double d8 = this.d() + this.e() - 5.0 - d6;
        class859.a(string3, d8, d4, Class1378.b.field_20);
        class859.a("/", d8 - 5.0 - d7, d4, Class1378.b.field_20);
        class859.a(string2, d8 - 10.0 - d7 - d5, d4, Class1378.b.field_19);
        double d10 = this.c() + 22.5;
        double d11 = 6.0;
        Class970.c(this.d() + 5.0, d10 - 0.5, this.e() - 10.0, 1.0, Class1378.b.field_16);
        int n10 = this.field_0 + this.field_1;
        if (n10 == 0) {
            Class970.a("greenglowsquare", this.d() + this.e() / 2.0, d10, 20.0, 20.0, Color.WHITE);
            return;
        }
        double d12 = (double)n6 / (double)n10;
        double d13 = this.e() / 2.0 - 5.0 - d11;
        double d14 = this.field_0 >= this.field_1 ? this.d() + 5.0 + d13 - d13 * d12 : this.d() + 5.0 + d13 + d11 * 2.0 + d13 * d12;
        if (this.field_0 >= this.field_1) {
            Class970.c(d14, d10 - 0.5, this.d() + this.e() / 2.0 - d14, 1.0, Class1378.b.field_0);
        } else {
            Class970.c(this.d() + this.e() / 2.0, d10 - 0.5, d14 - this.d() - this.e() / 2.0, 1.0, Class1378.b.field_2);
        }
        Class970.a(this.field_0 >= this.field_1 ? "greenglowsquare" : "redglowsquare", this.d() + this.e() / 2.0, d10, 20.0, 20.0, Color.WHITE);
        Class970.a(this.field_0 >= this.field_1 ? "greenglowsquare" : "redglowsquare", d14, d10, 20.0, 20.0, Color.WHITE);
    }

    public void b(int n) {
        this.field_1 = n;
    }

    public void a(int n) {
        this.field_0 = n;
    }

    @Override
    public void j() {
    }

    @Override
    public void a(Class1217 class1217) {
    }

    @Override
    public void i() {
    }

    @Override
    public double g() {
        return 20.0;
    }

    @Override
    public double h() {
        return 30.0;
    }
}

