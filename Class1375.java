/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1111;
import manthe.Class1217;
import manthe.Class1281;
import manthe.Class1306;
import manthe.Class1319;
import manthe.Class1339;
import manthe.Class1380;
import manthe.Class1405;
import manthe.Class1516;
import manthe.Class215;
import manthe.Class848;
import manthe.Class853;

public class Class1375
extends Class1380 {
    private Class1306 field_0 = new Class1306("newsearch", 0.9);
    private Class1306 field_1 = new Class1306("newalts");
    private Class1306 field_2 = new Class1306("moduleback");
    private Class1319 field_3 = new Class1319("newclose");
    private Class1339 field_4 = new Class1339(this);
    private Class1281 field_5;

    public Class1375(Class1281 class1281) {
        super(class1281);
        this.field_5 = class1281;
        this.field_0.c(new Class848(this));
        this.field_3.c(new Class1111(this, class1281));
        this.field_2.c(new Class853(this, class1281));
        this.field_1.c(new Class215(this));
        this.field_1.a(false);
        this.a(this.field_0, this.field_1, this.field_2, this.field_3, this.field_4);
    }

    @Override
    public void a() {
        this.field_5.aq();
        if (this.field_4.N().length() > 0) {
            this.field_3.a(true);
            this.field_0.a(false);
            this.field_3.c(this.field_2.b() ? this.d() + 10.0 + this.field_4.e() : this.d() - 5.0 + this.field_4.e());
            this.field_3.a(this.c());
            this.field_3.b(15.0);
            this.field_3.d(this.f());
        } else {
            this.field_0.a(true);
            this.field_3.a(false);
            this.field_0.c(this.d() - 5.0 + this.field_4.e());
            this.field_0.a(this.c());
            this.field_0.b(15.0);
            this.field_0.d(this.f());
        }
        if (this.field_5.ak() != null) {
            this.field_2.a(true);
            this.field_1.a(false);
            this.field_2.c(this.d() + 5.0);
            this.field_2.a(this.c());
            this.field_2.b(15.0);
            this.field_2.d(this.f());
        } else {
            this.field_2.a(false);
            this.field_1.c(this.d() + 5.0);
            this.field_1.a(this.c());
            this.field_1.b(15.0);
            this.field_1.d(this.f());
        }
        this.field_4.c(this.field_2.b() ? this.d() + 15.0 : this.d());
        this.field_4.a(this.c() - 2.0);
        this.field_4.b(this.field_2.b() ? this.e() - 30.0 : this.e() - 15.0);
        this.field_4.d(this.f() - 4.0);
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

    public void n() {
        this.field_5.a((Class1405)null);
        Class1516.b(Class1281.class).b(this.field_4.N());
    }

    static Class1339 method_0(Class1375 class1375) {
        return class1375.field_4;
    }
}

