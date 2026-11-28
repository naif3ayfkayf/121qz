/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import java.util.Random;
import manthe.Class106;
import manthe.Class133;
import manthe.Class135;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class151;
import manthe.Class169;
import manthe.Class193;
import manthe.Class204;
import manthe.Class255;
import manthe.Class336;
import manthe.Class363;
import manthe.Class390;
import manthe.Class404;
import manthe.Class424;
import manthe.Class494;
import manthe.Class754;
import manthe.Class842;
import manthe.Class919;
import manthe.Class938;
import manthe.Class971;
import manthe.Class973;

public class Class1501
extends Class1405 {
    private final Class151 field_0 = Class151.a(this);
    private final Class133 field_1 = Class133.a((Object)this, "Click Aim", true, "Only aim while mouse is down");
    private final Class133 field_2 = Class133.a((Object)this, "Aim Vertically", false, "Aims up and down as well");
    private final Class133 field_3 = Class133.a((Object)this, "Aim while on target", true, "Continue to adjust aim while hovering over target");
    private final Class133 field_4 = Class133.a((Object)this, "Strafe increase", false, "Increase speed whiling strafing away from target");
    private final Class133 field_5 = Class133.a((Object)this, "Check block break", false, "Prevents from aiming while breaking blocks");
    private final Class133 field_6 = Class133.a((Object)this, "Limit to items", false, "AimAssist functions only while holding selected items");
    private final Class135 field_7 = Class135.a((Object)this, "aimassist-alloweditems", "Allowed Items", Class135.field_0, new Class842("swords"));
    private final Class137 field_8 = Class137.a(this, "Vertical Speed", "#.#", "", 1.0, 5.0, 10.0);
    private final Class137 field_9 = Class137.a(this, "Horizontal Speed", "#.#", "", 1.0, 5.0, 10.0);
    private final Class137 field_10 = Class137.a(this, "Max Angle", "#", "", 1.0, 180.0, 360.0, 1.0, "Maximum allowed angle to still aim at target");
    private final Class137 field_11 = Class137.a(this, "Distance", "#.#", "", 1.0, 5.0, 8.0, 0.1, "Maximum distance allowed to still aim at target");
    private final Random field_12 = new Random();
    private final Random field_13 = new Random();
    private float field_14 = 0.0f;
    private float field_15 = 0.0f;
    private boolean field_16;
    private int field_17;
    private int field_18;
    private float field_19;
    private float field_20;
    private float field_21;
    private float field_22;
    private boolean field_23;
    private boolean field_24;
    private double field_25;
    private double field_26;
    private double field_27;
    private int field_28;
    private int field_29;
    private boolean field_30;
    private float field_31;
    private float field_32;
    private float field_33;
    private float field_34;
    private int field_35;
    private int field_36;
    private double field_37;
    private boolean field_38;
    private Class390 field_39 = null;
    private int field_40;
    private int field_41;
    private int field_42 = 0;

    public Class1501() {
        super("AimAssist", -327674, Class106.field_1, "Smoothly aims to closest valid target");
        this.field_2.a(new Class169[]{this.field_8});
        this.field_6.a(new Class169[]{this.field_7});
        this.a(this.field_0, this.field_1, this.field_3, this.field_4, this.field_5, this.field_2, this.field_8, this.field_9, this.field_10, this.field_11, this.field_6, this.field_7);
    }

    private void method_0() {
        if (Class336.t().e() || Class336.k().e()) {
            return;
        }
        if (!this.method_8()) {
            this.method_2();
            return;
        }
        if (this.field_39 != null && this.field_39.e()) {
            this.field_39 = null;
        }
        if (this.field_1.u().booleanValue() && !Class255.f()) {
            this.field_39 = null;
            this.method_2();
            return;
        }
        if (this.field_39 != null && (Class971.c(this.field_39) || (double)Class336.k().a(this.field_39) > this.field_11.a())) {
            this.method_2();
            this.field_39 = null;
        }
        if (this.field_1.u().booleanValue() && Class255.f() && this.field_39 == null || !this.field_1.u().booleanValue()) {
            Class390 class390 = this.method_9();
            if (!this.field_1.u().booleanValue()) {
                ++this.field_36;
                if (this.field_36 > 700 || this.field_39 == null) {
                    this.field_39 = class390;
                    this.field_36 = 0;
                }
            } else {
                this.field_39 = class390;
            }
        }
        if (Class336.t().a() == null) {
            return;
        }
        if (this.field_39 != null && Class336.x().a() == null) {
            this.method_1(this.field_38);
            this.method_5();
        } else {
            this.method_2();
        }
    }

    void method_1(boolean bl) {
        ++this.field_35;
        if (this.field_35 > 10) {
            this.field_32 = this.field_31;
            this.field_34 = this.field_33;
            this.field_33 = 0.0f;
            this.field_31 = 0.0f;
            this.field_35 = 0;
        }
    }

    void method_2() {
        this.field_19 = 0.0f;
        this.field_20 = 0.0f;
        this.field_40 = 0;
        this.field_41 = 0;
        this.field_17 = 0;
        this.field_18 = 0;
        this.field_21 = 0.0f;
    }

    void method_3(float f10) {
        if (f10 != 0.0f) {
            f10 *= 5.0f;
            float f11 = this.field_8.a().floatValue();
            float f12 = Class971.a((Class404)Class336.k(), this.field_39);
            if (f12 <= 10.0f) {
                this.field_15 = f11;
            }
            if (this.field_15 > 0.0f) {
                f11 -= this.field_15 / 3.0f;
                this.field_15 -= f12 / 200.0f;
            }
            float f13 = 1.0f * f11 * f10;
            this.field_20 += f13;
        } else {
            this.field_20 = 0.0f;
        }
    }

    void method_4(float f10) {
        if (f10 != 0.0f) {
            f10 *= 5.0f;
            float f11 = this.field_9.a().floatValue();
            float f12 = Class971.b(Class336.k(), this.field_39);
            if (f12 <= 10.0f) {
                this.field_14 = f11;
            }
            if (this.field_14 > 0.0f) {
                f11 -= this.field_14 / 3.0f;
                this.field_14 -= f12 / 200.0f;
            }
            float f13 = 1.0f * f11 * f10;
            this.field_19 += f13;
        } else {
            this.field_19 = 0.0f;
        }
    }

    @Override
    public void b(Class754 class754) {
        if (Class336.t().e()) {
            return;
        }
        float f10 = Class336.s().r();
        this.field_19 += (float)this.field_17;
        this.field_20 += (float)this.field_18;
        int n = (int)this.field_19;
        int n6 = (int)(-this.field_20);
        float f11 = f10 * 0.6f + 0.2f;
        float f12 = f11 * f11 * f11 * 8.0f;
        float f13 = (float)n * f12;
        float f14 = (float)n6 * f12;
        Class919.b(f13, f14);
        this.field_19 = 0.0f;
        this.field_20 = 0.0f;
        this.field_17 = 0;
        this.field_18 = 0;
    }

    private void method_5() {
        float f10;
        this.method_6();
        double d3 = this.field_39.W();
        double d4 = this.field_39.ab();
        double d5 = d3 - this.field_25;
        double d6 = d4 - this.field_26;
        this.field_25 = d3;
        this.field_26 = d4;
        Class363 class363 = Class336.k();
        double d7 = 1.6;
        this.field_16 = false;
        double d8 = Class971.b(class363.W(), class363.ab(), class363.U(), d3 + d5 * d7, d4 + d6 * d7);
        boolean bl = Class971.a(class363.W(), class363.ab(), (double)class363.U(), d3 + d5 * d7, d4 + d6 * d7);
        int n = Math.abs(Class971.a((Class404)class363, this.field_39)) - 10;
        float f11 = 1.0f;
        float f12 = 1.0f;
        if (this.field_16 && !this.field_3.u().booleanValue()) {
            this.method_2();
            return;
        }
        f11 = (float)((double)f11 + Class193.a(this.field_12, 0.0, 2.0));
        f11 = (float)((double)f11 + d8 / 50.0);
        if (Math.abs(d8 - this.field_27) > 6.0) {
            f11 = (float)((double)f11 + d8 / 35.0);
        }
        double d10 = (9.0f - class363.a(this.field_39)) / 2.5f - 2.0f;
        d10 = Math.max(0.0, d10);
        f11 = (float)((double)f11 + d10);
        if (this.field_4.u().booleanValue() && (!bl && class363.bg().h() > 0.0f || bl && class363.bg().h() < 0.0f)) {
            f11 = (float)((double)f11 * 1.3);
        }
        if (class363.a(this.field_39) < 0.5f) {
            f11 /= 5.0f;
        }
        float f13 = bl ? -f11 : (f11 /= 90.0f);
        boolean bl2 = Class971.c(class363, this.field_39);
        float f14 = f10 = bl2 ? f12 : -(f12 /= 90.0f);
        if (d8 < 5.0) {
            this.field_29 = 0;
            f13 = 0.0f;
            this.field_34 *= 0.7f;
            if (bl && class363.bg().h() > 0.0f || !bl && class363.bg().h() < 0.0f) {
                this.field_34 *= 0.5f;
            }
            if (this.field_16) {
                f10 = 0.0f;
                this.field_32 = 0.0f;
            }
        } else {
            ++this.field_29;
        }
        if (bl != this.field_23) {
            this.field_34 = -this.field_34;
            this.field_33 = -this.field_33;
            this.field_19 = 0.0f;
        }
        if (bl2 != this.field_24) {
            this.field_32 = -this.field_32;
            this.field_31 = -this.field_31;
            this.field_20 = 0.0f;
        }
        if (n < 5) {
            f10 = 0.0f;
            this.field_32 *= 0.7f;
        }
        this.field_33 += f13;
        this.field_31 += f10;
        f13 = this.field_34;
        f10 = this.field_32;
        if (Math.abs(f13) > 10.0f) {
            this.field_33 = 0.0f;
            this.field_34 = 0.0f;
            return;
        }
        float f15 = f13 * 0.15f;
        if (d8 <= 9.0) {
            f15 = (float)((double)f15 / (10.0 - d8));
        }
        boolean bl3 = this.field_38 = d8 > 5.0;
        if (Float.isNaN(f15)) {
            this.field_33 = 0.0f;
            this.field_34 = 0.0f;
            return;
        }
        this.method_4(f15);
        if (this.field_2.u().booleanValue()) {
            float f16 = (float)((double)f10 * 0.15);
            if (Float.isNaN(f16)) {
                this.field_31 = 0.0f;
                this.field_32 = 0.0f;
                return;
            }
            this.method_3(f16);
        }
        this.field_24 = bl2;
        this.field_23 = bl;
        ++this.field_28;
        if (this.field_28 > 10) {
            this.field_27 = d8;
            this.field_28 = 0;
        }
    }

    private void method_6() {
        this.field_37 += 1.0;
        if (this.field_37 >= (double)(250 + this.field_13.nextInt(50))) {
            this.field_37 = Class193.a(this.field_13, -100, -50);
            this.field_40 = Class193.a(this.field_13, -1, 2);
            this.field_41 = Class193.a(this.field_13, -1, 2);
        }
        int n = this.field_40;
        int n6 = this.field_41;
        if (this.field_13.nextInt(10) < 2) {
            // empty if block
        }
        if (this.field_13.nextInt(10) < 2) {
            // empty if block
        }
        if (this.field_13.nextInt(10) < 2) {
            n = 0;
        }
        if (this.field_13.nextInt(10) < 2) {
            n6 = 0;
        }
        if (this.field_37 < 0.0) {
            n = 0;
            n6 = 0;
        }
        if (this.field_13.nextInt(20) == 1) {
            this.field_17 += n;
            this.field_18 += n6;
        }
        if (this.field_19 > 0.0f && this.field_17 < 0 || this.field_19 < 0.0f && this.field_17 > 0) {
            this.field_17 = 0;
        }
    }

    private boolean method_7() {
        if (!this.field_6.u().booleanValue()) {
            return true;
        }
        Class424 class424 = Class336.k().a_();
        return this.field_7.a(class424, true);
    }

    private boolean method_8() {
        if (Class336.k().e() || Class336.K().e()) {
            return false;
        }
        if (this.field_5.u().booleanValue()) {
            if (Class336.K().g()) {
                this.field_42 = 250;
                return false;
            }
            if (this.field_42 > 0) {
                --this.field_42;
            }
            if (this.field_42 > 0) {
                return false;
            }
        }
        return this.method_7();
    }

    private Class390 method_9() {
        Class494 class494 = Class336.t();
        if (class494.e()) {
            return null;
        }
        Class390 class390 = null;
        double d3 = 360.0;
        Iterator iterator = class494.k().iterator();
        while (iterator.hasNext()) {
            double d4;
            Class204 class204;
            Object e10 = iterator.next();
            if (!this.field_0.a(new Class404(e10))) continue;
            Class363 class363 = Class336.k();
            if (class363.e()) {
                return null;
            }
            Class390 class3902 = new Class390(e10);
            if ((double)class363.a(class3902) > this.field_11.a() || (class204 = Class938.field_6.N().b(class3902.S())) != null && !class204.c() || !((d4 = (double)Class971.b(class363, class3902)) < d3) || !(d4 <= this.field_10.a() / 2.0)) continue;
            d3 = d4;
            class390 = class3902;
        }
        return class390;
    }

    public Class390 S() {
        return this.field_39;
    }

    @Override
    public void s() {
        if (!this.field_30) {
            this.field_30 = true;
            new Class973(this).start();
        }
    }

    static void method_10(Class1501 class1501) {
        class1501.method_0();
    }
}

