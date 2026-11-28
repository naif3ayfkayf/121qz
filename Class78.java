/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class1230;
import manthe.Class1462;
import manthe.Class390;
import manthe.Class404;

class Class78
implements Comparator<Class404> {
    final Class1462 field_0;

    private Class78(Class1462 class1462) {
        this.field_0 = class1462;
    }

    private float method_0(Class404 class404) {
        Class390 class390 = new Class390(class404.a());
        return class390.aD();
    }

    public int a(Class404 class404, Class404 class4042) {
        return Float.compare(this.method_0(class404), this.method_0(class4042));
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Class404)object, (Class404)object2);
    }

    Class78(Class1462 class1462, Class1230 class1230) {
        this(class1462);
    }
}

