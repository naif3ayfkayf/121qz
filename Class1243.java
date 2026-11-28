/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1199;
import manthe.Class14;
import manthe.Class1449;
import manthe.Class181;
import manthe.Class182;
import manthe.Class223;
import manthe.Class336;
import manthe.Class363;
import manthe.Class369;
import manthe.Class424;
import manthe.Class455;
import manthe.Class476;
import manthe.Class507;
import manthe.Class883;
import manthe.Class938;
import manthe.Class971;

class Class1243
implements Runnable {
    private final Class14 field_0;

    private Class1243(Class14 class14) {
        this.field_0 = class14;
    }

    private Class223 method_0() {
        Class363 class363 = Class336.k();
        double d3 = class363.k() * 2.0;
        double d4 = class363.u() * 2.0;
        return Class971.b(class363.Y().b(0.0, -5.0, 0.0));
    }

    /*
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void run() {
        block17: {
            try {
                Class507 class507;
                Class363 class363 = Class336.k();
                Class369 class369 = Class336.k().aU();
                int n = class369.i();
                boolean bl = false;
                boolean bl2 = false;
                Class938.a("run");
                for (int i = 0; i < 9; ++i) {
                    Class424 class424 = new Class424(class369.h()[i]);
                    if (class424.e()) continue;
                    Class455 class455 = class424.k();
                    if (Class14.method_0(this.field_0).u().booleanValue() && Class455.a(class455) == 326) {
                        class369.a(i);
                        bl = true;
                        break;
                    }
                    if (!Class14.method_1(this.field_0).u().booleanValue() || Class455.a(class455) != 30) continue;
                    class369.a(i);
                    bl = true;
                    bl2 = true;
                    break;
                }
                if (!bl) {
                    Class14.method_2(false);
                    return;
                }
                Class938.a("a " + class363.D());
                if (class363.D() >= 0.0) {
                    Class14.method_2(false);
                    return;
                }
                Class182 class182 = new Class182(-999.0f, 90.0f);
                class182.b(10.0f);
                Class1449.field_0.a(class182);
                Class938.a("b");
                int n6 = 0;
                while (!class182.e()) {
                    Thread.sleep(10L);
                    if (++n6 <= 100) continue;
                    Class14.method_2(false);
                    return;
                }
                Class938.a("c");
                boolean bl3 = false;
                int n10 = 0;
                int n11 = 0;
                int n12 = 0;
                for (int i = 0; i < 1000; ++i) {
                    Class223 class223 = this.method_0();
                    if (class223 != null) {
                        bl3 = true;
                        n10 = class223.a();
                        n11 = class223.b();
                        n12 = class223.c();
                        break;
                    }
                    if (class363.v()) break;
                    Thread.sleep(5L);
                }
                float f10 = class363.U();
                if (!bl3) break block17;
                for (int i = 0; i < 50; ++i) {
                    Class507 class5072;
                    Class223 class223 = this.method_0();
                    if (class223 != null) {
                        n10 = class223.a();
                        n11 = class223.b();
                        n12 = class223.c();
                    }
                    if ((class5072 = Class336.I()).g().equals(Class476.f())) {
                        Class1449.field_0.a((Class181)null);
                        break;
                    }
                    Thread.sleep(1L);
                }
                if ((class507 = Class336.I()).g().equals(Class476.f())) {
                    Class1199.c();
                    Thread.sleep(51L);
                    Class1199.b();
                    Thread.sleep(10L);
                    Thread.sleep(200L);
                    if (bl2) {
                        Thread.sleep(100L);
                    } else {
                        for (int i = 0; i < 100; ++i) {
                            if (class363.H()) {
                                Thread.sleep(50L);
                                break;
                            }
                            Thread.sleep(1L);
                        }
                        Thread.sleep(50L);
                        Class1199.c();
                        Thread.sleep(10L);
                        Class1199.b();
                        Thread.sleep(100L);
                    }
                }
                Class1449.field_0.a(new Class182(-999.0f, 0.0f).b(10.0f));
                class369.a(n);
            }
            catch (Exception exception) {
                Class938.a(exception);
            }
        }
        Class14.method_2(false);
    }

    Class1243(Class14 class14, Class883 class883) {
        this(class14);
    }
}

