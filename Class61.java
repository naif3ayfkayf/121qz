/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class1486;
import manthe.Class363;
import manthe.Class404;

class Class61
implements Comparator<Class404> {
    final Class363 field_0;
    final Class1486 field_1;

    Class61(Class1486 class1486, Class363 class363) {
        this.field_1 = class1486;
        this.field_0 = class363;
    }

    public int a(Class404 class404, Class404 class4042) {
        return Double.compare(this.field_0.a(class4042), this.field_0.a(class404));
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Class404)object, (Class404)object2);
    }
}

