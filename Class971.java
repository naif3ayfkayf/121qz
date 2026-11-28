/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import java.util.List;
import manthe.Class1238;
import manthe.Class15;
import manthe.Class192;
import manthe.Class193;
import manthe.Class223;
import manthe.Class236;
import manthe.Class255;
import manthe.Class281;
import manthe.Class301;
import manthe.Class336;
import manthe.Class341;
import manthe.Class342;
import manthe.Class346;
import manthe.Class356;
import manthe.Class387;
import manthe.Class390;
import manthe.Class404;
import manthe.Class424;
import manthe.Class433;
import manthe.Class436;
import manthe.Class490;
import manthe.Class507;
import manthe.Class938;

public class Class971 {
    private final static boolean field_0 = Class192.c() > 13;

    public static int b(Class404 class404, Class404 class4042) {
        double d3 = 0.0;
        double d4 = class4042.z() - class404.z();
        double d5 = class4042.g() - class404.g();
        if (d5 > 0.0 && d4 > 0.0) {
            d3 = Math.toDegrees(-Math.atan(d4 / d5));
        } else if (d5 > 0.0 && d4 < 0.0) {
            d3 = Math.toDegrees(-Math.atan(d4 / d5));
        } else if (d5 < 0.0 && d4 > 0.0) {
            d3 = -90.0 + Math.toDegrees(Math.atan(d5 / d4));
        } else if (d5 < 0.0 && d4 < 0.0) {
            d3 = 90.0 + Math.toDegrees(Math.atan(d5 / d4));
        }
        int n = (int)(Math.abs(130.0 - (double)class404.U()) % 360.0);
        return n > 180 ? 360 - n : n;
    }

    public static double b(double d3, double d4, double d5, double d6, double d7) {
        double d8 = 0.0;
        double d10 = d6 - d3;
        double d11 = d7 - d4;
        if (d11 > 0.0 && d10 > 0.0) {
            d8 = Math.toDegrees(-Math.atan(d10 / d11));
        } else if (d11 > 0.0 && d10 < 0.0) {
            d8 = Math.toDegrees(-Math.atan(d10 / d11));
        } else if (d11 < 0.0 && d10 > 0.0) {
            d8 = -90.0 + Math.toDegrees(Math.atan(d11 / d10));
        } else if (d11 < 0.0 && d10 < 0.0) {
            d8 = 90.0 + Math.toDegrees(Math.atan(d11 / d10));
        }
        double d12 = Math.abs(d8 - d5) % 360.0;
        double d13 = d12 > 180.0 ? 360.0 - d12 : d12;
        return d13;
    }

    public static double a(Class404 class404, double d3, double d4) {
        return Class971.b(class404.z(), class404.g(), class404.U(), d3, d4);
    }

    public static int a(Class404 class404, Class404 class4042) {
        double d3 = class4042.z() - class404.z();
        double d4 = class4042.l() - class404.l() + (double)(class4042.n() / 2.0f) + 0.2;
        if (Class192.c() > 13) {
            d4 = class4042.l() - 0.3 - class404.l();
        }
        double d5 = class4042.g() - class404.g();
        double d6 = Class193.e(16900.0 + d5 * d5);
        float f10 = (float)(-(Math.atan2(d4, d6) * 180.0 / Math.PI));
        float f11 = (float)Class193.a((double)(class404.K() - f10));
        return (int)f11;
    }

    public static int a(Class404 class404, double d3, double d4, double d5) {
        double d6 = d3 - class404.z();
        double d7 = d4 - class404.l();
        if (Class192.c() > 13) {
            d7 = d4 - 0.3 - class404.l();
        }
        double d8 = d5 - class404.g();
        double d10 = Class193.e(d6 * d6 + d8 * d8);
        float f10 = (float)(-(Math.atan2(d7, d10) * 180.0 / Math.PI));
        float f11 = (float)Class193.a((double)(class404.K() - f10));
        return (int)f11;
    }

    public static boolean c(Class404 class404) {
        if (!(class404 instanceof Class390)) {
            return class404.j();
        }
        Class390 class390 = (Class390)class404;
        return class404.j() || class390.aD() <= 0.0f;
    }

    public static boolean a(double d3, double d4, double d5, double d6, double d7) {
        double d8 = 0.0;
        double d10 = d6 - d3;
        double d11 = d7 - d4;
        if (d11 > 0.0 && d10 > 0.0) {
            d8 = Math.toDegrees(-Math.atan(d10 / d11));
        } else if (d11 > 0.0 && d10 < 0.0) {
            d8 = Math.toDegrees(-Math.atan(d10 / d11));
        } else if (d11 < 0.0 && d10 > 0.0) {
            d8 = -90.0 + Math.toDegrees(Math.atan(d11 / d10));
        } else if (d11 < 0.0 && d10 < 0.0) {
            d8 = 90.0 + Math.toDegrees(Math.atan(d11 / d10));
        }
        int n = (int)Class193.a((d8 - d5) % 360.0);
        return n < 0;
    }

    public static boolean b(Class404 class404, double d3, double d4) {
        return Class971.a(class404.z(), class404.g(), (double)class404.U(), d3, d4);
    }

    public static boolean c(Class404 class404, Class404 class4042) {
        double d3 = class4042.z() - class404.z();
        double d4 = class4042.l() - class404.l() + (double)(class4042.n() / 2.0f) + 0.2;
        if (Class192.c() > 13) {
            d4 = class4042.l() - 0.3 - class404.l();
        }
        double d5 = class4042.g() - class404.g();
        double d6 = Class193.e(16900.0 + d5 * d5);
        float f10 = (float)(-(Math.atan2(d4, d6) * 180.0 / Math.PI));
        float f11 = (float)Class193.a((double)(class404.K() - f10));
        return f11 < 0.0f;
    }

    public static boolean c(Class404 class404, double d3, double d4, double d5) {
        double d6 = d3 - class404.z();
        double d7 = d4 - class404.l();
        if (Class192.c() > 13) {
            d7 = d4 - 0.3 - class404.l();
        }
        double d8 = d5 - class404.g();
        double d10 = Class193.e(d6 * d6 + d8 * d8);
        float f10 = (float)(-(Math.atan2(d7, d10) * 180.0 / Math.PI));
        float f11 = (float)Class193.a((double)(class404.K() - f10));
        return (int)f11 < 0;
    }

    public static Class390 a(double d3, float f10, float f11, float f12) {
        if (Class336.B().a() != null && Class336.t().a() != null) {
            Class390 class390 = Class336.B();
            Class346 class346 = Class346.b(class390.i(), Class336.k().aV());
            class346.f(f11);
            class346.e(f12);
            class346.i(f11);
            class346.d(f12);
            return Class971.a(d3, f10, class390, class346);
        }
        return null;
    }

    public static Class390 a(double d3, float f10) {
        if (Class336.B().a() != null && Class336.t().a() != null) {
            return Class971.a(d3, f10, Class336.B(), Class336.B());
        }
        return null;
    }

    public static Class390 a(double d3, float f10, Class390 class390, Class390 class3902) {
        Class281 class281 = null;
        if (Class336.B().a() != null && Class336.t().a() != null) {
            Class390 class3903;
            double d4 = d3;
            double d5 = d3;
            Class490 class490 = class390.m(0.0f);
            Class490 class4902 = class3902.o(0.0f);
            Class490 class4903 = class490.a(class4902.g() * d4, class4902.h() * d4, class4902.f() * d4);
            float f11 = 1.0f;
            List list = Class336.t().a(class390, class390.s().e(class4902.g() * d4, class4902.h() * d4, class4902.f() * d4).d(f11, f11, f11));
            double d6 = d5;
            for (int i = 0; i < list.size(); ++i) {
                double d7;
                Class404 class404 = new Class404(list.get(i));
                if (!class404.V()) continue;
                float f12 = class404.r() + f10;
                Class433 class433 = class404.s().d(f12, f12, f12);
                Class507 class507 = class433.a(class490, class4903);
                if (class433.a(class490)) {
                    if (!(0.0 < d6) && d6 != 0.0) continue;
                    class281 = class404;
                    d6 = 0.0;
                    continue;
                }
                if (class507.a() == null || !((d7 = class490.a(class507.k())) < d6) && d6 != 0.0) continue;
                if (class404.a() == class390.m().a() && !class404.Q()) {
                    if (d6 != 0.0) continue;
                    class281 = class404;
                    continue;
                }
                class281 = class404;
                d6 = d7;
            }
            if (class281 != null && (d6 < d5 || Class336.I().a() == null) && Class336.k().c((Class404)class281) && Class15.field_15.isInstance(class281.a()) && !(class3903 = new Class390(class281.a())).j()) {
                return class3903;
            }
        }
        return null;
    }

    public static double b(Class404 class404, double d3, double d4, double d5) {
        double d6 = class404.z() - d3;
        double d7 = class404.l() - d4;
        double d8 = class404.g() - d5;
        return Class193.e(d6 * d6 + d7 * d7 + d8 * d8);
    }

    public static double a(double d3, double d4, double d5, double d6, double d7, double d8) {
        double d10 = d3 - d6;
        double d11 = d4 - d7;
        double d12 = d5 - d8;
        return Class193.e(d10 * d10 + d11 * d11 + d12 * d12);
    }

    public static boolean b(Class390 class390) {
        if (class390 == null) {
            return false;
        }
        if (Class15.field_3.isInstance(class390)) {
            Class356 class356 = (Class356)class390;
            boolean bl = false;
            for (Object object : class356.aU().g()) {
                Class424 class424 = new Class424(object);
                if (class424.e()) continue;
                bl = true;
            }
            return class390.ae() && class390.aG().e() && !bl;
        }
        return class390.ae() && class390.aG().e();
    }

    public static boolean a(Class390 class390) {
        if (class390.e()) {
            return false;
        }
        if (!class390.a(Class15.field_3)) {
            return false;
        }
        Class356 class356 = new Class356(class390);
        boolean bl = false;
        for (Object object : class356.aU().g()) {
            if (object == null) continue;
            if (Class192.c() >= 23) {
                Class424 class424 = new Class424(object);
                if (class424.k().h() == 0) continue;
                bl = true;
                continue;
            }
            bl = true;
        }
        return class390.aG().e() && !bl;
    }

    public static void a() {
        Class1238.c();
    }

    public static boolean a(Class390 class390, Class390 class3902, double d3) {
        return Class971.a(class390, class3902, 6.0, 130.0, 360.0);
    }

    public static boolean a(Class390 class390, Class390 class3902, double d3, double d4, double d5) {
        boolean bl;
        boolean bl2 = bl = class3902.j() || class3902.S().equals("") || (double)class390.a(class3902) > 130.0 || !class390.c(class3902);
        if (bl) {
            return false;
        }
        int n = Class971.b(class3902, class390);
        int n6 = Class971.a((Class404)class3902, class390);
        return (double)n < d4 && (double)n6 < d5;
    }

    public static boolean f(Class404 class404) {
        if (!class404.a(Class15.field_15)) {
            return false;
        }
        return !Class971.d(class404) && !class404.a(Class15.field_3);
    }

    public static boolean d(Class404 class404) {
        if (class404.a(Class15.field_15)) {
            return class404.a(Class15.field_271);
        }
        return false;
    }

    public static boolean b(Class404 class404, double d3, double d4, boolean bl) {
        Class346 class346;
        Object e10;
        Iterator iterator = Class336.t().j().iterator();
        do {
            if (iterator.hasNext()) continue;
            return false;
        } while (!Class15.field_32.isInstance(e10 = iterator.next()) || (class346 = new Class346(e10)).equals(class404) || bl && Class938.field_6.N().a(class346) || (double)class346.a(class404) >= d3 || !((double)Class971.b(class346, class404) < d4));
        return true;
    }

    public static boolean e(Class404 class404) {
        return Class971.b(class404, 6.0, 60.0, true);
    }

    public static boolean a(Class404 class404, double d3, double d4, boolean bl) {
        Class346 class346;
        Object e10;
        Iterator iterator = Class336.t().j().iterator();
        do {
            if (iterator.hasNext()) continue;
            return false;
        } while (!Class15.field_32.isInstance(e10 = iterator.next()) || (class346 = new Class346(e10)).equals(class404) || bl && Class938.field_6.N().a(class346) || (double)class346.a(class404) >= d3 || !((double)Class971.b(class404, class346) < d4));
        return true;
    }

    public static boolean b(Class404 class404) {
        return Class971.a(class404, 6.0, 60.0, true);
    }

    public static boolean a(Class404 class404) {
        return class404.k() == 0.0 && class404.u() == 0.0;
    }

    public static int a(Class404 class404, int n, boolean bl) {
        int n6 = 0;
        Iterator iterator = Class336.t().j().iterator();
        while (iterator.hasNext()) {
            Object e10 = iterator.next();
            if (!Class15.field_32.isInstance(e10)) continue;
            Class346 class346 = new Class346(e10);
            if (bl && Class938.field_6.N().a(class346) || !(class346.a(class404) <= (float)n)) continue;
            ++n6;
        }
        return n6;
    }

    public static int a(Class404 class404, int n) {
        return Class971.a(class404, n, true);
    }

    public static double d(Class404 class404, Class404 class4042) {
        double d3 = class404.a(class4042);
        double d4 = Math.cos(Math.toRadians(class404.U() + 90.0f)) * 130.0;
        double d5 = Math.sin(Math.toRadians(class404.U() + 90.0f)) * 130.0;
        double d6 = class404.z() + d4;
        double d7 = class404.g() + d5;
        return Class971.a(d6, 0.0, d7, class4042.z(), 0.0, class4042.g());
    }

    public static Class223 b(Class433 class433) {
        int n = Class193.c(class433.f());
        int n6 = Class193.c(class433.h() + 1.0);
        int n10 = Class193.c(class433.l());
        int n11 = Class193.c(class433.g() + 1.0);
        int n12 = Class193.c(class433.j());
        int n13 = Class193.c(class433.i() + 1.0);
        int n14 = n11;
        block0: while (n14 > n10) {
            int n15 = n;
            while (true) {
                if (n15 < n6) {
                } else {
                    --n14;
                    continue block0;
                }
                for (int i = n12; i < n13; ++i) {
                    Class341 class341 = Class336.t().b(n15, n14, i);
                    Class301 class301 = class341.h();
                    if (!class301.g()) continue;
                    return new Class223(n15, n14, i);
                }
                ++n15;
            }
            break;
        }
        return null;
    }

    public static Class236 a(Class433 class433) {
        int n = Class193.c(class433.f());
        int n6 = Class193.c(class433.h() + 1.0);
        int n10 = Class193.c(class433.l());
        int n11 = Class193.c(class433.g() + 1.0);
        int n12 = Class193.c(class433.j());
        int n13 = Class193.c(class433.i() + 1.0);
        int n14 = n11;
        block0: while (n14 > n10) {
            int n15 = n;
            while (true) {
                if (n15 < n6) {
                } else {
                    --n14;
                    continue block0;
                }
                for (int i = n12; i < n13; ++i) {
                    Class341 class341 = Class336.t().b(n15, n14, i);
                    Class301 class301 = class341.h();
                    if (!class301.g()) continue;
                    return new Class236(n15, n14, i, 0);
                }
                ++n15;
            }
            break;
        }
        return null;
    }

    public static float a(double d3, double d4, double d5, double d6) {
        double d7 = d5 - d3;
        double d8 = d6 - d4;
        float f10 = (float)Math.toDegrees(-Math.atan(d7 / d8));
        if (d8 < 0.0 && d7 < 0.0) {
            f10 = (float)(90.0 + Math.toDegrees(Math.atan(d8 / d7)));
        } else if (d8 < 0.0 && d7 > 0.0) {
            f10 = (float)(-90.0 + Math.toDegrees(Math.atan(d8 / d7)));
        }
        return f10;
    }

    public static int a(Class356 class356) {
        int n = 0;
        if (Class255.field_1) {
            Class436 class436 = Class336.k().bp();
            List list = Class342.f().a(class436.g());
            for (Object e10 : list) {
                Class387 class387 = new Class387(e10);
                if (!class387.f().d() || !class356.aV().equals(class387.f()) && !class356.S().equals(class387.f().f())) continue;
                n = Math.max(class387.g(), 0);
                break;
            }
        }
        return n;
    }

    public static double a(int n, int n6, int n10, int n11) {
        double d3 = n - n10;
        double d4 = n6 - n11;
        return Math.sqrt(d3 * d3 + d4 * d4);
    }
}

