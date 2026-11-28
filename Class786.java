/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1405;
import manthe.Class336;
import manthe.Class424;
import manthe.Class751;
import manthe.Class761;
import manthe.Class938;

public class Class786
extends Class761 {
    @Override
    public boolean fire() {
        Class424 class424 = Class336.k().aG();
        Class751 class751 = new Class751(class424);
        Iterator<Class1405> iterator = Class938.field_6.H().e().iterator();
        while (iterator.hasNext()) {
            Class1405 class1405 = iterator.next();
            if (!class1405.N()) continue;
            class1405.a(class751);
        }
        return super.fire();
    }
}

