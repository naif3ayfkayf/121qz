/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1405;
import manthe.Class404;
import manthe.Class761;
import manthe.Class938;

public class Class744
extends Class761 {
    private final Class404 field_0;

    public Class744(Class404 class404) {
        this.field_0 = class404;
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

    public Class404 getEntity() {
        return this.field_0;
    }
}

