/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import java.util.Random;
import manthe.Class106;
import manthe.Class133;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class193;
import manthe.Class28;
import manthe.Class336;
import manthe.Class363;
import manthe.Class404;
import manthe.Class410;
import manthe.Class458;
import manthe.Class463;
import manthe.Class498;
import manthe.Class731;
import manthe.Class763;
import manthe.Class971;
import manthe.Class998;

public class Class1504
extends Class1405 {
    private final Class133 field_0 = Class133.a((Object)this, "Only when targeting", false, "Only reduce knockback while being face to face with opponent");
    private final Class133 field_1 = Class133.a((Object)this, "Water check", false, "Won't reduce knockback if in water");
    private final Class133 field_2 = Class133.a((Object)this, "Kite mode", false, "Increases knockback while not facing opponent");
    private final Class133 field_3 = Class133.a((Object)this, "Always Kite", false, "Increase knockback regardless if not facing opponent");
    private final Class133 field_4 = Class133.a((Object)this, "Anti-Combo", false, "Helps prevent a combo on you.");
    private final Class133 field_5 = Class133.a((Object)this, "Air Only", false, "Only count hits in air.");
    private final Class137 field_6 = Class137.a(this, "Horizontal", "#", "%", 0.0, 90.0, 100.0);
    private final Class137 field_7 = Class137.a(this, "Vertical", "#", "%", 0.0, 100.0, 100.0);
    private final Class137 field_8 = Class137.a(this, "Chance", "#", "%", 0.0, 90.0, 100.0);
    private final Class137 field_9 = Class137.a(this, "Kite horizontal", "#", "%", 100.0, 120.0, 300.0);
    private final Class137 field_10 = Class137.a(this, "Kite vertical", "#", "%", 100.0, 120.0, 300.0);
    private final Class137 field_11 = Class137.a((Object)this, "Combo Amount", "#", "hits", 1.0, 3.0, 5.0, 1.0);
    private final Class28 field_12 = new Class28();
    private float field_13 = -999.0f;
    private Class498 field_14;
    private Class363 field_15;
    private int field_16;

    public Class1504() {
        super("Velocity", -65404, Class106.field_1, "Reduces knockback taken");
        this.field_2.a(this.field_9, this.field_10, this.field_3);
        this.field_4.a(this.field_5, this.field_11);
        this.a(this.field_6, this.field_7, this.field_8, this.field_0, this.field_1, this.field_4, this.field_5, this.field_11, this.field_2, this.field_9, this.field_10, this.field_3);
    }

    private boolean method_0() {
        Class363 class363 = Class336.k();
        if (class363.e()) {
            return true;
        }
        if (this.field_1.u().booleanValue() && class363.H()) {
            return true;
        }
        if (!this.field_4.u().booleanValue()) {
            return false;
        }
        return (double)this.field_16 < this.field_11.a();
    }

    @Override
    public void a(Class731 class731) {
        this.a(this.field_4.u() != false ? this.field_16 + "" : "");
        if (this.method_0()) {
            return;
        }
        try {
            double d3;
            double d4;
            double d5;
            double d6;
            double d7;
            double d8;
            double d10;
            double d11;
            double d12;
            int n;
            double d13;
            Random random;
            boolean bl;
            boolean bl2;
            Class363 class363;
            Class458 class458;
            if (class731.getPacketInstance() == null) {
                return;
            }
            Class458 class4582 = class731.getPacket();
            if (class4582.a(Class15.field_206)) {
                class458 = new Class463(class4582);
                class363 = Class336.k();
                bl2 = Class971.e(class363);
                bl = Class971.b((Class404)class363);
                if (this.field_2.u().booleanValue() && this.field_3.u().booleanValue()) {
                    bl = false;
                }
                if (bl2 && !bl && !this.field_2.u().booleanValue() && this.field_0.u().booleanValue()) {
                    return;
                }
                random = new Random();
                d13 = random.nextDouble();
                n = Class193.a(random, 0, 100);
                if ((double)n >= 100.0 - this.field_8.a()) {
                    d12 = ((Class463)class458).i();
                    d11 = ((Class463)class458).h();
                    d10 = ((Class463)class458).g();
                    if (bl2 && !bl && this.field_2.u().booleanValue()) {
                        double d14 = this.field_9.a() / 100.0;
                        double d15 = this.field_10.a() / 100.0;
                        double d16 = this.method_1(d12, d14);
                        double d17 = this.method_1(d11, d15);
                        double d18 = this.method_1(d10, d14);
                        ((Class463)class458).b((float)d16);
                        ((Class463)class458).a((float)d17);
                        ((Class463)class458).c((float)d18);
                        return;
                    }
                    d8 = this.field_6.a();
                    d7 = d8 + (d8 + 5.0 - d8) * d13;
                    if (d7 >= 100.0) {
                        d7 = 100.0;
                    }
                    if ((d6 = (d5 = this.field_7.a().doubleValue()) + (d5 + 5.0 - d5) * d13) >= 90.0) {
                        d6 = 100.0;
                    }
                    d4 = d7 / 100.0;
                    d3 = d6 / 100.0;
                    double d19 = this.method_1(d12, d4);
                    double d20 = this.method_1(d11, d3);
                    double d21 = this.method_1(d10, d4);
                    ((Class463)class458).b((float)d19);
                    ((Class463)class458).a((float)d20);
                    ((Class463)class458).c((float)d21);
                    if (d8 == 0.0 && d5 == 0.0) {
                        class731.a(true);
                    }
                }
            }
            if (class4582.a(Class15.field_208)) {
                class458 = new Class410(class4582);
                class363 = Class336.k();
                if (class363.e()) {
                    return;
                }
                if (((Class410)class458).h() == class363.q()) {
                    bl2 = Class971.e(class363);
                    bl = Class971.b((Class404)class363);
                    if (this.field_2.u().booleanValue() && this.field_3.u().booleanValue()) {
                        bl = false;
                    }
                    if (!bl2 && !bl && !this.field_2.u().booleanValue() && this.field_0.u().booleanValue()) {
                        return;
                    }
                    random = new Random();
                    d13 = random.nextDouble();
                    n = Class193.a(random, 0, 100);
                    if ((double)n >= 100.0 - this.field_8.a()) {
                        d12 = ((Class410)class458).j();
                        d11 = ((Class410)class458).g();
                        d10 = ((Class410)class458).i();
                        if (bl2 && !bl && this.field_2.u().booleanValue()) {
                            d8 = this.field_9.a() / 100.0;
                            d7 = this.field_10.a() / 100.0;
                            int n6 = (int)(d12 * d8);
                            int n10 = (int)(d11 * d7);
                            int n11 = (int)(d10 * d8);
                            ((Class410)class458).a(n6);
                            ((Class410)class458).c(n10);
                            ((Class410)class458).b(n11);
                            return;
                        }
                        d8 = this.field_6.a();
                        d7 = d8 + (d8 + 5.0 - d8) * d13;
                        if (d7 >= 100.0) {
                            d7 = 100.0;
                        }
                        if ((d6 = (d5 = this.field_7.a().doubleValue()) + (d5 + 5.0 - d5) * d13) >= 90.0) {
                            d6 = 100.0;
                        }
                        d4 = d7 / 100.0;
                        d3 = d6 / 100.0;
                        int n12 = (int)(d12 * d4);
                        int n13 = (int)(d11 * d3);
                        int n14 = (int)(d10 * d4);
                        ((Class410)class458).a(n12);
                        ((Class410)class458).c(n13);
                        ((Class410)class458).b(n14);
                        if (d8 == 0.0 && d5 == 0.0) {
                            class731.a(true);
                        }
                    }
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    @Override
    public void a(Class763 class763) {
        Class363 class363;
        this.a(this.field_4.u() != false ? this.field_16 + "" : "");
        if (this.field_4.u().booleanValue() && class763.getEntity().a(Class15.field_4)) {
            class363 = Class336.k();
            if (!(class363.aN() != 10 || this.field_5.u().booleanValue() && class363.v())) {
                ++this.field_16;
                this.field_12.d();
            }
            if (this.field_16 > 0 && class363.v() && this.field_12.a(200L)) {
                this.field_16 = 0;
            }
        }
        if (Class1.ib() || this.method_0()) {
            return;
        }
        if (this.field_14 == null || !this.field_14.equals(Class336.t())) {
            this.field_14 = Class336.t();
            this.field_13 = -999.0f;
            return;
        }
        if (this.field_15 == null || !this.field_15.equals(Class336.k())) {
            this.field_15 = Class336.k();
            this.field_13 = -999.0f;
            return;
        }
        class363 = Class336.k();
        if (class763.getEntity().equals(class363)) {
            boolean bl = Class971.e(class363);
            boolean bl2 = Class971.b((Class404)class363);
            if (this.field_2.u().booleanValue() && this.field_3.u().booleanValue()) {
                bl2 = false;
            }
            float f10 = class363.aD();
            if (this.field_13 == -999.0f || f10 > this.field_13) {
                this.field_13 = f10;
            } else if (f10 < this.field_13 && (class363.k() != 0.0 || class363.D() != 0.0 || class363.u() != 0.0)) {
                this.field_13 = f10;
                if (bl && !bl2 && !this.field_2.u().booleanValue() && this.field_0.u().booleanValue()) {
                    return;
                }
                Random random = new Random();
                double d3 = random.nextDouble();
                int n = random.nextInt(100);
                if ((double)n > 100.0 - this.field_8.a()) {
                    double d4;
                    double d5;
                    if (bl && !bl2 && this.field_2.u().booleanValue()) {
                        double d6 = this.field_9.a() / 100.0;
                        double d7 = this.field_10.a() / 100.0;
                        class363.k(this.method_1(class363.k(), d6));
                        class363.l(this.method_1(class363.D(), d7));
                        class363.d(this.method_1(class363.u(), d6));
                        return;
                    }
                    double d8 = this.field_6.a();
                    double d10 = d8 + (d8 + 5.0 - d8) * d3;
                    if (d10 >= 100.0) {
                        d10 = 100.0;
                    }
                    if ((d5 = (d4 = this.field_7.a().doubleValue()) + (d4 + 5.0 - d4) * d3) >= 90.0) {
                        d5 = 100.0;
                    }
                    double d11 = d10 / 100.0;
                    double d12 = d5 / 100.0;
                    class363.k(this.method_1(class363.k(), d11));
                    class363.l(this.method_1(class363.D(), d12));
                    class363.d(this.method_1(class363.u(), d11));
                    if (d8 <= 1.0) {
                        class363.k(0.0);
                        class363.d(0.0);
                    }
                    if (d4 <= 1.0) {
                        class363.l(0.0);
                    }
                }
            }
        }
    }

    private double method_1(double d3, double d4) {
        String string = Double.toString(Math.abs(d3));
        String string2 = string.contains(",") ? "," : ".";
        int n = string.indexOf(string2);
        int n6 = string.length() - n - 1;
        Class998 class998 = new Class998(n6);
        return class998.a(d3 * d4);
    }
}

