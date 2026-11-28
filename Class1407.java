/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1105;
import manthe.Class1247;

class Class1407
implements Class1247 {
    final Class1105 field_0;

    Class1407(Class1105 class1105) {
        this.field_0 = class1105;
    }

    @Override
    public void a(int n, int n6, int n10) {
        if (n10 == 0) {
            if (this.field_0.z()) {
                this.field_0.f(false);
                Class1105.method_3(this.field_0, true);
            } else {
                this.field_0.f(true);
                Class1105.method_3(this.field_0, false);
            }
        }
    }
}

