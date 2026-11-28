/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1405;
import manthe.Class356;
import manthe.Class392;
import manthe.Class761;
import manthe.Class938;

public class Class766
extends Class761 {
    private final Class392 field_0;
    private final Class356 field_1;
    private final float field_2;

    public Class766(Object object, Object object2, float f10) {
        this.field_0 = new Class392(object);
        this.field_1 = new Class356(object2);
        this.field_2 = f10;
    }

    @Override
    public boolean fire() {
        Iterator<Class1405> iterator = Class938.field_6.H().f().iterator();
        while (iterator.hasNext()) {
            Class1405 class1405 = iterator.next();
            class1405.a(this);
        }
        return this.d();
    }

    public Class356 getEntityPlayer() {
        return this.field_1;
    }

    public Class392 getRenderer() {
        return this.field_0;
    }

    public float getPartialTicks() {
        return this.field_2;
    }
}

