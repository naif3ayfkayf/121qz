/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.function.Consumer;
import manthe.Class1029;
import manthe.Class945;

class Class269
implements Consumer<Class945> {
    final double field_0;
    final Class1029 field_1;

    Class269(Class1029 class1029, double d3) {
        this.field_1 = class1029;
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

