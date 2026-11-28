/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1024;
import manthe.Class1122;
import manthe.Class144;

class Class1091
extends Class1122 {
    final boolean field_0;
    final Class144 field_1;
    final Class1024 field_2;

    Class1091(Class1024 class1024, int n, boolean bl, Class144 class144) {
        this.field_2 = class1024;
        this.field_0 = bl;
        this.field_1 = class144;
        super(n);
    }

    @Override
    public boolean a(char c2, int n) {
        if (n == 28 && !this.C().E().equals("")) {
            String string = this.C().E().replace("_", " ");
            if (this.field_0) {
                this.field_1.a(string, this.field_2.field_0.B().intValue());
            } else {
                this.field_1.a(string, -1);
            }
            this.C().a("");
            return true;
        }
        return super.a(c2, n);
    }
}

