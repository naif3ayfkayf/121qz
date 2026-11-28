/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1405;
import manthe.Class313;
import manthe.Class761;
import manthe.Class938;

public class Class746
extends Class761 {
    private final Class313 field_0;
    private final Object field_1;

    public Class746(Class313 class313) {
        this.field_0 = class313;
        this.field_1 = class313.g();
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

    public Object getOverlayType() {
        return this.field_1;
    }

    public Class313 getEvent() {
        return this.field_0;
    }
}

