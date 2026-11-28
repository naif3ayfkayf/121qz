/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import manthe.Class1067;
import manthe.Class1073;
import manthe.Class1247;

class Class111
implements Class1247 {
    final List field_0;
    final AtomicInteger field_1;
    final Class1073 field_2;

    Class111(Class1073 class1073, List list, AtomicInteger atomicInteger) {
        this.field_2 = class1073;
        this.field_0 = list;
        this.field_1 = atomicInteger;
    }

    @Override
    public void a(int n, int n6, int n10) {
        if (((Class1067)this.field_0.get(0)).e()) {
            return;
        }
        Class1067 class1067 = null;
        for (int i = this.field_0.size() - 1; i > 0; --i) {
            Class1067 class10672 = (Class1067)this.field_0.get(i);
            if (!class10672.e()) continue;
            class1067 = class10672;
            break;
        }
        Class1067 class10673 = null;
        for (Class1067 class10674 : this.field_0) {
            if (!class10674.e()) continue;
            int n11 = this.field_0.indexOf(class10674);
            class10673 = (Class1067)this.field_0.get(n11 - 1);
            break;
        }
        if (class1067 != null && class10673 != null) {
            int n12 = Integer.parseInt(class10673.z().E());
            this.field_1.set(n12 - 1);
            class1067.a(false);
            class10673.a(true);
            return;
        }
    }
}

