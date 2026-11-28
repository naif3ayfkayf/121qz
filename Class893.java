/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class1487;
import manthe.Class336;
import manthe.Class363;
import manthe.Class404;
import manthe.Class949;

class Class893
implements Comparator {
    final Class1487 field_0;

    private Class893(Class1487 class1487) {
        this.field_0 = class1487;
    }

    public int compare(Object object, Object object2) {
        Class363 class363 = Class336.k();
        return Float.compare(class363.a((Class404)object), class363.a((Class404)object2));
    }

    Class893(Class1487 class1487, Class949 class949) {
        this(class1487);
    }
}

