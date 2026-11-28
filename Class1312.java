/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1004;
import manthe.Class1293;
import manthe.Class1306;
import manthe.Class44;
import manthe.Class50;
import manthe.Class845;
import manthe.Class859;
import manthe.Class970;

public class Class1312
extends Class1293 {
    private Class44 field_0;
    private Class1306 field_1 = new Class1306("newworld", 0.8);
    private Class1306 field_2 = new Class1306("newcopy", 0.8);
    private Class1306 field_3 = new Class1306("newupdateprofile", 0.8);

    public Class1312(Class44 class44) {
        this.field_0 = class44;
        this.field_1.c(new Class1004(this, class44));
        this.field_1.a("Publish this profile");
        this.field_2.c(new Class845(this, class44));
        this.field_2.a("Copy this profiles UUID");
        this.field_3.c(new Class50(this));
        this.field_3.a("Update (save) this profile");
        this.a(this.field_1, this.field_2, this.field_3);
    }

    @Override
    public void a() {
        Class859 class859 = this.e(0.9);
        double d3 = class859.a(this.field_0.r());
        double d4 = this.c() + 9.0 - 65.0;
        double d5 = this.d() + 10.0;
        Class970.a(this.d() + 5.0 + 1.0, this.c() + 1.0, this.e() - 10.0 - 2.0, this.f() - 2.0, Class1312.b.field_15);
        class859.a(this.field_0.r(), d5, d4, Class1312.b.field_19);
        double d6 = this.d() + this.e() - 10.0 - 8.0;
        double d7 = this.c() + this.f() / 2.0 - 4.0;
        this.field_1.d(this.field_0.k() ? Class1312.b.field_4 : null);
        this.field_1.b(8.0);
        this.field_1.d(8.0);
        this.field_1.c(d6);
        this.field_1.a(d7);
        if (this.field_0.k()) {
            this.field_2.b(8.0);
            this.field_2.d(8.0);
            this.field_2.c(d6 -= 5.0 + this.field_1.e());
            this.field_2.a(d7);
            this.field_3.b(8.0);
            this.field_3.d(8.0);
            this.field_3.c(d6 -= 5.0 + this.field_2.e());
            this.field_3.a(d7);
        } else {
            this.field_2.a(false);
            this.field_3.a(false);
        }
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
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
        return 18.0;
    }

    public Class44 N() {
        return this.field_0;
    }
}

