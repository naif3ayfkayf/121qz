/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1306;
import manthe.Class1342;
import manthe.Class970;

public class Class1379
extends Class1342 {
    protected Class1306 field_0 = new Class1306("newsearch");

    public Class1379(String string) {
        super(string);
        this.I.a(false);
        this.a(this.field_0);
    }

    @Override
    public void a() {
        this.field_0.c(this.d() + this.n() - 10.0 - 8.0);
        this.field_0.a(this.c());
        this.field_0.d(this.f());
        this.field_0.b(8.0);
        Class970.a(this.d() + 5.0, this.c() + 2.5, this.n() - 10.0, this.f() - 5.0, this.K.q());
        Class970.a(this.d() + 5.0 + 0.5, this.c() + 2.5 + 0.5, this.n() - 10.0 - 1.0, this.f() - 5.0 - 1.0, Class1379.b.field_15);
        this.K();
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 20.0;
    }

    @Override
    public double l() {
        return this.n() - 35.0;
    }

    @Override
    public void Q() {
    }
}

