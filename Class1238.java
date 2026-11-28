/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1483;
import manthe.Class1494;
import manthe.Class15;
import manthe.Class192;
import manthe.Class193;
import manthe.Class255;
import manthe.Class281;
import manthe.Class333;
import manthe.Class336;
import manthe.Class390;
import manthe.Class404;
import manthe.Class433;
import manthe.Class473;
import manthe.Class476;
import manthe.Class490;
import manthe.Class494;
import manthe.Class507;
import manthe.Class509;
import manthe.Class938;

public class Class1238 {
    private static Class1494 field_0 = null;
    private static Class1483 field_1 = null;
    private static int field_2;

    public static void c() {
        if (field_0 == null) {
            field_0 = Class938.field_6.H().b(Class1494.class);
            field_1 = Class938.field_6.H().b(Class1483.class);
        }
        if (!field_0.N() && !field_1.N()) {
            return;
        }
        if (field_1.N() && Class1238.field_1.field_1.u().booleanValue()) {
            Class1238.method_0();
        } else {
            Class1238.method_1();
        }
    }

    private static void method_0() {
        Class404 class404 = null;
        Class404 class4042 = null;
        Class507 class507 = null;
        boolean bl = field_1.N() && Class1238.field_1.field_1.u() != false;
        boolean bl2 = false;
        if (Class336.I().a() != null && Class336.I().g().d() && !Class336.I().g().equals(Class476.g()) && !Class336.I().g().equals(Class476.f())) {
            if (!bl) {
                return;
            }
            class404 = Class336.M().h();
            class4042 = Class336.A();
            class507 = Class336.I();
            bl2 = true;
        }
        if (Class336.I().g().equals(Class476.f()) && Class336.I().i().d() && Class336.I().i().a(Class15.field_62)) {
            return;
        }
        if (field_0.N() && !field_0.T().x().booleanValue() || field_1.N()) {
            float f10 = (float)field_0.V();
            double d3 = field_1.S();
            float f11 = 1.0f;
            Class390 class390 = Class336.B();
            Class494 class494 = Class336.t();
            Class333 class333 = Class336.K();
            if (class390.d() && class494.d()) {
                double d4;
                Class281 class281;
                double d5;
                Class404 class4043 = new Class404(null);
                Class336.a(class4043);
                float f12 = class333.j();
                Class507 class5072 = class390.a((double)f12, f11);
                Class336.a(class5072);
                Class490 class490 = class390.m(f11);
                boolean bl3 = false;
                if (class333.i()) {
                    f12 = 6.0f;
                    d5 = 6.0;
                } else {
                    d5 = f10;
                    f12 = f10;
                    if ((double)f12 > 3.0) {
                        bl3 = true;
                    }
                }
                if (Class336.I().d()) {
                    d5 = !class333.i() ? class390.a(4.5 + (double)(f12 - 3.0f), f11).k().a(class490) : class390.a((double)f12, f11).k().a(class490);
                }
                if (d5 > 6.0) {
                    d5 = 6.0;
                }
                Class490 class4902 = class390.o(f11);
                Class490 class4903 = class490.a(class4902.g() * (double)f12, class4902.h() * (double)f12, class4902.f() * (double)f12);
                Class404 class4044 = new Class404(null);
                Class336.M().a(class4044);
                Class490 class4904 = null;
                float f13 = 1.0f;
                List list = class494.a(class390, class390.s().e(class4902.g() * (double)f12, class4902.h() * (double)f12, class4902.f() * (double)f12).d(f13, f13, f13));
                double d6 = d5;
                if (bl && list.size() > 2) {
                    list = field_1.a(list, class490, class4903);
                    if (bl2 && list.size() > 1) {
                        Class336.M().a(class404);
                        Class336.a(class4042);
                        Class336.a(class507);
                        return;
                    }
                }
                for (int i = 0; i < list.size(); ++i) {
                    Class404 class4045 = new Class404(list.get(i));
                    if (!class4045.V() || Class938.field_6.t().b(class4045)) continue;
                    if (class4045.a(Class15.field_15)) {
                        class281 = new Class390(class4045.a());
                        if (Class938.field_6.N().a((Class390)class281)) continue;
                    }
                    float f14 = (float)((double)class4045.r() + d3);
                    Class433 class433 = class4045.s().d(f14, f14, f14);
                    Class507 class5073 = class433.a(class490, class4903);
                    if (class433.a(class490)) {
                        if (!(0.0 < d6) && d6 != 0.0) continue;
                        Class336.M().a(class4045);
                        class4904 = class5073.e() ? new Class490(class490) : class5073.k();
                        d6 = 0.0;
                        continue;
                    }
                    if (!class5073.d()) continue;
                    d4 = class490.a(class5073.k());
                    double d7 = d6;
                    if (!field_0.a(class4045)) {
                        d7 = Math.min(d6, 3.0);
                    }
                    if (!(d4 < d7) && d6 != 0.0) continue;
                    if (class4045.equals(class390.m()) && !class4045.Q()) {
                        if (d6 != 0.0) continue;
                        Class336.M().a(class4045);
                        class4904 = class5073.k();
                        continue;
                    }
                    Class336.M().a(class4045);
                    class4904 = class5073.k();
                    d6 = d4;
                }
                Class404 class4046 = Class336.M().h();
                if (Class192.c() > 13 && class4046.d()) {
                    boolean bl4 = field_0.a(class4046);
                    if (bl3) {
                        double d8 = class490.a(class4904);
                        double d10 = bl4 ? (double)f10 : 3.0;
                        if (d8 > d10) {
                            Class336.M().a(class4044);
                            class281 = Class507.a(Class476.g(), class4904, new Class509(null), Class473.a(class4904));
                            Class336.a((Class507)class281);
                            class4046 = Class336.M().h();
                        }
                    }
                }
                if ((d6 < d5 || Class336.I().e()) && !class4046.e()) {
                    if (class4904 != null && d3 > 0.0) {
                        double d11 = class4046.z();
                        double d12 = class4046.l();
                        d4 = class4046.g();
                        Class433 class433 = class4046.Y().d(class4046.r(), class4046.r(), class4046.r());
                        double d13 = class433.h() - d11;
                        double d14 = class433.g() - d12;
                        double d15 = class433.l() - d12;
                        double d16 = class433.i() - d4;
                        double d17 = class4904.g() - d11;
                        double d18 = class4904.h() - d12;
                        double d19 = class4904.f() - d4;
                        double d20 = d13 * Class193.a(d17 / (d13 + (double)((float)d3)), -1.0, 1.0);
                        double d21 = Class193.a(d18 > 0.0 ? d18 / (double)((float)(d14 + d3)) : d18 / (d15 + (double)((float)d3)), -1.0, 1.0);
                        double d22 = d18 > 0.0 ? d14 * d21 : d15 * d21;
                        double d23 = d16 * Class193.a(d19 / (d16 + (double)((float)d3)), -1.0, 1.0);
                        class4904 = Class490.b(d11 + d20, d12 + d22, d4 + d23);
                    }
                    Class507 class5074 = Class507.a(class4046, class4904);
                    Class336.a(class5074);
                    if (Class15.field_15.isInstance(class4046) || Class15.field_21.isInstance(class4046)) {
                        Class336.a(class4046);
                    }
                }
                if (class507 != null && class4042 != null && class404 != null && bl && class507.d() && class4042.d() && class404.d() && class4046.e()) {
                    Class336.M().a(class404);
                    Class336.a(class4042);
                    Class336.a(class507);
                }
            }
        }
    }

    private static void method_1() {
        if (Class255.d()) {
            return;
        }
        if (field_0.N() && !field_0.T().x().booleanValue() || field_1.N()) {
            float f10 = (float)field_0.V();
            float f11 = field_1.S();
            float f12 = 1.0f;
            Class390 class390 = Class336.B();
            Class494 class494 = Class336.t();
            Class333 class333 = Class336.K();
            if (class390.d() && class494.d()) {
                Class281 class281;
                Class404 class404 = new Class404(null);
                Class336.a(class404);
                float f13 = 4.5f;
                Class507 class507 = class390.a((double)f13, f12);
                Class336.a(class507);
                Class490 class490 = class390.m(f12);
                boolean bl = false;
                double d3 = f10;
                f13 = f10;
                if ((double)f13 > 3.0) {
                    bl = true;
                }
                if (Class336.I().d()) {
                    d3 = class390.a(4.5 + (double)(f13 - 3.0f), f12).k().a(class490);
                }
                if (d3 > 6.0) {
                    d3 = 6.0;
                }
                Class490 class4902 = class390.o(f12);
                Class490 class4903 = class490.a(class4902.g() * (double)f13, class4902.h() * (double)f13, class4902.f() * (double)f13);
                Class404 class4042 = new Class404(null);
                Class336.M().a(class4042);
                Class490 class4904 = null;
                float f14 = 1.0f;
                List list = class494.a(class390, class390.s().e(class4902.g() * (double)f13, class4902.h() * (double)f13, class4902.f() * (double)f13).d(f14, f14, f14));
                double d4 = d3;
                for (int i = 0; i < list.size(); ++i) {
                    double d5;
                    class281 = new Class404(list.get(i));
                    if (!((Class404)class281).V()) continue;
                    float f15 = ((Class404)class281).r() + f11;
                    Class433 class433 = ((Class404)class281).s().d(f15, f15, f15);
                    Class507 class5072 = class433.a(class490, class4903);
                    if (class433.a(class490)) {
                        if (!(0.0 < d4) && d4 != 0.0) continue;
                        Class336.M().a((Class404)class281);
                        class4904 = class5072.e() ? new Class490(class490) : class5072.k();
                        d4 = 0.0;
                        continue;
                    }
                    if (!class5072.d() || !((d5 = class490.a(class5072.k())) < d4) && d4 != 0.0) continue;
                    if (class281.equals(class390.m()) && !((Class404)class281).Q()) {
                        if (d4 != 0.0) continue;
                        Class336.M().a((Class404)class281);
                        class4904 = class5072.k();
                        continue;
                    }
                    Class336.M().a((Class404)class281);
                    class4904 = class5072.k();
                    d4 = d5;
                }
                Class404 class4043 = Class336.M().h();
                if (Class192.c() > 13 && class4043.d() && bl && class490.a(class4904) > (double)f10) {
                    Class336.M().a(class4042);
                    class281 = Class507.a(Class476.g(), class4904, new Class509(null), Class473.a(class4904));
                    Class336.a((Class507)class281);
                    class4043 = Class336.M().h();
                }
                if ((d4 < d3 || Class336.I().e()) && !class4043.e()) {
                    class281 = Class507.a(class4043, class4904);
                    Class336.a((Class507)class281);
                    if (Class15.field_15.isInstance(class4043) || Class15.field_21.isInstance(class4043)) {
                        Class336.a(class4043);
                    }
                }
            }
        }
    }

    static {
        Class1238.b(0);
    }

    public static void b(int n) {
        field_2 = n;
    }

    public static int e() {
        return field_2;
    }

    public static int a() {
        int n = Class1238.e();
        if (n == 0) {
            return 61;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_2(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }
}

