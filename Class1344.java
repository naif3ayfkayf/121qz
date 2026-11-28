/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1212;
import manthe.Class1217;
import manthe.Class1297;
import manthe.Class1300;
import manthe.Class1328;
import manthe.Class1372;
import manthe.Class1379;

public class Class1344
extends Class1297 {
    private Class1372 field_0 = new Class1372("PUBLIC PROFILES");
    private Class1379 field_1 = new Class1379("Type Profile Name / UUID");
    private Class1328 field_2 = new Class1328();

    public Class1344(Class1300 class1300) {
        this.field_1.a(new Class1212(this, class1300));
        this.a(this.field_1, this.field_0, this.field_2);
    }

    @Override
    public void a() {
        this.field_0.c(this.d());
        this.field_0.a(this.c());
        this.field_1.c(this.d());
        this.field_1.a(this.c() + this.field_0.f());
        this.field_1.b(this.e() - 50.0);
        this.field_2.c(this.d() + this.field_1.e());
        this.field_2.a(this.c() + this.field_0.f());
        this.field_2.b(50.0);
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

    static Class1379 method_0(Class1344 class1344) {
        return class1344.field_1;
    }
}

