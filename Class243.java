/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1240;
import manthe.Class1467;
import manthe.Class169;
import manthe.Class96;

class Class243
implements Class96 {
    final Class1467 field_0;

    Class243(Class1467 class1467) {
        this.field_0 = class1467;
    }

    @Override
    public void a(Class169 class169) {
        Iterator iterator = Class1467.method_1(this.field_0).iterator();
        while (true) {
            if (!iterator.hasNext()) {
                Class1467.method_1(this.field_0).clear();
                return;
            }
            Class1240 class1240 = (Class1240)iterator.next();
            class1240.a();
        }
    }
}

