/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1405;
import manthe.Class761;
import manthe.Class938;

public class Class768
extends Class761 {
    private double field_0;
    private double field_1;
    private double field_2;

    public Class768(int n, double d3, double d4, double d5) {
        this.a = n;
        this.field_0 = 130.0;
        this.field_1 = d4;
        this.field_2 = d5;
    }

    public double getX() {
        return this.field_0;
    }

    public Class768 setX(double d3) {
        this.field_0 = d3;
        return this;
    }

    public double getY() {
        return this.field_1;
    }

    public Class768 setY(double d3) {
        this.field_1 = d3;
        return this;
    }

    public double getZ() {
        return this.field_2;
    }

    public Class768 setZ(double d3) {
        this.field_2 = d3;
        return this;
    }

    @Override
    public boolean fire() {
        Iterator<Class1405> iterator = Class938.field_6.H().e().iterator();
        while (iterator.hasNext()) {
            Class1405 class1405 = iterator.next();
            if (!class1405.N()) continue;
            class1405.a(this);
        }
        return super.fire();
    }
}

