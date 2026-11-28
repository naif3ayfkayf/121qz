/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1382;
import manthe.Class1398;
import manthe.Class968;

class Class262
implements Class968 {
    final Class1398 field_0;
    final Class1398 field_1;

    Class262(Class1398 class1398, Class1398 class13982) {
        this.field_1 = class1398;
        this.field_0 = class13982;
    }

    @Override
    public void b() {
        Class1382 class1382 = new Class1382(this.field_0, Class1398.method_1(this.field_1));
        Class1398.method_2(this.field_1).add(class1382);
        if (Class1398.method_3(this.field_1) == null) {
            Class1398.method_4(this.field_1, class1382);
        }
        this.field_1.M();
    }
}

