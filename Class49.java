/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class1025;
import manthe.Class954;

class Class49
implements Comparator<Class1025> {
    final Class954 field_0;

    Class49(Class954 class954) {
        this.field_0 = class954;
    }

    public int a(Class1025 class1025, Class1025 class10252) {
        if (class1025.b() == class10252.b()) {
            return 0;
        }
        return class1025.b() > class10252.b() ? -1 : 1;
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Class1025)object, (Class1025)object2);
    }
}

