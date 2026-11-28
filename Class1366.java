/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1217;
import manthe.Class1289;
import manthe.Class1297;
import manthe.Class424;
import manthe.Class859;
import manthe.Class970;

public class Class1366
extends Class1297 {
    private Class1289 field_0;

    public Class1366(Class1289 class1289) {
        this.field_0 = class1289;
    }

    @Override
    public void a() {
        Class859 class859 = this.e(0.8);
        double d3 = 55.0;
        double d4 = (this.e() - 130.0) / 2.0;
        Class424 class424 = this.field_0.m().n().get(this.field_0.ak()).a();
        Class970.a(this.d() + d4 - 0.5, this.c() + 20.0 - 5.0, 131.0, 131.0, Class1366.b.field_16);
        Class970.a(this.d() + d4, this.c() + 20.0 - 5.0 + 0.5, 130.0, 130.0, Class1366.b.field_13);
        if (class424 != null && class424.d()) {
            Class970.a(class424, 2.0, this.d() + 65.0 - 10.0, this.c() + 65.0);
        }
        String string = "SLOT " + (this.field_0.ak() + 1);
        class859.b(string, this.d() + 5.0 + 65.0, this.c() + 20.0 + 130.0 + class859.a(string), Class1366.b.field_19);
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
        return 55.0;
    }

    @Override
    public double h() {
        return 200.0;
    }
}

