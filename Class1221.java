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
import manthe.Class424;

class Class1221
implements Comparator {
    final Class1462 field_0;

    private Class1221(Class1462 class1462) {
        this.field_0 = class1462;
    }

    private double method_0(Class404 class404) {
        double d3 = 0.0;
        Object[] objectArray = new Class356(class404.a()).aU().g();
        int n = objectArray.length;
        int n6 = 0;
        while (n6 < n) {
            Object object = objectArray[n6];
            Class424 class424 = new Class424(object);
            d3 += Class200.a(class424);
            ++n6;
        }
        return 130.0;
    }

    public int compare(Object object, Object object2) {
        Class404 class404 = (Class404)object;
        Class404 class4042 = (Class404)object2;
        if (class404.a(Class15.field_3) && class4042.a(Class15.field_3)) {
            return Double.compare(this.method_0(class404), this.method_0(class4042));
        }
        Class363 class363 = Class336.k();
        return Float.compare(class363.a(class404), class363.a(class4042));
    }

    Class1221(Class1462 class1462, Class1230 class1230) {
        this(class1462);
    }
}

