/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1084;
import manthe.Class1131;
import manthe.Class1430;
import manthe.Class189;
import manthe.Class945;

class Class76
implements Class189 {
    final Class1084 field_0;

    Class76(Class1084 class1084) {
        this.field_0 = class1084;
    }

    public void a(Class945 class945) {
        if (Class1084.method_12(this.field_0) && Class1084.method_8(this.field_0) != null) {
            Class1084.method_5(this.field_0, false);
            Class1084.method_13(this.field_0).v().clear();
            Class1084.method_13(this.field_0).a(!(Class1084.method_8(this.field_0) instanceof Class1430));
            Class1084.method_13(this.field_0).b((Class945)Class1084.method_8(this.field_0).m().c());
            Class1084.method_13(this.field_0).b((Class945)Class1084.method_8(this.field_0).q().c());
            Class1084.method_13(this.field_0).b((Class945)Class1084.method_8(this.field_0).k().c());
            for (Class945 class9452 : Class1084.method_13(this.field_0).v()) {
                class9452.c(Class1084.method_13(this.field_0).q());
                if (class9452 instanceof Class1131) {
                    class9452.b(6.0);
                    continue;
                }
                class9452.b(10.0);
            }
        }
    }
}

