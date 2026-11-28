/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class1254;
import manthe.Class1451;
import manthe.Class336;
import manthe.Class363;
import manthe.Class404;

class Class1244
implements Comparator {
    final Class1451 field_0;

    private Class1244(Class1451 class1451) {
        this.field_0 = class1451;
    }

    public int compare(Object object, Object object2) {
        Class363 class363 = Class336.k();
        return Float.compare(class363.a((Class404)object), class363.a((Class404)object2));
    }

    Class1244(Class1451 class1451, Class1254 class1254) {
        this(class1451);
    }
}

