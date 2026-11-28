/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class1218;
import manthe.Class33;

class Class230
implements Comparator<Class33> {
    final Class1218 field_0;

    Class230(Class1218 class1218) {
        this.field_0 = class1218;
    }

    public int a(Class33 class33, Class33 class332) {
        if (class33.m() == class332.m()) {
            return 0;
        }
        return class33.m() > class332.m() ? -1 : 1;
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Class33)object, (Class33)object2);
    }
}

