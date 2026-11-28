/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1293;
import manthe.Class1297;
import manthe.Class471;

public abstract class Class1282
extends Class1293 {
    private Class471 field_0;
    private boolean field_1;
    private boolean field_2;

    public Class1282() {
        this.field_0 = new Class471(0.15, Class1282.b.field_16, Class1282.b.field_9);
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
        if (this.field_1 && !this.x()) {
            this.field_0.c();
            this.field_1 = false;
        }
    }

    @Override
    public void i() {
        if (!this.field_1) {
            this.field_0.c();
        }
        this.field_1 = true;
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 25.0;
    }

    public Class471 N() {
        return this.field_0;
    }

    public boolean P() {
        return this.field_1;
    }

    public boolean O() {
        return this.field_2;
    }

    public void f(boolean bl) {
        if (bl) {
            for (Class1297 class1297 : this.F().w()) {
                if (!(class1297 instanceof Class1282)) continue;
                ((Class1282)class1297).f(false);
            }
        }
        this.field_2 = bl;
    }
}

