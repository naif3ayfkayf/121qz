/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1405;
import manthe.Class761;
import manthe.Class938;

public class Class770
extends Class761 {
    private final float field_0;

    public Class770(float f10) {
        this.field_0 = f10;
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

    public float getTicks() {
        return this.field_0;
    }
}

