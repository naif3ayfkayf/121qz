/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1199;
import manthe.Class1449;
import manthe.Class15;
import manthe.Class181;
import manthe.Class182;
import manthe.Class236;
import manthe.Class27;
import manthe.Class336;
import manthe.Class363;
import manthe.Class369;
import manthe.Class424;
import manthe.Class455;
import manthe.Class476;
import manthe.Class507;
import manthe.Class938;
import manthe.Class971;

class Class899
implements Runnable {
    private final Class27 field_0;

    private Class899(Class27 class27) {
        this.field_0 = class27;
    }

    private Class236 method_0() {
        Class363 class363 = Class336.k();
        double d3 = class363.k() * 2.0;
        double d4 = class363.D() * 2.0;
        double d5 = class363.u() * 2.0;
        return Class971.a(class363.Y().b(130.0, d4, d5));
    }

    @Override
    public void run() {
        try {
            Class363 class363 = Class336.k();
            Class369 class369 = Class336.k().aU();
            int n = class369.i();
            boolean bl = false;
            for (int i = 0; i < 9; ++i) {
                Class455 class455;
                Class424 class424 = new Class424(class369.h()[i]);
                if (class424.e() || !(class455 = class424.k()).a(Class15.field_86) || !this.field_0.field_1.a(class424)) continue;
                class369.a(i);
                bl = true;
                break;
            }
            if (!bl) {
                Class27.method_0(false);
                return;
            }
            Class182 class182 = new Class182(0.0f, 0.0f);
            class182.b(15.0f);
            Class1449.field_0.a(class182);
            int n6 = 0;
            while (!class182.e()) {
                Thread.sleep(10L);
                if (++n6 <= 100) continue;
                Class27.method_0(false);
                return;
            }
            boolean bl2 = false;
            int n10 = 0;
            int n11 = 0;
            int n12 = 0;
            for (int i = 0; i < 1000; ++i) {
                Class236 class236 = this.method_0();
                if (class236 != null) {
                    bl2 = true;
                    n10 = class236.a();
                    n11 = class236.b();
                    n12 = class236.c();
                    break;
                }
                if (class363.v()) break;
                Thread.sleep(5L);
            }
            if (bl2) {
                Class507 class507;
                for (int i = 0; i < 50; ++i) {
                    Class507 class5072;
                    Class236 class236 = this.method_0();
                    if (class236 != null) {
                        n10 = class236.a();
                        n11 = class236.b();
                        n12 = class236.c();
                    }
                    if ((class5072 = Class336.I()).g().equals(Class476.f()) && n10 == class5072.l() && n11 == class5072.m() && n12 == class5072.j()) {
                        Class1449.field_0.a((Class181)null);
                        break;
                    }
                    Thread.sleep(1L);
                }
                if ((class507 = Class336.I()).g().equals(Class476.f())) {
                    Class1199.c();
                    Thread.sleep(51L);
                    Class1199.b();
                    Thread.sleep(210L);
                }
                class369.a(n);
            }
        }
        catch (Exception exception) {
            Class938.a(exception);
        }
        Class27.method_0(false);
    }
}

