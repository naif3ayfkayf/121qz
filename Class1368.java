/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1211;
import manthe.Class1217;
import manthe.Class1269;
import manthe.Class1304;
import manthe.Class1306;
import manthe.Class1339;
import manthe.Class1380;
import manthe.Class1516;
import manthe.Class71;
import manthe.Class725;
import manthe.Class938;
import manthe.Class961;

public class Class1368
extends Class1380 {
    private Class1306 field_0 = new Class1306("newsettings", 0.9);
    private Class1306 field_1 = new Class1306("newsync", 0.9);
    private Class1306 field_2 = new Class1306("newsearch", 0.9);
    private Class1339 field_3 = new Class1339(this);
    private boolean field_4 = false;
    private int field_5 = 0;
    private long field_6 = 0L;

    public Class1368(Class1304 class1304) {
        super(class1304);
        this.field_0.c(new Class71(this));
        this.field_0.a("Open settings");
        this.field_2.c(new Class1269(this));
        this.field_2.a("Search for modules");
        this.field_1.c(new Class1211(this));
        this.field_1.a("Save your profiles to the cloud");
        this.field_3.a(new Class961(this, class1304));
        this.a(this.field_3, this.field_2, this.field_1, this.field_0);
    }

    @Override
    public void a() {
        double d3 = this.d() + this.e() - 7.5 - 8.0;
        if (this.field_4) {
            this.field_3.a(true);
            this.field_3.c(this.d());
            this.field_3.a(this.c() - 2.5);
            this.field_3.b(this.e() - 17.5 - 16.0);
            this.field_3.d(this.f());
            this.field_1.a(false);
        } else {
            this.field_3.a(false);
            Class725.a(Class1368.b.field_10, (float)this.d() + 5.0f, (float)this.c() + 5.0f, "vapelogo", 0.3f, false);
            Class725.a(b.e(), (float)this.d() + 5.0f + 32.0f, (float)this.c() + 5.0f, "v4", 0.3f, false);
            if (Class938.field_6.q() && System.currentTimeMillis() > this.field_6 + 60000L) {
                this.field_1.a(true);
                this.field_1.c(d3);
                this.field_1.a(this.c());
                this.field_1.d(this.f());
                d3 -= 13.0;
            } else {
                this.field_1.a(false);
            }
        }
        this.field_0.d(this.l().ai() ? Class1368.b.field_10 : null);
        this.field_0.c(d3);
        this.field_0.a(this.c());
        this.field_0.d(this.f());
        d3 -= 13.0;
        this.field_2.a(Class1516.field_2.field_24.v().equals(Class1516.field_2.field_22));
        if (this.field_2.b()) {
            this.field_2.d(this.field_4 ? Class1368.b.field_10 : null);
            this.field_2.c(d3);
            this.field_2.a(this.c());
            this.field_2.d(this.f());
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

    public Class1339 n() {
        return this.field_3;
    }

    public void f(boolean bl) {
        this.field_4 = bl;
    }

    static boolean method_0(Class1368 class1368, boolean bl) {
        class1368.field_4 = bl;
        return class1368.field_4;
    }

    static Class1339 method_1(Class1368 class1368) {
        return class1368.field_3;
    }

    static long method_2(Class1368 class1368, long l) {
        class1368.field_6 = l;
        return class1368.field_6;
    }

    static Class1306 method_3(Class1368 class1368) {
        return class1368.field_1;
    }

    static int method_4(Class1368 class1368) {
        return class1368.field_5;
    }

    static int method_5(Class1368 class1368, int n) {
        class1368.field_5 = n;
        return class1368.field_5;
    }
}

