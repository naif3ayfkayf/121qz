/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class104;
import manthe.Class1217;
import manthe.Class1256;
import manthe.Class1297;
import manthe.Class1306;
import manthe.Class1334;
import manthe.Class1336;
import manthe.Class1337;
import manthe.Class1380;
import manthe.Class1405;
import manthe.Class1516;
import manthe.Class229;
import manthe.Class29;
import manthe.Class725;
import manthe.Class837;
import manthe.Class844;
import manthe.Class859;
import manthe.Class917;

public class Class1369
extends Class1380 {
    private Class1336 field_0;
    private Class1334 field_1 = new Class1334("", 0.75);
    private Class1334 field_2 = new Class1334("", 0.75);
    private String field_3;
    private String field_4;
    private int field_5 = 0;
    private Class1334 field_6 = new Class1334("Edit");
    private Class1306 field_7 = new Class1306("newhide", 0.7);
    private Class1306 field_8 = new Class1306("moduleback");
    private Class1306 field_9 = new Class1306("", 0.3);

    public Class1369(Class1336 class1336, String string, String string2) {
        super(class1336);
        this.field_0 = class1336;
        this.field_3 = string;
        this.field_4 = string2;
        this.field_7.c(new Class104(this));
        this.field_7.a("Edit hidden modules");
        this.field_8.c(new Class837(this));
        this.field_6.c(new Class29(this));
        this.field_9.c(new Class229(this, class1336));
        this.a(this.field_6, this.field_8, this.field_7, this.field_9, this.field_2, this.field_1);
    }

    @Override
    public void a() {
        Class859 class859 = this.e(0.9);
        double d3 = class859.a(this.field_4);
        double d4 = this.c() + this.f() / 2.0 - 65.0;
        double d5 = this.c() + this.f() / 2.0 - 4.0;
        class859.a(this.field_4, this.d() + 10.0 + 8.0, d4, Class1369.b.field_18);
        if (this.field_0.ak() != null && !Class1516.field_40) {
            this.field_7.a(false);
            this.field_6.a(false);
            this.field_8.d(Class1369.b.field_18);
            this.field_8.a(true);
            this.field_8.c(this.d() + 5.0);
            this.field_8.a(this.c());
            this.field_8.d(this.f());
            this.field_9.a(false);
            this.field_1.a(true);
            this.field_2.a(true);
            this.field_2.c(this.d() + this.e() - 5.0 - this.field_2.e());
            this.field_2.a(this.c());
            this.field_2.d(this.f());
            this.field_1.c(this.d() + this.e() - 10.0 - this.field_2.e() - this.field_1.e());
            this.field_1.a(this.c());
            this.field_1.d(this.f());
        } else {
            this.field_1.a(false);
            this.field_2.a(false);
            this.field_9.a(true);
            Class725.a(Class1369.b.field_18, (float)this.d() + 5.0f, (float)d5, this.field_3, 8.0f, 8.0f, false);
            this.field_8.a(false);
            if (Class1516.field_40) {
                this.field_7.a(false);
                this.field_6.a(true);
                this.field_6.b("Done");
                this.field_6.c(this.d() + this.e() - 10.0 - 16.0 - class859.b(this.field_6.O()) / 2.0);
                this.field_6.a(this.c());
                this.field_6.d(this.f());
            } else {
                if (((Class1369)this.F().Y()).n() > 0) {
                    class859.a("" + this.field_5, this.d() + this.e() - 15.0 - 16.0, d4, Class1369.b.field_19);
                    this.field_7.b("newhide");
                    this.field_7.a(true);
                } else {
                    this.field_7.b("newedit");
                    if (this.l().q().a(Class917.b())) {
                        this.field_7.a(true);
                    } else {
                        this.field_7.a(false);
                    }
                }
                this.field_6.a(false);
                this.field_7.d(Class1516.field_40 ? Class1369.b.field_10 : null);
                this.field_7.c(this.d() + this.e() - 10.0 - 16.0);
                this.field_7.a(this.c());
                this.field_7.d(this.f());
            }
            this.field_9.c(this.d() + this.e() - 7.5 - 8.0);
            this.field_9.a(this.c());
            this.field_9.d(this.f());
            this.field_9.b(this.field_0.m() ? "downexpand" : "upcollapse");
        }
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
        if (this.field_0.ak() != null && Class1516.field_40) {
            this.field_0.a((Class1405)null);
        }
    }

    @Override
    public void a(Class1217 class1217) {
    }

    @Override
    public void i() {
    }

    public void J() {
        if (Class1516.field_40) {
            Class1516.field_40 = false;
            Class1516.an();
        }
        if (this.field_0.ak() != null) {
            this.field_0.a((Class1405)null);
        }
        Class1516.a(this.field_0.an());
        Iterator<Class1297> iterator = this.l().w().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                this.l().M();
                return;
            }
            Class1297 class1297 = iterator.next();
            if (class1297 instanceof Class1380) continue;
            if (!(class1297 instanceof Class1337)) {
                class1297.a(false);
                continue;
            }
            class1297.a(!this.field_0.m() && ((Class1337)class1297).S().x());
        }
    }

    public void a(Class1405 class1405) {
        if (class1405 == null) {
            this.field_2.b("");
            return;
        }
        this.field_2.b(class1405.H().toUpperCase().substring(0, 3) + " >");
        this.field_2.b(new Class1256(this, class1405));
    }

    public void b(Class1405 class1405) {
        if (class1405 == null) {
            this.field_1.b("");
            return;
        }
        this.field_1.b("< " + class1405.H().toUpperCase().substring(0, 3));
        this.field_1.b(new Class844(this, class1405));
    }

    public int n() {
        return this.field_5;
    }

    public void a(int n) {
        this.field_5 = n;
    }

    static Class1336 method_0(Class1369 class1369) {
        return class1369.field_0;
    }
}

