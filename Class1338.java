/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.List;
import manthe.Class1217;
import manthe.Class1289;
import manthe.Class1297;
import manthe.Class1331;
import manthe.Class174;

public class Class1338
extends Class1297 {
    private Class1289 field_0;
    private List<Class1331> field_1 = new ArrayList<Class1331>();

    public Class1338(Class1289 class1289) {
        this.field_0 = class1289;
        int n = 0;
        while (n < 9) {
            Class1331 class1331 = new Class1331(Class1338.b.field_13, Class1338.b.field_15, 0);
            int n6 = n++;
            class1331.c(new Class174(this, class1289, n6));
            this.field_1.add(class1331);
            this.a(class1331);
        }
        return;
    }

    @Override
    public void a() {
        double d3 = this.c() + 10.0;
        double d4 = this.d() + 5.0;
        int n = 0;
        while (n < this.field_1.size()) {
            Class1331 class1331 = this.field_1.get(n);
            class1331.c(d4);
            class1331.a(d3);
            class1331.a(this.field_0.m().n().get(n).a());
            d4 += class1331.e();
            class1331.f(this.field_0.ak() == n);
            ++n;
        }
        return;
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
        return 220.0;
    }

    @Override
    public double h() {
        return 40.0;
    }
}

