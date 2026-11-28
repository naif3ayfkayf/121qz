/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import manthe.Class1493;
import manthe.Class422;
import manthe.Class424;
import manthe.Class434;
import manthe.Class452;

class Class258
implements Comparator<Class434> {
    final Class1493 field_0;

    Class258(Class1493 class1493) {
        this.field_0 = class1493;
    }

    public int a(Class434 class434, Class434 class4342) {
        Class424 class424 = class434.f();
        Class424 class4242 = class4342.f();
        List<Class422> list = new Class452(class424.k()).f(class424);
        List<Class422> list2 = new Class452(class4242.k()).f(class4242);
        int n = 0;
        Iterator<Class422> iterator = list.iterator();
        block0: while (iterator.hasNext()) {
            Class422 class422 = iterator.next();
            int n6 = class422.g();
            Iterator<Class422> iterator2 = list2.iterator();
            while (true) {
                if (!iterator2.hasNext()) continue block0;
                Class422 class4222 = iterator2.next();
                int n10 = class4222.g();
                if (n6 != n10) continue;
                n += Integer.compare(class422.h(), class4222.h());
            }
            break;
        }
        return n;
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Class434)object, (Class434)object2);
    }
}

