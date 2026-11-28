/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1105;
import manthe.Class1247;

class Class862
implements Class1247 {
    final Class1105 field_0;

    Class862(Class1105 class1105) {
        this.field_0 = class1105;
    }

    @Override
    public void a(int n, int n6, int n10) {
        if (n10 == 0) {
            this.field_0.F();
        } else if (n10 == 1 && Class1105.method_2(this.field_0).e()) {
            Class1105.method_2(this.field_0).a().a(n, n6, 0);
        }
    }
}

