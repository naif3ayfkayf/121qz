/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class192;
import manthe.Class281;
import manthe.Class336;
import manthe.Class341;
import manthe.Class404;
import manthe.Class473;
import manthe.Class476;
import manthe.Class490;
import manthe.Class509;
import manthe.Class654;

public class Class507
extends Class281 {
    public Class507(Object object) {
        super(object);
    }

    public static Class507 a(Class404 class404, Class490 class490) {
        return new Class507(Class507.a.M().field_24.b(class404.a(), class490.a()));
    }

    public static Class507 a(Class476 class476, Class490 class490, Class509 class509, Class473 class473) {
        return new Class507(Class507.a.M().field_24.a(class476.a(), class490.a(), class509.a(), class473.a()));
    }

    public Class404 h() {
        return new Class404(Class507.a.M().field_24.e(this.b));
    }

    public void a(Class404 class404) {
        Class507.a.M().field_24.a(this.b, class404.a());
    }

    public Class490 k() {
        return new Class490(Class507.a.M().field_24.a(this.b));
    }

    public Class476 g() {
        return new Class476(Class654.method_1(Class507.a.M().field_24, this.b));
    }

    public int l() {
        if (Class192.c() == 13) {
            return Class507.a.M().field_24.c(this.b);
        }
        Class473 class473 = new Class473(Class507.a.M().field_24.d(this.b));
        return class473.h();
    }

    public int m() {
        if (Class192.c() == 13) {
            return Class507.a.M().field_24.f(this.b);
        }
        Class473 class473 = new Class473(Class507.a.M().field_24.d(this.b));
        return class473.f();
    }

    public int j() {
        if (Class192.c() == 13) {
            return Class507.a.M().field_24.h(this.b);
        }
        Class473 class473 = new Class473(Class507.a.M().field_24.d(this.b));
        return class473.g();
    }

    public Class341 i() {
        return Class336.t().b(this.l(), this.m(), this.j());
    }

    public int f() {
        if (Class192.c() == 13) {
            return Class507.a.M().field_24.g(this.b);
        }
        return new Class509(Class507.a.M().field_24.b(this.b)).h();
    }
}

