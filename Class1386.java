/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1217;
import manthe.Class1248;
import manthe.Class1297;
import manthe.Class1307;
import manthe.Class133;
import manthe.Class1447;
import manthe.Class151;
import manthe.Class206;
import manthe.Class915;

public class Class1386
extends Class1297 {
    private Class151 field_0;
    private Class1307 field_1 = new Class1307("newplayers");
    private Class1307 field_2 = new Class1307("newmobs");
    private Class1307 field_3 = new Class1307("newpeaceful");
    private Class1307 field_4 = new Class1307("newneutral");

    public Class1386(Class151 class151) {
        this.field_0 = class151;
        this.field_1.c(new Class1248(this, class151));
        this.field_1.i(true);
        this.field_1.a("Target players");
        this.field_2.c(new Class206(this, class151));
        this.field_2.i(true);
        this.field_2.a("Target mobs");
        this.field_3.c(new Class1447(this, class151));
        this.field_3.i(true);
        this.field_3.a("Target peaceful");
        this.field_4.c(new Class915(this, class151));
        this.field_4.i(true);
        this.field_4.a("Target neutral");
        this.a(this.field_1, this.field_2, this.field_3, this.field_4);
    }

    @Override
    public void a() {
        double d3 = (this.e() - 10.0 - 6.0) / 4.0;
        double d4 = this.d() + 5.0;
        this.method_0(this.field_1, this.field_0.r().e(), d3, d4);
        this.method_0(this.field_2, this.field_0.r().i(), d3, d4 += d3 + 2.0);
        this.method_0(this.field_3, this.field_0.r().b(), d3, d4 += d3 + 2.0);
        this.method_0(this.field_4, this.field_0.r().h(), d3, d4 += d3 + 2.0);
    }

    private void method_0(Class1307 class1307, Class133 class133, double d3, double d4) {
        class1307.c(d4);
        class1307.a(this.c() + 2.5);
        class1307.b(d3);
        class1307.d(this.f() - 5.0);
        class1307.h(class133.u());
        class1307.d(class133.u() != false || class1307.x() ? b.c() : null);
        if (!class1307.Q().j() && !class1307.Q().d() && class133.u().booleanValue()) {
            class1307.Q().c();
        }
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

