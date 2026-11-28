/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1046;
import manthe.Class1051;
import manthe.Class1247;
import manthe.Class191;

class Class1272
implements Class1247 {
    final int field_0;
    final Class1046 field_1;
    final Class1051 field_2;

    Class1272(Class1051 class1051, int n, Class1046 class1046) {
        this.field_2 = class1051;
        this.field_0 = n;
        this.field_1 = class1046;
    }

    @Override
    public void a(int n, int n6, int n10) {
        if (n10 == 0) {
            Class1051.method_12(this.field_2, this.field_0);
        }
        if (n10 == 1) {
            this.field_1.B();
            Class1051.method_13(this.field_2).a().set(this.field_0, new Class191(0));
        }
    }
}

