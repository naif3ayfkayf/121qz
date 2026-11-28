/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1067;
import manthe.Class1084;
import manthe.Class189;
import manthe.Class945;

class Class864
implements Class189 {
    final Class1067 field_0;
    final Class1084 field_1;

    Class864(Class1084 class1084, Class1067 class1067) {
        this.field_1 = class1084;
        this.field_0 = class1067;
    }

    public void a(Class945 class945) {
        if (Class1084.method_14(this.field_1)) {
            this.field_0.z().a("Update");
        } else {
            this.field_0.z().a("Add");
        }
    }
}

