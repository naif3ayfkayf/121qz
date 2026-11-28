/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1304;
import manthe.Class1309;
import manthe.Class1358;
import manthe.Class1516;
import manthe.Class968;

class Class1253
implements Class968 {
    final Class1358 field_0;

    Class1253(Class1358 class1358) {
        this.field_0 = class1358;
    }

    @Override
    public void b() {
        Class1309 class1309 = Class1516.b(Class1309.class);
        Class1304 class1304 = Class1516.b(Class1304.class);
        if (class1309 == null || class1304 == null) {
            return;
        }
        class1309.a(!class1309.b());
        if (class1309.b()) {
            class1309.ac();
            class1309.a(1);
        }
        class1309.M();
    }
}

