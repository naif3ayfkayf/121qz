/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.Iterator;
import manthe.Class1405;
import manthe.Class1438;
import manthe.Class1461;
import manthe.Class1483;
import manthe.Class205;
import manthe.Class336;
import manthe.Class404;
import manthe.Class433;
import manthe.Class773;
import manthe.Class938;
import org.lwjgl.opengl.GL11;

public class Class1450
extends Class1438 {
    private final Class1461 field_0 = (Class1461)this.S();
    private Class1483 field_1;

    public Class1450(Class1405 class1405, String string) {
        super(class1405, string);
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
        double d3 = this.field_0.field_22.m();
        double d4 = this.field_0.field_22.n();
        double d5 = this.field_0.field_22.j();
        if (this.field_1 == null) {
            this.field_1 = Class938.field_6.H().b(Class1483.class);
        }
        Iterator iterator = Class336.t().k().iterator();
        while (true) {
            Color color;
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
            Class404 class404 = new Class404(e10);
            if (Class938.field_6.t().b(class404) && this.field_0.field_13.u().booleanValue() || (color = this.field_0.a(e10)) == null) continue;
            double d6 = class404.T() + (class404.z() - class404.T()) * (double)class773.getTicks();
            double d7 = class404.R() + (class404.l() - class404.R()) * (double)class773.getTicks();
            double d8 = class404.X() + (class404.g() - class404.X()) * (double)class773.getTicks();
            float f10 = class404.r() + (this.field_0.field_14.u() != false ? this.field_1.S() : 0.0f);
            Class433 class433 = class404.s();
            Class433 class4332 = class433.d(f10, f10, f10);
            Class205.a(d6 - (class4332.f() - class4332.h()) / 2.0, d7 + (class4332.l() - class404.l()), d8 - (class4332.j() - class4332.i()) / 2.0, class4332.j() - class4332.i(), class4332.g() - class4332.l(), class4332.f() - class4332.h(), 0.1, color, null, 130.0, d4, d5);
            if (!(this.field_1.S() > 0.0f) || !this.field_0.field_14.u().booleanValue() || !this.field_0.field_15.u().booleanValue()) continue;
            class4332 = class433.d(class404.r(), class404.r(), class404.r());
            Color color2 = new Color(255 - color.getRed(), 255 - color.getGreen(), 255 - color.getBlue(), 70);
            Class205.a(d6 - (class4332.f() - class4332.h()) / 2.0, d7 - (class4332.l() - class404.l()), d8 - (class4332.j() - class4332.i()) / 2.0, class4332.j() - class4332.i(), class4332.g() - class4332.l(), class4332.f() - class4332.h(), 0.1, color2, null, 130.0, d4, d5);
        }
    }
}

