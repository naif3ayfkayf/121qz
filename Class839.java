/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class1070;
import manthe.Class356;
import manthe.Class363;

class Class839
implements Comparator<Class356> {
    final Class363 field_0;
    final Class1070 field_1;

    Class839(Class1070 class1070, Class363 class363) {
        this.field_1 = class1070;
        this.field_0 = class363;
    }

    public int a(Class356 class356, Class356 class3562) {
        return (int)class356.a(this.field_0) - (int)class3562.a(this.field_0);
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Class356)object, (Class356)object2);
    }
}

