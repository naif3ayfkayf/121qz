/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import java.awt.Color;
import manthe.Class1167;
import manthe.Class1168;
import manthe.Class192;
import manthe.Class193;
import manthe.Class255;
import manthe.Class309;
import manthe.Class336;
import manthe.Class363;
import manthe.Class386;
import manthe.Class404;
import manthe.Class840;
import manthe.Class917;
import manthe.Class938;
import manthe.Class998;
import org.lwjgl.opengl.GL11;

public class Class205 {
    private final static Class840 field_0;
    private final static Class840 field_1;
    private final static boolean field_2;
    private final static Class998 field_3;

    public static void a(double d3, double d4, double d5, double d6, double d7, double d8, double d10, Color color) {
        Class386 class386 = Class336.r();
        Class309 class309 = Class336.m();
        Class363 class363 = Class336.k();
        Class336.M().a(0.0);
        GL11.glPushMatrix();
        GL11.glTranslated((double)d3, (double)(d4 + 1.4), (double)d5);
        GL11.glNormal3d(0.0, 1.0, 0.0);
        double d11 = 0.0;
        double d12 = d6 - Class336.k().z();
        double d13 = d8 - Class336.k().g();
        if (d13 > 0.0 && d12 > 0.0) {
            d11 = Math.toDegrees(-Math.atan(d12 / d13));
        } else if (d13 > 0.0 && d12 < 0.0) {
            d11 = Math.toDegrees(-Math.atan(d12 / d13));
        } else if (d13 < 0.0 && d12 > 0.0) {
            d11 = -90.0 + Math.toDegrees(Math.atan(d13 / d12));
        } else if (d13 < 0.0 && d12 < 0.0) {
            d11 = 90.0 + Math.toDegrees(Math.atan(d13 / d12));
        }
        GL11.glRotated((double)(-d11), 0.0, 1.0, 0.0);
        double d14 = d7 - class363.l() + d10 / 2.0 + 0.2;
        if (Class255.field_1) {
            d14 = d7 - 0.3 - class363.l();
        }
        double d15 = d8 - class363.g();
        double d16 = Class193.e(d12 * d12 + d15 * d15);
        float f10 = (float)(-(Math.atan2(d14, d16) * 180.0 / Math.PI));
        GL11.glRotated((double)f10, 1.0, 0.0, 0.0);
        GL11.glDisable(2896);
        GL11.glDisable(2929);
        double d17 = 0.5;
        double d18 = -1.0;
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glPushMatrix();
        GL11.glColor4d((double)((float)color.getRed() / 255.0f), (double)((float)color.getGreen() / 255.0f), (double)((float)color.getBlue() / 255.0f), (double)((float)color.getAlpha() / 255.0f));
        GL11.glLineWidth(3.0f);
        GL11.glBegin(2);
        GL11.glVertex2d((double)(-d17), (double)(-d18));
        GL11.glVertex2d((double)d17, (double)(-d18));
        GL11.glVertex2d((double)d17, (double)d18);
        GL11.glVertex2d((double)(-d17), (double)d18);
        GL11.glEnd();
        GL11.glEnable(2929);
        GL11.glBegin(2);
        GL11.glVertex2d((double)(-d17), (double)(-d18));
        GL11.glVertex2d((double)d17, (double)(-d18));
        GL11.glVertex2d((double)d17, (double)d18);
        GL11.glVertex2d((double)(-d17), (double)d18);
        GL11.glEnd();
        GL11.glPopMatrix();
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glEnable(2896);
        GL11.glPopMatrix();
        Class336.M().b(0.0);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public static void a(double d3, double d4, double d5, double d6, double d7, double d8, double d10, Color color, Color color2, double d11, double d12, double d13) {
        double d14;
        double d15;
        double d16;
        double d17;
        double d18;
        double d19;
        if (color2 != null) {
            GL11.glColor4d((double)((float)color2.getRed() / 255.0f), (double)((float)color2.getGreen() / 255.0f), (double)((float)color2.getBlue() / 255.0f), (double)((float)color2.getAlpha() / 255.0f));
            field_1.c();
            d19 = d3 + d6 - d11;
            d18 = d3 - d11;
            d17 = d4 + d7 - d12;
            d16 = d4 - d12;
            d15 = d5 + d8 - d13;
            d14 = d5 - d13;
            field_1.a(d18, d16, d14);
            field_1.a(d18, d17, d14);
            field_1.a(d19, d16, d14);
            field_1.a(d19, d17, d14);
            field_1.a(d19, d16, d15);
            field_1.a(d19, d17, d15);
            field_1.a(d18, d16, d15);
            field_1.a(d18, d17, d15);
            field_1.a(d19, d17, d14);
            field_1.a(d19, d16, d14);
            field_1.a(d18, d17, d14);
            field_1.a(d18, d16, d14);
            field_1.a(d18, d17, d15);
            field_1.a(d18, d16, d15);
            field_1.a(d19, d17, d15);
            field_1.a(d19, d16, d15);
            field_1.a(d18, d17, d14);
            field_1.a(d19, d17, d14);
            field_1.a(d19, d17, d15);
            field_1.a(d18, d17, d15);
            field_1.a(d18, d17, d14);
            field_1.a(d18, d17, d15);
            field_1.a(d19, d17, d15);
            field_1.a(d19, d17, d14);
            field_1.a(d18, d16, d14);
            field_1.a(d19, d16, d14);
            field_1.a(d19, d16, d15);
            field_1.a(d18, d16, d15);
            field_1.a(d18, d16, d14);
            field_1.a(d18, d16, d15);
            field_1.a(d19, d16, d15);
            field_1.a(d19, d16, d14);
            field_1.a(d18, d16, d14);
            field_1.a(d18, d17, d14);
            field_1.a(d18, d16, d15);
            field_1.a(d18, d17, d15);
            field_1.a(d19, d16, d15);
            field_1.a(d19, d17, d15);
            field_1.a(d19, d16, d14);
            field_1.a(d19, d17, d14);
            field_1.a(d18, d17, d15);
            field_1.a(d18, d16, d15);
            field_1.a(d18, d17, d14);
            field_1.a(d18, d16, d14);
            field_1.a(d19, d17, d14);
            field_1.a(d19, d16, d14);
            field_1.a(d19, d17, d15);
            field_1.a(d19, d16, d15);
            field_1.a();
        }
        if (color != null) {
            GL11.glColor4d((double)((float)color.getRed() / 255.0f), (double)((float)color.getGreen() / 255.0f), (double)((float)color.getBlue() / 255.0f), (double)((float)color.getAlpha() / 255.0f));
            field_0.c();
            d19 = d3 + d6 - d11;
            d18 = d3 - d11;
            d17 = d4 + d7 - d12;
            d16 = d4 - d12;
            d15 = d5 + d8 - d13;
            d14 = d5 - d13;
            field_0.a(d18, d16, d14);
            field_0.a(d19, d16, d14);
            field_0.a(d18, d16, d15);
            field_0.a(d19, d16, d15);
            field_0.a(d18, d16, d14);
            field_0.a(d18, d16, d15);
            field_0.a(d19, d16, d14);
            field_0.a(d19, d16, d15);
            field_0.a(d18, d17, d14);
            field_0.a(d19, d17, d14);
            field_0.a(d18, d17, d15);
            field_0.a(d19, d17, d15);
            field_0.a(d18, d17, d14);
            field_0.a(d18, d17, d15);
            field_0.a(d19, d17, d14);
            field_0.a(d19, d17, d15);
            field_0.a(d18, d16, d14);
            field_0.a(d18, d17, d14);
            field_0.a(d18, d16, d15);
            field_0.a(d18, d17, d15);
            field_0.a(d19, d16, d15);
            field_0.a(d19, d17, d15);
            field_0.a(d19, d16, d14);
            field_0.a(d19, d17, d14);
            field_0.a();
        }
    }

    public static void a(Class1167 class1167, double d3, double d4, double d5) {
        Class205.a(class1167.field_0, class1167.field_1, class1167.field_2, 1.0, 1.0, 1.0, 0.1, class1167.field_4, null, d3, d4, d5);
    }

    public static void a(double d3, double d4, double d5, Class1167 class1167) {
        Class1168 class1168;
        GL11.glColor4d((double)((float)class1167.field_4.getRed() / 255.0f), (double)((float)class1167.field_4.getGreen() / 255.0f), (double)((float)class1167.field_4.getBlue() / 255.0f), (double)((float)class1167.field_4.getAlpha() / 255.0f));
        field_1.c();
        double d6 = (double)(class1167.field_0 + 1) - d3;
        double d7 = (double)class1167.field_0 - d3;
        double d8 = (double)(class1167.field_1 + 1) - d4;
        double d10 = (double)class1167.field_1 - d4;
        double d11 = (double)(class1167.field_2 + 1) - d5;
        double d12 = (double)class1167.field_2 - d5;
        field_1.a(d7, d10, d12);
        field_1.a(d7, d8, d12);
        field_1.a(d6, d10, d12);
        field_1.a(d6, d8, d12);
        field_1.a(d6, d10, d11);
        field_1.a(d6, d8, d11);
        field_1.a(d7, d10, d11);
        field_1.a(d7, d8, d11);
        field_1.a(d6, d8, d12);
        field_1.a(d6, d10, d12);
        field_1.a(d7, d8, d12);
        field_1.a(d7, d10, d12);
        field_1.a(d7, d8, d11);
        field_1.a(d7, d10, d11);
        field_1.a(d6, d8, d11);
        field_1.a(d6, d10, d11);
        field_1.a(d7, d8, d12);
        field_1.a(d6, d8, d12);
        field_1.a(d6, d8, d11);
        field_1.a(d7, d8, d11);
        field_1.a(d7, d8, d12);
        field_1.a(d7, d8, d11);
        field_1.a(d6, d8, d11);
        field_1.a(d6, d8, d12);
        field_1.a(d7, d10, d12);
        field_1.a(d6, d10, d12);
        field_1.a(d6, d10, d11);
        field_1.a(d7, d10, d11);
        field_1.a(d7, d10, d12);
        field_1.a(d7, d10, d11);
        field_1.a(d6, d10, d11);
        field_1.a(d6, d10, d12);
        field_1.a(d7, d10, d12);
        field_1.a(d7, d8, d12);
        field_1.a(d7, d10, d11);
        field_1.a(d7, d8, d11);
        field_1.a(d6, d10, d11);
        field_1.a(d6, d8, d11);
        field_1.a(d6, d10, d12);
        field_1.a(d6, d8, d12);
        field_1.a(d7, d8, d11);
        field_1.a(d7, d10, d11);
        field_1.a(d7, d8, d12);
        field_1.a(d7, d10, d12);
        field_1.a(d6, d8, d12);
        field_1.a(d6, d10, d12);
        field_1.a(d6, d8, d11);
        field_1.a(d6, d10, d11);
        field_1.a();
        if (class1167 instanceof Class1168 && (class1168 = (Class1168)class1167).c() > 0.0f) {
            GL11.glColor4d((double)((double)(255 - class1168.c.getRed()) / 255.0), (double)((255.0 - (double)class1168.c.getGreen()) / 255.0), (double)((255.0 - (double)class1168.c.getBlue()) / 255.0), 0.7);
            GL11.glLineWidth(3.0f);
            field_0.c();
            field_0.a(d7, d10, d12);
            field_0.a(d7, d8, d12);
            field_0.a(d6, d10, d12);
            field_0.a(d6, d8, d12);
            field_0.a(d7, d10, d11);
            field_0.a(d7, d8, d11);
            field_0.a(d6, d10, d11);
            field_0.a(d6, d8, d11);
            field_0.a(d6, d10, d12);
            field_0.a(d6, d10, d11);
            field_0.a(d6, d8, d12);
            field_0.a(d6, d8, d11);
            field_0.a(d7, d10, d12);
            field_0.a(d7, d10, d11);
            field_0.a(d7, d8, d12);
            field_0.a(d7, d8, d11);
            field_0.a(d7, d10, d12);
            field_0.a(d6, d10, d12);
            field_0.a(d7, d8, d12);
            field_0.a(d6, d8, d12);
            field_0.a(d7, d10, d11);
            field_0.a(d6, d10, d11);
            field_0.a(d7, d8, d11);
            field_0.a(d6, d8, d11);
            field_0.a();
        }
    }

    public static void a(Class404 class404, double d3, Color color, Color color2, float f10) {
        Class386 class386 = Class336.r();
        double d4 = class386.m();
        double d5 = class386.n();
        double d6 = class386.j();
        double d7 = class404.T() + (class404.z() - class404.T()) * (double)f10;
        double d8 = class404.R() + (class404.l() - class404.R()) * (double)f10;
        double d10 = class404.X() + (class404.g() - class404.X()) * (double)f10;
        GL11.glPushMatrix();
        Class336.M().a(1.0);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glLineWidth(1.5f);
        GL11.glDisable(3553);
        GL11.glEnable(2848);
        GL11.glDisable(2929);
        GL11.glDepthMask((boolean)false);
        double d11 = 0.15;
        Class205.a(d7 - (double)(class404.A() / 2.0f) - d11, d8, d10 - (double)(class404.A() / 2.0f) - d11, (double)class404.A() + d11 * 2.0, class404.n(), (double)class404.A() + d11 * 2.0, d3, color, color2, d4, d5, d6);
        GL11.glDepthMask((boolean)true);
        GL11.glEnable(2929);
        GL11.glEnable(3553);
        GL11.glDisable(2848);
        GL11.glDisable(3042);
        Class336.M().b(1.0);
        GL11.glPopMatrix();
    }

    public static void a(String string, double d3, double d4, double d5, double d6, double d7, int n, Color color, double d8) {
        Class386 class386 = Class336.r();
        Class309 class309 = Class336.m();
        Class336.M().a(0.0);
        GL11.glPushMatrix();
        GL11.glTranslated((double)d3, (double)(d4 + d8), (double)d5);
        GL11.glNormal3d(0.0, 1.0, 0.0);
        GL11.glRotated((double)(-class386.i()), 0.0, 1.0, 0.0);
        GL11.glRotated((double)class386.g(), 1.0, 0.0, 0.0);
        float f10 = d7 / 5.0 <= 2.0 ? 2.0f : (float)(d7 / 5.0);
        float f11 = (float)(0.01666666753590107 * ((double)f10 * d6));
        GL11.glScaled((double)(-f11), (double)(-f11), (double)f11);
        boolean bl = GL11.glIsEnabled(2896);
        if (bl) {
            GL11.glDisable(2896);
        }
        int n6 = class309.c(string) / 2;
        int n10 = -(class309.b(string) - 1);
        Class917.a((double)(-n6) - 2.0, (double)n10 - 2.0, (double)n6 + 2.0, 2.0, color);
        GL11.glDisable(2929);
        Class917.a((double)(-n6) - 2.0, (double)n10 - 2.0, (double)n6 + 2.0, 2.0, color);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        class309.c(string, (double)(-n6), (double)n10 + 0.1, n);
        GL11.glEnable(2929);
        class309.c(string, (double)(-n6), (double)n10 + 0.1, n);
        if (bl) {
            GL11.glEnable(2896);
        }
        GL11.glEnable(2929);
        GL11.glPopMatrix();
        Class336.M().b(0.0);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public static Color a(Color color) {
        int n = color.getRGB();
        n = 0xFFFFFF - n;
        return new Color(n);
    }

    public static double[] a(double d3, double d4, double d5) {
        return Class1.trn(d3, d4, d5);
    }

    static {
        field_2 = Class192.c() > 13;
        field_3 = new Class998("#.#");
        field_0 = Class938.field_6.y();
        field_1 = new Class840();
        field_1.a(48, 7);
    }
}

