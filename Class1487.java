/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import manthe.Class106;
import manthe.Class1246;
import manthe.Class133;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class150;
import manthe.Class193;
import manthe.Class204;
import manthe.Class255;
import manthe.Class336;
import manthe.Class363;
import manthe.Class389;
import manthe.Class390;
import manthe.Class404;
import manthe.Class47;
import manthe.Class476;
import manthe.Class754;
import manthe.Class762;
import manthe.Class893;
import manthe.Class918;
import manthe.Class920;
import manthe.Class938;
import manthe.Class967;
import manthe.Class971;

public class Class1487
extends Class1405 {
    private Class967 field_0 = new Class967("Distance");
    private Class967 field_1 = new Class967("FOV");
    private Class150 field_2 = Class150.a((Object)this, "Sort Target", this.field_0, this.field_0, this.field_1);
    private Class137 field_3 = Class137.a((Object)this, "Max angle", "#", "", 35.0, 90.0, 360.0, 5.0);
    private Class137 field_4 = Class137.a(this, "Horizontal Speed", "#.#", "", 0.1, 5.0, 15.0, 0.1, "Use a lower value if blatant is disabled.");
    private Class137 field_5 = Class137.a(this, "Vertical Speed", "#.#", "", 0.1, 5.0, 15.0, 0.1, "Use a lower value if blatant is disabled.");
    private Class137 field_6 = Class137.a((Object)this, "Distance", "#.#", "m", 1.0, 0.1, 128.0, 0.1);
    private Class133 field_7 = Class133.a((Object)this, "Invisibles", "Aim at invisible entities", false);
    private Class133 field_8 = Class133.a((Object)this, "Through Blocks", false, "Aim through blocks at entities");
    private Class133 field_9 = Class133.a((Object)this, "Silent Aim", false, "Aims silently server side\nMay not bypass anti-cheats well");
    private Class133 field_10 = Class133.a((Object)this, "Check Block Break", false, "Prevents from aiming while breaking blocks");
    private float field_11;
    private float field_12;
    private HashMap<Integer, Class918> field_13 = new HashMap();

    public Class1487() {
        super("BowAimbot", new Color(198, 53, 53).getRGB(), Class106.field_1, "Aims at a target with prediction + correction.");
        this.field_9.d(true);
        this.a(this.field_2, this.field_9, this.field_10, this.field_7, this.field_4, this.field_5, this.field_6, this.field_3);
    }

    @Override
    public boolean n() {
        return true;
    }

    @Override
    public void a(Class762 class762) {
        if (class762.c()) {
            this.method_0(class762);
        }
    }

    private void method_0(Class762 class762) {
        boolean bl;
        Class390 class390 = this.method_4();
        Class363 class363 = Class336.k();
        boolean bl2 = bl = class363.bd() && class363.aG().d() && class363.aG().k().a(Class15.field_115);
        if (bl && class390 != null && class390.d()) {
            float[] fArray = this.method_2(class390, 1.0f, this.field_11, this.field_12);
            float f10 = fArray[0];
            float f11 = fArray[1];
            float f12 = this.field_4.a().floatValue() / 2.0f;
            float f13 = this.field_5.a().floatValue() / 2.0f;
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
            float f19 = this.field_11 + f17;
            float f20 = this.field_12 + f18;
            if (this.field_9.x().booleanValue()) {
                this.field_11 = f19;
                Class762.setRotationYaw(this.field_11);
                if (!Float.isNaN(f20)) {
                    this.field_12 = f20;
                    Class762.setRotationPitch(this.field_12);
                }
            } else {
                this.field_11 = f19;
                class363.i(this.field_11);
                if (!Float.isNaN(f20)) {
                    this.field_12 = f20;
                    class363.d(this.field_12);
                }
            }
        } else {
            this.field_11 = class363.U();
            this.field_12 = class363.K();
            this.field_13.clear();
        }
    }

    @Override
    public void b(Class754 class754) {
        boolean bl;
        if (Class1.ib() || Class336.t().e()) {
            return;
        }
        Class390 class390 = this.method_4();
        Class363 class363 = Class336.k();
        boolean bl2 = bl = class363.bd() && class363.aG().d() && class363.aG().k().a(Class15.field_115);
        if (class390 != null && class390.d() && bl) {
            float[] fArray = this.method_2(class390, 1.0f, class363.U(), class363.K());
            float f10 = fArray[0];
            float f11 = fArray[1];
            float f12 = this.field_4.a().floatValue() / 5.0f;
            float f13 = this.field_5.a().floatValue() / 5.0f;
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
            class363.i(f19);
            if (!Float.isNaN(f20)) {
                class363.d(f20);
            }
        } else {
            this.field_13.clear();
        }
    }

    private boolean method_1() {
        if (this.field_10.u().booleanValue() && Class336.I().d() && Class336.I().g().equals(Class476.f())) {
            if (Class255.f()) {
                Class389 class389 = Class336.s().m();
                Class389.a(class389.i(), true);
            }
            return true;
        }
        return false;
    }

    private float[] method_2(Class404 class404, float f10, float f11, float f12) {
        double[] dArray;
        double d3 = class404.z() - class404.T();
        double d4 = class404.g() - class404.X();
        double d5 = class404.l() - class404.R();
        Class363 class363 = Class336.k();
        if (d3 != 0.0 || d4 != 0.0) {
            if (this.field_13.containsKey(class404.q())) {
                this.field_13.put(class404.q(), Class918.method_2(this.field_13.get(class404.q()), d3, d4, class363.ad()));
            } else {
                this.field_13.put(class404.q(), new Class918(this, d3, d4, null));
            }
        }
        if (d3 == 0.0 && d4 == 0.0) {
            double[] dArray2 = new double[2];
            dArray2[0] = 0.0;
            dArray = dArray2;
            dArray2[1] = 0.0;
        } else {
            dArray = Class918.method_3(this.field_13.get(class404.q()));
        }
        double[] dArray3 = dArray;
        double d6 = class363.a(class404);
        d6 -= d6 % 0.8;
        double d7 = d6 / 0.8 * dArray3[0] * 0.66;
        double d8 = d6 / 0.8 * dArray3[1] * 0.66;
        double d10 = 0.0;
        if (!class404.v() && !class404.J() && d5 < 0.0 && class404.t() > 1.0f) {
            d7 *= 0.15;
            d8 *= 0.15;
            d10 = d6 / 0.8 * d5 * 0.5;
            d10 += d10 * 0.98 - 0.08;
        }
        double d11 = class404.z() + d7 - class363.z();
        double d12 = class404.g() + d8 - class363.g();
        float f13 = this.method_3(d11, d12, f11);
        float f14 = Class47.a(new Class920(class404.z() + d7, class404.l() + (double)class404.am() + d10, class404.g() + d8), (double)f10 * 2.93) - f12;
        return new float[]{f13, f14};
    }

    private float method_3(double d3, double d4, float f10) {
        double d5 = d4 < 0.0 && d3 < 0.0 ? 90.0 + Math.toDegrees(Math.atan(d4 / d3)) : (d4 < 0.0 && d3 > 0.0 ? -90.0 + Math.toDegrees(Math.atan(d4 / d3)) : Math.toDegrees(-Math.atan(d3 / d4)));
        return Class193.a(-(f10 - (float)d5));
    }

    private Class390 method_4() {
        ArrayList<Class390> arrayList = new ArrayList<Class390>();
        ArrayList arrayList2 = new ArrayList(Class336.t().k());
        for (Object e10 : arrayList2) {
            Class390 class390;
            Class404 class404 = new Class404(e10);
            if (Class255.field_1 && class404.a(Class15.field_176) || !class404.a(Class15.field_15) || !this.method_5(class390 = new Class390(e10))) continue;
            arrayList.add(class390);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (this.field_2.v() == this.field_1) {
            arrayList.sort(new Class1246(this, null));
        }
        if (this.field_2.v() == this.field_0) {
            arrayList.sort(new Class893(this, null));
        }
        return (Class390)arrayList.get(0);
    }

    private boolean method_5(Class390 class390) {
        if (class390.e()) {
            return false;
        }
        if (class390.equals(Class336.k())) {
            return false;
        }
        if (!this.method_6(class390)) {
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
        return (this.field_8.u() != false || Class336.k().c(class390)) && (double)Class336.k().a(class390) < this.field_6.a();
    }

    private boolean method_6(Class390 class390) {
        return Class938.field_6.t().a(class390, this.field_7.u() == false);
    }
}

