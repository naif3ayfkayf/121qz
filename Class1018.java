/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import manthe.Class1066;
import manthe.Class1067;
import manthe.Class1073;
import manthe.Class1247;

class Class1018
implements Class1247 {
    final List field_0;
    final Class1067 field_1;
    final Class1066 field_2;
    final AtomicInteger field_3;
    final int field_4;
    final Class1073 field_5;

    Class1018(Class1073 class1073, List list, Class1067 class1067, Class1066 class1066, AtomicInteger atomicInteger, int n) {
        this.field_5 = class1073;
        this.field_0 = list;
        this.field_1 = class1067;
        this.field_2 = class1066;
        this.field_3 = atomicInteger;
        this.field_4 = n;
    }

    @Override
    public void a(int n, int n6, int n10) {
        Iterator iterator = this.field_0.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                this.field_2.v().get(this.field_3.get()).a(false);
                this.field_2.v().get(this.field_4).a(true);
                this.field_2.u().b();
                this.field_3.set(this.field_4);
                return;
            }
            Class1067 class1067 = (Class1067)iterator.next();
            if (class1067 == this.field_1) {
                class1067.z().j(true);
                class1067.e(true);
                continue;
            }
            class1067.z().j(false);
            class1067.z().b(Color.WHITE);
            class1067.e(false);
        }
    }
}

