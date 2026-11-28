/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1086;
import manthe.Class1516;
import manthe.Class189;
import manthe.Class938;
import manthe.Class945;

class Class40
implements Class189 {
    final Class1516 field_0;

    Class40(Class1516 class1516) {
        this.field_0 = class1516;
    }

    public void a(Class945 class945) {
        if (((Class1086)this.field_0.field_20.c()).g()) {
            if (!Class1516.method_4(this.field_0)) {
                Class938.field_6.l().d(Class938.field_6.l().a());
                Class1516.method_5(this.field_0, true);
            }
        } else if (Class1516.method_4(this.field_0)) {
            Class1516.method_5(this.field_0, false);
        }
    }
}

