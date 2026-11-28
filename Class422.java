/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class192;
import manthe.Class281;
import manthe.Class441;
import manthe.Class711;

public class Class422
extends Class281 {
    public Class422(Object object) {
        super(object);
    }

    public static Class422 a(int n, int n6, int n10) {
        if (Class192.c() >= 23) {
            return Class422.a(Class441.a(n), n6, n10);
        }
        return new Class422(Class711.method_5(Class422.a.M().field_72, n, n6, n10));
    }

    public static Class422 a(Class441 class441, int n, int n6) {
        return new Class422(Class422.a.M().field_72.a(class441.a(), n, n6));
    }

    public int h() {
        return Class711.method_6(Class422.a.M().field_72, this.b);
    }

    public int g() {
        if (Class192.c() >= 23) {
            return new Class441(Class711.method_7(Class422.a.M().field_72, this.b)).g();
        }
        return Class711.method_8(Class422.a.M().field_72, this.b);
    }

    public int f() {
        return Class711.method_9(Class422.a.M().field_72, this.b);
    }
}

