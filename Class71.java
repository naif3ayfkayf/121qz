/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1304;
import manthe.Class1327;
import manthe.Class1368;
import manthe.Class1516;
import manthe.Class968;

class Class71
implements Class968 {
    final Class1368 field_0;

    Class71(Class1368 class1368) {
        this.field_0 = class1368;
    }

    @Override
    public void b() {
        Class1327 class1327 = Class1516.b(Class1327.class);
        Class1304 class1304 = Class1516.b(Class1304.class);
        if (class1327 == null || class1304 == null) {
            return;
        }
        class1327.a(!class1327.b());
        if (class1327.b()) {
            class1327.ac();
        }
        class1327.c(class1304.d());
        class1327.a(class1304.c());
        class1327.M();
    }
}

