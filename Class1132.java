/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1036;
import manthe.Class1067;
import manthe.Class1122;

class Class1132
extends Class1122 {
    final Class1067 field_0;
    final Class1036 field_1;

    Class1132(Class1036 class1036, int n, Class1067 class1067) {
        this.field_1 = class1036;
        this.field_0 = class1067;
        super(n);
    }

    @Override
    public boolean a(char c2, int n) {
        if (this.y() && n == 28) {
            this.field_0.a().a(0, 0, 0);
            return true;
        }
        return super.a(c2, n);
    }
}

