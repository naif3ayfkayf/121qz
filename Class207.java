/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1025;
import manthe.Class1090;
import manthe.Class1418;
import manthe.Class1516;
import manthe.Class189;
import manthe.Class865;
import manthe.Class945;

class Class207
implements Class189 {
    final Class1516 field_0;
    final Class1025 field_1;
    final Class1090 field_2;

    Class207(Class1090 class1090, Class1516 class1516, Class1025 class1025) {
        this.field_2 = class1090;
        this.field_0 = class1516;
        this.field_1 = class1025;
    }

    public void a(Class945 class945) {
        if (this.field_0.Z()) {
            this.field_2.W().z().b(Class865.field_0);
            this.field_2.a(true);
        } else {
            this.field_2.W().z().b(Class865.field_1);
            this.field_2.a(this.field_2.Y().G());
            if (!this.field_2.e()) {
                this.field_1.a(false);
            }
        }
        if (!this.field_2.W().G()) {
            this.field_2.W().z().b(Color.WHITE);
        } else {
            this.field_2.W().z().b(Class1418.a(this.field_2.W().f(), 45, 240));
        }
    }
}

