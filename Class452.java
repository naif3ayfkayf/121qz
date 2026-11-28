/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.Class15;
import manthe.Class192;
import manthe.Class422;
import manthe.Class424;
import manthe.Class455;
import manthe.Class620;

public class Class452
extends Class455 {
    public Class452(Object object) {
        super(object);
    }

    public static boolean d(Class424 class424) {
        if (Class192.c() >= 23) {
            return class424.k().d() && class424.k().a(Class15.field_232);
        }
        return (class424.m() & 0x4000) != 0;
    }

    public List c(Class424 class424) {
        return Class620.method_2(Class452.a.M().field_32, this.b, class424.a());
    }

    public List<Class422> f(Class424 class424) {
        ArrayList<Class422> arrayList = new ArrayList<Class422>();
        List list = Class620.method_2(Class452.a.M().field_32, this.b, class424.a());
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            Object e10 = iterator.next();
            arrayList.add(new Class422(e10));
        }
        return arrayList;
    }

    public List e(Class424 class424) {
        return Class620.method_2(Class452.a.M().field_32, this.b, class424.a());
    }

    public List<Class422> b(int n) {
        ArrayList<Class422> arrayList = new ArrayList<Class422>();
        List list = Class620.method_2(Class452.a.M().field_32, this.b, n);
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            Object e10 = iterator.next();
            arrayList.add(new Class422(e10));
        }
        return arrayList;
    }

    @Override
    public String a(Class424 class424) {
        return Class620.method_3(Class452.a.M().field_32, this.b, class424.a());
    }
}

