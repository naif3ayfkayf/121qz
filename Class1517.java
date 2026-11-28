/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import manthe.Class1017;
import manthe.Class106;
import manthe.Class133;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class150;
import manthe.Class193;
import manthe.Class268;
import manthe.Class28;
import manthe.Class281;
import manthe.Class336;
import manthe.Class346;
import manthe.Class358;
import manthe.Class363;
import manthe.Class369;
import manthe.Class377;
import manthe.Class404;
import manthe.Class413;
import manthe.Class455;
import manthe.Class47;
import manthe.Class490;
import manthe.Class494;
import manthe.Class507;
import manthe.Class744;
import manthe.Class754;
import manthe.Class763;
import manthe.Class769;
import manthe.Class920;
import manthe.Class967;

public class Class1517
extends Class1405 {
    private final Class967 field_0 = new Class967("On bind");
    private final Class967 field_1 = new Class967("Aggro");
    private final Class150 field_2 = Class150.a((Object)this, "Mode", "On bind - searches for thrown pearls and throws upon pressing bind\nAggro - Throws pearl as soon as enemy throws theirs", this.field_0, this.field_0, this.field_1);
    private final Class137 field_3 = Class137.a((Object)this, "Angle Limit", "#", "", 30.0, 180.0, 360.0, 5.0);
    private final Class137 field_4 = Class137.a(this, "Distance Limit", "#.#", "m", 0.0, 6.0, 10.0, 0.1, "The minimum distance a pearl needs to land away from you\nin order to pearl towards it.");
    private final Class137 field_5 = Class137.a((Object)this, "Horizontal Speed", "#.#", "", 0.1, 5.0, 15.0, 0.5);
    private final Class137 field_6 = Class137.a((Object)this, "Vertical Speed", "#.#", "", 0.1, 5.0, 15.0, 0.5);
    private final Class133 field_7 = Class133.a((Object)this, "Silent Throw", false, "Throws the enderpearl without swapping your hand.");
    private final Class133 field_8 = Class133.a((Object)this, "Vertical Check", false, "Checks if the pearl landing positions Y is higher a certain amount above you.");
    private final Class28 field_9 = new Class28();
    private final Class1017 field_10 = new Class1017(Collections.singleton(Class15.field_146), Color.WHITE);
    private boolean field_11;
    private boolean field_12;
    private boolean field_13;
    private Class377 field_14;
    private int field_15;
    private boolean field_16;
    private float field_17;
    private float field_18;

    public Class1517() {
        super("AutoPearl", -16711936, Class106.field_2, "Aims and throws a pearl at an enemies pearl trajectory.");
        this.a(this.field_2, this.field_5, this.field_6, this.field_3, this.field_4, this.field_8, this.field_7);
    }

    @Override
    public void s() {
        Class363 class363 = Class336.k();
        if (class363.d()) {
            this.field_17 = class363.U();
            this.field_18 = class363.K();
        }
        if (this.field_11 && this.field_2.v().equals(this.field_0)) {
            this.d(false);
            return;
        }
        if (this.method_6() || this.field_2.v().equals(this.field_1)) {
            this.field_11 = true;
        } else {
            this.d(false);
        }
    }

    @Override
    public void J() {
        this.field_11 = false;
    }

    private void method_0(Class369 class369, Class363 class363, int n) {
        class369.a(n);
        if (this.field_7.u().booleanValue()) {
            class363.bp().a(Class413.a(n));
            Class336.K().h();
        }
    }

    private Class268 method_1(Class377 class377) {
        Class268 class268;
        if (class377.v()) {
            return null;
        }
        Iterator<Class268> iterator = this.method_2().iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(class268 = iterator.next()).a(class377));
        return class268;
    }

    private List<Class268> method_2() {
        ArrayList<Class268> arrayList = new ArrayList<Class268>();
        arrayList.add(this.field_10);
        return arrayList;
    }

    private Class490 method_3(Class377 class377) {
        if (!class377.a(Class15.field_143)) {
            return null;
        }
        Class494 class494 = Class336.t();
        double d3 = class377.z();
        double d4 = class377.l();
        double d5 = class377.g();
        double d6 = class377.k();
        double d7 = class377.D();
        double d8 = class377.u();
        while (true) {
            Class490 class490 = Class490.b(d3, d4, d5);
            Class490 class4902 = Class490.b(d3 + d6, d4 + d7, d5 + d8);
            Class507 class507 = class494.a(class490, class4902, false, class377.a(Class15.field_140), false);
            d3 += d6;
            d4 += d7;
            d5 += d8;
            if (class507.d()) {
                d3 = class507.k().g();
                d4 = class507.k().h();
                d5 = class507.k().f();
                Class363 class363 = Class336.k();
                return (double)Math.abs(this.method_4(d3, d5)) <= this.field_3.a() / 2.0 && class363.a(d3, d4, d5) > this.field_4.a() && (this.field_8.u() == false || d4 - class363.l() < 7.0) ? Class490.b(d3, d4, d5) : null;
            }
            if (d4 < -128.0) {
                return null;
            }
            d6 *= class377.H() ? 0.8 : 0.99;
            d7 *= class377.H() ? 0.8 : 0.99;
            d8 *= class377.H() ? 0.8 : 0.99;
            d7 -= 0.05;
        }
    }

    private float method_4(double d3, double d4) {
        Class363 class363 = Class336.k();
        double d5 = d3 - class363.z();
        double d6 = d4 - class363.g();
        double d7 = d6 < 0.0 && d5 < 0.0 ? 90.0 + Math.toDegrees(Math.atan(d6 / d5)) : (d6 < 0.0 && d5 > 0.0 ? -90.0 + Math.toDegrees(Math.atan(d6 / d5)) : Math.toDegrees(-Math.atan(d5 / d6)));
        return Class193.a(-(class363.U() - (float)d7));
    }

    @Override
    public void a(Class744 class744) {
        if (!this.field_2.v().equals(this.field_1)) {
            return;
        }
        Class404 class404 = class744.getEntity();
        Class363 class363 = Class336.k();
        if (class404.a(Class15.field_143)) {
            Class358 class358 = new Class358(class404.a());
            Class377 class377 = new Class377(class404.a());
            Class268 class268 = this.method_1(class358);
            if (class268 != null) {
                Class920 class920;
                float f10;
                Class346 class346 = this.method_5();
                if (class346.e()) {
                    return;
                }
                float f11 = class363.a(class377);
                float f12 = class346.a(class377);
                if (f12 < f11 && !Float.isNaN(f10 = Class47.a(class920 = new Class920(class377.z(), class377.l(), class404.g()), 1.5))) {
                    this.field_14 = class377;
                    this.field_9.d();
                }
            }
        }
    }

    private Class346 method_5() {
        float f10 = 999.0f;
        int n = 0;
        Class494 class494 = Class336.t();
        Class363 class363 = Class336.k();
        for (Object e10 : class494.l()) {
            float f11;
            Class404 class404 = new Class404(e10);
            if (class404.equals(class363) || !class404.a(Class15.field_32) || !((f11 = class363.a(class404)) < f10)) continue;
            n = class404.q();
            f10 = f11;
        }
        if (n == 0) {
            return new Class346(null);
        }
        return new Class346(class494.a(n));
    }

    @Override
    public void b(Class769 class769) {
        Class363 class363 = Class336.k();
        if (!this.field_13) {
            return;
        }
        int n = 36;
        while (n < 45) {
            Class455 class455;
            if (class363.aY().a(n).h() && (class455 = class363.aY().a(n).f().k()).a(Class15.field_41)) {
                Class369 class369 = class363.aU();
                this.field_15 = class369.i();
                if (class369.i() != n - 36) {
                    this.method_0(class369, class363, n - 36);
                }
                if (Class336.K().a(class363, class363.i(), class363.aY().a(n).f())) {
                    if (this.field_2.v().equals(this.field_0)) {
                        if (this.field_7.u().booleanValue()) {
                            this.method_0(class369, class363, this.field_15);
                        }
                        this.d(false);
                    } else {
                        this.field_16 = true;
                    }
                    this.field_14 = null;
                    this.field_12 = false;
                    this.field_13 = false;
                    return;
                }
            }
            ++n;
        }
        return;
    }

    @Override
    public void b(Class754 class754) {
        Class281 class281;
        Class363 class363 = Class336.k();
        if (class363.e()) {
            return;
        }
        if (this.field_9.a(1000L) && this.field_14 != null) {
            this.field_14 = null;
        }
        if (this.field_16) {
            class281 = class363.aU();
            this.method_0((Class369)class281, class363, this.field_15);
            this.field_16 = false;
            this.field_14 = null;
        }
        class281 = Class336.t();
        Class281 class2812 = null;
        if (this.field_2.v().equals(this.field_1)) {
            if (this.field_14 != null) {
                if (!this.method_6()) {
                    this.field_14 = null;
                    return;
                }
                class2812 = this.method_3(this.field_14);
            }
        } else {
            for (Object e10 : ((Class494)class281).l()) {
                Class404 class404 = new Class404(e10);
                if (!class404.a(Class15.field_143)) continue;
                Class358 class358 = new Class358(class404.a());
                Class377 class377 = new Class377(class404.a());
                Class268 class268 = this.method_1(class358);
                if (class268 == null) continue;
                class2812 = this.method_3(class377);
            }
        }
        if (class2812 != null && class2812.d()) {
            float f10 = this.method_4(((Class490)class2812).g(), ((Class490)class2812).f());
            if (f10 > this.field_5.a().floatValue()) {
                f10 = this.field_5.a().floatValue();
            } else if (f10 < -this.field_5.a().floatValue()) {
                f10 = -this.field_5.a().floatValue();
            }
            float f11 = this.field_17 + f10;
            float f12 = -(this.field_18 - Class47.a(((Class490)class2812).i(), 1.5));
            if (f12 > this.field_6.a().floatValue()) {
                f12 = this.field_6.a().floatValue();
            } else if (f12 < -this.field_6.a().floatValue()) {
                f12 = -this.field_6.a().floatValue();
            }
            float f13 = this.field_18 + f12;
            this.field_17 = f11;
            class363.i(this.field_17);
            if (!Float.isNaN(f13)) {
                this.field_18 = f13;
                class363.d(this.field_18);
            }
            if (!this.field_12) {
                this.field_12 = (double)Math.abs(this.method_4(((Class490)class2812).g(), ((Class490)class2812).f())) < 0.5 && (double)Math.abs(f12) < 0.5;
                return;
            }
            if (!this.field_13) {
                return;
            }
        } else {
            this.field_17 = class363.U();
            this.field_18 = class363.K();
        }
        if (this.field_2.v().equals(this.field_0)) {
            this.d(false);
        }
    }

    @Override
    public void a(Class763 class763) {
        if (this.field_12 && !this.field_13) {
            this.field_13 = true;
        }
    }

    private boolean method_6() {
        Class363 class363 = Class336.k();
        int n = 36;
        while (n < 45) {
            Class455 class455;
            if (class363.aY().a(n).h() && (class455 = class363.aY().a(n).f().k()).a(Class15.field_41)) {
                return true;
            }
            ++n;
        }
        return false;
    }
}

