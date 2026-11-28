/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import manthe.Class1067;
import manthe.Class1073;
import manthe.Class1247;

class Class222
implements Class1247 {
    final AtomicInteger field_0;
    final List field_1;
    final Class1073 field_2;

    Class222(Class1073 class1073, AtomicInteger atomicInteger, List list) {
        this.field_2 = class1073;
        this.field_0 = atomicInteger;
        this.field_1 = list;
    }

    @Override
    public void a(int n, int n6, int n10) {
        if (this.field_0.get() + 4 >= this.field_1.size() - 1) {
            return;
        }
        Class1067 class1067 = null;
        for (Class1067 class10672 : this.field_1) {
            if (!class10672.e()) continue;
            class1067 = class10672;
            break;
        }
        if (class1067 == null) {
            return;
        }
        int n11 = Integer.parseInt(class1067.z().E());
        this.field_0.set(n11);
        class1067.a(false);
        ((Class1067)this.field_1.get(this.field_0.get() + 4)).a(true);
    }
}

