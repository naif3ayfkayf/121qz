/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1295;
import manthe.Class1297;
import manthe.Class133;
import manthe.Class1516;
import manthe.Class51;
import manthe.Class859;
import manthe.Class970;

public class Class1317
extends Class1295 {
    private String field_0;
    private int field_1;
    private Class field_2;

    public Class1317(String string, String string2, double d3, int n) {
        super(string, d3);
        this.field_0 = string2;
        this.field_1 = n;
        this.g(true);
    }

    public Class1317(String string, String string2) {
        super(string);
        this.field_0 = string2;
        this.g(true);
    }

    public Class1317(Class133 class133, String string) {
        super(class133);
        this.field_0 = string;
        this.g(true);
    }

    @Override
    protected void method_0() {
        if (this.field_2 != null && ((Class1297)Class1516.b(this.field_2)).b() != this.T() && !this.P()) {
            this.N();
        }
        super.method_1();
    }

    @Override
    protected void method_1() {
        Class859 class859 = this.e(this.E);
        double d3 = class859.a(this.I);
        double d4 = this.c() + this.f() / 2.0 - 65.0;
        Class970.a(this.field_0, this.d() + 5.0 + 4.0, this.c() + this.f() / 2.0, (double)this.field_1, (double)this.field_1, this.L);
        class859.a(this.I, this.d() + (double)this.field_1 + 10.0, d4, this.L);
    }

    @Override
    public double h() {
        return 20.0;
    }

    public void a(Class clazz) {
        this.field_2 = clazz;
        this.c(new Class51(this, clazz));
    }
}

