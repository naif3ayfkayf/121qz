/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.Iterator;
import manthe.Class106;
import manthe.Class1167;
import manthe.Class1168;
import manthe.Class133;
import manthe.Class136;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class169;
import manthe.Class192;
import manthe.Class205;
import manthe.Class336;
import manthe.Class386;
import manthe.Class414;
import manthe.Class437;
import manthe.Class442;
import manthe.Class773;
import org.lwjgl.opengl.GL11;

public class Class1520
extends Class1405 {
    private final Class386 field_0;
    private final Class133 field_1 = Class133.a((Object)this, "Outline open", true, "Outlines open chests by contrasting color");
    private final Class133 field_2 = Class133.a(this, "Render Chests", true);
    private final Class133 field_3 = Class133.a(this, "Render Trapped Chests", true);
    private final Class133 field_4 = Class133.a(this, "Render Enderchests", false);
    private final Class133 field_5 = Class133.a(this, "Render Hopper", false);
    private final Class133 field_6 = Class133.a(this, "Render Furnace", false);
    private final Class133 field_7 = Class133.a(this, "Render Dispenser", false);
    private final Class133 field_8 = Class133.a(this, "Render Dropper", false);
    private final Class133 field_9 = Class133.a(this, "Render Shulker", false);
    private final Class136 field_10 = Class136.a((Object)this, "Chest Color", new Color(1, 255, 146, 100));
    private final Class136 field_11 = Class136.a((Object)this, "Chest Color", new Color(255, 0, 0, 100));
    private final Class136 field_12 = Class136.a((Object)this, "Ender Chest Color", new Color(126, 21, 156, 100));
    private final Class136 field_13 = Class136.a((Object)this, "Hopper Color", new Color(-7697782));
    private final Class136 field_14 = Class136.a((Object)this, "Furnace Color", new Color(-10855846));
    private final Class136 field_15 = Class136.a((Object)this, "Dispenser Color", new Color(1, 20, 200, 100));
    private final Class136 field_16 = Class136.a((Object)this, "Dropper Color", new Color(70, 200, 200, 100));
    private final Class136 field_17 = Class136.a((Object)this, "Shulker Color", new Color(255, 255, 255, 100));

    public Class1520() {
        super("StorageESP", 3465010, Class106.field_3);
        this.field_2.a(new Class169[]{this.field_10});
        this.field_3.a(new Class169[]{this.field_11});
        this.field_4.a(new Class169[]{this.field_12});
        this.field_5.a(new Class169[]{this.field_13});
        this.field_6.a(new Class169[]{this.field_14});
        this.field_7.a(new Class169[]{this.field_15});
        this.field_8.a(new Class169[]{this.field_16});
        this.field_9.a(new Class169[]{this.field_17});
        this.a(this.field_1, this.field_2, this.field_10, this.field_3, this.field_11, this.field_4, this.field_12, this.field_5, this.field_13, this.field_6, this.field_14, this.field_7, this.field_15, this.field_8, this.field_16, this.field_9, this.field_17);
        this.field_0 = Class336.r();
    }

    @Override
    public void a(Class773 class773) {
        Class336.M().a(1.0);
        GL11.glPushMatrix();
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glLineWidth(1.5f);
        GL11.glDisable(3553);
        GL11.glEnable(2848);
        GL11.glDisable(2929);
        GL11.glDepthMask((boolean)false);
        double d3 = this.field_0.m();
        double d4 = this.field_0.n();
        double d5 = this.field_0.j();
        Iterator iterator = Class336.t().h().iterator();
        while (true) {
            Object object;
            if (!iterator.hasNext()) {
                GL11.glDepthMask((boolean)true);
                GL11.glEnable(2929);
                GL11.glEnable(3553);
                GL11.glDisable(2848);
                GL11.glDisable(3042);
                GL11.glPopMatrix();
                Class336.M().b(1.0);
                return;
            }
            Object e10 = iterator.next();
            Color color = null;
            Class437 class437 = null;
            if ((this.field_2.u().booleanValue() || this.field_3.u().booleanValue()) && Class15.field_92.isInstance(e10)) {
                object = new Class414(e10);
                int n = ((Class414)object).l();
                if (this.field_2.u().booleanValue() && n == 0) {
                    color = this.field_10.K();
                    class437 = object;
                }
                if (this.field_3.u().booleanValue() && n == 1) {
                    color = this.field_11.K();
                    class437 = object;
                }
            } else if (this.field_4.u().booleanValue() && Class15.field_93.isInstance(e10)) {
                color = this.field_12.K();
                class437 = new Class442(e10);
            } else if (this.field_5.u().booleanValue() && Class15.field_95.isInstance(e10)) {
                color = this.field_13.K();
            } else if (this.field_6.u().booleanValue() && Class15.field_96.isInstance(e10)) {
                color = this.field_14.K();
            } else if (this.field_8.u().booleanValue() && Class15.field_97.equals(e10.getClass())) {
                color = this.field_16.K();
            } else if (this.field_7.u().booleanValue() && Class15.field_98.equals(e10.getClass())) {
                color = this.field_15.K();
            } else if (Class192.c() >= 23 && this.field_9.u().booleanValue() && Class15.field_239.isInstance(e10)) {
                color = this.field_17.K();
            }
            if (color == null) continue;
            if (class437 == null) {
                class437 = new Class437(e10);
            }
            color = new Color(((Color)color).getRed(), ((Color)color).getGreen(), ((Color)color).getBlue(), 100);
            if (class437 instanceof Class414) {
                Class414 class414 = (Class414)class437;
                object = this.field_1.u().booleanValue() ? new Class1168(class437.f(), class437.g(), class437.h(), -1, color, class414.j()) : new Class1167(class437.f(), class437.g(), class437.h(), -1, color);
            } else if (class437 instanceof Class442) {
                Class437 class4372 = class437;
                object = new Class1168(class437.f(), class437.g(), class437.h(), -1, color, ((Class442)class4372).k());
            } else {
                object = new Class1167(class437.f(), class437.g(), class437.h(), -1, color);
            }
            Class205.a(130.0, d4, d5, (Class1167)object);
        }
    }
}

