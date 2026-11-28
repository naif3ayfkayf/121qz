/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class1483;
import manthe.Class390;
import manthe.Class404;
import manthe.Class855;

class Class1187
implements Comparator<Class404> {
    final Class1483 field_0;

    private Class1187(Class1483 class1483) {
        this.field_0 = class1483;
    }

    private float method_0(Class404 class404) {
        Class390 class390 = new Class390(class404.a());
        float f10 = class390.aD();
        if (Float.isNaN(f10)) {
            f10 = 0.0f;
        }
        if (this.field_0.field_3.u().booleanValue() && class390.aN() > 4) {
            f10 += (float)class390.aN();
        }
        return f10;
    }

    public int a(Class404 class404, Class404 class4042) {
        return Float.compare(this.method_0(class404), this.method_0(class4042));
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Class404)object, (Class404)object2);
    }

    Class1187(Class1483 class1483, Class855 class855) {
        this(class1483);
    }
}

