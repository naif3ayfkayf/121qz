/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1513;
import manthe.Class189;
import manthe.Class336;
import manthe.Class945;

class Class235
implements Class189 {
    final Class1513 field_0;

    Class235(Class1513 class1513) {
        this.field_0 = class1513;
    }

    public void a(Class945 class945) {
        if (!this.field_0.N()) {
            return;
        }
        if (Class1513.method_1(this.field_0).v().equals(Class1513.method_0(this.field_0))) {
            Class336.k().f(16);
        } else if (Class1513.method_2(this.field_0) != -1.0f) {
            Class336.s().b(Class1513.method_2(this.field_0));
        }
    }
}

