/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1282;
import manthe.Class1297;
import manthe.Class1314;
import manthe.Class1316;
import manthe.Class1516;
import manthe.Class336;

public abstract class Class1283<T extends Class1282>
extends Class1316 {
    private T field_0;
    private double field_1;
    private double field_2;

    public Class1283(T t) {
        this.a(Class1283.b.field_14);
        this.W().e(false);
        this.W().b("wrap");
        this.c(300.0);
        this.a(100.0);
        this.field_0 = t;
        this.k(false);
        this.j(false);
    }

    public void n() {
        if (((Class1297)this.field_0).d() != this.field_1 || ((Class1297)this.field_0).c() != this.field_2) {
            double d3 = ((Class1297)this.field_0).c();
            Class1314 class1314 = ((Class1297)this.field_0).F();
            if (class1314.U()) {
                d3 = Math.min(d3, class1314.c() + class1314.L() - ((Class1297)this.field_0).f());
                d3 = Math.max(d3, class1314.c() + class1314.Y().f());
            }
            if (((Class1297)this.field_0).d() + ((Class1297)this.field_0).e() + this.e() > (double)Class336.p().g()) {
                this.a(((Class1297)this.field_0).d() - this.e(), d3);
            } else {
                this.a(((Class1297)this.field_0).d() + ((Class1297)this.field_0).e(), d3);
            }
            this.field_1 = ((Class1297)this.field_0).d();
            this.field_2 = ((Class1297)this.field_0).c();
        }
    }

    public T m() {
        return this.field_0;
    }

    @Override
    public void V() {
        if (Class1516.ap().equals(((Class1297)this.field_0).F())) {
            Class1516.a(this);
        }
    }

    @Override
    public boolean b() {
        return ((Class1297)this.field_0).b() && ((Class1297)this.field_0).F().b() && ((Class1282)this.field_0).O();
    }

    @Override
    public void K() {
    }

    @Override
    public String ad() {
        return "sidecar_" + this.field_0.hashCode();
    }
}

