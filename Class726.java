/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1405;
import manthe.Class404;
import manthe.Class761;
import manthe.Class938;

public class Class726
extends Class761 {
    private final Class404 field_0;
    private final double field_1;
    private final double field_2;
    private final double field_3;

    public Class726(Class404 class404, double d3, double d4, double d5) {
        this.field_0 = class404;
        this.field_1 = 130.0;
        this.field_2 = d4;
        this.field_3 = d5;
    }

    @Override
    public boolean fire() {
        Iterator<Class1405> iterator = Class938.field_6.H().f().iterator();
        while (iterator.hasNext()) {
            Class1405 class1405 = iterator.next();
            class1405.a(this);
        }
        return super.fire();
    }

    public Class404 getEntity() {
        return this.field_0;
    }

    public double getX() {
        return this.field_1;
    }

    public double getY() {
        return this.field_2;
    }

    public double getZ() {
        return this.field_3;
    }
}

