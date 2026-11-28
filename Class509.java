/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class192;
import manthe.Class281;
import manthe.Class508;
import manthe.Class709;

public class Class509
extends Class281 {
    public Class509(Object object) {
        super(object);
    }

    public static Class509[] f() {
        Object[] objectArray = Class192.c() > 13 ? Class509.a.M().field_161.e() : Class509.a.M().field_161.d();
        Class509[] class509Array = new Class509[6];
        int n = 0;
        while (n < objectArray.length) {
            class509Array[n] = new Class509(objectArray[n]);
            ++n;
        }
        return class509Array;
    }

    public int h() {
        if (Class192.c() > 13) {
            return Class509.a.M().field_161.d(this.b);
        }
        return Class709.method_5(Class509.a.M().field_161, this.b);
    }

    public Class509 g() {
        if (Class192.c() > 13) {
            return new Class509(Class509.a.M().field_161.c(this.b));
        }
        return Class509.f()[Class709.method_6(Class509.a.M().field_161, this.b)];
    }

    public Class508 l() {
        return new Class508(Class509.a.M().field_161.h(this.b));
    }

    public String m() {
        return String.valueOf(Class509.a.M().field_161.f(this.b));
    }

    public int i() {
        return Class709.method_7(Class509.a.M().field_161, this.b);
    }

    public int j() {
        return Class709.method_8(Class509.a.M().field_161, this.b);
    }

    public int k() {
        return Class709.method_9(Class509.a.M().field_161, this.b);
    }
}

