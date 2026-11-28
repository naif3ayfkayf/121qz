/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.A5;
import manthe.d6_0;
import manthe.ds_2;
import manthe.dy_1;
import manthe.eC;
import manthe.ef_0;
import manthe.el_0;
import manthe.ex_0;
import manthe.ez_0;
import manthe.kq_0;
import manthe.kx_0;
import manthe.o7;
import manthe.on;
import manthe.y5;
import manthe.yc_0;
import manthe.z2;
import org.lwjgl.opengl.GL11;

public class yL
extends yc_0 {
    private final z2 v = (z2)this.S();

    public yL(y5 y52, String string) {
        super(y52, string);
    }

    @Override
    public void a(kq_0 kq_02) {
        eC eC2 = kq_02.getEntityPlayer();
        float f10 = 57.29578f;
        ef_0 ef_02 = ds_2.r();
        GL11.glPushMatrix();
        GL11.glDisable(2929);
        ds_2.M().a(0.0);
        double d3 = ef_02.m();
        double d4 = ef_02.n();
        double d5 = ef_02.j();
        Color color = this.v.a(eC2.a());
        if (color != null) {
            el_0 el_02;
            d6_0 d6_02;
            if (on.p.t().b((ex_0)eC2) && this.v.z.u().booleanValue()) {
                return;
            }
            if (on.p.t().a((ex_0)eC2)) {
                color = Color.BLUE;
            }
            float f11 = ds_2.O().g();
            double d6 = eC2.T() + (eC2.z() - eC2.T()) * (double)f11 - d3;
            double d7 = eC2.R() + (eC2.l() - eC2.R()) * (double)f11 - d4;
            double d8 = eC2.X() + (eC2.g() - eC2.X()) * (double)f11 - d5;
            boolean bl = GL11.glIsEnabled(3042);
            GL11.glPushMatrix();
            GL11.glBlendFunc(770, 771);
            if (!bl) {
                GL11.glEnable(3042);
            }
            GL11.glBlendFunc(770, 771);
            o7.a(color);
            GL11.glDisable(2896);
            GL11.glEnable(2848);
            GL11.glDisable(3553);
            GL11.glTranslated((double)d6, (double)d7, (double)d8);
            ez_0 ez_02 = this.v.E.a(eC2);
            if (ez_02.a(A5.p) && (d6_02 = (el_02 = new el_0(ez_02.a())).g()).d() && d6_02.a(A5.bz)) {
                float f12 = ds_2.k().a(eC2);
                float f13 = 4.0f * ((100.0f - Math.min(f12, 100.0f)) / 100.0f);
                GL11.glLineWidth((float)f13);
                dy_1 dy_12 = new dy_1(d6_02.a());
                boolean bl2 = eC2.af();
                float f14 = bl2 ? 0.6f : 0.75f;
                GL11.glRotatef((float)eC2.aH(), 0.0f, -999.0f, 0.0f);
                double d10 = bl2 ? -0.2 : 0.0;
                GL11.glTranslated(-0.15, (double)f14, (double)d10);
                float f15 = dy_12.i().m() * f10;
                float f16 = dy_12.i().g() * f10;
                float f17 = dy_12.i().j() * f10;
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
                f15 = dy_12.h().m() * f10;
                f16 = dy_12.h().g() * f10;
                f17 = dy_12.h().j() * f10;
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
                if (eC2.af()) {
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
                f15 = dy_12.k().m() * f10;
                f16 = dy_12.k().g() * f10;
                f17 = dy_12.k().j() * f10;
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
                f15 = dy_12.j().m() * f10;
                f16 = dy_12.j().g() * f10;
                f17 = dy_12.j().j() * f10;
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
                GL11.glRotatef((float)(-eC2.aH()), 0.0f, -999.0f, 0.0f);
                double d11 = 0.4;
                GL11.glRotated((double)eC2.U(), 0.0, -999.0, 0.0);
                GL11.glRotated((double)eC2.K(), 999.0, 0.0, 0.0);
                GL11.glBegin(1);
                GL11.glVertex3d(0.0, 0.0, 0.0);
                GL11.glVertex3d(0.0, (double)d11, 0.0);
                GL11.glEnd();
                GL11.glBegin(1);
                GL11.glVertex3d(0.0, (double)d11, 0.0);
                GL11.glVertex3d(0.0, (double)d11, 0.25);
                GL11.glEnd();
                GL11.glRotated((double)eC2.K(), 999.0, 0.0, 0.0);
                GL11.glRotated((double)(-eC2.U()), 0.0, 999.0, 0.0);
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
        ds_2.M().b(0.0);
        GL11.glEnable(2929);
        GL11.glPopMatrix();
    }

    @Override
    public void a(kx_0 kx_02) {
    }
}

