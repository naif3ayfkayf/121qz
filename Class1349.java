/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1217;
import manthe.Class1279;
import manthe.Class1297;
import manthe.Class1452;
import manthe.Class859;

public class Class1349
extends Class1297 {
    private String field_0;
    private Class1279 field_1;

    public Class1349(String string, Class1452 class1452) {
        this.field_0 = string;
        this.field_1 = new Class1279(class1452);
        this.a(this.field_1);
    }

    @Override
    public void a() {
        Class859 class859 = this.e(0.9);
        double d3 = class859.a(this.field_0);
        class859.a(this.field_0, this.d() + 5.0, this.c() + this.f() / 2.0 - 65.0, Class1349.b.field_19);
        this.field_1.c(this.d() + this.e() - 5.0 - this.field_1.e());
        this.field_1.a(this.c() + 5.0);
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

