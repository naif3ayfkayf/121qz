/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.List;
import manthe.Class1285;
import manthe.Class1297;
import manthe.Class1316;
import manthe.Class1338;
import manthe.Class1352;
import manthe.Class1355;
import manthe.Class1366;
import manthe.Class1382;
import manthe.Class1516;
import manthe.Class191;
import manthe.Class65;
import manthe.Class970;

public class Class1289
extends Class1316 {
    private Class1382 field_0;
    private List<Class191> field_1;
    private int field_2;
    private String field_3 = "";
    private Class1366 field_4 = new Class1366(this);
    private Class1352 field_5 = new Class1352(this);
    private Class1285 field_6 = new Class1285(this);
    private Class1338 field_7 = new Class1338(this);

    public Class1289() {
        this.c(200.0);
        this.a(200.0);
        this.W().e(false);
        this.W().a(false);
        this.W().c(false);
        this.W().d(false);
        this.a(new Class1355(this, this, null, "New AutoHotbar").a(new Class65(this)));
        Class1516.T().add(this.field_6);
        this.a(new Class1297[]{this.field_4});
        this.a((Class1297)this.field_5, "wrap");
        this.a((Class1297)this.field_7, new Object[0]);
        this.a(false);
        this.m(true);
        this.j(false);
    }

    public void b(String string) {
        this.field_3 = string;
        this.field_6.m();
    }

    @Override
    public void V() {
        this.field_4.c(this.d());
        this.field_4.a(this.c() + this.Y().f());
        this.field_5.c(this.d() + this.field_4.e());
        this.field_5.a(this.c() + this.Y().f());
        this.field_7.c(this.d() + this.field_4.e());
        this.field_7.a(this.c() + this.Y().f() + 200.0 - this.field_5.f());
    }

    @Override
    public void C() {
        super.C();
        this.field_6.a(this.d() + this.field_4.e(), this.c() + this.Y().f() + this.field_5.f());
        this.field_6.b(220.0);
        this.field_6.d(200.0 - this.field_5.f() * 2.0);
        this.field_6.g(200.0 - this.field_5.f() * 2.0);
        Class970.c(this.d(), this.Y().c() + this.Y().f(), this.e(), 0.5, Class1289.b.field_16);
    }

    @Override
    public void a(boolean bl) {
        super.a(bl);
        this.field_6.a(bl);
    }

    @Override
    public String ad() {
        return "hotbarshell";
    }

    @Override
    public void ac() {
        super.ac();
        this.field_6.ac();
    }

    @Override
    public void K() {
    }

    public Class1382 m() {
        return this.field_0;
    }

    public int ak() {
        return this.field_2;
    }

    public String n() {
        return this.field_3;
    }

    public void a(Class1382 class1382) {
        this.field_0 = class1382;
        this.field_1 = new ArrayList<Class191>(class1382.n());
    }

    public void a(int n) {
        this.field_2 = n;
    }

    static List method_0(Class1289 class1289) {
        return class1289.field_1;
    }

    static Class1382 method_1(Class1289 class1289) {
        return class1289.field_0;
    }
}

