/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1217;
import manthe.Class1239;
import manthe.Class1289;
import manthe.Class1297;
import manthe.Class1323;
import manthe.Class1379;
import manthe.Class860;

public class Class1352
extends Class1297 {
    private Class1379 field_0 = new Class1379("Search Item Name");
    private Class1323 field_1;

    public Class1352(Class1289 class1289) {
        this.field_1 = new Class1323("Save & Exit", Class1352.b.field_0);
        this.field_0.a(new Class860(this, class1289));
        this.field_1.c(new Class1239(this, class1289));
        this.a(this.field_0, this.field_1);
    }

    @Override
    public void a() {
        double d3 = 27.5;
        this.field_0.c(this.d());
        this.field_0.a(this.c() + 20.0 - 5.0 - 2.5);
        this.field_0.b(d3 * 6.0 + 5.0);
        this.field_1.b(d3 * 2.0);
        this.field_1.d(15.0);
        this.field_1.c(this.d() + this.field_0.e() + d3);
        this.field_1.a(this.c() + 20.0 - 5.0);
    }

    @Override
    public void k() {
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
        return 220.0;
    }

    @Override
    public double h() {
        return 40.0;
    }

    static Class1379 method_0(Class1352 class1352) {
        return class1352.field_0;
    }
}

