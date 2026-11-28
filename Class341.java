/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class192;
import manthe.Class281;
import manthe.Class301;
import manthe.Class303;
import manthe.Class336;
import manthe.Class404;
import manthe.Class433;
import manthe.Class473;
import manthe.Class498;
import manthe.Class551;

public class Class341
extends Class281 {
    public Class341(Object object) {
        super(object);
    }

    public static int a(Class341 class341) {
        return Class341.a.M().field_47.b(class341.a());
    }

    public static Class341 a(String string) {
        Object object = Class341.a.M().field_47.a(string);
        if (object == null) {
            return null;
        }
        return new Class341(object);
    }

    public int g() {
        return Class551.method_12(Class341.a.M().field_47, this.b);
    }

    public Class301 h() {
        if (Class192.c() >= 23) {
            return new Class301(Class551.method_13(Class341.a.M().field_47, this.b, null));
        }
        return new Class301(Class551.method_14(Class341.a.M().field_47, this.b));
    }

    public void a(Class498 class498, int n, int n6, int n10, Class404 class404) {
        Class551.method_15(Class341.a.M().field_47, this.b, class498.a(), n, n6, n10, class404.a());
    }

    public void a(Class498 class498, Class404 class404) {
        Class551.method_16(Class341.a.M().field_47, this.b, class498.a(), class404.a());
    }

    public void a(Class498 class498, Class473 class473, Class404 class404) {
        if (Class192.c() >= 23) {
            return;
        }
        Class551.method_17(Class341.a.M().field_47, this.b, class498.a(), class473.a(), class404.a());
    }

    public Class433 a(Class498 class498, int n, int n6, int n10) {
        if (Class192.c() >= 23) {
            return null;
        }
        return new Class433(Class551.method_18(Class341.a.M().field_47, this.b, class498.a(), n, n6, n10));
    }

    public Boolean a(Class303 class303, boolean bl) {
        return Class341.a.M().field_47.a(this.b, class303, bl);
    }

    public boolean a(int n, boolean bl) {
        return Class551.method_19(Class341.a.M().field_47, this.b, n, bl);
    }

    public int a(int n, int n6, int n10) {
        if (Class192.c() == 13) {
            return Class551.method_20(Class341.a.M().field_47, this.b, Class336.t().a(), n, n6, n10);
        }
        if (Class192.c() == 15) {
            return Class551.method_21(Class341.a.M().field_47, this.b, Class336.t().a(), Class473.a(n, n6, n10).a());
        }
        if (Class192.c() == 23) {
            return Class551.method_22(Class341.a.M().field_47, this.b, Class336.t().a(Class473.a(n, n6, n10)).a());
        }
        return 0;
    }

    public float f() {
        return Class551.method_23(Class341.a.M().field_47, this.b);
    }

    public boolean a(Class303 class303) {
        if (Class192.c() >= 23) {
            return Class341.a.M().field_47.a(this.b, class303.a());
        }
        return Class341.a.M().field_47.e(this.b);
    }

    public boolean b(Class303 class303) {
        if (Class192.c() >= 23) {
            return Class341.a.M().field_47.b(this.b, class303.a());
        }
        return Class341.a.M().field_47.a(this.b);
    }
}

