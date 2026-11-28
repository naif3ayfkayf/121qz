/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class407;

public class Class590
extends Class407<Double> {
    private double field_0;
    private double field_1;
    private double field_2;

    public Class590(double d3, double d4, double d5) {
        super(d3);
        this.field_0 = d4;
        this.field_1 = d5;
        this.field_2 = d5 - d4;
    }

    public Double o() {
        if (this.h() == 0L) {
            return this.field_1;
        }
        double d3 = this.l();
        if (d3 == 0.0) {
            return this.field_0;
        }
        if (d3 == 100.0) {
            return this.field_1;
        }
        return this.field_0 + this.l() * this.field_2 / 100.0;
    }

    public double p() {
        return this.field_0;
    }

    public double n() {
        return this.field_1;
    }

    @Override
    public Object f() {
        return this.o();
    }
}

