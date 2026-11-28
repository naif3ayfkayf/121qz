/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class1484;
import manthe.Class255;
import manthe.Class424;

class Class1263
implements Comparator<Class424> {
    final Class1484 field_0;

    Class1263(Class1484 class1484) {
        this.field_0 = class1484;
    }

    public int a(Class424 class424, Class424 class4242) {
        return Double.compare(Class255.c(class424), Class255.c(class4242));
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Class424)object, (Class424)object2);
    }
}

