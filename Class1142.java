/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1064;
import manthe.Class1067;
import manthe.Class1122;

class Class1142
extends Class1122 {
    final Class1067 field_0;
    final Class1064 field_1;

    Class1142(Class1064 class1064, int n, Class1067 class1067) {
        this.field_1 = class1064;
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

