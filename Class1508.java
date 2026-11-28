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
import manthe.Class1405;
import manthe.Class15;
import manthe.Class268;
import manthe.Class336;
import manthe.Class358;
import manthe.Class363;
import manthe.Class377;
import manthe.Class386;
import manthe.Class404;
import manthe.Class433;
import manthe.Class490;
import manthe.Class494;
import manthe.Class507;
import manthe.Class773;
import manthe.Class917;
import manthe.Class990;
import manthe.Class999;
import org.lwjgl.opengl.GL11;

public class Class1508
extends Class1405 {
    private final Class999 field_0 = new Class999();
    private final Class990 field_1 = new Class990();
    private final Class1017 field_2 = new Class1017(Collections.singleton(Class15.field_146), new Color(173, 12, 255));
    private final Class1017 field_3 = new Class1017(Collections.singleton(Class15.field_147), new Color(255, 238, 154));
    private final Class1017 field_4 = new Class1017(Collections.singleton(Class15.field_145), new Color(255, 255, 255));
    private final Class386 field_5;
    private final Class133 field_6 = Class133.a(this, "Show Arrows", true);
    private final Class133 field_7 = Class133.a(this, "Show Pearls", true);
    private final Class133 field_8 = Class133.a(this, "Show Potions", false);
    private final Class133 field_9 = Class133.a(this, "Show Eggs", false);
    private final Class133 field_10 = Class133.a(this, "Show Snowballs", false);

    public Class1508() {
        super("Projectiles", -16535661, Class106.field_3, "Shows projectile trajectories while in air");
        this.field_5 = Class336.r();
        this.a(this.field_6, this.field_7, this.field_8, this.field_9, this.field_10);
    }

    @Override
    public void a(Class773 class773) {
        Class494 class494 = Class336.t();
        Iterator iterator = class494.l().iterator();
        while (iterator.hasNext()) {
            Object e10 = iterator.next();
            Class404 class404 = new Class404(e10);
            if (!class404.a(Class15.field_143)) continue;
            Class358 class358 = new Class358(class404.a());
            Class377 class377 = new Class377(class404.a());
            Class268 class268 = this.method_1(class358);
            if (class268 == null) continue;
            this.method_3(class377, class268);
        }
        return;
    }

    private List<Class268> method_0() {
        ArrayList<Class268> arrayList = new ArrayList<Class268>();
        if (this.field_6.u().booleanValue()) {
            arrayList.add(this.field_0);
        }
        if (this.field_8.u().booleanValue()) {
            arrayList.add(this.field_1);
        }
        if (this.field_7.u().booleanValue()) {
            arrayList.add(this.field_2);
        }
        if (this.field_9.u().booleanValue()) {
            arrayList.add(this.field_3);
        }
        if (this.field_10.u().booleanValue()) {
            arrayList.add(this.field_4);
        }
        return arrayList;
    }

    private Class268 method_1(Class377 class377) {
        Class268 class268;
        if (class377.v()) {
            return null;
        }
        if (class377.z() == class377.T() && class377.g() == class377.X()) {
            return null;
        }
        Iterator<Class268> iterator = this.method_0().iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(class268 = iterator.next()).a(class377));
        return class268;
    }

    private void method_2(double d3, double d4, double d5) {
        GL11.glVertex3d((double)(d3 - this.field_5.m()), (double)(d4 - this.field_5.n()), (double)(d5 - this.field_5.j()));
    }

    private void method_3(Class377 class377, Class268 class268) {
        if (!class377.a(Class15.field_143)) {
            return;
        }
        Class363 class363 = Class336.k();
        Class494 class494 = Class336.t();
        Color color = class268.a(class377.a());
        if (color == null) {
            color = new Color(255, 255, 255);
        }
        GL11.glPushMatrix();
        GL11.glLineWidth(1.5f);
        Class917.a(color);
        GL11.glEnable(2848);
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glDisable(2929);
        GL11.glBegin(3);
        double d3 = class377.z();
        double d4 = class377.l();
        double d5 = class377.g();
        double d6 = class377.k();
        double d7 = class377.D();
        double d8 = class377.u();
        this.method_2(d3, d4, d5);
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
            List list = class494.a(class363, class433.e(d6, d7, d8).d(1.0, 1.0, 1.0));
            double d10 = 0.0;
            for (Object e10 : list) {
                double d11;
                Class507 class5072;
                Class404 class404 = new Class404(e10);
                if (!class404.a(Class15.field_15) || class404.a(Class15.field_144) || !class404.V() || class404.equals(class363) || !(class5072 = (class433 = class404.s().d(0.3, 0.3, 0.3)).a(class4902, class490)).d() || !((d11 = class4902.a(class5072.k())) < d10) && d10 != 0.0) continue;
                d10 = d11;
                class5072.a(class404);
                class507 = class5072;
            }
            d3 += d6;
            d4 += d7;
            d5 += d8;
            if (class507.d()) {
                d3 = class507.k().g();
                d4 = class507.k().h();
                d5 = class507.k().f();
                break;
            }
            if (d4 < -128.0) break;
            d7 *= class377.H() ? 0.8 : 0.99;
            this.method_2(d3 + (d6 *= class377.H() ? 0.8 : 0.99), d4 + (d7 -= 0.05), d5 + (d8 *= class377.H() ? 0.8 : 0.99));
        }
        GL11.glEnd();
        GL11.glDisable(2848);
        GL11.glDisable(3042);
        GL11.glEnable(3553);
        GL11.glEnable(2929);
        GL11.glPopMatrix();
    }
}

