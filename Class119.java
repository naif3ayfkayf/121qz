/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import java.util.List;
import manthe.Class1201;
import manthe.Class1484;
import manthe.Class424;
import manthe.Class434;
import manthe.Class938;

class Class119
implements Comparator<Integer> {
    final List field_0;
    final Class1201 field_1;

    Class119(Class1201 class1201, List list) {
        this.field_1 = class1201;
        this.field_0 = list;
    }

    public int a(Integer n, Integer n6) {
        try {
            Class424 class424 = ((Class434)this.field_0.get(n)).f();
            Class424 class4242 = ((Class434)this.field_0.get(n6)).f();
            double d3 = Class1484.b(class424);
            double d4 = Class1484.b(class4242);
            return Double.compare(d3, d4);
        }
        catch (Exception exception) {
            Class938.a(exception);
            return 0;
        }
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Integer)object, (Integer)object2);
    }
}

