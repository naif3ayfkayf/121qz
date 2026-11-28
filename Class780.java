/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class341;
import manthe.Class48;
import manthe.Class761;
import manthe.Class938;

public class Class780
extends Class761 {
    private final Class341 field_0;

    public Class780(Object object) {
        this.field_0 = new Class341(object);
    }

    public Class341 getBlock() {
        return this.field_0;
    }

    @Override
    public boolean fire() {
        if (!Class938.field_6.H().a(Class48.class)) {
            return super.fire();
        }
        Class938.field_6.H().b(Class48.class).a(this);
        return super.fire();
    }
}

