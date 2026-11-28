/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.Iterator;
import manthe.Class1135;
import manthe.Class1217;
import manthe.Class1297;
import manthe.Class1306;
import manthe.Class136;
import manthe.Class1380;
import manthe.Class1387;
import manthe.Class1390;
import manthe.Class148;
import manthe.Class725;
import manthe.Class86;
import manthe.Class889;
import manthe.Class917;

public class Class1348
extends Class1297 {
    private boolean field_0 = true;
    private Class136 field_1;
    private Class1390 field_2;
    private Class1390 field_3;
    private Class1390 field_4;
    private Class1306 field_5 = new Class1306("", 0.3);
    private Class148 field_6 = new Class148(0.0, 0.0, 0.0, 0.0);
    private boolean field_7;

    public Class1348(Class136 class136) {
        this.field_1 = class136;
        this.a(class136);
        this.field_2 = new Class1390(Class1135.RAINBOW, class136);
        this.field_2.a((Class1297)this);
        this.field_3 = new Class1390(Class1135.SATURATION, class136);
        this.field_4 = new Class1390(Class1135.VIBRANCE, class136);
        this.field_2.a(Color.WHITE);
        this.field_3.a(Class1348.b.field_13);
        this.field_4.a(Class1348.b.field_13);
        this.field_2.a("Double click for rainbow");
        this.field_3.a((Class1387)null);
        this.field_4.a((Class1387)null);
        this.field_5.c(new Class889(this));
        this.a(this.field_5, this.field_2, this.field_3, this.field_4);
    }

    @Override
    public void a() {
        this.o();
        this.field_2.c(this.d());
        this.field_2.a(this.c());
        this.field_5.c(this.d() + this.field_2.O() + 5.0);
        this.field_5.a(this.c() + 2.5 - 2.0);
        this.field_5.d(this.field_2.f() / 2.0);
        this.field_5.b(this.field_0 ? "downexpand" : "upcollapse");
        Class725.a((Color)this.field_1.K(), (float)(this.d() + this.e() - 5.0 - 6.0), (float)this.c() + 5.0f, "colorpreview", 6.0f, 6.0f, false);
        this.field_6 = new Class148(this.d() + this.e() - 10.0 - 5.0 - 6.0, this.c() + 5.0, 6.0, 6.0);
        Class725.a(this.field_1.J() ? (this.field_7 ? Class1348.b.field_10 : Class1348.b.field_9) : (this.field_7 ? Class1348.b.field_10 : Class1348.b.field_9), (float)this.field_6.a(), (float)this.field_6.b(), "rainbow_4", (float)this.field_6.d(), (float)this.field_6.c(), false);
        Class725.a(this.field_1.J() ? Class1348.b.field_2 : (this.field_7 ? Class1348.b.field_10 : Class1348.b.field_9), (float)this.field_6.a(), (float)this.field_6.b(), "rainbow_3", (float)this.field_6.d(), (float)this.field_6.c(), false);
        Class725.a(this.field_1.J() ? Class1348.b.field_6 : (this.field_7 ? Class1348.b.field_10 : Class1348.b.field_9), (float)this.field_6.a(), (float)this.field_6.b(), "rainbow_2", (float)this.field_6.d(), (float)this.field_6.c(), false);
        Class725.a(this.field_1.J() ? Class1348.b.field_0 : (this.field_7 ? Class1348.b.field_10 : Class1348.b.field_9), (float)this.field_6.a(), (float)this.field_6.b(), "rainbow_1", (float)this.field_6.d(), (float)this.field_6.c(), false);
        if (this.field_0) {
            this.field_3.a(false);
            this.field_4.a(false);
        } else {
            Class725.a(Class1348.b.field_13, (float)this.field_2.J().a() - 3.5f, (float)(this.c() + this.field_2.f() - 2.0), "dropdownnotch", 7.0f, 3.0f, false);
            this.field_3.a(true);
            this.field_3.c(this.d());
            this.field_3.a(this.c() + 20.0 + 5.0);
            this.field_4.a(true);
            this.field_4.c(this.d());
            this.field_4.a(this.c() + 40.0 + 10.0);
        }
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
        if (this.field_7 && !this.field_6.a(Class917.b())) {
            this.field_7 = false;
        }
    }

    @Override
    public void a(Class1217 class1217) {
    }

    @Override
    public void b(Class1217 class1217) {
        if (this.field_6.b(class1217.a(), class1217.b())) {
            this.field_1.d(!this.field_1.J());
            return;
        }
        Iterator<Class1297> iterator = this.w().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                return;
            }
            Class1297 class1297 = iterator.next();
            if (!class1297.b() || !class1297.x()) continue;
            class1297.b(class1217);
            if (!(class1297 instanceof Class1380)) break;
        }
    }

    @Override
    public void i() {
        Class86 class86 = Class917.b();
        if (this.field_6.a(class86)) {
            this.field_7 = true;
        }
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return this.field_0 ? 25.0 : 75.0;
    }

    static boolean method_0(Class1348 class1348, boolean bl) {
        class1348.field_0 = bl;
        return class1348.field_0;
    }

    static boolean method_1(Class1348 class1348) {
        return class1348.field_0;
    }
}

