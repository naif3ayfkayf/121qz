/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import manthe.Class1285;
import manthe.Class191;
import manthe.Class424;
import manthe.Class968;

class Class506
implements Class968 {
    final List field_0;
    final int field_1;
    final Class1285 field_2;

    Class506(Class1285 class1285, List list, int n) {
        this.field_2 = class1285;
        this.field_0 = list;
        this.field_1 = n;
    }

    @Override
    public void b() {
        Class191 class191 = Class191.a((Class424)this.field_0.get(this.field_1));
        Class1285.method_1(this.field_2).m().n().set(Class1285.method_1(this.field_2).ak(), class191);
    }
}

