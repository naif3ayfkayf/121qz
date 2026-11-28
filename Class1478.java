/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class133;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class336;
import manthe.Class386;
import manthe.Class399;
import manthe.Class773;
import manthe.Class917;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.Sphere;

public class Class1478
extends Class1405 {
    public Class133 field_0 = Class133.a((Object)this, "Blast ring", true, "Shows the blast radius where blocks will be broken");

    public Class1478() {
        super("Explosions", 11534100, Class106.field_3, "Shows the explosion radius of TNT");
        this.a(this.field_0);
    }

    @Override
    public void a(Class773 class773) {
        Class386 class386 = Class336.r();
        double d3 = class386.m();
        double d4 = class386.n();
        double d5 = class386.j();
        boolean bl = GL11.glIsEnabled(3042);
        double d6 = 4.0;
        double d7 = 8.0;
        for (Object e10 : Class336.t().k()) {
            Sphere sphere;
            if (!Class15.field_142.isAssignableFrom(e10.getClass())) continue;
            Class399 class399 = new Class399(e10);
            GL11.glPushMatrix();
            GL11.glEnable(3042);
            GL11.glDisable(3553);
            GL11.glBlendFunc(770, 771);
            float f10 = class773.getTicks();
            double d8 = class399.T() + (class399.z() - class399.T()) * (double)f10;
            double d10 = class399.R() + (class399.l() - class399.R()) * (double)f10;
            double d11 = class399.X() + (class399.g() - class399.X()) * (double)f10;
            double d12 = Class336.k().a(d8, d10, d11);
            GL11.glTranslated((double)(d8 - d3), (double)(d10 - d4), (double)(d11 - d5));
            float f11 = ((float)(class399.at() % 5) - f10 + 1.0f) / 5.0f;
            float f12 = class399.at() / 5 % 2 == 0 ? 1.0f : f11 * f11;
            int n = Math.max(Math.min((int)(255.0f * f12), 255), 0);
            if (this.field_0.u().booleanValue()) {
                Class917.a(255, 255, 0, (int)((float)n * 0.75f));
                sphere = new Sphere();
                sphere.setDrawStyle(100011);
                sphere.draw((float)d6, 24, 24);
            }
            Class917.a(255, 0, 0, (int)((float)n * 0.4f));
            sphere = new Sphere();
            sphere.setDrawStyle(100012);
            sphere.setOrientation(d12 < d7 ? 100021 : 100020);
            sphere.draw((float)d7, 32, 32);
            GL11.glEnable(3553);
            GL11.glDisable(3042);
            GL11.glPopMatrix();
        }
        if (bl) {
            GL11.glEnable(3042);
        }
    }
}

