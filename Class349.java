/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import manthe.Class192;
import manthe.Class281;
import manthe.Class626;

public class Class349
extends Class281 {
    public Class349(Object object) {
        super(object);
    }

    public static Class349 m() {
        return Class349.a(0);
    }

    public static Class349 r() {
        return Class349.a(34);
    }

    public static Class349 f() {
        return Class349.a(16);
    }

    public static Class349 g() {
        return Class349.a(20);
    }

    public static Class349 s() {
        return Class349.a(32);
    }

    public static Class349 i() {
        return Class349.a(2);
    }

    public static Class349 t() {
        return Class349.a(48);
    }

    public static Class349 u() {
        return Class349.a(50);
    }

    public static Class349 p() {
        return Class349.a(49);
    }

    public static Class349 q() {
        return Class349.a(35);
    }

    public static Class349 o() {
        return Class349.a(51);
    }

    public static Class349 h() {
        return Class349.a(7);
    }

    public static Class349 v() {
        return Class349.a(19);
    }

    public static Class349 j() {
        return Class349.a(1);
    }

    public static Class349 n() {
        return Class349.a(3);
    }

    public static Class349[] k() {
        if (Class192.c() >= 23) {
            Iterable iterable = (Iterable)Class626.method_6(Class349.a.M().field_111);
            ArrayList<Class349> arrayList = new ArrayList<Class349>();
            Iterator iterator = iterable.iterator();
            while (true) {
                if (!iterator.hasNext()) {
                    return arrayList.toArray(new Class349[arrayList.size()]);
                }
                Object t = iterator.next();
                Class349 class349 = new Class349(t);
                arrayList.add(class349);
            }
        }
        Object[] objectArray = Class626.method_7(Class349.a.M().field_111);
        Class349[] class349Array = new Class349[objectArray.length];
        int n = 0;
        while (n < objectArray.length) {
            class349Array[n] = new Class349(objectArray[n]);
            ++n;
        }
        return class349Array;
    }

    public static Class349 a(int n) {
        if (Class192.c() >= 23) {
            return new Class349(Class626.method_8(Class349.a.M().field_111, n));
        }
        Class349[] class349Array = Class349.k();
        int n6 = class349Array.length;
        int n10 = 0;
        while (n10 < n6) {
            Class349 class349 = class349Array[n10];
            if (class349 != null && !class349.e() && class349.l() == n) {
                return class349;
            }
            ++n10;
        }
        return null;
    }

    public String b(int n) {
        return Class626.method_9(Class349.a.M().field_111, this.b, n);
    }

    public int l() {
        if (Class192.c() >= 23) {
            return Class626.method_10(Class349.a.M().field_111, this.b);
        }
        return Class626.method_11(Class349.a.M().field_111, this.b);
    }
}

