/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1405;
import manthe.Class154;
import manthe.Class404;
import manthe.Class761;
import manthe.Class938;

public class Class753
extends Class761 {
    private static float field_0;
    private final Class404 field_1;

    public Class753(int n, Object object) {
        this.field_1 = new Class404(object);
        this.a = n;
        if (n == Class154.field_0) {
            field_0 = this.field_1.x();
        }
    }

    @Override
    public boolean fire() {
        Iterator<Class1405> iterator = Class938.field_6.H().e().iterator();
        while (iterator.hasNext()) {
            Class1405 class1405 = iterator.next();
            if (!class1405.N()) continue;
            class1405.a(this);
        }
        return this.d();
    }

    public double getStepHeight() {
        return this.field_1.x();
    }

    public void setStepHeight(double d3) {
        this.field_1.c((float)d3);
    }

    public double getRealHeight() {
        return field_0;
    }

    static float access$000() {
        return field_0;
    }
}

