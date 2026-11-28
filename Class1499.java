/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import manthe.Class106;
import manthe.Class118;
import manthe.Class133;
import manthe.Class136;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class1418;
import manthe.Class15;
import manthe.Class193;
import manthe.Class205;
import manthe.Class282;
import manthe.Class309;
import manthe.Class336;
import manthe.Class347;
import manthe.Class356;
import manthe.Class363;
import manthe.Class386;
import manthe.Class404;
import manthe.Class725;
import manthe.Class773;
import manthe.Class917;
import manthe.Class938;
import org.lwjgl.opengl.GL11;

public class Class1499
extends Class1405 {
    private final Class136 field_0 = Class136.a((Object)this, "Color", new Color(255, 0, 0));
    private final Class133 field_1 = Class133.a((Object)this, "Show Distance", false, "Renders the distance next to the arrow.");
    private final Class133 field_2 = Class133.a((Object)this, "Scale Opacity", false, "Lowers the opacity the farther they are.");
    private final Class137 field_3 = Class137.a((Object)this, "Radius Scale", "#.##", "x", 0.0, 0.5, 1.0, 0.05);
    private final Map<Class404, double[]> field_4 = new HashMap<Class404, double[]>();

    public Class1499() {
        super("Arrows", 14223934, Class106.field_3, "Draws arrows on screen when entities\nare out of your field of view.");
        this.a(this.field_0, this.field_3, this.field_1, this.field_2);
    }

    public boolean a(Class404 class404) {
        if (Class118.e()) {
            return false;
        }
        if (!class404.a(Class15.field_3)) {
            return false;
        }
        if (class404.a(Class15.field_4)) {
            return false;
        }
        Class356 class356 = new Class356(class404.a());
        if (Class938.field_6.t().b((Class404)class356)) {
            return false;
        }
        if (Class938.field_6.t().a((Class404)class356)) {
            return false;
        }
        return !Class938.field_6.N().c(class356.S());
    }

    @Override
    public void a(Class773 class773) {
        this.field_4.clear();
        Class386 class386 = Class336.r();
        Iterator iterator = Class336.t().k().iterator();
        while (iterator.hasNext()) {
            Object e10 = iterator.next();
            Class404 class404 = new Class404(e10);
            if (!this.a(class404)) continue;
            double d3 = class404.T() + (class404.z() - class404.T()) * (double)class773.getTicks() - class386.m();
            double d4 = class404.R() + (class404.l() - class404.R()) * (double)class773.getTicks() - class386.n();
            double d5 = class404.X() + (class404.g() - class404.X()) * (double)class773.getTicks() - class386.j();
            double[] dArray = Class205.a(d3, d4, d5);
            this.field_4.put(class404, dArray);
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
        Iterator<Class404> iterator = this.field_4.keySet().iterator();
        while (true) {
            Color color;
            Object object;
            int n;
            if (!iterator.hasNext()) {
                this.field_4.clear();
                return;
            }
            Class404 class404 = iterator.next();
            double[] dArray = this.field_4.get(class404);
            double d3 = dArray[0];
            double d4 = (double)Class336.H() - dArray[1];
            if (dArray[2] < 1.0 && this.method_0(d3 / (double)class282.f(), d4 / (double)class282.f(), class282)) continue;
            float f12 = this.method_1(f10, d3 / (double)class282.f(), f11, d4 / (double)class282.f()) + (float)(dArray[2] > 1.0 ? 180 : 0);
            double d5 = (double)f10 * this.field_3.a();
            double d6 = (double)f11 * this.field_3.a();
            double d7 = Math.sqrt(1.0 / (1.0 / (d5 * d5) + Math.pow(Math.tan(Math.toRadians(f12)), 2.0) / (d6 * d6)));
            double d8 = Math.tan(Math.toRadians(f12)) * d7;
            float f13 = Class193.a(f12 + 90.0f);
            if (f13 < 0.0f) {
                d7 = -d7;
                if (f13 > -180.0f) {
                    d8 = -d8;
                }
            }
            if ((n = (int)((double)class363.a(class404) * 1.5)) > 255) {
                n = 255;
            }
            if (this.field_1.u().booleanValue() && n < 255) {
                GL11.glPushMatrix();
                object = (int)class363.a(class404) + "m";
                GL11.glTranslated((double)(d7 + (double)((float)class282.g() / 2.0f)), (double)(d8 + (double)((float)class282.h() / 2.0f)), 0.0);
                GL11.glScaled(0.5, 0.5, 0.0);
                Class347.r();
                color = new Color(255, 255, 255, 255 - (this.field_2.u() != false ? n : 0));
                class309.d((String)object, (double)((float)(-class309.c((String)object)) / 2.0f), -class309.a((String)object), Class1418.a(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()));
                Class347.f();
                GL11.glPopMatrix();
            }
            GL11.glPushMatrix();
            GL11.glTranslated((double)(d7 + (double)((float)class282.g() / 2.0f)), (double)(d8 + (double)((float)class282.h() / 2.0f)), 0.0);
            GL11.glRotatef((float)(f12 - 90.0f), 0.0f, 0.0f, 1.0f);
            GL11.glScaled(0.375, 0.5, 0.0);
            object = this.field_0.K();
            color = new Color(((Color)object).getRed(), ((Color)object).getGreen(), ((Color)object).getBlue(), 255 - (this.field_2.u() != false ? n : 0));
            Class725.a(color, -16.0f, 0.0f, "exo", 1.0f, false);
            GL11.glPopMatrix();
        }
    }

    private boolean method_0(double d3, double d4, Class282 class282) {
        return d3 > 0.0 && d4 > 0.0 && d3 < (double)class282.g() && d4 < (double)class282.h();
    }

    private float method_1(double d3, double d4, double d5, double d6) {
        return (float)Math.toDegrees(Math.atan2(d6 - d5, d4 - d3));
    }
}

