/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1217;
import manthe.Class1297;
import manthe.Class1307;
import manthe.Class1385;
import manthe.Class168;

public class Class1346
extends Class1297 {
    private Class1307 field_0 = new Class1307("newpublicprofiles");
    private Class1385 field_1 = new Class1385("Type name");

    public Class1346() {
        this.field_0.c(new Class168(this));
        this.field_0.a("Browse public profiles");
        this.a(this.field_1, this.field_0);
    }

    @Override
    public void a() {
        double d3 = (this.e() - 10.0) / 5.0;
        double d4 = this.e() - d3 - 7.5;
        this.field_1.c(this.d());
        this.field_1.a(this.c());
        this.field_1.b(d4);
        this.field_1.d(this.f());
        this.field_0.a(this.c() + 2.5);
        this.field_0.c(this.d() + d3 * 4.0 + 2.5);
        this.field_0.b(d3 + 2.5);
        this.field_0.d(this.f() - 5.0);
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
        return 110.0;
    }

    @Override
    public double h() {
        return 20.0;
    }
}

