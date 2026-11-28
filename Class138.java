/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1382;
import manthe.Class1398;
import manthe.Class968;

class Class138
implements Class968 {
    final Class1382 field_0;
    final Class1398 field_1;

    Class138(Class1398 class1398, Class1382 class1382) {
        this.field_1 = class1398;
        this.field_0 = class1382;
    }

    @Override
    public void b() {
        if (this.field_0.equals(Class1398.method_3(this.field_1)) && Class1398.method_2(this.field_1).size() > 0) {
            this.field_1.a((Class1382)Class1398.method_2(this.field_1).get(0));
        }
        this.field_1.b(this.field_0);
        this.field_1.M();
    }
}

