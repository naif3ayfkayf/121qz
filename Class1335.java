/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1316;
import manthe.Class148;
import manthe.Class970;

public abstract class Class1335
extends Class1316 {
    @Override
    public void b(double d3) {
        super.b(d3 - 10.0);
    }

    @Override
    public void c(double d3) {
        super.c(d3 + 5.0);
    }

    @Override
    public void f(boolean bl) {
        Class970.a(this.d() - 5.0, this.c(), this.e() + 10.0, bl ? this.K + 2.0 : this.f() + 2.0, this.I());
    }

    @Override
    public Class148 q() {
        if (this.H) {
            return new Class148(this.d() - 5.0, this.c(), this.e() + 10.0, this.L());
        }
        return new Class148(this.d() - 5.0, this.c(), this.e() + 10.0, this.f());
    }

    @Override
    public void Z() {
        this.F = new Class148(this.F.a() + 5.0, this.F.b(), this.F.d(), this.F.c());
        super.Z();
    }
}

