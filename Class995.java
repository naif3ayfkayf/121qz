/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1039;
import manthe.Class1085;
import manthe.Class1247;
import manthe.Class1516;

class Class995
implements Class1247 {
    final Class1039 field_0;
    final Class1085 field_1;

    Class995(Class1085 class1085, Class1039 class1039) {
        this.field_1 = class1085;
        this.field_0 = class1039;
    }

    @Override
    public void a(int n, int n6, int n10) {
        if (n10 != 0) {
            return;
        }
        if (!Class1085.method_2(this.field_1)) {
            this.field_0.b(this.field_1);
        } else {
            Class1516.field_2.a(this.field_1);
        }
    }
}

