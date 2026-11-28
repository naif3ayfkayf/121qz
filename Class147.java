/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class124;
import manthe.Class1441;
import manthe.Class895;

class Class147
extends Class124 {
    boolean field_0;
    final Class1441 field_1;

    Class147(Class1441 class1441, Object object, String string) {
        this.field_1 = class1441;
        super(object, string);
    }

    @Override
    public void l() {
        if (this.field_0) {
            return;
        }
        this.field_0 = true;
        if (!this.field_1.field_1.a().equals("")) {
            Class895.field_15.field_2.z().a(this.field_1.field_1.a());
        }
    }
}

