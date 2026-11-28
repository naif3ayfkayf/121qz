/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class1459;
import manthe.Class363;
import manthe.Class390;

class Class892
implements Comparator<Class390> {
    final Class363 field_0;
    final Class1459 field_1;

    Class892(Class1459 class1459, Class363 class363) {
        this.field_1 = class1459;
        this.field_0 = class363;
    }

    public int a(Class390 class390, Class390 class3902) {
        double d3;
        double d4 = class390.a(this.field_0);
        if (d4 == (d3 = (double)class3902.a(this.field_0))) {
            return 0;
        }
        return d4 > d3 ? 1 : -1;
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Class390)object, (Class390)object2);
    }
}

