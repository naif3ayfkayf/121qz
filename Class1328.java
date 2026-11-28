/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1217;
import manthe.Class1220;
import manthe.Class1225;
import manthe.Class1297;
import manthe.Class148;
import manthe.Class1516;
import manthe.Class859;
import manthe.Class86;
import manthe.Class917;
import manthe.Class970;

public class Class1328
extends Class1297 {
    private final Class1225[] field_0 = Class1225.values();
    protected boolean field_1;
    private Class1225 field_2 = null;
    private boolean field_3;

    @Override
    public void a() {
        String string = this.field_2 != null ? this.field_2.a() : "Sort by";
        Class859 class859 = this.e(0.7);
        double d3 = class859.a(string);
        double d4 = this.c() + this.f() / 2.0 - d3 / 2.0;
        Class970.a("newsort", this.d() + 2.5, this.c() + this.f() / 2.0, 5.0, 5.0, this.field_1 ? Class1328.b.field_18 : Class1328.b.field_19);
        class859.b(string, this.d() + this.e() / 2.0, d4, this.field_1 ? Class1328.b.field_18 : Class1328.b.field_19);
        if (this.field_3) {
            double d5 = 5.0 + (d3 + 5.0) * (double)this.field_0.length;
            Class970.a(this.d(), this.c() + d3 + 15.0, this.e(), d5 - 1.0, Class1328.b.field_13);
            Class970.a("dropdownnotch", this.d() + this.e() / 2.0, this.c() + d3 + 15.0, 4.0, 4.0, Class1328.b.field_13);
            Class86 class86 = Class917.b();
            for (int i = 0; i < this.field_0.length; ++i) {
                double d6 = d4 + 5.0 + (d3 + 5.0) * (double)(i + 1);
                Class148 class148 = new Class148(this.d(), d6 - 2.5, this.e(), d3 + 5.0);
                if (class148.a(class86)) {
                    Class970.c(class148.a(), class148.b(), class148.d(), class148.c(), Class1328.b.field_15);
                }
                class859.b(this.field_0[i].a(), this.d() + this.e() / 2.0, d6, Class1328.b.field_19);
            }
        }
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
        if (this.field_1 && !this.x()) {
            this.field_1 = false;
        }
    }

    @Override
    public void a(Class1217 class1217) {
        boolean bl = this.field_3 = !this.field_3;
        if (this.field_3) {
            Class1516.field_38 = this;
        } else {
            Class859 class859 = this.e(0.7);
            double d3 = class859.a("Sort by");
            double d4 = this.c() + this.f() / 2.0 - d3 / 2.0;
            for (int i = 0; i < this.field_0.length; ++i) {
                double d5 = d4 + 5.0 + (d3 + 5.0) * (double)(i + 1);
                Class148 class148 = new Class148(this.d(), d5 - 2.5, this.e(), d3 + 5.0);
                if (!class148.b(class1217.a(), class1217.b())) continue;
                this.field_2 = this.field_0[i];
                Class1220.a(this.field_2);
            }
            Class1516.field_38 = null;
        }
    }

    @Override
    public void i() {
        this.field_1 = true;
    }

    @Override
    public double g() {
        return 0.0;
    }

    @Override
    public double h() {
        return 20.0;
    }
}

