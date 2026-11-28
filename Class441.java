/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import manthe.Class192;
import manthe.Class281;
import manthe.Class390;
import manthe.Class684;

public class Class441
extends Class281 {
    public Class441(Object object) {
        super(object);
    }

    public static Class441 q() {
        if (Class192.c() >= 23) {
            return new Class441(Class684.method_17(Class441.a.M().field_71, 1));
        }
        return new Class441(Class684.method_18(Class441.a.M().field_71));
    }

    public static Class441 h() {
        if (Class192.c() >= 23) {
            return new Class441(Class684.method_17(Class441.a.M().field_71, 2));
        }
        return new Class441(Class684.method_19(Class441.a.M().field_71));
    }

    public static Class441 o() {
        if (Class192.c() >= 23) {
            return new Class441(Class684.method_17(Class441.a.M().field_71, 5));
        }
        return new Class441(Class441.a.M().field_71.d());
    }

    public static Class441 m() {
        if (Class192.c() >= 23) {
            return new Class441(Class684.method_17(Class441.a.M().field_71, 6));
        }
        return new Class441(Class684.method_20(Class441.a.M().field_71));
    }

    public static Class441 f() {
        if (Class192.c() >= 23) {
            return new Class441(Class684.method_17(Class441.a.M().field_71, 10));
        }
        return new Class441(Class684.method_21(Class441.a.M().field_71));
    }

    public static Class441 l() {
        if (Class192.c() >= 23) {
            return new Class441(Class684.method_17(Class441.a.M().field_71, 11));
        }
        return new Class441(Class684.method_22(Class441.a.M().field_71));
    }

    public static Class441 n() {
        if (Class192.c() >= 23) {
            return new Class441(Class684.method_17(Class441.a.M().field_71, 12));
        }
        return new Class441(Class684.method_23(Class441.a.M().field_71));
    }

    public static Class441 k() {
        if (Class192.c() >= 23) {
            return new Class441(Class684.method_17(Class441.a.M().field_71, 8));
        }
        return new Class441(Class684.method_24(Class441.a.M().field_71));
    }

    public static Class441 a(int n) {
        if (Class192.c() >= 23) {
            return new Class441(Class684.method_17(Class441.a.M().field_71, n));
        }
        return Class441.i()[n];
    }

    public static Class441 s() {
        if (Class192.c() >= 23) {
            return new Class441(Class684.method_17(Class441.a.M().field_71, 15));
        }
        return new Class441(Class684.method_25(Class441.a.M().field_71));
    }

    public static Class441[] i() {
        if (Class192.c() >= 23) {
            Iterable iterable = (Iterable)Class684.method_26(Class441.a.M().field_71);
            ArrayList<Class441> arrayList = new ArrayList<Class441>();
            arrayList.add(null);
            Iterator iterator = iterable.iterator();
            while (true) {
                if (!iterator.hasNext()) {
                    return arrayList.toArray(new Class441[arrayList.size()]);
                }
                Object t = iterator.next();
                Class441 class441 = new Class441(t);
                arrayList.add(class441);
            }
        }
        Object[] objectArray = Class684.method_27(Class441.a.M().field_71);
        Class441[] class441Array = new Class441[objectArray.length];
        int n = 0;
        while (n < objectArray.length) {
            class441Array[n] = new Class441(objectArray[n]);
            ++n;
        }
        return class441Array;
    }

    public boolean p() {
        return Class684.method_28(Class441.a.M().field_71, this.b);
    }

    public int j() {
        return Class684.method_29(Class441.a.M().field_71, this.b);
    }

    public boolean r() {
        return Class684.method_30(Class441.a.M().field_71, this.b);
    }

    public int g() {
        if (Class192.c() >= 23) {
            return Class684.method_31(Class441.a.M().field_71, this.a());
        }
        return Class684.method_32(Class441.a.M().field_71, this.b);
    }

    public void a(Class390 class390, Object object, int n) {
        Class684.method_33(Class441.a.M().field_71, this.b, class390.a(), object, n);
    }
}

