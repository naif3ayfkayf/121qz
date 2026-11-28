/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1025;
import manthe.Class1067;
import manthe.Class130;
import manthe.Class1516;
import manthe.Class336;
import manthe.Class79;
import manthe.Class938;
import manthe.Class969;

public class Class1081
extends Class1025 {
    private final Class1516 field_0 = Class938.field_6.H().b(Class1516.class);

    public Class1081() {
        super("Edit", false);
        this.aj().a(new Class130(0.0, 0.0, 5000, 1, new Class969(0, 0, 0, 0)));
        Class1067 class1067 = new Class1067("Finish editing", false);
        class1067.c(120.0);
        class1067.b(30.0);
        class1067.a(new Class79(this));
        this.aj().b(class1067);
        this.k(true);
        this.n(true);
    }

    @Override
    public void c(boolean bl) {
        super.c(true);
    }

    @Override
    public void c() {
        super.c();
        this.f(false);
        this.a((double)Class336.p().g() - this.q());
        this.d(0.0);
        this.c(100.0);
        this.b(20.0);
        this.a(this.field_0.Z());
    }

    @Override
    public boolean ag() {
        return false;
    }

    static Class1516 method_0(Class1081 class1081) {
        return class1081.field_0;
    }
}

