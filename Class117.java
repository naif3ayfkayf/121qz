/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import manthe.Class1067;
import manthe.Class1073;
import manthe.Class189;
import manthe.Class945;

class Class117
implements Class189 {
    final Class1067 field_0;
    final AtomicInteger field_1;
    final List field_2;
    final Class1073 field_3;

    Class117(Class1073 class1073, Class1067 class1067, AtomicInteger atomicInteger, List list) {
        this.field_3 = class1073;
        this.field_0 = class1067;
        this.field_1 = atomicInteger;
        this.field_2 = list;
    }

    public void a(Class945 class945) {
        this.field_0.z().j(this.field_1.get() + 4 < this.field_2.size() - 1);
        this.field_0.e(this.field_0.z().i());
        if (!this.field_0.z().i()) {
            this.field_0.z().b(Color.WHITE);
        }
    }
}

