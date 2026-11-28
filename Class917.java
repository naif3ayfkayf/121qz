/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.Arrays;
import java.util.HashSet;
import manthe.Class1516;
import manthe.Class282;
import manthe.Class336;
import manthe.Class382;
import manthe.Class86;
import manthe.Class945;
import manthe.Class970;
import manthe.Class997;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public final class Class917 {
    private static IntBuffer field_0;
    private static FloatBuffer field_1;
    private static FloatBuffer field_2;
    private final static float[] field_3;
    private final static Color[] field_4;
    private final static Color[] field_5;

    private Class917() {
    }

    public static void a(Color color) {
        GL11.glColor4f((float)((float)color.getRed() / 255.0f), (float)((float)color.getGreen() / 255.0f), (float)((float)color.getBlue() / 255.0f), (float)((float)color.getAlpha() / 255.0f));
    }

    public static boolean a(double d3, double d4, double d5, double d6) {
        boolean bl = GL11.glIsEnabled(3089);
        if (!bl) {
            GL11.glEnable(3089);
        }
        Class282 class282 = Class336.p();
        int n = Class336.H();
        int n6 = class282.f();
        if (Class1516.field_2.field_9.u().booleanValue()) {
            n6 = 2;
        }
        int n10 = (int)(d5 * (double)n6);
        int n11 = (int)(d6 * (double)n6);
        double d7 = d3 * (double)n6;
        int n12 = (int)d7;
        double d8 = d4 * (double)n6;
        int n13 = (int)((double)n - d8 - (double)n11);
        GL11.glScissor((int)n12, (int)n13, (int)n10, (int)n11);
        return bl;
    }

    public static void a(Color color, double d3, double d4, double d5, double d6, double d7, double d8, double d10, double d11) {
        Class917.a(color);
        GL11.glBegin(7);
        GL11.glVertex2d((double)d3, (double)d4);
        GL11.glVertex2d((double)d5, (double)d6);
        GL11.glVertex2d((double)d7, (double)d8);
        GL11.glVertex2d((double)d10, (double)d11);
        GL11.glEnd();
        GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
    }

    public static void a(Color color, Color color2, double d3, double d4, double d5, double d6, double d7, double d8, double d10, double d11) {
        GL11.glDisable(3553);
        GL11.glEnable(3042);
        GL11.glDisable(3008);
        GL11.glBlendFunc(770, 771);
        GL11.glShadeModel(7425);
        Class917.a(color2);
        GL11.glBegin(7);
        GL11.glVertex2d((double)d3, (double)d4);
        GL11.glVertex2d((double)d5, (double)d6);
        Class917.a(color);
        GL11.glVertex2d((double)d7, (double)d8);
        GL11.glVertex2d((double)d10, (double)d11);
        GL11.glEnd();
        GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
        GL11.glShadeModel(7424);
        GL11.glDisable(3042);
        GL11.glEnable(3008);
        GL11.glEnable(3553);
    }

    public static void a(Color color, Class945 class945) {
        Class917.a(color, class945.t(), class945.k() + class945.b(), class945.t() + class945.q(), class945.k() + class945.b(), class945.t() + class945.q(), class945.k(), class945.t(), class945.k());
    }

    public static void a(Color color, double d3, double d4, Class945 class945, Integer ... integerArray) {
        HashSet<Integer> hashSet = new HashSet<Integer>(Arrays.asList(integerArray));
        double d5 = class945.q();
        double d6 = class945.b();
        double d7 = class945.t();
        double d8 = class945.k();
        class945.c(d5 - d4 * 2.0);
        class945.b(d6 - d4 * 2.0);
        class945.a(d7 + d4);
        class945.d(d8 + d4);
        boolean bl = hashSet.contains(4);
        if (bl || hashSet.contains(0)) {
            Class917.a(color, class945.t(), class945.k() + class945.b(), class945.t() + d3, class945.k() + class945.b(), class945.t() + d3, class945.k(), class945.t(), class945.k());
        }
        if (bl || hashSet.contains(3)) {
            Class917.a(color, class945.t() + d3, class945.k() + class945.b(), class945.t() + class945.q() - d3, class945.k() + class945.b(), class945.t() + class945.q() - d3, class945.k() + class945.b() - d3, class945.t() + d3, class945.k() + class945.b() - d3);
        }
        if (bl || hashSet.contains(2)) {
            Class917.a(color, class945.t() + class945.q() - d3, class945.k() + class945.b(), class945.t() + class945.q(), class945.k() + class945.b(), class945.t() + class945.q(), class945.k(), class945.t() + class945.q() - d3, class945.k());
        }
        if (bl || hashSet.contains(1)) {
            Class917.a(color, class945.t() + d3, class945.k() + d3, class945.t() + class945.q() - d3, class945.k() + d3, class945.t() + class945.q() - d3, class945.k(), class945.t() + d3, class945.k());
        }
        class945.b(d6);
        class945.c(d5);
        class945.a(d7);
        class945.d(d8);
    }

    public static void a(Color color, double d3, Class945 class945, Integer ... integerArray) {
        HashSet<Integer> hashSet = new HashSet<Integer>(Arrays.asList(integerArray));
        boolean bl = hashSet.contains(4);
        if (bl || hashSet.contains(0)) {
            Class917.a(color, class945.t(), class945.k() + class945.b(), class945.t() + d3, class945.k() + class945.b(), class945.t() + d3, class945.k(), class945.t(), class945.k());
        }
        if (bl || hashSet.contains(3)) {
            Class917.a(color, class945.t() + d3, class945.k() + class945.b(), class945.t() + class945.q() - d3, class945.k() + class945.b(), class945.t() + class945.q() - d3, class945.k() + class945.b() - d3, class945.t() + d3, class945.k() + class945.b() - d3);
        }
        if (bl || hashSet.contains(2)) {
            Class917.a(color, class945.t() + class945.q() - d3, class945.k() + class945.b(), class945.t() + class945.q(), class945.k() + class945.b(), class945.t() + class945.q(), class945.k(), class945.t() + class945.q() - d3, class945.k());
        }
        if (bl || hashSet.contains(1)) {
            Class917.a(color, class945.t() + d3, class945.k() + d3, class945.t() + class945.q() - d3, class945.k() + d3, class945.t() + class945.q() - d3, class945.k(), class945.t() + d3, class945.k());
        }
    }

    public static Class86 b() {
        int n;
        int n6 = Class336.s().x();
        if (n6 == 0) {
            n6 = 1000;
        }
        for (n = 0; n < n6 && Class336.F() / (n + 1) >= 320 && Class336.H() / (n + 1) >= 240; ++n) {
        }
        if (n == 0) {
            n = 2;
        }
        return new Class86(Mouse.getX() / n, Class336.H() / n - Mouse.getY() / n - 1);
    }

    public static void a(double d3, double d4, double d5, double d6, Color color, int n) {
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glPushMatrix();
        GL11.glColor4d((double)(color.getRed() / 255), (double)(color.getGreen() / 255), (double)(color.getBlue() / 255), (double)(n / 255));
        GL11.glBegin(9);
        GL11.glVertex2d((double)d3, (double)d4);
        GL11.glVertex2d((double)(d3 + d5 / 2.0), (double)(d4 + d6));
        GL11.glVertex2d((double)(d3 + d5), (double)d4);
        GL11.glEnd();
        GL11.glPopMatrix();
        GL11.glDisable(2848);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
    }

    public static void a(double d3, double d4, double d5, double d6, double d7, Color color, Color color2) {
        Class970.a(d3, d4, d5 - d3, d6 - d4, d7, color, color2);
    }

    public static void b(double d3, double d4, double d5, double d6, double d7, double d8, double d10, double d11) {
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glPushMatrix();
        GL11.glColor4d((double)d7, (double)d8, (double)d10, (double)d11);
        GL11.glBegin(7);
        GL11.glVertex2d((double)d5, (double)d4);
        GL11.glVertex2d((double)d3, (double)d4);
        GL11.glVertex2d((double)d3, (double)d6);
        GL11.glVertex2d((double)d5, (double)d6);
        GL11.glEnd();
        GL11.glPopMatrix();
        GL11.glDisable(2848);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
    }

    public static void a(double d3, double d4, double d5, double d6, Color color) {
        boolean bl = GL11.glIsEnabled(3042);
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glPushMatrix();
        GL11.glColor4d((double)((float)color.getRed() / 255.0f), (double)((float)color.getGreen() / 255.0f), (double)((float)color.getBlue() / 255.0f), (double)((float)color.getAlpha() / 255.0f));
        GL11.glBegin(7);
        GL11.glVertex2d((double)d5, (double)d4);
        GL11.glVertex2d((double)d3, (double)d4);
        GL11.glVertex2d((double)d3, (double)d6);
        GL11.glVertex2d((double)d5, (double)d6);
        GL11.glEnd();
        GL11.glPopMatrix();
        GL11.glDisable(2848);
        GL11.glEnable(3553);
        if (!bl) {
            GL11.glDisable(3042);
        }
    }

    public static void e(double d3, double d4, double d5, double d6) {
    }

    public static void d(double d3, double d4, double d5, double d6) {
        Class382 class382 = Class382.f();
        class382.a(7);
        class382.a(d3, d6, 0.0, 1.0, 0.0);
        class382.a(d5, d6, 0.0, 0.0, 0.0);
        class382.a(d5, d4, 0.0, 0.0, 1.0);
        class382.a(d3, d4, 0.0, 1.0, 1.0);
        class382.j();
    }

    public static void a(int n, int n6, int n10, int n11, int n12, int n13) {
        float f10 = 0.00390625f;
        float f11 = 0.00390625f;
        GL11.glBegin(7);
        Class917.a((double)n, (double)(n6 + n13), 0.0, (double)((float)n10 * f10), (float)(n11 + n13) * f11);
        Class917.a((double)(n + n12), (double)(n6 + n13), 0.0, (double)((float)(n10 + n12) * f10), (float)(n11 + n13) * f11);
        Class917.a((double)(n + n12), (double)n6, 0.0, (double)((float)(n10 + n12) * f10), (float)(n11 + 0) * f11);
        Class917.a((double)n, (double)n6, 0.0, (double)((float)n10 * f10), (float)(n11 + 0) * f11);
        GL11.glEnd();
    }

    public static void a(double d3, double d4, double d5, double d6, double d7) {
        GL11.glTexCoord2d((double)d6, (double)d7);
        GL11.glVertex3d((double)d3, (double)d4, 5.0);
    }

    public static void c(double d3, double d4, double d5, double d6) {
    }

    public static void b(double d3, double d4, double d5, double d6) {
        GL11.glBegin(7);
        GL11.glTexCoord2f(1.0f, 0.0f);
        GL11.glVertex3d((double)d3, (double)d6, 0.0);
        GL11.glTexCoord2f(0.0f, 0.0f);
        GL11.glVertex3d((double)d5, (double)d6, 0.0);
        GL11.glTexCoord2f(0.0f, 1.0f);
        GL11.glVertex3d((double)d5, (double)d4, 0.0);
        GL11.glTexCoord2f(1.0f, 1.0f);
        GL11.glVertex3d((double)d3, (double)d4, 0.0);
        GL11.glEnd();
    }

    public static void a(int n) {
        float f10 = (float)(n >> 24 & 0xFF) / 255.0f;
        float f11 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f12 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f13 = (float)(n & 0xFF) / 255.0f;
        GL11.glColor4f((float)f11, (float)f12, (float)f13, (float)f10);
    }

    public static void a(int n, int n6, int n10, int n11) {
        float f10 = 0.003921569f * (float)n;
        float f11 = 0.003921569f * (float)n6;
        float f12 = 0.003921569f * (float)n10;
        float f13 = 0.003921569f * (float)n11;
        GL11.glColor4f((float)f10, (float)f11, (float)f12, (float)f13);
    }

    public static void a(float f10, float f11, float f12, float f13, float f14, int n) {
        float f15 = (f13 - f11) / 4.0f;
        float f16 = (f12 - f10) / 4.0f;
        Class917.a(f10 - f14, f11, f10, f11 + f15, n);
        Class917.a(f10 - f14, f11 - f14, f10 + f16, f11, n);
        Class917.a(f12, f11, f12 + f14, f11 + f15, n);
        Class917.a(f12 - f16, f11 - f14, f12 + f14, f11, n);
        Class917.a(f10 - f14, f13 - f15, f10, f13, n);
        Class917.a(f10 - f14, f13, f10 + f16, f13 + f14, n);
        Class917.a(f12, f13 - f15, f12 + f14, f13, n);
        Class917.a(f12 - f16, f13, f12 + f14, f13 + f14, n);
    }

    public static void a(float f10, float f11, float f12, float f13, int n) {
        Class917.a();
        Class917.a(n);
        Class917.a(f10, f11, f12, f13);
        Class917.c();
    }

    public static void a(double d3, double d4, double d5, double d6, int n) {
        Class917.a();
        Class917.a(n);
        Class917.a((float)d3, (float)d4, (float)d5, (float)d6);
        Class917.c();
    }

    public static void a(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        Class917.a();
        GL11.glColor4f((float)f14, (float)f15, (float)f16, (float)f17);
        Class917.a(f10, f11, f12, f13);
        Class917.c();
    }

    public static void a(float f10, float f11, float f12, float f13) {
        GL11.glBegin(7);
        GL11.glVertex2f((float)f10, (float)f13);
        GL11.glVertex2f((float)f12, (float)f13);
        GL11.glVertex2f((float)f12, (float)f11);
        GL11.glVertex2f((float)f10, (float)f11);
        GL11.glEnd();
    }

    public static void a() {
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
    }

    public static void c() {
        GL11.glDisable(2848);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
    }

    public static void a(double d3, double d4, double d5, double d6, double d7, double d8, double d10, double d11) {
        double d12;
        Class917.a();
        double d13 = d6 / 2.0;
        d3 += d13;
        d4 += d13;
        boolean bl = GL11.glIsEnabled(2884);
        if (bl) {
            GL11.glDisable(2884);
        }
        double d14 = Math.PI * 2;
        GL11.glColor4d((double)d7, (double)d8, (double)d10, (double)d11);
        GL11.glBegin(6);
        for (d12 = Math.PI; d12 <= d14; d12 += 0.001) {
            GL11.glVertex2d((double)(d3 + Math.sin(d12) * d13), (double)(d4 + Math.cos(d12) * d13));
        }
        GL11.glEnd();
        GL11.glBegin(6);
        for (d12 = 0.0; d12 <= d14 / 2.0; d12 += 0.001) {
            GL11.glVertex2d((double)(d3 + Math.sin(d12) * d13), (double)(d4 + Math.cos(d12) * d13));
        }
        GL11.glEnd();
        GL11.glColor4d((double)d7, (double)d8, (double)d10, 0.8);
        GL11.glBegin(2);
        for (d12 = Math.PI; d12 < d14 * 1.5; d12 += 0.1) {
            GL11.glVertex2d((double)(d3 + Math.sin(d12) * d13), (double)(d4 + Math.cos(d12) * d13));
        }
        GL11.glEnd();
        if (bl) {
            GL11.glEnable(2884);
        }
        Class917.c();
    }

    public static Color a(float f10) {
        return Class917.a(f10, false);
    }

    public static Color a(float f10, boolean bl) {
        return Class917.a(field_3, bl ? field_5 : field_4, f10);
    }

    public static Color a(float[] fArray, Color[] colorArray, float f10) {
        Color color = Color.RED;
        if (fArray != null && colorArray != null && fArray.length == colorArray.length) {
            int[] nArray = Class917.method_0(fArray, f10);
            float[] fArray2 = new float[]{fArray[nArray[0]], fArray[nArray[1]]};
            Color[] colorArray2 = new Color[]{colorArray[nArray[0]], colorArray[nArray[1]]};
            float f11 = fArray2[1] - fArray2[0];
            float f12 = f10 - fArray2[0];
            float f13 = f12 / f11;
            color = Class917.method_1(colorArray2[0], colorArray2[1], 1.0f - f13);
        }
        return color;
    }

    private static int[] method_0(float[] fArray, float f10) {
        int n;
        int[] nArray = new int[2];
        for (n = 0; n < fArray.length && fArray[n] <= f10; ++n) {
        }
        if (n >= fArray.length) {
            n = fArray.length - 1;
        }
        nArray[0] = n - 1;
        nArray[1] = n;
        return nArray;
    }

    private static Color method_1(Color color, Color color2, double d3) {
        Color color3;
        float f10 = 130.0f;
        float f11 = 1.0f - f10;
        float[] fArray = new float[3];
        float[] fArray2 = new float[3];
        color.getColorComponents(fArray);
        color2.getColorComponents(fArray2);
        float f12 = fArray[0] * f10 + fArray2[0] * f11;
        float f13 = fArray[1] * f10 + fArray2[1] * f11;
        float f14 = fArray[2] * f10 + fArray2[2] * f11;
        if (f12 < 0.0f) {
            f12 = 0.0f;
        } else if (f12 > 255.0f) {
            f12 = 255.0f;
        }
        if (f13 < 0.0f) {
            f13 = 0.0f;
        } else if (f13 > 255.0f) {
            f13 = 255.0f;
        }
        if (f14 < 0.0f) {
            f14 = 0.0f;
        } else if (f14 > 255.0f) {
            f14 = 255.0f;
        }
        try {
            color3 = new Color(f12, f13, f14);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return Color.RED;
        }
        return color3;
    }

    static {
        field_3 = new float[]{0.0f, 0.5f, 1.0f};
        field_4 = new Color[]{Color.RED, Color.YELLOW, Color.GREEN};
        field_5 = new Color[]{Color.RED, Color.YELLOW, Class997.field_0.field_0};
    }
}

