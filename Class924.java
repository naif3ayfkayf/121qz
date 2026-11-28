/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class1483;
import manthe.Class15;
import manthe.Class336;
import manthe.Class363;
import manthe.Class390;
import manthe.Class404;
import manthe.Class855;
import manthe.Class971;

class Class924
implements Comparator<Class404> {
    final Class1483 field_0;

    private Class924(Class1483 class1483) {
        this.field_0 = class1483;
    }

    private double method_0(Class404 class404) {
        Class363 class363 = Class336.k();
        double d3 = (float)(Class971.b(class363, class404) + Class971.a((Class404)class363, class404)) + class363.a(class404);
        if (this.field_0.field_3.u().booleanValue() && class404.a(Class15.field_15)) {
            Class390 class390 = new Class390(class404.a());
            float f10 = class390.aD();
            d3 += (double)((Float.isNaN(f10) ? 0.0f : f10) / 2.0f);
            if (class390.aN() > 4) {
                d3 += (double)class390.aN();
            }
        }
        return d3;
    }

    public int a(Class404 class404, Class404 class4042) {
        return Double.compare(this.method_0(class404), this.method_0(class4042));
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Class404)object, (Class404)object2);
    }

    Class924(Class1483 class1483, Class855 class855) {
        this(class1483);
    }
}

