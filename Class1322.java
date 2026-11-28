/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1293;
import manthe.Class471;
import manthe.Class970;

public class Class1322
extends Class1293 {
    private Class471 field_0;
    protected boolean field_1;

    public Class1322() {
        this.field_0 = new Class471(0.15, Class1322.b.field_16, Class1322.b.field_20);
    }

    @Override
    public void a() {
        Class970.a(this.d() + 5.0, this.c() + 2.5, this.e() - 10.0, this.f() - 5.0, this.field_0.q());
        Class970.a(this.d() + 5.0 + 0.5, this.c() + 2.5 + 0.5, this.e() - 10.0 - 1.0, this.f() - 1.0 - 5.0, Class1322.b.field_14);
        Class970.a("newadd", this.d() + this.e() / 2.0, this.c() + this.f() / 2.0, 6.0, 6.0, Class1322.b.field_0);
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
        if (this.field_1 && !this.x()) {
            this.field_1 = false;
            this.field_0.c();
        }
    }

    @Override
    public void i() {
        if (!this.field_1) {
            this.field_0.c();
        }
        this.field_1 = true;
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

