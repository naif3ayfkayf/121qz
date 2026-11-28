/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class220;
import manthe.Class490;
import manthe.Class508;
import manthe.Class509;
import manthe.Class666;

public class Class473
extends Class508 {
    public Class473(Object object) {
        super(object);
    }

    public static Class473 a(Class490 class490) {
        return new Class473(Class473.a.M().field_28.d(class490.a()));
    }

    public static Class473 a(Class220 class220) {
        return Class473.a(class220.d(), class220.c(), class220.a());
    }

    public static Class473 a(int n, int n6, int n10) {
        return new Class473(Class473.a.M().field_28.a(n, n6, n10));
    }

    public static Class473 a(double d3, double d4, double d5) {
        return new Class473(Class473.a.M().field_28.a(d3, d4, d5));
    }

    public Class473 b(int n, int n6, int n10) {
        return Class473.a(this.h() + n, this.f() + n6, this.g() + n10);
    }

    public Class473 l() {
        return new Class473(Class666.method_6(Class473.a.M().field_28, this.b));
    }

    public Class473 k() {
        return new Class473(Class666.method_7(Class473.a.M().field_28, this.b));
    }

    public Class473 n() {
        return new Class473(Class666.method_8(Class473.a.M().field_28, this.b));
    }

    public Class473 j() {
        return new Class473(Class666.method_9(Class473.a.M().field_28, this.b));
    }

    public Class473 i() {
        return new Class473(Class666.method_10(Class473.a.M().field_28, this.b));
    }

    public Class473 m() {
        return new Class473(Class666.method_11(Class473.a.M().field_28, this.b));
    }

    public Class473 a(Class509 class509) {
        return new Class473(Class473.a.M().field_28.a(this.b, class509.a(), 1));
    }

    @Override
    public String toString() {
        return this.h() + " " + this.f() + " " + this.g();
    }
}

