/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1129;
import manthe.Class1405;
import manthe.Class283;
import manthe.Class404;
import manthe.Class750;
import manthe.Class938;

public class Class1099
extends Class1129 {
    public Class1099() {
        super("net/minecraftforge/event/entity/PlaySoundAtEntityEvent", 0);
    }

    @Override
    public void a(Object object) {
        Class283 class283 = new Class283(object);
        Class750 class750 = new Class750(new Class404(class283.g()), class283.h());
        Iterator<Class1405> iterator = Class938.field_6.H().e().iterator();
        while (iterator.hasNext()) {
            Class1405 class1405 = iterator.next();
            if (!class1405.N()) continue;
            class1405.a(class750);
        }
        return;
    }
}

