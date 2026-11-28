/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1026;
import manthe.Class1247;
import manthe.Class938;

class Class955
implements Class1247 {
    final Class1026 field_0;

    Class955(Class1026 class1026) {
        this.field_0 = class1026;
    }

    @Override
    public void a(int n, int n6, int n10) {
        if (System.currentTimeMillis() < Class1026.method_0(this.field_0)) {
            return;
        }
        Class938.field_6.K();
        Class1026.method_1(this.field_0, System.currentTimeMillis() + 60000L);
    }
}

