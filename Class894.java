/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class192;
import manthe.Class193;
import manthe.Class220;
import manthe.Class303;
import manthe.Class336;
import manthe.Class356;
import manthe.Class397;
import manthe.Class473;
import manthe.Class498;

public class Class894 {
    public static void a(Class356 class356) {
        if (Math.abs(class356.k()) < 0.005) {
            class356.k(0.0);
        }
        if (Math.abs(class356.D()) < 0.005) {
            class356.l(0.0);
        }
        if (Math.abs(class356.u()) < 0.005) {
            class356.d(0.0);
        }
        class356.k(class356.ay() * 0.98f);
        class356.n(class356.aF() * 0.98f);
        Class894.a(class356, class356.z() - (double)class356.A() * 0.35, class356.Y().l() + 0.5, class356.g() + (double)class356.A() * 0.35);
        Class894.a(class356, class356.z() - (double)class356.A() * 0.35, class356.Y().l() + 0.5, class356.g() - (double)class356.A() * 0.35);
        Class894.a(class356, class356.z() + (double)class356.A() * 0.35, class356.Y().l() + 0.5, class356.g() - (double)class356.A() * 0.35);
        Class894.a(class356, class356.z() + (double)class356.A() * 0.35, class356.Y().l() + 0.5, class356.g() + (double)class356.A() * 0.35);
        Class894.a(class356, class356.ay(), class356.aF());
    }

    public static void a(Class356 class356, float f10, float f11) {
        Class498 class498 = Class336.k().i();
        class356.i(false);
        if (!class356.H() || class356.a8().h()) {
            if (!class356.w() || class356.a8().h()) {
                boolean bl;
                float f12 = 0.91f;
                if (class356.v()) {
                    if (Class192.c() > 13) {
                        f12 = class498.a(Class473.a(Class193.c(class356.z()), Class193.c(class356.Y().l()) - 1, Class193.c(class356.g()))).f().f() * 0.91f;
                    } else {
                        Class220 class220 = new Class220(Class193.c(class356.z()), Class193.c(class356.s().l()) - 1, Class193.c(class356.g()));
                        f12 = class498.b(class220.d(), class220.c(), class220.a()).f() * 0.91f;
                    }
                }
                float f13 = 0.16277136f / (f12 * f12 * f12);
                float f14 = class356.v() ? class356.a6() * f13 : class356.az();
                if (Class192.c() < 23) {
                    class356.a(f10, f11, f14);
                }
                f12 = 0.91f;
                if (class356.v()) {
                    if (Class192.c() > 13) {
                        f12 = class498.a(Class473.a(Class193.c(class356.z()), Class193.c(class356.Y().l()) - 1, Class193.c(class356.g()))).f().f() * 0.91f;
                    } else {
                        Class220 class220 = new Class220(Class193.c(class356.z()), Class193.c(class356.s().l()) - 1, Class193.c(class356.g()));
                        f12 = class498.b(class220.d(), class220.c(), class220.a()).f() * 0.91f;
                    }
                }
                if (class356.aQ()) {
                    boolean bl2;
                    float f15 = 0.15f;
                    class356.k(Class193.a(class356.k(), (double)(-f15), (double)f15));
                    class356.d(Class193.a(class356.u(), (double)(-f15), (double)f15));
                    class356.j(0.0f);
                    if (class356.D() < -0.15) {
                        class356.l(-0.15);
                    }
                    if ((bl2 = class356.af()) && class356.D() < 0.0) {
                        class356.l(0.0);
                    }
                }
                class356.d(class356.k(), class356.D(), class356.u());
                if (class356.E() && class356.aQ()) {
                    class356.l(0.2);
                }
                if (Class192.c() > 13) {
                    bl = !class498.c(Class473.a((int)class356.z(), 0, (int)class356.g())) || !class498.b(Class473.a((int)class356.z(), 0, (int)class356.g())).f();
                } else {
                    boolean bl3 = bl = !class498.a((int)class356.z(), 0, (int)class356.g()) || !class498.b((int)class356.z(), (int)class356.g()).f();
                }
                if (class498.i() && bl) {
                    if (class356.l() > 0.0) {
                        class356.l(-0.1);
                    } else {
                        class356.l(0.0);
                    }
                } else {
                    class356.l(class356.D() - 0.08);
                }
                class356.l(class356.D() * (double)0.98f);
                class356.k(class356.k() * (double)f12);
                class356.d(class356.u() * (double)f12);
            } else {
                double d3 = class356.l();
                if (Class192.c() < 23) {
                    class356.a(f10, f11, 0.02f);
                }
                class356.d(class356.k(), class356.D(), class356.u());
                class356.k(class356.k() * 0.5);
                class356.l(class356.D() * 0.5);
                class356.d(class356.u() * 0.5);
                class356.l(class356.D() - 0.02);
                if (class356.E() && class356.b(class356.k(), class356.D() + (double)0.6f - class356.l() + d3, class356.u())) {
                    class356.l((double)0.3f);
                }
            }
        } else {
            float f16;
            double d4 = class356.l();
            float f17 = 0.8f;
            float f18 = 0.02f;
            float f19 = f16 = (float)Class192.c() > 13.0f ? (float)Class397.a(class356) : 0.0f;
            if (f16 > 3.0f) {
                f16 = 3.0f;
            }
            if (!class356.v()) {
                f16 *= 0.5f;
            }
            if (f16 > 0.0f) {
                f17 += (0.54600006f - f17) * f16 / 3.0f;
                f18 += (class356.a6() * 1.0f - f18) * f16 / 3.0f;
            }
            if (Class192.c() < 23) {
                class356.a(f10, f11, f18);
            }
            class356.d(class356.k(), class356.D(), class356.u());
            class356.k(class356.k() * (double)f17);
            class356.l(class356.D() * (double)0.8f);
            class356.d(class356.u() * (double)f17);
            class356.l(class356.D() - 0.02);
            if (class356.E() && class356.b(class356.k(), class356.D() + (double)0.6f - class356.l() + d4, class356.u())) {
                class356.l((double)0.3f);
            }
        }
    }

    public static void a(Class356 class356, double d3, double d4, double d5) {
        Class473 class473 = Class473.a(d3, d4, d5);
        double d6 = d3 - (double)class473.h();
        double d7 = d5 - (double)class473.g();
        if (!Class894.method_0(class473)) {
            int n = -1;
            double d8 = 9999.0;
            if (Class894.method_0(class473.m()) && d6 < d8) {
                d8 = d6;
                n = 0;
            }
            if (Class894.method_0(class473.j()) && 1.0 - d6 < d8) {
                d8 = 1.0 - d6;
                n = 1;
            }
            if (Class894.method_0(class473.n()) && d7 < d8) {
                d8 = d7;
                n = 4;
            }
            if (Class894.method_0(class473.i()) && 1.0 - d7 < d8) {
                d8 = 1.0 - d7;
                n = 5;
            }
            float f10 = 0.1f;
            if (n == 0) {
                class356.k((double)(-f10));
            }
            if (n == 1) {
                class356.k((double)f10);
            }
            if (n == 4) {
                class356.d((double)(-f10));
            }
            if (n == 5) {
                class356.d((double)f10);
            }
        }
    }

    private static boolean method_0(Class473 class473) {
        Class498 class498 = Class336.k().i();
        Class303 class303 = null;
        if (Class192.c() >= 23) {
            class303 = class498.a(class473);
        }
        Class303 class3032 = null;
        if (Class192.c() >= 23) {
            class3032 = class498.a(class473.k());
        }
        return !class498.a(class473).f().b(class303) && !class498.a(class473.k()).f().b(class3032);
    }
}

