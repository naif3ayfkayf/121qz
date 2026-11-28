/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class1230;
import manthe.Class1462;
import manthe.Class336;
import manthe.Class363;
import manthe.Class404;
import manthe.Class971;

class Class1318
implements Comparator {
    final Class1462 field_0;

    private Class1318(Class1462 class1462) {
        this.field_0 = class1462;
    }

    public int compare(Object object, Object object2) {
        Class363 class363 = Class336.k();
        return Integer.compare(Class971.b(class363, (Class404)object), Class971.b(class363, (Class404)object2));
    }

    Class1318(Class1462 class1462, Class1230 class1230) {
        this(class1462);
    }
}

