/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1030;
import manthe.Class1066;
import manthe.Class945;

class Class1058
extends Class1066 {
    final Class1030 field_0;

    Class1058(Class1030 class1030, boolean bl) {
        this.field_0 = class1030;
        super(bl);
    }

    @Override
    public void d(double d3) {
        super.d(d3 - Class1030.method_0(this.field_0));
    }

    @Override
    public void a(Class945 class945) {
        super.a(class945);
        this.field_0.a((int)(-class945.b()));
    }
}

