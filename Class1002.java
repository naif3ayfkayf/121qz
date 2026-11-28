/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.List;
import manthe.Class1067;
import manthe.Class1073;
import manthe.Class189;
import manthe.Class945;

class Class1002
implements Class189 {
    final Class1067 field_0;
    final List field_1;
    final Class1073 field_2;

    Class1002(Class1073 class1073, Class1067 class1067, List list) {
        this.field_2 = class1073;
        this.field_0 = class1067;
        this.field_1 = list;
    }

    public void a(Class945 class945) {
        this.field_0.z().j(!((Class1067)this.field_1.get(0)).e());
        this.field_0.e(this.field_0.z().i());
        if (!this.field_0.z().i()) {
            this.field_0.z().b(Color.WHITE);
        }
    }
}

