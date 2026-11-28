/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class326;
import manthe.Class403;
import manthe.Class404;
import manthe.Class721;
import manthe.Class784;

public class Class790
extends Class784 {
    private final Class326 field_0;

    public Class790(Class326 class326) {
        super(class326);
        this.field_0 = class326;
    }

    public Class403 getRenderer() {
        return this.field_0.j();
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

    @Override
    public boolean fire() {
        Class721 class721 = new Class721(this.getEntity().a());
        class721.fire();
        return class721.d();
    }
}

