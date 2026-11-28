/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.function.Consumer;
import manthe.Class1084;
import manthe.Class945;

class Class838
implements Consumer<Class945> {
    final double field_0;
    final Class1084 field_1;

    Class838(Class1084 class1084, double d3) {
        this.field_1 = class1084;
        this.field_0 = 130.0;
    }

    public void a(Class945 class945) {
        if (class945.equals(this.field_1.aj())) {
            return;
        }
        class945.c(this.field_0 - 2.0);
    }

    @Override
    public void accept(Object object) {
        this.a((Class945)object);
    }
}

