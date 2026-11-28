/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class192;
import manthe.Class220;
import manthe.Class281;
import manthe.Class356;
import manthe.Class363;
import manthe.Class404;
import manthe.Class421;
import manthe.Class424;
import manthe.Class430;
import manthe.Class436;
import manthe.Class473;
import manthe.Class490;
import manthe.Class492;
import manthe.Class494;
import manthe.Class498;
import manthe.Class509;
import manthe.Class576;

public class Class333
extends Class281 {
    public Class333(Object object) {
        super(object);
    }

    public float j() {
        return Class333.a.M().field_20.a(this.b);
    }

    public boolean i() {
        return false;
    }

    public Class424 a(int n, int n6, int n10, int n11, Class356 class356) {
        if (Class192.c() >= 23) {
            return new Class424(Class333.a.M().field_20.a(this.b, n, n6, n10, Class430.field_0[n11].a(), class356.a()));
        }
        return new Class424(Class333.a.M().field_20.a(this.b, n, n6, n10, n11, class356.a()));
    }

    public boolean a(Class356 class356, Class498 class498, Class424 class424) {
        if (Class192.c() >= 23) {
            Class421 class421 = new Class421(Class333.a.M().field_20.b(this.b, class356.a(), class498.a(), Class492.f().a()));
            return class421.equals(Class421.f());
        }
        return Class333.a.M().field_20.a(this.b, class356.a(), class498.a(), class424.a());
    }

    public void a(Class356 class356) {
        Class333.a.M().field_20.a(this.b, class356.a());
    }

    public boolean a(Class363 class363, Class494 class494, Class424 class424, Class220 class220, Class509 class509, Class490 class490) {
        if (Class192.c() <= 13) {
            return Class333.a.M().field_20.a(this.b, class363.a(), class494.a(), class424.a(), class220.d(), class220.c(), class220.a(), class509.h(), class490.a());
        }
        if (Class192.c() >= 23) {
            Boolean bl = Class333.a.M().field_20.b(this.b, class363.a(), class494.a(), Class473.a(class220).a(), class509.a(), class490.a(), Class492.f().a());
            Class421 class421 = new Class421(bl);
            return class421.equals(Class421.f());
        }
        return Class333.a.M().field_20.a(this.b, class363.a(), class494.a(), class424.a(), Class473.a(class220).a(), class509.a(), class490.a());
    }

    public void a(Class356 class356, Class404 class404) {
        Class576.method_4(Class333.a.M().field_20, this.b, class356.a(), class404.a());
    }

    public void f() {
        Class576.method_5(Class333.a.M().field_20, this.b);
    }

    public void h() {
        Class333.a.M().field_20.c(this.b);
    }

    public Class436 k() {
        return new Class436(Class576.method_6(Class333.a.M().field_20, this.b));
    }

    public boolean g() {
        return Class576.method_7(Class333.a.M().field_20, this.b);
    }
}

