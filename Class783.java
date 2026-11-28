/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class404;
import manthe.Class726;
import manthe.Class761;

public class Class783
extends Class761 {
    private final Object field_0;
    private final double field_1;
    private final double field_2;
    private final double field_3;

    public Class783(Object object, double d3, double d4, double d5) {
        this.field_0 = object;
        this.field_1 = 130.0;
        this.field_2 = d4;
        this.field_3 = d5;
    }

    @Override
    public boolean fire() {
        boolean bl = new Class726(new Class404(this.field_0), this.field_1, this.field_2, this.field_3).fire();
        return bl;
    }
}

