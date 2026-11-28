/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import manthe.V;
import manthe.cy_0;
import manthe.iZ;

public class e5
extends cy_0 {
    public e5(Object object) {
        super(object);
    }

    public static e5 m() {
        return e5.a(0);
    }

    public static e5 r() {
        return e5.a(34);
    }

    public static e5 f() {
        return e5.a(16);
    }

    public static e5 g() {
        return e5.a(20);
    }

    public static e5 s() {
        return e5.a(32);
    }

    public static e5 i() {
        return e5.a(2);
    }

    public static e5 t() {
        return e5.a(48);
    }

    public static e5 u() {
        return e5.a(50);
    }

    public static e5 p() {
        return e5.a(49);
    }

    public static e5 q() {
        return e5.a(35);
    }

    public static e5 o() {
        return e5.a(51);
    }

    public static e5 h() {
        return e5.a(7);
    }

    public static e5 v() {
        return e5.a(19);
    }

    public static e5 j() {
        return e5.a(1);
    }

    public static e5 n() {
        return e5.a(3);
    }

    public static e5[] k() {
        if (V.c() >= 23) {
            Iterable iterable = (Iterable)iZ.a(e5.a.M().bE);
            ArrayList<e5> arrayList = new ArrayList<e5>();
            Iterator iterator = iterable.iterator();
            while (true) {
                if (!iterator.hasNext()) {
                    return arrayList.toArray(new e5[arrayList.size()]);
                }
                Object t = iterator.next();
                e5 e52 = new e5(t);
                arrayList.add(e52);
            }
        }
        Object[] objectArray = iZ.b(e5.a.M().bE);
        e5[] e5Array = new e5[objectArray.length];
        int n = 0;
        while (n < objectArray.length) {
            e5Array[n] = new e5(objectArray[n]);
            ++n;
        }
        return e5Array;
    }

    public static e5 a(int n) {
        if (V.c() >= 23) {
            return new e5(iZ.a(e5.a.M().bE, n));
        }
        e5[] e5Array = e5.k();
        int n6 = e5Array.length;
        int n10 = 0;
        while (n10 < n6) {
            e5 e52 = e5Array[n10];
            if (e52 != null && !e52.e() && e52.l() == n) {
                return e52;
            }
            ++n10;
        }
        return null;
    }

    public String b(int n) {
        return iZ.a(e5.a.M().bE, this.b, n);
    }

    public int l() {
        if (V.c() >= 23) {
            return iZ.a(e5.a.M().bE, this.b);
        }
        return iZ.b(e5.a.M().bE, this.b);
    }
}

