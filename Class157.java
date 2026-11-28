/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class1230;
import manthe.Class1462;
import manthe.Class15;
import manthe.Class200;
import manthe.Class336;
import manthe.Class356;
import manthe.Class363;
import manthe.Class404;
import manthe.Class422;
import manthe.Class441;

class Class157
implements Comparator {
    final Class1462 field_0;

    private Class157(Class1462 class1462) {
        this.field_0 = class1462;
    }

    private float method_0(Class404 class404) {
        float f10 = 0.0f;
        Class356 class356 = new Class356(class404.a());
        if (class356.aG().d()) {
            Class422 class422;
            f10 += Class200.b(class356.aG());
            if (class356.a(Class441.o()) && (class422 = class356.b(Class441.o())).f() > 0) {
                f10 = (float)((double)f10 * (1.375 * (double)class422.h()));
            }
        }
        return f10;
    }

    public int compare(Object object, Object object2) {
        Class404 class404 = (Class404)object;
        Class404 class4042 = (Class404)object2;
        if (class404.a(Class15.field_3) && class4042.a(Class15.field_3)) {
            return Float.compare(this.method_0((Class404)object), this.method_0((Class404)object2));
        }
        Class363 class363 = Class336.k();
        return Float.compare(class363.a(class404), class363.a(class4042));
    }

    Class157(Class1462 class1462, Class1230 class1230) {
        this(class1462);
    }
}

