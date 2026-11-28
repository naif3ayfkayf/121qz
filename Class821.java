/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1405;
import manthe.Class280;
import manthe.Class404;
import manthe.Class784;
import manthe.Class938;

public class Class821
extends Class784 {
    private Class404 field_0;

    public Class821(Class280 class280, Class404 class404) {
        super(class280);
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

    public Class404 getEntity() {
        return this.field_0;
    }
}

