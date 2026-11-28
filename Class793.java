/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1405;
import manthe.Class280;
import manthe.Class356;
import manthe.Class784;
import manthe.Class938;

public class Class793
extends Class784 {
    private final Class356 field_0;
    private final float field_1;

    public Class793(Class280 class280, Class356 class356, float f10) {
        super(class280);
        this.field_0 = class356;
        this.field_1 = f10;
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

    public Class356 getClientPlayer() {
        return this.field_0;
    }

    public float getPartial() {
        return this.field_1;
    }
}

