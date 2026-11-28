/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1094;
import manthe.Class1405;
import manthe.Class189;
import manthe.Class945;

class Class1255
implements Class189 {
    final Class1405 field_0;
    final Class1094 field_1;

    Class1255(Class1094 class1094, Class1405 class1405) {
        this.field_1 = class1094;
        this.field_0 = class1405;
    }

    public void a(Class945 class945) {
        if (this.field_0.L()) {
            this.field_1.H.d(Color.WHITE);
        } else {
            this.field_1.H.d(Color.GRAY);
        }
    }
}

