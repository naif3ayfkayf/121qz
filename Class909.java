/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class1493;
import manthe.Class255;
import manthe.Class434;

class Class909
implements Comparator<Class434> {
    final Class1493 field_0;

    Class909(Class1493 class1493) {
        this.field_0 = class1493;
    }

    public int a(Class434 class434, Class434 class4342) {
        return Double.compare(Class255.b(class434.f()), Class255.b(class4342.f()));
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Class434)object, (Class434)object2);
    }
}

