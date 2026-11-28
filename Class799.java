/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class341;
import manthe.Class478;
import manthe.Class48;
import manthe.Class761;
import manthe.Class938;

public class Class799
extends Class761 {
    private final Class341 field_0;
    private final Class478 field_1;
    private boolean field_2;

    public Class799(Object object, Object object2) {
        this.field_0 = new Class341(object);
        this.field_1 = new Class478(object2);
    }

    public boolean shouldRender() {
        return this.field_2;
    }

    public void setShouldRender(boolean bl) {
        this.field_2 = bl;
    }

    public Class341 getBlock() {
        return this.field_0;
    }

    public Class478 getEnumWorldBlockLayer() {
        return this.field_1;
    }

    @Override
    public boolean fire() {
        Class938.field_6.H().b(Class48.class).a(this);
        return super.fire();
    }
}

