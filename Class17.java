/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import java.util.Set;
import manthe.Class106;
import manthe.Class133;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class169;
import manthe.Class192;
import manthe.Class193;
import manthe.Class220;
import manthe.Class255;
import manthe.Class28;
import manthe.Class290;
import manthe.Class315;
import manthe.Class336;
import manthe.Class341;
import manthe.Class346;
import manthe.Class356;
import manthe.Class363;
import manthe.Class389;
import manthe.Class397;
import manthe.Class410;
import manthe.Class420;
import manthe.Class438;
import manthe.Class444;
import manthe.Class445;
import manthe.Class454;
import manthe.Class458;
import manthe.Class463;
import manthe.Class464;
import manthe.Class473;
import manthe.Class731;
import manthe.Class740;
import manthe.Class746;
import manthe.Class754;
import manthe.Class768;
import manthe.Class769;
import manthe.Class774;
import manthe.Class938;
import org.lwjgl.input.Keyboard;

public class Class17
extends Class1405 {
    private final Class28 field_0 = new Class28();
    private final Class137 field_1 = Class137.a((Object)this, "Speed", "#.#", "", 1.0, 3.0, 5.0, 0.1);
    private final Class133 field_2 = Class133.a((Object)this, "Spawn Fake", true, "Spawns an entity on where your player is server-sided.\nUsing this will allow for simulated physics.");
    private final Class133 field_3 = Class133.a((Object)this, "Move Fake", false, "Move your fake entity with your arrow keys.");
    private boolean field_4;
    private int field_5;
    private int field_6;
    private Class346 field_7;
    private double field_8;
    private double field_9;
    private double field_10;
    private double field_11;
    private double field_12;
    private double field_13;
    private float field_14;
    private float field_15;
    private double field_16;
    private double field_17;
    private double field_18;
    private double field_19;
    private double field_20;
    private boolean field_21;
    private Class290 field_22;
    private double field_23;
    private int field_24;
    private boolean field_25;
    private double field_26;
    private double field_27;
    private double field_28;
    private float field_29;
    private float field_30;

    public Class17() {
        super("Freecam", 3248986, Class106.field_5, "Lets you fly and clip through walls freely\nwithout moving your player server-sided.");
        this.field_2.a(new Class169[]{this.field_3});
        this.a(this.field_1, this.field_2, this.field_3);
    }

    private boolean method_0() {
        return Class1.ib();
    }

    @Override
    public void a(Class740 class740) {
        Class315 class315 = class740.getGuiScreen();
        if (class315.a(Class15.field_261) || class315.a(Class15.field_259) || class315.a(Class15.field_260)) {
            this.d(false);
        }
    }

    @Override
    public void b(Class754 class754) {
        if (Class336.t().a() == null || this.method_0()) {
            return;
        }
        if (this.field_2.u().booleanValue() && Class336.t().a(-420).e()) {
            Class336.t().a(-420, this.field_7);
            this.field_7.r(this.field_14);
        }
        this.method_5();
        if (this.field_0.a(10L)) {
            this.method_7();
            this.field_0.d();
        }
        this.method_4();
        if (Class192.c() == 13) {
            Class336.a(null);
        }
        if (this.field_22 == null) {
            this.field_22 = new Class290(Class1.grh());
        }
        if (!Class938.field_6.h()) {
            Class336.t().g().a(this.field_22);
        }
    }

    @Override
    public void a(Class754 class754) {
        if (Class336.t().a() == null || this.method_0()) {
            return;
        }
        this.method_6();
        Class336.k().t(Class336.k().K());
        Class336.k().u(Class336.k().U());
        if (this.field_7 != null) {
            Class363 class363 = Class336.k();
            this.field_7.a(class363.z(), Class255.field_1 ? class363.l() : class363.l() - 1.5, class363.g(), this.field_14, this.field_15);
        }
        if (!Class938.field_6.h()) {
            Class336.t().g().a(new Class290(null));
        }
    }

    @Override
    public void a(Class768 class768) {
        if (!this.method_0()) {
            return;
        }
        Class363 class363 = Class336.k();
        class363.i(true);
        if (class363.bg().f()) {
            class768.setY(0.42f);
        } else if (class363.bg().g()) {
            class768.setY(-0.42);
        } else {
            class768.setY(0.0);
        }
        class363.l(class768.getY());
        double d3 = this.field_1.a() / 5.0;
        double d4 = class363.bg().j();
        double d5 = class363.bg().h();
        float f10 = class363.U();
        if (d4 == 0.0 && d5 == 0.0) {
            class768.setX(0.0);
            class768.setZ(0.0);
        } else {
            if (d4 != 0.0) {
                if (d5 > 0.0) {
                    f10 += (float)(d4 > 0.0 ? -45 : 45);
                } else if (d5 < 0.0) {
                    f10 += (float)(d4 > 0.0 ? 45 : -45);
                }
                d5 = 0.0;
                d4 = d4 > 0.0 ? 1.0 : -1.0;
            }
            class768.setX(d4 * d3 * Math.cos(Math.toRadians(f10 + 90.0f)) + d5 * d3 * Math.sin(Math.toRadians(f10 + 90.0f)));
            class768.setZ(d4 * d3 * Math.sin(Math.toRadians(f10 + 90.0f)) - d5 * d3 * Math.cos(Math.toRadians(f10 + 90.0f)));
        }
    }

    @Override
    public void a(Class774 class774) {
        if (!this.method_0() || Class336.t().e()) {
            return;
        }
        if (this.field_7 == null || this.field_7.e() || Class336.t().a(-420).e()) {
            if (class774.getPacket().a(Class15.field_191)) {
                if (this.field_24 < 20) {
                    class774.setPacket(Class444.a(this.field_21));
                    ++this.field_24;
                } else {
                    if (Class255.field_1) {
                        class774.setPacket(Class464.a(this.field_8, this.field_10, this.field_12, this.field_21));
                    } else {
                        double d3 = Class336.k().s().l() - Class336.k().l();
                        class774.setPacket(Class464.a(this.field_8, this.field_10 + 130.0, this.field_10, this.field_12, this.field_21));
                    }
                    this.field_24 = 0;
                }
            }
            return;
        }
        Class458 class458 = class774.getPacket();
        if (!this.field_25 && (class458.a(Class15.field_191) || class458.a(Class15.field_221) || class458.a(Class15.field_220) || class458.a(Class15.field_222))) {
            float f10 = 0.0f;
            float f11 = 0.0f;
            if (this.field_3.u().booleanValue()) {
                if (Keyboard.isKeyDown(200)) {
                    f10 += 1.0f;
                }
                if (Keyboard.isKeyDown(208)) {
                    f10 -= 1.0f;
                }
                if (Keyboard.isKeyDown(203)) {
                    f11 += 1.0f;
                }
                if (Keyboard.isKeyDown(205)) {
                    f11 -= 1.0f;
                }
            }
            f11 = (float)((double)f11 * 0.98);
            f10 = (float)((double)f10 * 0.98);
            this.a(this.field_7, f11, f10);
            this.a(this.field_7, class774);
        }
    }

    @Override
    public void a(Class731 class731) {
        Class458 class458;
        if (this.field_7 == null || !this.method_0() || Class336.t().e()) {
            return;
        }
        Class458 class4582 = class731.getPacket();
        if (class4582.a(Class15.field_215)) {
            class458 = new Class454(class4582.a());
            Class346 class346 = this.field_7;
            double d3 = ((Class454)class458).k();
            double d4 = ((Class454)class458).i();
            double d5 = ((Class454)class458).l();
            float f10 = ((Class454)class458).g();
            float f11 = ((Class454)class458).j();
            if (Class192.c() > 13) {
                Set set = ((Class454)class458).h();
                for (Object e10 : set) {
                    Class420 class420 = new Class420(e10);
                    if (class420.r() == Class420.p()) {
                        d3 += class346.z();
                    } else {
                        class346.k(0.0);
                    }
                    if (class420.r() == Class420.n()) {
                        d4 += class346.l();
                    } else {
                        class346.l(0.0);
                    }
                    if (class420.r() == Class420.m()) {
                        d5 += class346.g();
                    } else {
                        class346.d(0.0);
                    }
                    if (class420.r() == Class420.q()) {
                        f11 += class346.K();
                    }
                    if (class420.r() != Class420.o()) continue;
                    f10 += class346.U();
                }
            }
            this.field_7.a(d3, d4, d5, f10, f11);
            this.field_25 = true;
            Class336.k().bp().a(Class255.field_1 ? Class438.a(class346.z(), class346.Y().l(), class346.g(), class346.U(), class346.K(), false) : Class438.a(class346.z(), class346.s().l(), class346.l(), class346.g(), class346.U(), class346.K(), false));
            this.field_25 = false;
            class731.a(true);
        }
        if (class4582.a(Class15.field_208)) {
            class458 = new Class410(class4582.a());
            if (((Class410)class458).h() == Class336.k().q()) {
                this.field_7.e((double)((Class410)class458).j() / 8000.0, (double)((Class410)class458).g() / 8000.0, (double)((Class410)class458).i() / 8000.0);
            }
        } else if (class4582.a(Class15.field_206)) {
            class458 = new Class463(class4582.a());
            this.field_7.k(this.field_7.k() + (double)((Class463)class458).i());
            this.field_7.l(this.field_7.D() + (double)((Class463)class458).h());
            this.field_7.d(this.field_7.u() + (double)((Class463)class458).g());
        }
    }

    @Override
    public void s() {
        this.method_3();
        this.field_4 = true;
        this.field_6 = Class336.s().v();
        Class336.s().a(0);
        Class363 class363 = Class336.k();
        if (this.field_2.u().booleanValue()) {
            this.field_7 = Class346.b(Class336.t(), class363.aV());
            this.field_7.a(class363, true);
            this.method_1();
            Class336.t().a(-420, this.field_7);
            this.field_24 = class363.bh();
            this.field_29 = class363.bi();
            this.field_30 = class363.bl();
            this.field_26 = class363.bo();
            this.field_27 = class363.bj();
            this.field_28 = class363.bk();
        }
        Class336.G().f();
        if (this.method_0()) {
            this.method_5();
            this.field_24 = 0;
        }
    }

    private void method_1() {
        Class363 class363 = Class336.k();
        this.field_7.r(class363.aP());
        this.field_7.e(class363.v());
        this.field_7.k(class363.k());
        this.field_7.l(class363.v() ? 0.0 : class363.D());
        this.field_7.d(class363.u());
        this.field_7.a(class363.z(), Class255.field_1 ? class363.l() : class363.s().l(), class363.g(), class363.U(), class363.K());
    }

    @Override
    public void J() {
        Class363 class363 = Class336.k();
        if (class363.e() || class363.i().e()) {
            this.field_7 = null;
            return;
        }
        class363.i(this.field_14);
        class363.d(this.field_15);
        if (this.method_0()) {
            this.method_6();
            if (this.field_7 == null) {
                class363.k(0.0);
                class363.l(0.0);
                class363.d(0.0);
            } else {
                class363.k(this.field_7.k());
                class363.l(this.field_7.D());
                class363.d(this.field_7.u());
            }
        }
        Class336.s().a(this.field_6);
        if (this.field_7 != null) {
            Class336.t().a(this.field_7);
        }
        this.field_7 = null;
        class363.i(false);
        Class336.G().f();
    }

    public void a(Class356 class356, Class774 class774) {
        double d3 = class356.z() - this.field_26;
        double d4 = (Class255.field_1 ? class356.Y().l() : class356.s().l()) - this.field_27;
        double d5 = class356.g() - this.field_28;
        double d6 = class356.U() - this.field_29;
        double d7 = class356.K() - this.field_30;
        boolean bl = d3 * d3 + d4 * d4 + d5 * d5 > 9.0E-4 || this.field_24 >= 20;
        boolean bl2 = d6 != 0.0 || d7 != 0.0;
        this.field_25 = true;
        if (class356.m().e()) {
            if (bl && bl2) {
                class774.setPacket(Class255.field_1 ? Class438.a(class356.z(), class356.Y().l(), class356.g(), class356.U(), class356.K(), class356.v()) : Class438.a(class356.z(), class356.s().l(), class356.l(), class356.g(), class356.U(), class356.K(), class356.v()));
            } else if (bl) {
                class774.setPacket(Class255.field_1 ? Class464.a(class356.z(), class356.Y().l(), class356.g(), class356.v()) : Class464.a(class356.z(), class356.s().l(), class356.l(), class356.g(), class356.v()));
            } else if (bl2) {
                class774.setPacket(Class445.a(class356.U(), class356.K(), class356.v()));
            } else {
                class774.setPacket(Class444.a(class356.v()));
            }
        } else {
            class774.setPacket(Class255.field_1 ? Class438.a(class356.k(), -999.0, class356.u(), class356.U(), class356.K(), class356.v()) : Class438.a(class356.z(), -999.0, -999.0, class356.g(), class356.U(), class356.K(), class356.v()));
            bl = false;
        }
        this.field_25 = false;
        ++this.field_24;
        if (bl) {
            this.field_26 = class356.z();
            this.field_27 = Class255.field_1 ? class356.l() : class356.s().l();
            this.field_28 = class356.g();
            this.field_24 = 0;
        }
        if (bl2) {
            this.field_29 = class356.U();
            this.field_30 = class356.K();
        }
    }

    private Class341 method_2(Class220 class220) {
        return Class336.k().i().b(class220.d(), class220.c(), class220.a());
    }

    public void a(Class356 class356, float f10, float f11) {
        float f12;
        class356.i(false);
        if (!class356.H() || class356.a8().h()) {
            if (!class356.w() || class356.a8().h()) {
                boolean bl;
                float f13 = 0.91f;
                if (class356.v()) {
                    if (Class192.c() > 13) {
                        f13 = Class336.t().a(Class473.a(Class193.c(class356.z()), Class193.c(class356.Y().l()) - 1, Class193.c(class356.g()))).f().f() * 0.91f;
                    } else {
                        Class220 class220 = new Class220(Class193.c(class356.z()), Class193.c(class356.s().l()) - 1, Class193.c(class356.g()));
                        f13 = this.method_2(class220).f() * 0.91f;
                    }
                }
                float f14 = 0.16277136f / (f13 * f13 * f13);
                f12 = class356.v() ? class356.a6() * f14 : class356.az();
                if (Class192.c() < 23) {
                    class356.a(f10, f11, f12);
                }
                f13 = 0.91f;
                if (class356.v()) {
                    if (Class192.c() > 13) {
                        f13 = Class336.t().a(Class473.a(Class193.c(class356.z()), Class193.c(class356.Y().l()) - 1, Class193.c(class356.g()))).f().f() * 0.91f;
                    } else {
                        Class220 class220 = new Class220(Class193.c(class356.z()), Class193.c(class356.s().l()) - 1, Class193.c(class356.g()));
                        f13 = this.method_2(class220).f() * 0.91f;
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
                    bl = !Class336.t().c(Class473.a((int)class356.z(), 0, (int)class356.g())) || !Class336.t().b(Class473.a((int)class356.z(), 0, (int)class356.g())).f();
                } else {
                    boolean bl3 = bl = !Class336.t().a((int)class356.z(), 0, (int)class356.g()) || !Class336.t().b((int)class356.z(), (int)class356.g()).f();
                }
                if (Class336.t().i() && bl) {
                    if (class356.l() > 0.0) {
                        class356.l(-0.1);
                    } else {
                        class356.l(0.0);
                    }
                } else {
                    class356.l(class356.D() - 0.08);
                }
                class356.l(class356.D() * (double)0.98f);
                class356.k(class356.k() * (double)f13);
                class356.d(class356.u() * (double)f13);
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
            f12 = 0.8f;
            float f17 = 0.02f;
            float f18 = f16 = (float)Class192.c() > 13.0f ? (float)Class397.a(class356) : 0.0f;
            if (f16 > 3.0f) {
                f16 = 3.0f;
            }
            if (!class356.v()) {
                f16 *= 0.5f;
            }
            if (f16 > 0.0f) {
                f12 += (0.54600006f - f12) * f16 / 3.0f;
                f17 += (class356.a6() * 1.0f - f17) * f16 / 3.0f;
            }
            if (Class192.c() < 23) {
                class356.a(f10, f11, f17);
            }
            class356.d(class356.k(), class356.D(), class356.u());
            class356.k(class356.k() * (double)f12);
            class356.l(class356.D() * (double)0.8f);
            class356.d(class356.u() * (double)f12);
            class356.l(class356.D() - 0.02);
            if (class356.E() && class356.b(class356.k(), class356.D() + (double)0.6f - class356.l() + d4, class356.u())) {
                class356.l((double)0.3f);
            }
        }
        class356.q(class356.aL());
        double d5 = class356.z() - class356.aq();
        double d6 = class356.g() - class356.ap();
        float f19 = Class193.e(d5 * d5 + d6 * d6) * 4.0f;
        if (f19 > 1.0f) {
            f19 = 1.0f;
        }
        class356.p(class356.aL() + (f19 - class356.aL()) * 0.4f);
        class356.l(class356.aA() + class356.aL());
    }

    private void method_3() {
        Class363 class363 = Class336.k();
        this.field_16 = class363.z();
        this.field_17 = class363.l();
        this.field_18 = class363.g();
        this.field_19 = class363.T();
        this.field_20 = class363.R();
        this.field_23 = class363.X();
        this.field_14 = class363.U();
        this.field_15 = class363.K();
        this.field_21 = class363.v();
        this.field_4 = false;
    }

    @Override
    public void b(Class769 class769) {
        if (this.method_0()) {
            return;
        }
        if (this.field_4) {
            this.method_3();
        }
        if (Class336.x().d()) {
            return;
        }
        int n = Class336.s().j().i();
        int n6 = Class336.s().A().i();
        int n10 = Class336.s().g().i();
        int n11 = Class336.s().n().i();
        int n12 = Class336.s().l().i();
        int n13 = Class336.s().u().i();
        Class389.a(n, false);
        Class389.a(n6, false);
        Class389.a(n10, false);
        Class389.a(n11, false);
        Class389.a(n12, false);
        Class389.a(n13, false);
    }

    @Override
    public void a(Class769 class769) {
        if (this.method_0()) {
            return;
        }
        if (this.field_4) {
            this.method_3();
        }
    }

    private void method_4() {
        Class336.k().h(this.field_16);
        Class336.k().b(this.field_19);
        Class336.k().i(this.field_17);
        Class336.k().c(this.field_20);
        Class336.k().e(this.field_18);
        Class336.k().f(this.field_23);
    }

    private void method_5() {
        this.field_8 = Class336.k().z();
        this.field_9 = Class336.k().T();
        this.field_10 = Class336.k().l();
        this.field_11 = Class336.k().R();
        this.field_12 = Class336.k().g();
        this.field_13 = Class336.k().X();
    }

    private void method_6() {
        Class363 class363 = Class336.k();
        if (this.method_0() && this.field_7 != null) {
            class363.i(this.field_7.U());
            class363.d(this.field_7.K());
            class363.g(this.field_24);
            class363.u(this.field_29);
            class363.t(this.field_30);
            class363.s(this.field_26);
            class363.u(this.field_27);
            class363.t(this.field_28);
            class363.h(this.field_7.z());
            class363.b(this.field_7.T());
            class363.i(this.field_7.l());
            class363.c(this.field_7.R());
            class363.e(this.field_7.g());
            class363.f(this.field_7.X());
            if (Class192.c() > 13) {
                class363.a(this.field_7.z(), this.field_7.l(), this.field_7.g(), this.field_7.U(), this.field_7.K());
            } else {
                class363.a(this.field_7.s());
            }
            class363.e(this.field_7.k(), this.field_7.D(), this.field_7.u());
        } else {
            class363.h(this.field_8);
            class363.b(this.field_9);
            class363.i(this.field_10);
            class363.c(this.field_11);
            class363.e(this.field_12);
            class363.f(this.field_13);
            class363.c(this.field_8, this.field_10, this.field_12);
        }
    }

    private void method_7() {
        boolean bl;
        if (Class336.x().d()) {
            return;
        }
        int n = Class336.s().j().i();
        int n6 = Class336.s().A().i();
        int n10 = Class336.s().g().i();
        int n11 = Class336.s().n().i();
        double d3 = this.field_1.a() / 5.0;
        if (Class255.a(Class336.s().l()) && Class336.N()) {
            this.field_17 += d3;
            this.field_20 += d3;
        } else if (Class255.a(Class336.s().u()) && Class336.N()) {
            this.field_17 -= d3;
            this.field_20 -= d3;
        }
        double d4 = Class336.k().U() + 90.0f;
        boolean bl2 = Keyboard.isKeyDown((int)n) && Class336.N();
        boolean bl3 = Keyboard.isKeyDown((int)n6) && Class336.N();
        boolean bl4 = Keyboard.isKeyDown((int)n10) && Class336.N();
        boolean bl5 = bl = Keyboard.isKeyDown((int)n11) && Class336.N();
        if (bl2) {
            if (bl4) {
                d4 -= 45.0;
            } else if (bl) {
                d4 += 45.0;
            }
        } else if (bl3) {
            d4 += 180.0;
            if (bl4) {
                d4 += 45.0;
            } else if (bl) {
                d4 -= 45.0;
            }
        } else if (bl4) {
            d4 -= 90.0;
        } else if (bl) {
            d4 += 90.0;
        }
        if (bl2 || bl4 || bl3 || bl) {
            this.field_16 += Math.cos(Math.toRadians(d4)) * d3;
            this.field_18 += Math.sin(Math.toRadians(d4)) * d3;
            this.field_19 += Math.cos(Math.toRadians(d4)) * d3;
            this.field_23 += Math.sin(Math.toRadians(d4)) * d3;
        }
    }

    @Override
    public void a(Class746 class746) {
        if (class746.getOverlayType().toString().toUpperCase().equals("BLOCK")) {
            class746.getEvent().a(true);
        }
    }
}

