/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1217;
import manthe.Class1287;
import manthe.Class1297;
import manthe.Class725;
import manthe.Class859;

public class Class1391
extends Class1297 {
    private Class1287 field_0;

    public Class1391(Class1287 class1287) {
        this.field_0 = class1287;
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
        Class859 class859 = this.e(0.9);
        double d3 = class859.a("Aim");
        double d4 = this.c() + this.f() / 2.0 - 65.0;
        double d5 = this.c() + this.f() / 2.0 - 3.0;
        Class725.a(Class1391.b.field_19, (float)this.d() + 5.0f, (float)d5, "newaim", 6.0f, 6.0f, false);
        class859.a(this.field_0.ao(), this.d() + 8.0 + 10.0, d4, Class1391.b.field_19);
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
        return 110.0;
    }

    @Override
    public double h() {
        return 20.0;
    }
}

