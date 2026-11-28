/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class192;
import manthe.Class281;
import manthe.Class287;
import manthe.Class303;
import manthe.Class336;
import manthe.Class415;
import manthe.Class428;
import manthe.Class450;
import manthe.Class455;
import manthe.Class473;
import manthe.Class494;
import manthe.Class597;

public class Class424
extends Class281 {
    public Class424(Object object) {
        super(object);
    }

    public static Class424 a(Class455 class455) {
        return new Class424(Class424.a.M().field_31.f(class455.a()));
    }

    public void a(Class428 class428) {
        Class424.a.M().field_31.d(this.b, class428.a());
    }

    public Class428 i() {
        return new Class428(Class424.a.M().field_31.h(this.b));
    }

    public String g() {
        return Class424.a.M().field_31.g(this.a());
    }

    public Class455 k() {
        return new Class455(Class424.a.M().field_31.j(this.b));
    }

    public String j() {
        return Class597.method_8(Class424.a.M().field_31, this.b);
    }

    public int m() {
        return Class597.method_9(Class424.a.M().field_31, this.b);
    }

    public void a(int n) {
        Class597.method_10(Class424.a.M().field_31, this.b, n);
    }

    public Class450 l() {
        return new Class450(Class597.method_11(Class424.a.M().field_31, this.b));
    }

    public boolean a(Class424 class424) {
        return this.b(class424) && this.j().equals(class424.j());
    }

    public boolean b(Class424 class424) {
        return Class424.a.M().field_31.b(this.b, class424.a());
    }

    public Class287 f() {
        if (Class192.c() >= 23) {
            return new Class287(Class597.method_12(Class424.a.M().field_31, this.b, Class415.g().a()));
        }
        return new Class287(Class597.method_13(Class424.a.M().field_31, this.b));
    }

    public float a(int n, int n6, int n10) {
        Class494 class494 = Class336.t();
        if (Class192.c() >= 23) {
            Class303 class303 = class494.a(Class473.a(n, n6, n10));
            return Class597.method_14(Class424.a.M().field_31, this.b, class303.a());
        }
        return Class597.method_14(Class424.a.M().field_31, this.b, class494.b(n, n6, n10).a());
    }

    public int n() {
        return Class424.a.M().field_31.e(this.b);
    }

    public void b(int n) {
        Class424.a.M().field_31.b(this.b, n);
    }

    public int h() {
        return Class597.method_15(Class424.a.M().field_31, this.b);
    }

    @Override
    public boolean e() {
        return this.b != null && (this.j().equals("Air") || this.toString().contains("tile.air")) || super.e();
    }
}

