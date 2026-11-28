/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class1316;
import manthe.Class1327;

class Class83
implements Comparator<Class1316> {
    final Class1327 field_0;

    Class83(Class1327 class1327) {
        this.field_0 = class1327;
    }

    public int a(Class1316 class1316, Class1316 class13162) {
        if (class1316.f() == class13162.f()) {
            return 0;
        }
        return class1316.f() > class13162.f() ? -1 : 1;
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Class1316)object, (Class1316)object2);
    }
}

