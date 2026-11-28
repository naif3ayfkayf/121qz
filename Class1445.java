/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1054;
import manthe.Class1066;
import manthe.Class189;
import manthe.Class945;

class Class1445
implements Class189 {
    final Class1066 field_0;
    final Class1054 field_1;

    Class1445(Class1054 class1054, Class1066 class1066) {
        this.field_1 = class1054;
        this.field_0 = class1066;
    }

    public void a(Class945 class945) {
        if (Class1054.method_4(this.field_1).H() == Class1054.method_4(this.field_1).Z()) {
            this.field_0.b(Class945.field_3);
            return;
        }
        if (Class1054.method_4(this.field_1).H() > Class1054.method_4(this.field_1).Z()) {
            this.field_0.b(new Color(100, 0, 0, 125));
        } else {
            this.field_0.b(new Color(0, 100, 0, 125));
        }
    }
}

