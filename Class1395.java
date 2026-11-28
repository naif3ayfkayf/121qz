/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class1483;
import manthe.Class15;
import manthe.Class200;
import manthe.Class336;
import manthe.Class356;
import manthe.Class363;
import manthe.Class390;
import manthe.Class404;
import manthe.Class422;
import manthe.Class441;
import manthe.Class855;

class Class1395
implements Comparator<Class404> {
    final Class1483 field_0;

    private Class1395(Class1483 class1483) {
        this.field_0 = class1483;
    }

    private float method_0(Class404 class404) {
        float f10 = 0.0f;
        Class356 class356 = new Class356(class404.a());
        if (this.field_0.field_3.u().booleanValue()) {
            float f11 = new Class390(class404.a()).aD();
            f10 += (Float.isNaN(f11) ? 0.0f : f11) / 5.0f;
        }
        if (class356.aG().d()) {
            Class422 class422;
            f10 += Class200.b(class356.aG());
            if (class356.a(Class441.o()) && (class422 = class356.b(Class441.o())).f() > 0) {
                f10 = (float)((double)f10 * (1.375 * (double)class422.h()));
            }
        }
        return f10;
    }

    public int a(Class404 class404, Class404 class4042) {
        if (class404.a(Class15.field_3) && class4042.a(Class15.field_3)) {
            return Float.compare(this.method_0(class404), this.method_0(class4042));
        }
        Class363 class363 = Class336.k();
        return Float.compare(class363.a(class404), class363.a(class4042));
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Class404)object, (Class404)object2);
    }

    Class1395(Class1483 class1483, Class855 class855) {
        this(class1483);
    }
}

