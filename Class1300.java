/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1288;
import manthe.Class1297;
import manthe.Class1315;
import manthe.Class1316;
import manthe.Class1344;
import manthe.Class1345;
import manthe.Class1516;
import manthe.Class970;

public class Class1300
extends Class1316 {
    private Class1344 field_0 = new Class1344(this);
    private Class1288 field_1 = new Class1288();
    private Class1315 field_2 = new Class1315(this);
    private String field_3 = "";

    public Class1300() {
        this.c(200.0);
        this.a(200.0);
        this.W().e(false);
        this.W().a(false);
        this.W().c(false);
        this.W().d(false);
        this.a(new Class1345(this, this, "newprofiles", "Profiles", 0.7));
        Class1516.T().add(this.field_1);
        Class1516.T().add(this.field_2);
        this.a((Class1297)this.field_0, new Object[0]);
        this.a(false);
        this.j(false);
        this.m(true);
    }

    @Override
    public void V() {
    }

    @Override
    public void C() {
        super.C();
        this.field_1.d(200.0);
        this.field_1.g(200.0);
        this.field_1.a(this.d(), this.c() + this.Y().f());
        this.field_0.c(this.d() + this.field_1.e());
        this.field_0.a(this.c() + this.Y().f());
        this.field_0.b(220.0);
        this.field_2.d(200.0 - this.field_0.f());
        this.field_2.g(200.0 - this.field_0.f());
        this.field_2.a(this.d() + this.field_1.e() - 1.0, this.c() + this.Y().f() + this.field_0.f());
        Class970.c(this.d(), this.Y().c() + this.Y().f(), this.e(), 0.5, Class1300.b.field_16);
        Class970.c(this.d() + this.field_1.e(), this.Y().c() + this.Y().f() + 0.5, 0.5, this.f() - this.Y().f(), Class1300.b.field_16);
    }

    @Override
    public void K() {
    }

    @Override
    public void a(boolean bl) {
        super.a(bl);
        this.field_2.a(bl);
        this.field_1.a(bl);
        this.field_2.m();
    }

    @Override
    public void ac() {
        super.ac();
        this.field_1.ac();
        this.field_2.ac();
    }

    public void b(String string) {
        this.field_3 = string;
        this.field_2.n();
        this.field_2.h(0.0);
        this.field_2.m();
    }

    public String m() {
        return this.field_3;
    }

    @Override
    public String ad() {
        return "publicprofileshell";
    }

    @Override
    public double g() {
        return 330.0;
    }

    @Override
    public double f() {
        return this.Y().f() + 200.0;
    }
}

