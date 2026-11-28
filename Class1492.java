/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import manthe.Class106;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class205;
import manthe.Class28;
import manthe.Class281;
import manthe.Class336;
import manthe.Class386;
import manthe.Class404;
import manthe.Class416;
import manthe.Class433;
import manthe.Class458;
import manthe.Class473;
import manthe.Class508;
import manthe.Class731;
import manthe.Class773;
import org.lwjgl.opengl.GL11;

public class Class1492
extends Class1405 {
    private final List<Object> field_0;
    private final Class28 field_1 = new Class28();
    private final Class386 field_2;

    public Class1492() {
        super("PropHunt", 0, 15962879, Class106.field_6, "Renders where all the hidden props are.");
        this.field_0 = new CopyOnWriteArrayList<Object>();
        this.field_2 = Class336.r();
    }

    @Override
    public void a(Class731 class731) {
        Class416 class416;
        Class473 class473;
        Class458 class458 = class731.getPacket();
        if (class458.a(Class15.field_213) && (class473 = (class416 = new Class416(class458.a())).g()).h() >= -30000000 && class473.g() >= -30000000 && class473.h() < 30000000 && class473.g() < 30000000 && class473.f() >= 0 && class473.f() < 256 && !this.field_0.contains(class473.a()) && this.field_0.size() < 1024) {
            this.field_0.add(class473.a());
        }
    }

    @Override
    public void a(Class773 class773) {
        double d3;
        double d4;
        double d5;
        Class281 class281;
        if (this.field_1.a(2000L)) {
            this.field_1.d();
            this.field_0.clear();
        }
        Class336.M().a(1.0);
        GL11.glPushMatrix();
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glLineWidth(1.5f);
        GL11.glDisable(3553);
        GL11.glEnable(2848);
        GL11.glDisable(2929);
        GL11.glDepthMask((boolean)false);
        double d6 = this.field_2.m();
        double d7 = this.field_2.n();
        double d8 = this.field_2.j();
        for (Object object : Class336.t().k()) {
            class281 = new Class404(object);
            if (!class281.a(Class15.field_22)) continue;
            d5 = ((Class404)class281).T() + (((Class404)class281).z() - ((Class404)class281).T()) * (double)class773.getTicks();
            d4 = ((Class404)class281).R() + (((Class404)class281).l() - ((Class404)class281).R()) * (double)class773.getTicks();
            d3 = ((Class404)class281).X() + (((Class404)class281).g() - ((Class404)class281).X()) * (double)class773.getTicks();
            float f10 = ((Class404)class281).r();
            Class433 class433 = ((Class404)class281).s();
            Class433 class4332 = class433.d(f10, f10, f10);
            Color color = new Color(0x23FFFFFF, true);
            Class205.a(d5 - (class4332.f() - class4332.h()) / 2.0, d4 + (class4332.l() - ((Class404)class281).l()), d3 - (class4332.j() - class4332.i()) / 2.0, class4332.j() - class4332.i(), class4332.g() - class4332.l(), class4332.f() - class4332.h(), 0.1, Color.WHITE, color, d6, d7, d8);
        }
        Iterator<Object> iterator = this.field_0.iterator();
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
            object = iterator.next();
            class281 = new Class473(object);
            d5 = ((Class508)class281).h();
            d4 = ((Class508)class281).f();
            d3 = ((Class508)class281).g();
            Color color = new Color(603914752, true);
            Class205.a(d5, d4, d3, 1.0, 1.0, 1.0, 0.1, Color.RED, color, d6, d7, d8);
        }
    }
}

