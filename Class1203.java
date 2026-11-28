/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1046;
import manthe.Class1051;
import manthe.Class1247;

class Class1203
implements Class1247 {
    final Class1046 field_0;
    final Class1051 field_1;

    Class1203(Class1051 class1051, Class1046 class1046) {
        this.field_1 = class1051;
        this.field_0 = class1046;
    }

    @Override
    public void a(int n, int n6, int n10) {
        if (n10 != 0) {
            return;
        }
        Class1051.method_15(this.field_1).a(this.field_0.C());
        Class1051.method_13(this.field_1).a().set(Class1051.method_16(this.field_1), this.field_0.x());
        Class1051.method_17(this.field_1, Class1051.method_16(this.field_1));
    }
}

