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
import manthe.Class106;
import manthe.Class112;
import manthe.Class133;
import manthe.Class136;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class169;
import manthe.Class175;
import manthe.Class184;
import manthe.Class192;
import manthe.Class336;
import manthe.Class356;
import manthe.Class363;
import manthe.Class386;
import manthe.Class390;
import manthe.Class404;
import manthe.Class773;
import manthe.Class892;
import manthe.Class917;
import manthe.Class920;
import manthe.Class938;
import manthe.Class971;
import org.lwjgl.opengl.GL11;

public class Class1459
extends Class1405 {
    private final Class133 field_0 = Class133.a(this, "Enemy Only", false);
    private final Class133 field_1 = Class133.a(this, "Enemies List Only", false);
    private final Class133 field_2 = Class133.a(this, "Render Players", true);
    private final Class133 field_3 = Class133.a(this, "Render Mobs", false);
    private final Class133 field_4 = Class133.a(this, "Render Animals", false);
    private final Class133 field_5 = Class133.a(this, "Distance Check", false);
    private final Class133 field_6 = Class133.a(this, "Distance Check", false);
    private final Class133 field_7 = Class133.a(this, "Distance Check", false);
    private final Class133 field_8 = Class133.a(this, "Invisibles", false);
    private final Class133 field_9 = Class133.a(this, "Color by distance", false);
    private final Class133 field_10 = Class133.a((Object)this, "Highlight if focusing", false, "If another player is looking at you their tracer will be highlighted");
    private final Class175 field_11 = Class175.a(this, "Player Distance", "#", "", 0.0, 0.0, 32.0, 256.0);
    private final Class175 field_12 = Class175.a(this, "Mob Distance", "#", "", 0.0, 0.0, 32.0, 256.0);
    private final Class175 field_13 = Class175.a(this, "Animal Distance", "#", "", 0.0, 0.0, 32.0, 256.0);
    private final Class136 field_14 = Class136.a((Object)this, "Player Color", new Color(0, 150, 255));
    private final Class136 field_15 = Class136.a((Object)this, "Mob Color", 0.0);
    private final Class136 field_16 = Class136.a((Object)this, "Animal Color", 0.0);
    private final Map<Class390, Class112> field_17 = new HashMap<Class390, Class112>();
    private double field_18;
    private List<Class390> field_19;

    public Class1459() {
        super("Tracers", -12274966, Class106.field_3);
        this.field_2.a(this.field_0, this.field_5, this.field_14);
        this.field_3.a(this.field_6, this.field_15);
        this.field_4.a(this.field_7, this.field_16);
        this.field_5.a(new Class169[]{this.field_11});
        this.field_6.a(new Class169[]{this.field_12});
        this.field_7.a(new Class169[]{this.field_13});
        this.a(this.field_8, this.field_9, this.field_10, this.field_2, this.field_0, this.field_5, this.field_11, this.field_14, this.field_4, this.field_7, this.field_13, this.field_16, this.field_3, this.field_6, this.field_12, this.field_15);
    }

    private void method_0() {
        if (this.field_9.u().booleanValue()) {
            Class363 class363 = Class336.k();
            for (Class390 class390 : this.field_19) {
                double d3 = class363.a(class390);
                float f10 = 0.35f;
                double d4 = (double)(Math.round(d3 / 3.0) * 3L) - this.field_18 / 3.0;
                float f11 = (float)((double)f10 * (d4 / this.field_18));
                if (d3 > this.field_18) {
                    f11 = f10;
                }
                Color color = new Color(Color.HSBtoRGB(f11, 1.0f, 1.0f));
                int n = 255;
                if (d3 > this.field_18 && (n = (int)(255.0 / (d3 / this.field_18))) < 150) {
                    n = 150;
                }
                color = new Color(color.getRed(), color.getGreen(), color.getBlue(), n);
                this.field_17.get(class390).a(color);
            }
        }
    }

    private void method_1() {
        if (this.field_10.u().booleanValue()) {
            ArrayList<Class390> arrayList = new ArrayList<Class390>();
            Class363 class363 = Class336.k();
            for (Class390 class390 : this.field_19) {
                if (!class390.c(class363) || !(Class971.d(class390, class363) < 5.0)) continue;
                arrayList.add(class390);
            }
            if (!arrayList.isEmpty()) {
                for (Class390 class390 : this.field_19) {
                    Class112 class112 = this.field_17.get(class390);
                    if (arrayList.contains(class390)) {
                        class112.a(3.0);
                        class112.a(true);
                        continue;
                    }
                    class112.a(0.75);
                }
            }
        }
    }

    private void method_2() {
        Class363 class363 = Class336.k();
        Collections.sort(this.field_19, new Class892(this, class363));
        ArrayList<Double> arrayList = new ArrayList<Double>();
        Iterator<Map.Entry<Class390, Class112>> iterator = this.field_17.entrySet().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                Collections.sort(arrayList);
                this.field_18 = (Double)arrayList.get(arrayList.size() / 2);
                return;
            }
            Map.Entry<Class390, Class112> entry = iterator.next();
            Class390 class390 = entry.getKey();
            arrayList.add(Double.valueOf(class363.a(class390)));
        }
    }

    @Override
    public void b(Class773 class773) {
        Class363 class363 = Class336.k();
        Class386 class386 = Class336.r();
        this.method_3();
        if (this.field_17.size() == 0) {
            return;
        }
        GL11.glPushMatrix();
        GL11.glDisable(2929);
        Class336.M().a(0.0);
        double d3 = class386.m();
        double d4 = class386.n();
        double d5 = class386.j();
        double d6 = Class192.c() > 13 ? (double)class363.am() : 0.0;
        this.field_19 = new ArrayList<Class390>(this.field_17.keySet());
        this.method_2();
        this.method_0();
        this.method_1();
        Collections.reverse(this.field_19);
        Iterator<Class390> iterator = this.field_19.iterator();
        while (true) {
            Class184 class184;
            if (!iterator.hasNext()) {
                GL11.glColor3d(1.0, 1.0, 1.0);
                Class336.M().b(0.0);
                GL11.glEnable(2929);
                GL11.glPopMatrix();
                this.field_17.clear();
                return;
            }
            Class390 class390 = iterator.next();
            Class112 class112 = this.field_17.get(class390);
            Color color = class112.c();
            if (class390.a(Class15.field_3) && (class184 = Class938.field_6.t().b(new Class356(class390))) != null) {
                color = class184;
            }
            this.method_4(class390, color, (float)class112.a(), class773.getTicks(), d3, d4, d5, d6, class112.b());
        }
    }

    private void method_3() {
        Iterator iterator = Class336.t().k().iterator();
        while (iterator.hasNext()) {
            Object e10 = iterator.next();
            Class404 class404 = new Class404(e10);
            if (!class404.a(Class15.field_15) || class404.equals(Class336.k())) continue;
            Class390 class390 = new Class390(class404);
            if (!this.field_8.u().booleanValue() && Class971.b(class390) || Class938.field_6.t().b(class390) || this.field_0.u().booleanValue() && (this.field_1.u() != false ? !Class938.field_6.b().a(class404.S()) : !Class938.field_6.t().a(class404, false))) continue;
            float f10 = class390.a(Class336.k());
            if (class404.a(Class15.field_32)) {
                if (!this.field_2.u().booleanValue() || this.field_5.u().booleanValue() && ((double)f10 < this.field_11.v()[0] || (double)f10 > this.field_11.v()[1])) continue;
                if (Class938.field_6.N().c(class390.S()) && Class938.field_6.N().field_4.u().booleanValue()) {
                    this.field_17.put(class390, new Class112(Class938.field_6.N().field_5.K(), null));
                    continue;
                }
                if (Class938.field_6.b().a(class390.S()) && Class938.field_6.b().field_4.u().booleanValue()) {
                    this.field_17.put(class390, new Class112(Class938.field_6.b().field_5.K(), null));
                    continue;
                }
                this.field_17.put(class390, new Class112(this.field_14.K(), null));
                continue;
            }
            if (class404.a(Class15.field_34)) {
                if (!this.field_3.u().booleanValue() || this.field_6.u().booleanValue() && ((double)f10 < this.field_12.v()[0] || (double)f10 > this.field_12.v()[1])) continue;
                this.field_17.put(class390, new Class112(this.field_15.K(), null));
                continue;
            }
            if (!this.field_4.u().booleanValue() || this.field_7.u().booleanValue() && ((double)f10 < this.field_13.v()[0] || (double)f10 > this.field_13.v()[1])) continue;
            this.field_17.put(class390, new Class112(this.field_16.K(), null));
        }
        return;
    }

    private void method_4(Class404 class404, Color color, float f10, float f11, double d3, double d4, double d5, double d6, boolean bl) {
        double d7 = class404.T() + (class404.z() - class404.T()) * (double)f11 - d3;
        double d8 = class404.R() + (class404.l() - class404.R()) * (double)f11 - d4;
        double d10 = class404.X() + (class404.g() - class404.X()) * (double)f11 - d5;
        boolean bl2 = GL11.glIsEnabled(3042);
        boolean bl3 = GL11.glIsEnabled(2896);
        GL11.glBlendFunc(770, 771);
        if (!bl2) {
            GL11.glEnable(3042);
        }
        if (bl3) {
            GL11.glDisable(2896);
        }
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glDisable(3553);
        double d11 = 0.0;
        double d12 = 0.0;
        if (Class192.c() >= 23) {
            Class363 class363 = Class336.k();
            Class920 class920 = new Class920(0.0, 0.0, 1.0);
            class920.a((float)(-Math.toRadians(class363.K())));
            class920.b((float)(-Math.toRadians(class363.U())));
            d11 = class920.a();
            d6 += class920.b();
            d12 = class920.d();
        }
        if (bl) {
            GL11.glLineWidth((float)(f10 + f10 * 0.5f));
            GL11.glBegin(1);
            Class917.a(Color.black);
            GL11.glVertex3d((double)d11, (double)d6, (double)d12);
            GL11.glVertex3d((double)d7, (double)(d8 + (double)class404.am()), (double)d10);
            GL11.glEnd();
        }
        GL11.glLineWidth((float)f10);
        GL11.glBegin(1);
        Class917.a(color);
        GL11.glVertex3d((double)d11, (double)d6, (double)d12);
        GL11.glVertex3d((double)d7, (double)(d8 + (double)class404.am()), (double)d10);
        GL11.glEnd();
        if (bl3) {
            GL11.glEnable(2896);
        }
        if (!bl2) {
            GL11.glDisable(3042);
        }
        GL11.glEnable(3553);
        GL11.glDisable(2848);
    }
}

