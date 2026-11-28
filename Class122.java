/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.function.Consumer;
import manthe.Class1077;
import manthe.Class945;

class Class122
implements Consumer<Class945> {
    final double field_0;
    final Class1077 field_1;

    Class122(Class1077 class1077, double d3) {
        this.field_1 = class1077;
        this.field_0 = 130.0;
    }

    public void a(Class945 class945) {
        class945.c(this.field_0);
    }

    @Override
    public void accept(Object object) {
        this.a((Class945)object);
    }
}

