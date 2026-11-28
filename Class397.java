/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import manthe.Class192;
import manthe.Class281;
import manthe.Class349;
import manthe.Class383;
import manthe.Class385;
import manthe.Class404;
import manthe.Class405;
import manthe.Class424;
import manthe.Class460;
import manthe.Class640;

public class Class397
extends Class281 {
    public Class397(Object object) {
        super(object);
    }

    public static int a(int n, Class424 class424) {
        if (Class192.c() >= 23) {
            Class349 class349 = Class349.a(n);
            return Class640.method_9(Class397.a.M().field_109, class349.a(), class424.a());
        }
        return Class640.method_10(Class397.a.M().field_109, n, class424.a());
    }

    public static int a(Class404 class404) {
        return Class640.method_11(Class397.a.M().field_109, class404.a());
    }

    public static float a(Class424 class424, Class405 class405) {
        return Class640.method_12(Class397.a.M().field_109, class424.a(), class405.a());
    }

    public static int a(Class424[] class424Array, Class460 class460) {
        if (Class192.c() >= 23) {
            ArrayList<Object> arrayList = new ArrayList<Object>();
            Class424[] class424Array2 = class424Array;
            int n = class424Array2.length;
            int n6 = 0;
            while (true) {
                if (n6 >= n) {
                    return Class640.method_13(Class397.a.M().field_109, arrayList, class460.a());
                }
                Class424 class424 = class424Array2[n6];
                arrayList.add(class424.a());
                ++n6;
            }
        }
        Object[] objectArray = new Object[class424Array.length];
        int n = 0;
        while (n < class424Array.length) {
            objectArray[n] = class424Array[n].a();
            ++n;
        }
        return Class640.method_14(Class397.a.M().field_109, objectArray, class460.a());
    }

    public static float b(Class424 class424, Class405 class405) {
        return Class640.method_12(Class397.a.M().field_109, class424.a(), class405.a());
    }

    public static Class385 f() {
        return new Class385(Class640.method_15(Class397.a.M().field_109));
    }

    public static void a(Class383 class383, Class424[] class424Array) {
        if (Class192.c() >= 23) {
            ArrayList<Object> arrayList = new ArrayList<Object>();
            Class424[] class424Array2 = class424Array;
            int n = class424Array2.length;
            int n6 = 0;
            while (true) {
                if (n6 >= n) {
                    Class640.method_16(Class397.a.M().field_109, class383.a(), arrayList);
                    return;
                }
                Class424 class424 = class424Array2[n6];
                arrayList.add(class424.a());
                ++n6;
            }
        }
        Object[] objectArray = new Object[class424Array.length];
        int n = 0;
        while (true) {
            if (n >= class424Array.length) {
                Class640.method_17(Class397.a.M().field_109, class383.a(), objectArray);
                return;
            }
            objectArray[n] = class424Array[n].a();
            ++n;
        }
    }
}

