/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1032;
import manthe.Class1122;

class Class1107
extends Class1122 {
    final Class1032 field_0;

    Class1107(Class1032 class1032, int n) {
        this.field_0 = class1032;
        super(n);
    }

    @Override
    public boolean a(char c2, int n) {
        if (this.y() && n == 28 && this.z().E() != null && this.z().E().equals("")) {
            Class1032.method_1(this.field_0).a().a(0, 0, 0);
            return true;
        }
        return super.a(c2, n);
    }
}

