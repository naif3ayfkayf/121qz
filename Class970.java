/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.nio.FloatBuffer;
import manthe.Class282;
import manthe.Class336;
import manthe.Class347;
import manthe.Class364;
import manthe.Class388;
import manthe.Class424;
import manthe.Class455;
import manthe.Class725;
import manthe.Class788;
import manthe.Class798;
import manthe.Class825;
import manthe.Class831;
import manthe.Class840;
import manthe.Class856;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class Class970 {
    private static Class840 field_0 = new Class840();
    private static Class840 field_1 = new Class840();
    private static Class825 field_2;
    private static Class856 field_3;
    private static Class831 field_4;
    private static Class798 field_5;
    private static Class788 field_6;
    private static boolean field_7;
    private static boolean field_8;
    private static boolean field_9;
    private static FloatBuffer field_10;

    private static void method_0() {
        field_7 = GL11.glIsEnabled(2884);
        field_8 = GL11.glIsEnabled(3042);
        field_9 = GL11.glIsEnabled(3553);
        if (field_7) {
            Class347.m();
        }
        if (!field_8) {
            Class347.r();
        }
        if (field_9) {
            Class347.j();
        }
        GL11.glBlendFunc(770, 771);
        GL11.glPushMatrix();
    }

    private static void method_1() {
        GL11.glPopMatrix();
        if (field_9) {
            Class347.p();
        }
        if (!field_8) {
            Class347.f();
        }
        if (field_7) {
            Class347.t();
        }
    }

    public static void a(Color color) {
        GL11.glColor4f((float)((float)color.getRed() / 255.0f), (float)((float)color.getGreen() / 255.0f), (float)((float)color.getBlue() / 255.0f), (float)((float)color.getAlpha() / 255.0f));
    }

    public static void a(double d3, double d4, double d5, double d6, float f10, Color color) {
        field_3.c();
        field_3.a((float)d3, (float)d4, (float)d5, (float)d6);
        field_3.a(f10);
        field_3.a(color);
        Class970.method_0();
        field_0.c();
        field_0.a((float)d3 - f10, (float)d4 - f10);
        field_0.a((float)(d3 + d5 + (double)f10), (float)d4 - f10);
        field_0.a((float)(d3 + d5 + (double)f10), (float)(d4 + d6 + (double)f10));
        field_0.a((float)d3 - f10, (float)(d4 + d6 + (double)f10));
        field_0.a();
        GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
        Class970.method_1();
        field_3.d();
    }

    public static void a(double d3, double d4, double d5, double d6, Color color, boolean bl, float f10, float f11) {
        Class970.a(d3, d4, d5, d6, color, bl, f10, f11, 8.0f, new Color(0, 0, 0, 102));
    }

    public static void a(double d3, double d4, double d5, double d6, Color color, float f10, float f11, float f12) {
        float f13 = 0.5f;
        float f14 = f12;
        field_6.c();
        field_6.a((float)(d3 -= (double)f14 - 0.5) + f10 + f11, (float)(d4 -= (double)f14) + f10 + f11, (float)(d3 + (d5 += (double)(f14 * 1.0f))) - (f10 + f11), (float)(d4 + (d6 += (double)f14 * 1.5)) - (f10 + f11));
        field_6.a(f10, f12, f11);
        Class970.method_0();
        Class970.a(color);
        field_0.c();
        field_0.a((float)d3 + f13, (float)d4 + f13);
        field_0.a((float)(d3 + d5 - (double)f13), (float)d4 + f13);
        field_0.a((float)(d3 + d5 - (double)f13), (float)(d4 + d6 - (double)f13));
        field_0.a((float)d3 + f13, (float)(d4 + d6 - (double)f13));
        field_0.a();
        GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
        Class970.method_1();
        field_6.d();
    }

    public static void a(double d3, double d4, double d5, double d6, Color color, boolean bl, float f10, float f11, float f12, Color color2) {
        if (bl) {
            Class970.a(d3, d4 + 0.5, d5, d6 - 0.5, f12, color2);
        }
        float f13 = 0.5f;
        if (f10 == 0.0f) {
            f13 = 0.0f;
        }
        float f14 = f11;
        float f15 = Math.max(0.0f, (f10 += f13 * 2.0f) - f14);
        if (f10 != 0.0f) {
            d3 -= (double)f14 - 0.5;
            d4 -= (double)f14;
            d6 += (double)f14 * 1.5;
            d5 += (double)(f14 * 1.0f);
        }
        field_2.c();
        field_2.a(f15);
        field_2.a((float)d3 + f10, (float)d4 + f10, (float)(d3 + d5) - f10, (float)(d4 + d6) - f10);
        field_2.b(f14);
        Class970.method_0();
        Class970.a(color);
        field_0.c();
        field_0.a((float)d3 + f13, (float)d4 + f13);
        field_0.a((float)(d3 + d5 - (double)f13), (float)d4 + f13);
        field_0.a((float)(d3 + d5 - (double)f13), (float)(d4 + d6 - (double)f13));
        field_0.a((float)d3 + f13, (float)(d4 + d6 - (double)f13));
        field_0.a();
        GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
        Class970.method_1();
        field_2.d();
    }

    public static void a(double d3, double d4, double d5, double d6, Color color) {
        Class970.a(d3, d4, d5, d6, color, false, 2.0f, 1.0f);
    }

    public static void c(double d3, double d4, double d5, double d6, Color color) {
        Class970.a((float)d3, (float)d4, (float)d5, (float)d6, color);
    }

    public static void a(float f10, float f11, float f12, float f13, Color color) {
        Class970.method_0();
        Class970.a(color);
        field_0.c();
        field_0.a(f10, f11);
        field_0.a(f10 + f12, f11);
        field_0.a(f10 + f12, f11 + f13);
        field_0.a(f10, f11 + f13);
        field_0.a();
        GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
        Class970.method_1();
    }

    public static void a(double d3, double d4, double d5, double d6, double d7, Color color, Color color2) {
        if (color.equals(color2)) {
            d7 = 0.0;
            Class970.c(d3, d4, d5 - d7, d6 - d7, color);
            return;
        }
        Class970.c(d3 -= d7, d4, (d5 += d7) - d7, (d6 += d7) - d7, color);
        Class970.method_0();
        field_1.c();
        Class970.a(color2);
        field_1.a((float)(d3 - d7), (float)(d4 - d7));
        field_1.a((float)(d3 + d5), (float)(d4 - d7));
        field_1.a((float)(d3 + d5), (float)d4);
        field_1.a((float)(d3 - d7), (float)d4);
        field_1.a((float)(d3 - d7), (float)(d4 + d6 - d7));
        field_1.a((float)(d3 + d5), (float)(d4 + d6 - d7));
        field_1.a((float)(d3 + d5), (float)(d4 + d6));
        field_1.a((float)(d3 - d7), (float)(d4 + d6));
        field_1.a((float)(d3 - d7), (float)d4);
        field_1.a((float)d3, (float)d4);
        field_1.a((float)d3, (float)(d4 + d6 - d7));
        field_1.a((float)(d3 - d7), (float)(d4 + d6 - d7));
        field_1.a((float)(d3 + d5 - d7), (float)d4);
        field_1.a((float)(d3 + d5), (float)d4);
        field_1.a((float)(d3 + d5), (float)(d4 + d6 - d7));
        field_1.a((float)(d3 + d5 - d7), (float)(d4 + d6 - d7));
        field_1.a();
        GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
        Class970.method_1();
    }

    public static void a(String string, double d3, double d4, double d5, double d6, Color color) {
        Class970.a(string, (float)d3, (float)d4, (float)d5, (float)d6, color);
    }

    public static void a(String string, float f10, float f11, float f12, float f13, Color color) {
        Class725.a(color, f10 - f12 / 2.0f, f11 - f13 / 2.0f, string, f12, f13, false);
    }

    public static void a(Class424 class424, double d3, double d4, double d5, boolean bl) {
        GL11.glPushMatrix();
        boolean bl2 = GL11.glIsEnabled(2929);
        boolean bl3 = GL11.glIsEnabled(3042);
        if (bl2 != bl) {
            if (bl) {
                Class347.g();
            } else {
                Class347.u();
            }
        }
        if (!bl3) {
            Class347.r();
        }
        Class364 class364 = Class336.J();
        float f10 = class364.g();
        class364.a(150.0f);
        Class388.h();
        Class388.g();
        double d6 = 1.0 / d3;
        GL11.glScaled((double)d3, (double)d3, (double)d3);
        class364.a(Class336.m(), Class336.l(), class424, (int)(d4 * d6), (int)(d5 * d6));
        GL11.glScaled((double)d6, (double)d6, (double)d6);
        Class388.h();
        class364.a(f10);
        if (bl2 != bl) {
            if (bl) {
                Class347.g();
            } else {
                Class347.u();
            }
        }
        if (!bl3) {
            Class347.f();
        }
        GL11.glPopMatrix();
    }

    public static void a(Class424 class424, double d3, double d4, double d5) {
        Class970.a(class424, d3, d4, d5, false);
    }

    public static void a(int n, double d3, double d4, double d5) {
        if (n < 1) {
            return;
        }
        Class970.a(Class424.a(Class455.a(n)), d3, d4, d5);
    }

    public static void b(double d3, double d4, double d5, double d6, Color color) {
        Class970.a((float)d3, (float)d4, (float)d5, (float)d6, color, 0.0, null);
    }

    public static void a(float f10, float f11, float f12, float f13, Color color, double d3, Color color2) {
        f10 -= f13 / 2.0f;
        f11 -= f13 / 2.0f;
        float f14 = f12 += f13;
        float f15 = f12;
        if (color2 != null) {
            Class970.a(color2);
            double d4 = (double)(f10 + f14 / 2.0f) - d3 / 2.0;
            Class970.a(d4, (double)f11, d3, (double)f12, color2);
        }
        field_4.c();
        Class970.method_0();
        field_4.b(f12 / 2.0f);
        field_4.a(f13);
        field_4.a(f10 + f14 / 2.0f, f11 + f15 / 2.0f);
        Class970.a(color);
        field_0.c();
        field_0.a(f10, f11);
        field_0.a(f10 + f14, f11);
        field_0.a(f10 + f14, f11 + f15);
        field_0.a(f10, f11 + f15);
        field_0.a();
        GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
        Class970.method_1();
        field_4.d();
    }

    public static void a(float f10, float f11, float f12, float f13, float f14, Color color) {
        f10 -= f14 / 2.0f;
        f11 -= f14 / 2.0f;
        float f15 = f12 += f14;
        float f16 = f12;
        field_5.c();
        field_5.b(f12 / 2.0f, f13);
        field_5.a(f14);
        field_5.a(f10 + f15 / 2.0f, f11 + f16 / 2.0f);
        Class970.method_0();
        Class970.a(color);
        field_0.c();
        field_0.a(f10, f11);
        field_0.a(f10 + f15, f11);
        field_0.a(f10 + f15, f11 + f16);
        field_0.a(f10, f11 + f16);
        field_0.a();
        GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
        Class970.method_1();
        field_5.d();
    }

    public static void b(double d3, double d4, double d5, float f10, Color color) {
        boolean bl = GL11.glIsEnabled(3042);
        boolean bl2 = GL11.glIsEnabled(3553);
        if (!bl) {
            Class347.r();
        }
        if (bl2) {
            Class347.j();
        }
        GL11.glColor4d((double)((double)color.getRed() / 255.0), (double)((double)color.getGreen() / 255.0), (double)((double)color.getBlue() / 255.0), (double)((double)color.getAlpha() / 255.0));
        GL11.glLineWidth((float)f10);
        GL11.glBegin(3);
        GL11.glVertex2d((double)d3, (double)d4);
        GL11.glVertex2d((double)(d3 + d5), (double)d4);
        GL11.glEnd();
        if (bl2) {
            Class347.p();
        }
        if (!bl) {
            Class347.f();
        }
    }

    public static void a(double d3, double d4, double d5, float f10, Color color) {
        boolean bl = GL11.glIsEnabled(3042);
        boolean bl2 = GL11.glIsEnabled(3553);
        if (!bl) {
            Class347.r();
        }
        if (bl2) {
            Class347.j();
        }
        GL11.glColor4d((double)((double)color.getRed() / 255.0), (double)((double)color.getGreen() / 255.0), (double)((double)color.getBlue() / 255.0), (double)((double)color.getAlpha() / 255.0));
        GL11.glLineWidth((float)f10);
        GL11.glBegin(3);
        GL11.glVertex2f((float)((float)d3), (float)((float)d4));
        GL11.glVertex2f((float)((float)d3), (float)((float)(d4 + d5)));
        GL11.glEnd();
        if (bl2) {
            Class347.p();
        }
        if (!bl) {
            Class347.f();
        }
    }

    public static void d() {
        Class282 class282 = Class282.a(new Class336(), Class336.F(), Class336.H());
        GL11.glPushMatrix();
        GL11.glGetFloat(2983, (FloatBuffer)field_10);
        GL11.glMatrixMode(5889);
        GL11.glLoadIdentity();
        GL11.glOrtho(0.0, (double)class282.g(), (double)class282.h(), 0.0, 1000.0, 3000.0);
        GL11.glMatrixMode(5888);
        GL11.glLoadIdentity();
        GL11.glPushMatrix();
        GL11.glTranslatef(0.0f, 0.0f, -2000.0f);
    }

    public static void c() {
        GL11.glPopMatrix();
        GL11.glMatrixMode(5889);
        GL11.glLoadIdentity();
        GL11.glLoadMatrix((FloatBuffer)field_10);
        GL11.glMatrixMode(5888);
        GL11.glLoadIdentity();
        GL11.glPopMatrix();
    }

    public static void a(double d3, double d4, double d5, double d6, double d7, double d8, Color color) {
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2881);
        GL11.glPushMatrix();
        GL11.glColor4d((double)((double)color.getRed() / 255.0), (double)((double)color.getGreen() / 255.0), (double)((double)color.getBlue() / 255.0), (double)((double)color.getAlpha() / 255.0));
        GL11.glBegin(6);
        GL11.glVertex2d((double)d5, (double)d6);
        GL11.glVertex2d((double)d3, (double)d4);
        GL11.glVertex2d((double)d7, (double)d8);
        GL11.glEnd();
        GL11.glPopMatrix();
        GL11.glDisable(2881);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
    }

    static {
        field_0.a(8, 7, 2);
        field_1.a(40, 7, 2);
        field_2 = new Class825();
        field_3 = new Class856();
        field_4 = new Class831();
        field_5 = new Class798();
        field_6 = new Class788();
        field_10 = BufferUtils.createFloatBuffer(16);
    }
}

