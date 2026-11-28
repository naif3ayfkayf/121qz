/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class181;
import manthe.Class336;
import manthe.Class404;
import manthe.Class971;

public class Class183
extends Class181 {
    private final double field_0;
    private final double field_1;
    private final double field_2;

    public Class183(double d3, double d4, double d5) {
        this.field_0 = d3;
        this.field_1 = d4;
        this.field_2 = d5;
    }

    @Override
    public boolean f() {
        double d3 = Class971.a((Class404)Class336.k(), this.field_0, this.field_2);
        if (!(d3 > (double)this.b)) {
            return true;
        }
        this.c = Class971.b(Class336.k(), this.field_0, this.field_2) ? (this.c -= this.a()) : (this.c += this.a());
        return false;
    }

    @Override
    public boolean d() {
        double d3 = Class971.a((Class404)Class336.k(), this.field_0, this.field_1, this.field_2);
        if (!(d3 > (double)this.b) && !(d3 < (double)(-this.b))) {
            return true;
        }
        this.f = Class971.c(Class336.k(), this.field_0, this.field_1, this.field_2) ? (this.f += this.a()) : (this.f -= this.a());
        return false;
    }
}

