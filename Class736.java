/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1405;
import manthe.Class496;
import manthe.Class761;
import manthe.Class938;

public class Class736
extends Class761 {
    private Class496 field_0;

    public Class736(Class496 class496) {
        this.field_0 = class496;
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

    public Class496 getMessage() {
        return this.field_0;
    }

    public void setMessage(Class496 class496) {
        this.field_0 = class496;
    }
}

