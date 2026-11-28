/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class341;
import manthe.Class375;
import manthe.Class48;
import manthe.Class761;
import manthe.Class938;

public class Class771
extends Class761 {
    private Class375 field_0;
    private Class341 field_1;

    public Class771(Object object, Object object2) {
        this.field_0 = new Class375(object);
        this.field_1 = new Class341(object2);
    }

    @Override
    public boolean fire() {
        Class938.field_6.H().b(Class48.class).a(this);
        return super.fire();
    }

    public Class375 getRenderBlocks() {
        return this.field_0;
    }

    public Class341 getBlock() {
        return this.field_1;
    }
}

