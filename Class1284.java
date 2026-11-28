/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1217;
import manthe.Class1279;
import manthe.Class1290;
import manthe.Class1293;
import manthe.Class1295;
import manthe.Class1306;
import manthe.Class1307;
import manthe.Class1323;
import manthe.Class1376;
import manthe.Class1436;
import manthe.Class188;
import manthe.Class196;
import manthe.Class775;
import manthe.Class859;
import manthe.Class871;
import manthe.Class882;
import manthe.Class886;
import manthe.Class923;
import manthe.Class970;

public class Class1284
extends Class1293 {
    private Class1290 field_0;
    private Class1436 field_1;
    private Class1436 field_2;
    private boolean field_3;
    private Class1295 field_4;
    private Class1376 field_5;
    private Class1376 field_6;
    private Class1323 field_7;
    private Class1323 field_8;
    private Class1307 field_9;
    private Class1306 field_10;
    private Class1279 field_11;

    public Class1284(Class1290 class1290, Class1436 class1436) {
        this.field_7 = new Class1323("Update", 0.7, Class1284.b.field_0);
        this.field_8 = new Class1323("Cancel", 0.7, Class1284.b.field_0);
        this.field_9 = new Class1307("newtrash", 0.8, Class1284.b.field_2);
        this.field_10 = new Class1306("settingdots");
        this.field_0 = class1290;
        this.field_1 = class1436;
        this.field_11 = new Class1279(class1436);
        Class1284 class1284 = this;
        this.field_10.c(new Class882(this, class1290, class1284, class1436));
        this.field_5 = new Class1376(class1436.m());
        this.field_6 = new Class1376(class1436.k());
        this.field_4 = new Class1295(class1436.q());
        this.field_4.c(new Class775(this, class1290));
        this.field_9.c(new Class871(this, class1436, class1290));
        this.field_8.c(new Class196(this, class1436));
        this.field_7.c(new Class188(this, class1290));
        this.field_4.a(false);
        this.field_4.c(true);
        this.field_4.a(Class1284.b.field_15);
        this.field_5.a(false);
        this.field_5.c(true);
        this.field_5.a(Class1284.b.field_15);
        this.field_6.a(false);
        this.field_6.c(true);
        this.field_6.a(Class1284.b.field_15);
        this.field_8.a(false);
        this.field_8.a(Class1284.b.field_15);
        this.field_7.a(false);
        this.field_7.a(Class1284.b.field_15);
        this.field_9.a(false);
        this.field_9.a(Class1284.b.field_15);
        this.a(this.field_10, this.field_11, this.field_4, this.field_5, this.field_6, this.field_8, this.field_7, this.field_9);
    }

    @Override
    public void a(Class1217 class1217) {
        if (this.field_0.ak() != null && this.field_0.ak().equals(this) && !this.q().b(class1217.a(), class1217.b())) {
            if (this.field_10 == null) {
                this.field_0.a((Class1284)null);
                return;
            }
            this.field_10.J();
            return;
        }
        super.a(class1217);
    }

    @Override
    public void a() {
        double d3;
        Class859 class859 = this.e(0.9);
        double d4 = class859.a(this.field_1.l());
        double d5 = this.c() + 9.0 - d4 / 2.0;
        double d6 = this.c() + 9.0;
        double d7 = this.d() + 10.0;
        if (this.field_3) {
            Class970.a(this.d() + 5.0 - 0.5, this.c() + 0.5, this.e() - 10.0 + 1.0, this.f() - 1.0, Class1284.b.field_16);
        }
        Class970.a(this.d() + 5.0, this.c() + 1.0, this.e() - 10.0, this.f() - 2.0, Class1284.b.field_15);
        if (this.field_3) {
            d3 = this.d() + 5.0;
            double d8 = this.c() + 20.0;
            double d10 = this.e() - 10.0;
            this.field_5.c(d3);
            this.field_5.a(d8);
            this.field_5.b(d10);
            this.field_4.c(d3);
            this.field_4.a(d8 += this.field_5.f());
            this.field_4.b(d10);
            d8 += this.field_4.f();
            if (this.field_4.O().u().booleanValue()) {
                this.field_6.a(true);
                this.field_6.c(d3);
                this.field_6.a(d8);
                this.field_6.b(d10);
                d8 += this.field_6.f();
            } else {
                this.field_6.a(false);
                d8 += 5.0;
            }
            double d11 = (this.e() - 25.0) / 5.0;
            double d12 = this.d() + 10.0;
            if (this.field_9 != null) {
                this.field_9.c(d12);
                this.field_9.a(d8);
                this.field_9.d(18.0);
                this.field_9.b(d11);
            }
            this.field_8.c(d12 += d11 + 2.5);
            this.field_8.a(d8);
            this.field_8.d(18.0);
            this.field_8.b(d11 * 2.0);
            this.field_7.c(d12 += d11 * 2.0 + 2.5);
            this.field_7.a(d8);
            this.field_7.d(18.0);
            this.field_7.b(d11 * 2.0);
        }
        d3 = this.d() + this.e() - 15.0;
        class859.a(this.field_1.l(), d7, d5, Class1284.b.field_19);
        if (this.field_10 != null) {
            this.field_10.d(this.field_3 ? Class1284.b.field_10 : null);
            this.field_10.c(d3);
            this.field_10.a(this.c());
            this.field_10.d(18.0);
            d3 -= 5.0;
        }
        if (!this.field_3) {
            this.field_11.c(d3 -= this.field_11.e());
            this.field_11.a(this.c() + 4.0);
            Class970.a("newclock", d3 -= 9.0, d6, 8.0, 8.0, Class1284.b.field_11);
        }
    }

    public void O() {
        this.field_10.J();
        this.field_9 = null;
        this.field_10 = null;
        this.field_8 = new Class1323("Cancel", 0.7, Class1284.b.field_2);
        this.field_7 = new Class1323("Add", 0.7, Class1284.b.field_0);
        this.field_8.a(Class1284.b.field_15);
        this.field_7.a(Class1284.b.field_15);
        this.field_8.c(new Class923(this));
        this.field_7.c(new Class886(this));
        this.a(this.field_8, this.field_7);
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
        return this.field_3 ? (this.field_4.O().u().booleanValue() ? 120.0 : 90.0) : 18.0;
    }

    public Class1436 N() {
        return this.field_1;
    }

    static boolean method_0(Class1284 class1284, boolean bl) {
        class1284.field_3 = bl;
        return class1284.field_3;
    }

    static boolean method_1(Class1284 class1284) {
        return class1284.field_3;
    }

    static Class1436 method_2(Class1284 class1284, Class1436 class1436) {
        class1284.field_2 = class1436;
        return class1284.field_2;
    }

    static Class1295 method_3(Class1284 class1284) {
        return class1284.field_4;
    }

    static Class1376 method_4(Class1284 class1284) {
        return class1284.field_5;
    }

    static Class1376 method_5(Class1284 class1284) {
        return class1284.field_6;
    }

    static Class1323 method_6(Class1284 class1284) {
        return class1284.field_8;
    }

    static Class1323 method_7(Class1284 class1284) {
        return class1284.field_7;
    }

    static Class1307 method_8(Class1284 class1284) {
        return class1284.field_9;
    }

    static Class1279 method_9(Class1284 class1284) {
        return class1284.field_11;
    }

    static Class1436 method_10(Class1284 class1284) {
        return class1284.field_2;
    }

    static Class1306 method_11(Class1284 class1284) {
        return class1284.field_10;
    }

    static Class1290 method_12(Class1284 class1284) {
        return class1284.field_0;
    }

    static Class1436 method_13(Class1284 class1284, Class1436 class1436) {
        class1284.field_1 = class1436;
        return class1284.field_1;
    }

    static Class1436 method_14(Class1284 class1284) {
        return class1284.field_1;
    }
}

