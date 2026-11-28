/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1084;
import manthe.Class1247;

class Class77
implements Class1247 {
    final Class1084 field_0;

    Class77(Class1084 class1084) {
        this.field_0 = class1084;
    }

    @Override
    public void a(int n, int n6, int n10) {
        if (Class1084.method_8(this.field_0) == null) {
            return;
        }
        if (Class1084.method_14(this.field_0)) {
            Class1084.method_15(this.field_0, false);
            Class1084.method_6(this.field_0, null);
        } else {
            Class1084.method_15(this.field_0, false);
            Class1084.method_5(this.field_0, false);
            Class1084.method_4(this.field_0, Class1084.method_8(this.field_0));
            Class1084.method_6(this.field_0, null);
        }
    }
}

