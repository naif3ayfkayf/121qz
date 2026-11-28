/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1312;
import manthe.Class44;
import manthe.Class938;
import manthe.Class968;

class Class1004
implements Class968 {
    final Class44 field_0;
    final Class1312 field_1;

    Class1004(Class1312 class1312, Class44 class44) {
        this.field_1 = class1312;
        this.field_0 = class44;
    }

    @Override
    public void b() {
        if (!this.field_0.k() && !this.field_0.o()) {
            return;
        }
        this.field_0.b(!this.field_0.k());
        Class938.field_6.p();
        Class938.field_6.l().a(this.field_0);
        Class938.field_6.l().b(this.field_0);
    }
}

