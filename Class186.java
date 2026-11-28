/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import manthe.Class192;
import manthe.Class341;
import manthe.Class424;
import manthe.Class455;
import manthe.Class480;

public class Class186 {
    private static int method_0(String string, Class455 class455) {
        Object object;
        if (class455.e()) {
            return -1;
        }
        Class424 class424 = Class424.a(class455);
        if (class424.e()) {
            return -1;
        }
        List list = new ArrayList();
        if (Class192.c() >= 23) {
            list = (List)Class480.f().a();
        }
        class455.a(class455, list);
        if (list.size() > 0) {
            object = list.iterator();
            while (object.hasNext()) {
                Object e10 = object.next();
                Class424 class4242 = new Class424(e10);
                if (!class4242.j().equalsIgnoreCase(string)) continue;
                return class4242.m();
            }
        }
        if (((String)(object = class424.j().toLowerCase())).equalsIgnoreCase(string)) {
            return class424.m();
        }
        return -1;
    }

    public static int[] a(String string) {
        Object object;
        int[] nArray = new int[]{0, 0};
        Map map = Class455.i();
        if (map != null) {
            object = map.keySet();
            Iterator iterator = object.iterator();
            while (iterator.hasNext()) {
                Object k = iterator.next();
                Object v = map.get(k);
                Class341 class341 = new Class341(k);
                Class455 class455 = new Class455(v);
                int n = Class186.method_0(string, class455);
                if (n == -1) continue;
                nArray[0] = Class341.a(class341);
                nArray[1] = n;
            }
        }
        if ((object = Class341.a(string.replace(" ", "_"))) != null) {
            nArray[0] = Class341.a((Class341)object);
        }
        return nArray;
    }
}

