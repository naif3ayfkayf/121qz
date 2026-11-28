/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1289;
import manthe.Class1338;
import manthe.Class191;
import manthe.Class968;

class Class174
implements Class968 {
    final Class1289 field_0;
    final int field_1;
    final Class1338 field_2;

    Class174(Class1338 class1338, Class1289 class1289, int n) {
        this.field_2 = class1338;
        this.field_0 = class1289;
        this.field_1 = n;
    }

    @Override
    public void b() {
        this.field_0.a(this.field_1);
    }

    @Override
    public void a() {
        this.field_0.m().n().set(this.field_1, new Class191(0));
    }
}

