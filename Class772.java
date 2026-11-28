/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import manthe.Class1067;
import manthe.Class1073;
import manthe.Class189;
import manthe.Class945;

class Class772
implements Class189 {
    final List field_0;
    final Class1067 field_1;
    final Class1067 field_2;
    final Class1073 field_3;

    Class772(Class1073 class1073, List list, Class1067 class1067, Class1067 class10672) {
        this.field_3 = class1073;
        this.field_0 = list;
        this.field_1 = class1067;
        this.field_2 = class10672;
    }

    public void a(Class945 class945) {
        Class1067 class1067 = null;
        for (Class1067 class10672 : this.field_0) {
            if (!class10672.z().i()) continue;
            class1067 = class10672;
            break;
        }
        if (class1067 == null) {
            return;
        }
        String string = class1067.z().E();
        int n = this.field_0.size();
        String string2 = (String)string + "/" + n;
        this.field_1.b(string2);
        this.field_1.z().b(string2);
        this.field_2.b(string2);
        this.field_2.z().b(string2);
    }
}

