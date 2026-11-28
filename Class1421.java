/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1405;
import manthe.Class1438;
import manthe.Class1461;
import manthe.Class15;
import manthe.Class288;
import manthe.Class316;
import manthe.Class336;
import manthe.Class356;
import manthe.Class386;
import manthe.Class392;
import manthe.Class404;
import manthe.Class406;
import manthe.Class766;
import manthe.Class773;
import manthe.Class917;
import manthe.Class938;
import org.lwjgl.opengl.GL11;

public class Class1421
extends Class1438 {
    private final Class1461 field_0 = (Class1461)this.S();

    public Class1421(Class1405 class1405, String string) {
        super(class1405, string);
    }

    @Override
    public void a(Class766 class766) {
        Class356 class356 = class766.getEntityPlayer();
        float f10 = 57.29578f;
        Class386 class386 = Class336.r();
        GL11.glPushMatrix();
        GL11.glDisable(2929);
        Class336.M().a(0.0);
        double d3 = class386.m();
        double d4 = class386.n();
        double d5 = class386.j();
        Color color = this.field_0.a(class356.a());
        if (color != null) {
            Class392 class392;
            Class288 class288;
            if (Class938.field_6.t().b((Class404)class356) && this.field_0.field_13.u().booleanValue()) {
                return;
            }
            if (Class938.field_6.t().a((Class404)class356)) {
                color = Color.BLUE;
            }
            float f11 = Class336.O().g();
            double d6 = class356.T() + (class356.z() - class356.T()) * (double)f11 - d3;
            double d7 = class356.R() + (class356.l() - class356.R()) * (double)f11 - d4;
            double d8 = class356.X() + (class356.g() - class356.X()) * (double)f11 - d5;
            boolean bl = GL11.glIsEnabled(3042);
            GL11.glPushMatrix();
            GL11.glBlendFunc(770, 771);
            if (!bl) {
                GL11.glEnable(3042);
            }
            GL11.glBlendFunc(770, 771);
            Class917.a(color);
            GL11.glDisable(2896);
            GL11.glEnable(2848);
            GL11.glDisable(3553);
            GL11.glTranslated((double)d6, (double)d7, (double)d8);
            Class406 class406 = this.field_0.field_22.a(class356);
            if (class406.a(Class15.field_135) && (class288 = (class392 = new Class392(class406.a())).g()).d() && class288.a(Class15.field_134)) {
                float f12 = Class336.k().a(class356);
                float f13 = 4.0f * ((100.0f - Math.min(f12, 100.0f)) / 100.0f);
                GL11.glLineWidth((float)f13);
                Class316 class316 = new Class316(class288.a());
                boolean bl2 = class356.af();
                float f14 = bl2 ? 0.6f : 0.75f;
                GL11.glRotatef((float)class356.aH(), 0.0f, -999.0f, 0.0f);
                double d10 = bl2 ? -0.2 : 0.0;
                GL11.glTranslated(-0.15, (double)f14, (double)d10);
                float f15 = class316.i().m() * f10;
                float f16 = class316.i().g() * f10;
                float f17 = class316.i().j() * f10;
                GL11.glRotatef((float)f15, 1.0f, 0.0f, 0.0f);
                GL11.glRotatef((float)(-f16), 0.0f, 1.0f, 0.0f);
                GL11.glRotatef((float)(-f17), 0.0f, 0.0f, 1.0f);
                GL11.glBegin(1);
                GL11.glVertex3d(0.0, 0.0, 0.0);
                GL11.glVertex3d(0.0, (double)(-f14), 0.0);
                GL11.glEnd();
                GL11.glRotatef((float)f17, 0.0f, 0.0f, 1.0f);
                GL11.glRotatef((float)f16, 0.0f, 1.0f, 0.0f);
                GL11.glRotatef((float)(-f15), 1.0f, 0.0f, 0.0f);
                GL11.glTranslated(0.3, 0.0, 0.0);
                f15 = class316.h().m() * f10;
                f16 = class316.h().g() * f10;
                f17 = class316.h().j() * f10;
                GL11.glRotatef((float)f15, 1.0f, 0.0f, 0.0f);
                GL11.glRotatef((float)(-f16), 0.0f, 1.0f, 0.0f);
                GL11.glRotatef((float)(-f17), 0.0f, 0.0f, 1.0f);
                GL11.glBegin(1);
                GL11.glVertex3d(0.0, 0.0, 0.0);
                GL11.glVertex3d(0.0, (double)(-f14), 0.0);
                GL11.glEnd();
                GL11.glRotatef((float)f17, 0.0f, 0.0f, 1.0f);
                GL11.glRotatef((float)f16, 0.0f, 1.0f, 0.0f);
                GL11.glRotatef((float)(-f15), 1.0f, 0.0f, 0.0f);
                GL11.glTranslated(-0.15, 0.0, 0.0);
                GL11.glBegin(1);
                GL11.glVertex3d(0.15, 0.0, 0.0);
                GL11.glVertex3d(-0.15, 0.0, 0.0);
                GL11.glEnd();
                if (class356.af()) {
                    GL11.glRotatef(20.0f, 1.0f, 0.0f, 0.0f);
                }
                GL11.glBegin(1);
                GL11.glVertex3d(0.0, 0.0, 0.0);
                GL11.glVertex3d(0.0, 0.65, 0.0);
                GL11.glEnd();
                GL11.glTranslated(0.0, 0.65, 0.0);
                GL11.glBegin(1);
                GL11.glVertex3d(0.35, 0.0, 0.0);
                GL11.glVertex3d(-0.35, 0.0, 0.0);
                GL11.glEnd();
                GL11.glTranslated(-0.35, 0.0, 0.0);
                f15 = class316.k().m() * f10;
                f16 = class316.k().g() * f10;
                f17 = class316.k().j() * f10;
                GL11.glRotatef((float)f15, 1.0f, 0.0f, 0.0f);
                GL11.glRotatef((float)(-f16), 0.0f, 1.0f, 0.0f);
                GL11.glRotatef((float)(-f17), 0.0f, 0.0f, 1.0f);
                GL11.glBegin(1);
                GL11.glVertex3d(0.0, 0.0, 0.0);
                GL11.glVertex3d(0.0, -0.6, 0.0);
                GL11.glEnd();
                GL11.glRotatef((float)f17, 0.0f, 0.0f, 1.0f);
                GL11.glRotatef((float)f16, 0.0f, 1.0f, 0.0f);
                GL11.glRotatef((float)(-f15), 1.0f, 0.0f, 0.0f);
                GL11.glTranslated(0.7, 0.0, 0.0);
                f15 = class316.j().m() * f10;
                f16 = class316.j().g() * f10;
                f17 = class316.j().j() * f10;
                GL11.glRotatef((float)f15, 1.0f, 0.0f, 0.0f);
                GL11.glRotatef((float)(-f16), 0.0f, 1.0f, 0.0f);
                GL11.glRotatef((float)(-f17), 0.0f, 0.0f, 1.0f);
                GL11.glBegin(1);
                GL11.glVertex3d(0.0, 0.0, 0.0);
                GL11.glVertex3d(0.0, -0.6, 0.0);
                GL11.glEnd();
                GL11.glRotatef((float)f17, 0.0f, 0.0f, 1.0f);
                GL11.glRotatef((float)f16, 0.0f, 1.0f, 0.0f);
                GL11.glRotatef((float)(-f15), 1.0f, 0.0f, 0.0f);
                GL11.glTranslated(-0.35, 0.0, 0.0);
                GL11.glRotatef((float)(-class356.aH()), 0.0f, -999.0f, 0.0f);
                double d11 = 0.4;
                GL11.glRotated((double)class356.U(), 0.0, -999.0, 0.0);
                GL11.glRotated((double)class356.K(), 999.0, 0.0, 0.0);
                GL11.glBegin(1);
                GL11.glVertex3d(0.0, 0.0, 0.0);
                GL11.glVertex3d(0.0, (double)d11, 0.0);
                GL11.glEnd();
                GL11.glBegin(1);
                GL11.glVertex3d(0.0, (double)d11, 0.0);
                GL11.glVertex3d(0.0, (double)d11, 0.25);
                GL11.glEnd();
                GL11.glRotated((double)class356.K(), 999.0, 0.0, 0.0);
                GL11.glRotated((double)(-class356.U()), 0.0, 999.0, 0.0);
            }
            if (!bl) {
                GL11.glDisable(3042);
            }
            GL11.glEnable(3553);
            GL11.glDisable(2848);
            GL11.glEnable(2896);
            GL11.glPopMatrix();
        }
        GL11.glColor3d(1.0, 1.0, 1.0);
        Class336.M().b(0.0);
        GL11.glEnable(2929);
        GL11.glPopMatrix();
    }

    @Override
    public void a(Class773 class773) {
    }
}

