/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import manthe.Class1184;
import manthe.Class1244;
import manthe.Class137;
import manthe.Class1408;
import manthe.Class15;
import manthe.Class150;
import manthe.Class193;
import manthe.Class204;
import manthe.Class255;
import manthe.Class28;
import manthe.Class336;
import manthe.Class363;
import manthe.Class389;
import manthe.Class390;
import manthe.Class393;
import manthe.Class404;
import manthe.Class424;
import manthe.Class47;
import manthe.Class754;
import manthe.Class769;
import manthe.Class920;
import manthe.Class938;
import manthe.Class967;
import manthe.Class971;

public class Class1451
extends Class1408 {
    private final Class967 field_0 = new Class967("Distance");
    private final Class967 field_1 = new Class967("FOV");
    private final Class150 field_2 = Class150.a((Object)this, "Sort Target", this.field_0, this.field_0, this.field_1);
    private final Class137 field_3 = Class137.a((Object)this, "Max angle", "#", "", 35.0, 90.0, 360.0, 5.0);
    private final Class137 field_4 = Class137.a((Object)this, "Distance", "#.#", "m", 1.0, 5.0, 7.0, 0.1);
    private final Class137 field_5 = Class137.a(this, "Horizontal Speed", "#.#", "", 1.0, 5.0, 15.0, 0.1, "Use a lower value if blatant is disabled.");
    private final Class137 field_6 = Class137.a(this, "Vertical Speed", "#.#", "", 1.0, 5.0, 15.0, 0.1, "Use a lower value if blatant is disabled.");
    private final Class28 field_7 = new Class28();
    private int field_8 = -1;
    private boolean field_9;
    private boolean field_10;

    public Class1451() {
        super("RodAimbot", "Aims at a target with prediction + correction.");
        this.a(this.field_5, this.field_6, this.field_3, this.field_4, this.field_2);
    }

    @Override
    public void s() {
        this.field_9 = false;
        this.field_10 = false;
        this.field_8 = -1;
    }

    @Override
    public void J() {
        if (this.field_8 != -1) {
            int n = Class336.s().s().i();
            Class389.a(n, false);
            Class389.a(n);
            Class336.k().aU().a(this.field_8);
        }
    }

    @Override
    public void b(Class769 class769) {
        Class363 class363 = Class336.k();
        if (class363.aW().e() && this.field_10 && !this.field_9 && this.field_7.a(50L)) {
            for (int i = 36; i < 45; ++i) {
                Class424 class424;
                if (!class363.aY().a(i).h() || !(class424 = class363.aY().a(i).f()).k().d() || !class424.k().a(Class15.field_117)) continue;
                this.field_8 = Class336.k().aU().i();
                class363.aU().a(i - 36);
                int n = Class336.s().s().i();
                Class389.a(n, true);
                Class389.a(n);
                Class389.a(n, false);
                this.field_9 = true;
                this.field_7.d();
                return;
            }
        }
        if (class363.aW().d()) {
            boolean bl;
            Class393 class393 = class363.aW();
            double d3 = Math.abs(class393.k());
            double d4 = Math.abs(class393.D());
            double d5 = Math.abs(class393.u());
            boolean bl2 = bl = d3 < 0.001 && d4 < 0.001 && d5 < 0.001;
            if (class363.aU().i() == this.field_8) {
                this.d(false);
            }
            if (class393.au().d() || bl || this.field_7.a(500L)) {
                this.field_9 = false;
                this.d(false);
            }
        }
    }

    @Override
    public void a(Class769 class769) {
    }

    @Override
    public void b(Class754 class754) {
        if (Class336.t().e()) {
            return;
        }
        if (this.field_9) {
            return;
        }
        Class390 class390 = this.method_2();
        Class363 class363 = Class336.k();
        if (class390 != null && class390.d() && class363.aW().e()) {
            float[] fArray = this.method_0(class390, 1.4f);
            if (!Float.isNaN(fArray[1])) {
                float f10 = fArray[0];
                float f11 = fArray[1];
                float f12 = this.field_5.a().floatValue() / 3.0f;
                float f13 = this.field_6.a().floatValue() / 3.0f;
                if (f10 > f12) {
                    f10 = f12;
                } else if (f10 < -f12) {
                    f10 = -f12;
                }
                if (f11 > f13) {
                    f11 = f13;
                } else if (f11 < -f13) {
                    f11 = -f13;
                }
                float f14 = Class336.s().r();
                float f15 = f14 * 0.6f + 0.2f;
                float f16 = f15 * f15 * f15 * 8.0f;
                int n = Math.round(f10 / f16);
                int n6 = Math.round(f11 / f16);
                float f17 = (float)n * f16;
                float f18 = (float)n6 * f16;
                float f19 = class363.U() + f17;
                float f20 = class363.K() + f18;
                boolean bl = this.field_10;
                boolean bl2 = this.field_10 = Math.abs(fArray[0]) <= 3.0f && Math.abs(fArray[1]) <= 3.0f && class363.aW().e();
                if (!bl && this.field_10) {
                    this.field_7.d();
                }
                class363.i(f19);
                class363.d(f20);
            }
        } else {
            if (!this.field_9) {
                this.d(false);
            }
            this.field_10 = false;
        }
    }

    private float[] method_0(Class404 class404, float f10) {
        double d3 = class404.z() - class404.T();
        double d4 = class404.g() - class404.X();
        double d5 = class404.l() - class404.R();
        Class363 class363 = Class336.k();
        double d6 = class363.a(class404);
        d6 -= d6 % 0.8;
        double d7 = d6 / 0.32 * d3 * 0.87;
        double d8 = d6 / 0.32 * d4 * 0.87;
        double d10 = 0.0;
        double d11 = class404.z() + d7 - class363.z();
        double d12 = class404.g() + d8 - class363.g();
        float f11 = this.method_1(d11, d12, class363.U());
        float f12 = Class47.a(new Class920(class404.z() + d7, class404.l() + 1.0 + d10, class404.g() + d8), f10) - class363.K();
        return new float[]{f11, f12};
    }

    private float method_1(double d3, double d4, float f10) {
        double d5 = d4 < 0.0 && d3 < 0.0 ? 90.0 + Math.toDegrees(Math.atan(d4 / d3)) : (d4 < 0.0 && d3 > 0.0 ? -90.0 + Math.toDegrees(Math.atan(d4 / d3)) : Math.toDegrees(-Math.atan(d3 / d4)));
        return Class193.a(-(f10 - (float)d5));
    }

    private Class390 method_2() {
        ArrayList<Class390> arrayList = new ArrayList<Class390>();
        ArrayList arrayList2 = new ArrayList(Class336.t().k());
        for (Object e10 : arrayList2) {
            Class390 class390;
            Class404 class404 = new Class404(e10);
            if (Class255.field_1 && class404.a(Class15.field_176) || !class404.a(Class15.field_15) || !this.method_3(class390 = new Class390(e10))) continue;
            arrayList.add(class390);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (this.field_2.v() == this.field_1) {
            arrayList.sort(new Class1184(this, null));
        }
        if (this.field_2.v() == this.field_0) {
            arrayList.sort(new Class1244(this, null));
        }
        return (Class390)arrayList.get(0);
    }

    private boolean method_3(Class390 class390) {
        if (class390.e()) {
            return false;
        }
        if (class390.equals(Class336.k())) {
            return false;
        }
        if (!this.method_4(class390)) {
            return false;
        }
        if (class390.aD() <= 0.0f || class390.j()) {
            return false;
        }
        if (Class971.b(Class336.k(), class390) > this.field_3.a().intValue() / 2) {
            return false;
        }
        Class204 class204 = Class938.field_6.N().b(class390.S());
        if (class204 != null && !class204.c()) {
            return false;
        }
        float f10 = Class336.k().a(class390);
        return f10 >= 1.0f && (double)f10 < this.field_4.a();
    }

    private boolean method_4(Class390 class390) {
        return Class938.field_6.t().a(class390, true);
    }
}

