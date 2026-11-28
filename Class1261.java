/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1072;
import manthe.Class1084;
import manthe.Class189;
import manthe.Class945;

class Class1261
implements Class189 {
    final Class1072 field_0;
    final Class1084 field_1;

    Class1261(Class1084 class1084, Class1072 class1072) {
        this.field_1 = class1084;
        this.field_0 = class1072;
    }

    public void a(Class945 class945) {
        if (Class1084.method_8(this.field_1) != null) {
            this.field_0.a(Class1084.method_8(this.field_1).l());
        } else {
            this.field_0.a("N/A");
        }
    }
}

