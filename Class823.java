/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class286;
import manthe.Class404;
import manthe.Class726;
import manthe.Class784;

public class Class823
extends Class784 {
    private final Class286 field_0;

    public Class823(Class286 class286) {
        super(class286);
        this.field_0 = class286;
    }

    @Override
    public boolean fire() {
        Class726 class726 = new Class726(this.field_0.g(), this.field_0.k(), this.field_0.h(), this.field_0.i());
        class726.fire();
        this.field_0.a(class726.d());
        return class726.d();
    }

    public Class404 getEntity() {
        return this.field_0.g();
    }

    public double getX() {
        return this.field_0.k();
    }

    public double getY() {
        return this.field_0.h();
    }

    public double getZ() {
        return this.field_0.i();
    }
}

