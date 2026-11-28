/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import manthe.Class1017;
import manthe.Class106;
import manthe.Class118;
import manthe.Class133;
import manthe.Class136;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class1418;
import manthe.Class15;
import manthe.Class150;
import manthe.Class193;
import manthe.Class205;
import manthe.Class249;
import manthe.Class268;
import manthe.Class282;
import manthe.Class309;
import manthe.Class336;
import manthe.Class346;
import manthe.Class347;
import manthe.Class358;
import manthe.Class363;
import manthe.Class371;
import manthe.Class377;
import manthe.Class386;
import manthe.Class404;
import manthe.Class424;
import manthe.Class433;
import manthe.Class455;
import manthe.Class490;
import manthe.Class494;
import manthe.Class507;
import manthe.Class725;
import manthe.Class773;
import manthe.Class917;
import manthe.Class967;
import manthe.Class990;
import manthe.Class999;
import org.lwjgl.opengl.GL11;

public class Class1470
extends Class1405 {
    private final Class999 field_0 = new Class999();
    private final Class990 field_1 = new Class990();
    private final Class1017 field_2 = new Class1017(Collections.singleton(Class15.field_146), new Color(173, 12, 255));
    private final Class1017 field_3 = new Class1017(Collections.singleton(Class15.field_147), new Color(255, 238, 154));
    private final Class1017 field_4 = new Class1017(Collections.singleton(Class15.field_145), new Color(255, 255, 255));
    private final Class967 field_5 = new Class967("Always");
    private final Class967 field_6 = new Class967("Threat");
    private final Class967 field_7 = new Class967("Hit Only");
    private final Class150 field_8 = Class150.a((Object)this, "Alert Type", this.field_6, this.field_5, this.field_6, this.field_7);
    private final Class136 field_9 = Class136.a((Object)this, "Color", new Color(255, 0, 0));
    private final Class133 field_10 = Class133.a((Object)this, "Show Distance", false, "Renders the distance next to the arrow.");
    private final Class137 field_11 = Class137.a((Object)this, "Radius Scale", "#.##", "x", 0.0, 0.15, 1.0, 0.05);
    private final Class133 field_12 = Class133.a(this, "Show Arrows", true);
    private final Class133 field_13 = Class133.a(this, "Show Pearls", false);
    private final Class133 field_14 = Class133.a(this, "Show Potions", false);
    private final Class133 field_15 = Class133.a(this, "Show Eggs", true);
    private final Class133 field_16 = Class133.a(this, "Show Snowballs", true);
    private final Class133 field_17 = Class133.a(this, "Show Fireballs", true);
    private Class346 field_18;
    private final Map<Class404, double[]> field_19 = new HashMap<Class404, double[]>();
    private Class424 field_20;
    private Class424 field_21;
    private Class424 field_22;
    private Class424 field_23;
    private Class424 field_24;
    private Class424 field_25;

    public Class1470() {
        super("Indicators", 16746028, Class106.field_3, "Draws arrows on screen when projectiles\nare nearby/hitting you.");
        this.a(this.field_8, this.field_9, this.field_12, this.field_13, this.field_14, this.field_15, this.field_16, this.field_17, this.field_11, this.field_10);
    }

    public boolean c(Class404 class404) {
        Class358 class358;
        Class268 class268;
        if (Class118.e()) {
            return false;
        }
        if (class404.a(Class15.field_136) && this.field_17.u().booleanValue()) {
            double d3 = this.method_3(new Class371(class404.a()));
            if (this.field_8.v() == this.field_7) {
                return 130.0 == 0.0;
            }
            return 130.0 != -1.0;
        }
        if (class404.a(Class15.field_143) && (class268 = this.method_2(class358 = new Class358(class404.a()))) != null) {
            double d4 = this.method_4(class358, class268);
            if (this.field_8.v() == this.field_7) {
                return d4 == 0.0;
            }
            return d4 != -1.0;
        }
        return false;
    }

    @Override
    public void a(Class773 class773) {
        if (this.field_18 == null) {
            this.field_18 = Class346.b(Class336.t(), Class249.a(UUID.randomUUID(), "nig"));
        }
        this.field_19.clear();
        Class386 class386 = Class336.r();
        Iterator iterator = Class336.t().k().iterator();
        while (iterator.hasNext()) {
            Object e10 = iterator.next();
            Class404 class404 = new Class404(e10);
            if (!this.c(class404)) continue;
            double d3 = class404.T() + (class404.z() - class404.T()) * (double)class773.getTicks() - class386.m();
            double d4 = class404.R() + (class404.l() - class404.R()) * (double)class773.getTicks() - class386.n();
            double d5 = class404.X() + (class404.g() - class404.X()) * (double)class773.getTicks() - class386.j();
            double[] dArray = Class205.a(d3, d4, d5);
            this.field_19.put(class404, dArray);
        }
        return;
    }

    @Override
    public void t() {
        Class363 class363 = Class336.k();
        if (class363.e() || class363.i().e()) {
            return;
        }
        Class282 class282 = Class282.a(new Class336(), Class336.F(), Class336.H());
        float f10 = (float)class282.g() / 2.0f;
        float f11 = (float)class282.h() / 2.0f;
        Class917.a(Color.WHITE, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
        Class309 class309 = Class336.m();
        Iterator<Class404> iterator = this.field_19.keySet().iterator();
        while (true) {
            Color color;
            Object object;
            Object object2;
            if (!iterator.hasNext()) {
                this.field_19.clear();
                return;
            }
            Class404 class404 = iterator.next();
            boolean bl = this.field_8.v() == this.field_7;
            double d3 = 0.0;
            double d4 = 0.0;
            if (!bl) {
                if (class404.a(Class15.field_143)) {
                    object2 = new Class358(class404.a());
                    Class268 class268 = this.method_2((Class377)object2);
                    if (class268 != null) {
                        d3 = this.method_4((Class377)object2, class268);
                        bl = d3 == 0.0;
                        d4 = 5.0;
                    }
                } else if (class404.a(Class15.field_136)) {
                    d3 = this.method_3(new Class371(class404.a()));
                    bl = d3 < 3.0;
                    d4 = 12.0;
                }
            }
            if (this.field_8.v() == this.field_6 && d3 > d4) continue;
            object2 = this.field_19.get(class404);
            Object object3 = object2[0];
            double d5 = (double)Class336.H() - object2[1];
            if (object2[2] < 1.0 && this.method_5((double)(object3 / (double)class282.f()), d5 / (double)class282.f(), class282)) continue;
            float f12 = this.method_6(f10, (double)(object3 / (double)class282.f()), f11, d5 / (double)class282.f()) + (float)(object2[2] > 1.0 ? 180 : 0);
            double d6 = (double)f10 * this.field_11.a();
            double d7 = (double)f11 * this.field_11.a();
            double d8 = Math.sqrt(1.0 / (1.0 / (d6 * d6) + Math.pow(Math.tan(Math.toRadians(f12)), 2.0) / (d7 * d7)));
            double d10 = Math.tan(Math.toRadians(f12)) * d8;
            float f13 = Class193.a(f12 + 90.0f);
            if (f13 < 0.0f) {
                d8 = -d8;
                if (f13 > -180.0f) {
                    d10 = -d10;
                }
            }
            int n = 0;
            if (!bl && this.field_8.v() == this.field_6) {
                n = (int)(class363.a(class404) * 2.0f);
            }
            if (n > 200) {
                n = 200;
            }
            Class424 class424 = this.a(class404);
            GL11.glPushMatrix();
            GL11.glTranslated((double)(d8 + (double)((float)class282.g() / 2.0f)), (double)(d10 + (double)((float)class282.h() / 2.0f)), 0.0);
            if (bl) {
                GL11.glScaled(1.5, 1.5, 1.0);
            }
            GL11.glPushMatrix();
            GL11.glRotatef((float)(f12 - 90.0f), 0.0f, 0.0f, 1.0f);
            Class336.J().a(Class336.m(), Class336.l(), class424, -8, -20);
            GL11.glPopMatrix();
            if (this.field_10.u().booleanValue() && n < 200) {
                GL11.glPushMatrix();
                object = (bl ? "\u00a7l" : "") + (int)class363.a(class404) + "m";
                GL11.glScaled(0.5, 0.5, 0.0);
                Class347.r();
                color = bl ? new Color(255, 0, 0) : new Color(255, 255, 255, 255 - n);
                class309.d((String)object, (double)((float)(-class309.c((String)object)) / 2.0f), -class309.a((String)object), Class1418.a(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()));
                Class347.f();
                GL11.glPopMatrix();
            }
            GL11.glRotatef((float)(f12 - 90.0f), 0.0f, 0.0f, 1.0f);
            GL11.glScaled(0.375, 0.5, 0.0);
            object = this.method_0(class404);
            color = new Color(((Color)object).getRed(), ((Color)object).getGreen(), ((Color)object).getBlue(), 255 - n);
            Class725.a(color, -16.0f, 0.0f, "exo", 1.0f, false);
            GL11.glPopMatrix();
        }
    }

    public Class424 a(Class404 class404) {
        if (this.field_20 == null) {
            this.field_20 = Class424.a(Class455.a(262));
            this.field_21 = Class424.a(Class455.a(368));
            this.field_22 = Class424.a(Class455.a(438));
            this.field_23 = Class424.a(Class455.a(344));
            this.field_24 = Class424.a(Class455.a(332));
            this.field_25 = Class424.a(Class455.a(385));
        }
        if (class404.a(Class15.field_140)) {
            return this.field_20;
        }
        if (class404.a(Class15.field_146)) {
            return this.field_21;
        }
        if (class404.a(Class15.field_138)) {
            return this.field_22;
        }
        if (class404.a(Class15.field_147)) {
            return this.field_23;
        }
        if (class404.a(Class15.field_145)) {
            return this.field_24;
        }
        return this.field_25;
    }

    private Color method_0(Class404 class404) {
        if (class404.a(Class15.field_143)) {
            Class358 class358 = new Class358(class404.a());
            Color color = this.method_2(class358).a(class358.a());
            if (color == null) {
                color = new Color(255, 255, 255);
            }
            return color;
        }
        if (class404.a(Class15.field_137)) {
            return new Color(255, 109, 0);
        }
        return this.field_9.K();
    }

    private List<Class268> method_1() {
        ArrayList<Class268> arrayList = new ArrayList<Class268>();
        if (this.field_12.u().booleanValue()) {
            arrayList.add(this.field_0);
        }
        if (this.field_14.u().booleanValue()) {
            arrayList.add(this.field_1);
        }
        if (this.field_13.u().booleanValue()) {
            arrayList.add(this.field_2);
        }
        if (this.field_15.u().booleanValue()) {
            arrayList.add(this.field_3);
        }
        if (this.field_16.u().booleanValue()) {
            arrayList.add(this.field_4);
        }
        return arrayList;
    }

    private Class268 method_2(Class377 class377) {
        Class268 class268;
        if (class377.v()) {
            return null;
        }
        if (class377.z() == class377.T() && class377.g() == class377.X()) {
            return null;
        }
        Iterator<Class268> iterator = this.method_1().iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(class268 = iterator.next()).a(class377));
        return class268;
    }

    private double method_3(Class371 class371) {
        if (!class371.a(Class15.field_136)) {
            return -1.0;
        }
        Class363 class363 = Class336.k();
        Class494 class494 = Class336.t();
        double d3 = class371.z();
        double d4 = class371.l();
        double d5 = class371.g();
        double d6 = class371.k();
        double d7 = class371.D();
        double d8 = class371.u();
        double d10 = 1000.0;
        for (int i = 0; i < 100; ++i) {
            Class490 class490;
            float f10 = class371.n();
            float f11 = class371.A();
            Class433 class433 = Class433.a(d3 - (double)f10, d4, d5 - (double)f10, d3 + (double)f10, d4 + (double)f11, d5 + (double)f10);
            Class490 class4902 = Class490.b(d3, d4, d5);
            Class507 class507 = class494.a(class4902, class490 = Class490.b(d3 + d6, d4 + d7, d5 + d8), false, true, false);
            if (class507.d()) {
                class490 = Class490.b(class507.k().g(), class507.k().h(), class507.k().f());
            }
            List list = class494.a(this.field_18, class433.e(d6, d7, d8).d(1.0, 1.0, 1.0));
            double d11 = 0.0;
            for (Object e10 : list) {
                double d12;
                Class507 class5072;
                Class404 class404 = new Class404(e10);
                if (!class404.a(Class15.field_15) || class404.a(Class15.field_144) || !class404.V() || !class404.equals(class363) || !(class5072 = (class433 = class404.s().d(0.3, 0.3, 0.3)).a(class4902, class490)).d() || !((d12 = class4902.a(class5072.k())) < d11) && d11 != 0.0) continue;
                d11 = d12;
                class5072.a(class404);
                class507 = class5072;
            }
            double d13 = class363.a(d3 += d6, d4 += d7, d5 += d8);
            if (d13 < d10) {
                d10 = d13;
            }
            if (!class507.d()) continue;
            d3 = class507.k().g();
            d4 = class507.k().h();
            d5 = class507.k().f();
            if (!class507.h().d()) break;
            return class507.h().a(Class15.field_4) ? 0.0 : class363.a(d3, d4, d5);
        }
        return d10;
    }

    private double method_4(Class377 class377, Class268 class268) {
        if (!class377.a(Class15.field_143)) {
            return -1.0;
        }
        Class363 class363 = Class336.k();
        Class494 class494 = Class336.t();
        double d3 = class377.z();
        double d4 = class377.l();
        double d5 = class377.g();
        double d6 = class377.k();
        double d7 = class377.D();
        double d8 = class377.u();
        double d10 = 1000.0;
        while (true) {
            Class490 class490;
            float f10 = class268.b();
            float f11 = class268.a();
            Class433 class433 = Class433.a(d3 - (double)f10, d4, d5 - (double)f10, d3 + (double)f10, d4 + (double)f11, d5 + (double)f10);
            Class490 class4902 = Class490.b(d3, d4, d5);
            Class507 class507 = class494.a(class4902, class490 = Class490.b(d3 + d6, d4 + d7, d5 + d8), false, class377.a(Class15.field_140), false);
            if (class507.d()) {
                class490 = Class490.b(class507.k().g(), class507.k().h(), class507.k().f());
            }
            List list = class494.a(this.field_18, class433.e(d6, d7, d8).d(1.0, 1.0, 1.0));
            double d11 = 0.0;
            for (Object e10 : list) {
                double d12;
                Class507 class5072;
                Class404 class404 = new Class404(e10);
                if (!class404.a(Class15.field_15) || class404.a(Class15.field_144) || !class404.V() || !class404.equals(class363) || !(class5072 = (class433 = class404.s().d(0.3, 0.3, 0.3)).a(class4902, class490)).d() || !((d12 = class4902.a(class5072.k())) < d11) && d11 != 0.0) continue;
                d11 = d12;
                class5072.a(class404);
                class507 = class5072;
            }
            double d13 = class363.a(d3 += d6, d4 += d7, d5 += d8);
            if (d13 < d10) {
                d10 = d13;
            }
            if (class507.d()) {
                d3 = class507.k().g();
                d4 = class507.k().h();
                d5 = class507.k().f();
                if (!class507.h().d()) break;
                return class507.h().a(Class15.field_4) ? 0.0 : class363.a(d3, d4, d5);
            }
            if (d4 < -128.0) break;
            d6 *= class377.H() ? 0.8 : 0.99;
            d7 *= class377.H() ? 0.8 : 0.99;
            d8 *= class377.H() ? 0.8 : 0.99;
            d7 -= 0.05;
        }
        return d10;
    }

    private boolean method_5(double d3, double d4, Class282 class282) {
        return d3 > 0.0 && d4 > 0.0 && d3 < (double)class282.g() && d4 < (double)class282.h();
    }

    private float method_6(double d3, double d4, double d5, double d6) {
        return (float)Math.toDegrees(Math.atan2(d6 - d5, d4 - d3));
    }
}

