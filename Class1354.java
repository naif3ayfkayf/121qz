/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1342;
import manthe.Class1418;
import manthe.Class590;

public abstract class Class1354
extends Class1342 {
    private Class590 field_0 = new Class590(0.15, 0.0, 100.0);
    private double field_1 = 0.0;
    protected boolean field_2;
    protected boolean field_3;

    public Class1354() {
        super("");
    }

    public abstract void R();

    @Override
    public void j() {
        if (!this.x() && this.field_2) {
            this.field_2 = false;
            this.field_0.c();
        }
        if (!this.J() && this.field_3) {
            this.field_3 = false;
            this.Q();
        }
        if (this.J() && !this.field_3) {
            this.field_3 = true;
            this.R();
        }
    }

    @Override
    public void i() {
        if (!this.field_2) {
            this.field_2 = true;
            this.field_0.c();
        }
    }

    @Override
    public double g() {
        return this.l();
    }

    @Override
    public double h() {
        return 6.0;
    }

    @Override
    public double l() {
        return 15.0;
    }

    public boolean S() {
        return this.field_3;
    }

    public Color T() {
        if (this.J()) {
            return Class1418.a(Class1354.b.field_16, (int)this.field_0.n());
        }
        return Class1418.a(Class1354.b.field_16, this.field_0.o().intValue());
    }
}

