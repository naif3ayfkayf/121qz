/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1055;
import manthe.Class1084;
import manthe.Class1247;
import manthe.Class1436;

class Class512
implements Class1247 {
    final Class1084 field_0;
    final Class1436 field_1;
    final Class1055 field_2;

    Class512(Class1055 class1055, Class1084 class1084, Class1436 class1436) {
        this.field_2 = class1055;
        this.field_0 = class1084;
        this.field_1 = class1436;
    }

    @Override
    public void a(int n, int n6, int n10) {
        if (n10 == 0) {
            this.field_0.a(this.field_1);
            this.field_0.p(true);
            this.field_0.q(true);
        }
    }
}

