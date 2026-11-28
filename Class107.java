/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1316;
import manthe.Class1359;
import manthe.Class1516;
import manthe.Class968;

class Class107
implements Class968 {
    final Class1316 field_0;
    final Class1359 field_1;

    Class107(Class1359 class1359, Class1316 class1316) {
        this.field_1 = class1359;
        this.field_0 = class1316;
    }

    @Override
    public void b() {
        if (Class1359.method_0(this.field_1) != null) {
            Class1359.method_0(this.field_1).b();
        }
        Class1516.a(this.field_0.getClass());
    }
}

