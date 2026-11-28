/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.Random;
import manthe.Class193;
import manthe.Class35;
import manthe.Class938;

public class Class1418 {
    public static int a(Color color) {
        return Class1418.a(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
    }

    public static int a(int n) {
        return Class1418.a(n, n, n, 255);
    }

    public static int a(int n, int n6) {
        return Class1418.a(n, n, n, n6);
    }

    public static int a(int n, int n6, int n10) {
        return Class1418.a(n, n6, n10, 255);
    }

    public static int a(int n, int n6, int n10, int n11) {
        int n12 = 0;
        n12 |= Class193.b(n11, 0, 255) << 24;
        n12 |= Class193.b(n, 0, 255) << 16;
        n12 |= Class193.b(n6, 0, 255) << 8;
        return n12 |= Class193.b(n10, 0, 255);
    }

    public static int c(Color color) {
        double d3 = (double)(color.getRed() * color.getRed()) * 0.241;
        double d4 = (double)(color.getGreen() * color.getGreen()) * 0.691;
        double d5 = (double)(color.getBlue() * color.getBlue()) * 0.068;
        double d6 = Math.sqrt(d3 + d4 + d5);
        return (int)d6;
    }

    public static Color a(Color color, int n) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), n);
    }

    public static Color a(Color color, double d3) {
        double d4 = Math.max(0.0, Math.min(255.0, (double)color.getRed() + d3));
        double d5 = Math.max(0.0, Math.min(255.0, (double)color.getGreen() + d3));
        double d6 = Math.max(0.0, Math.min(255.0, (double)color.getBlue() + d3));
        return new Color((int)d4, (int)d5, (int)d6, color.getAlpha());
    }

    public static Color a(Color color, int n, int n6) {
        return Class1418.a(color, n, n6, false);
    }

    public static Color a(Color color, int n, int n6, boolean bl) {
        double d3;
        int n10 = Class1418.c(color);
        double d4 = d3 = !bl && Class938.field_6.t().field_27.J() ? 0.0 : 130.0;
        if ((double)n10 > d3) {
            return new Color(n, n, n);
        }
        return new Color(n6, n6, n6);
    }

    public static boolean b(Color color) {
        double d3;
        int n = Class1418.c(color);
        return !((double)n > 130.0);
    }

    public static Color a() {
        return Class1418.a(Class938.field_6.t().field_27.K(), 45, 240);
    }

    private static float method_0(float f10, float f11, float f12) {
        if (f12 < 0.0f) {
            f12 += 1.0f;
        }
        if (f12 > 1.0f) {
            f12 -= 1.0f;
        }
        if (6.0f * f12 < 1.0f) {
            return f10 + (f11 - f10) * 6.0f * f12;
        }
        if (2.0f * f12 < 1.0f) {
            return f11;
        }
        if (3.0f * f12 < 2.0f) {
            return f10 + (f11 - f10) * 6.0f * (0.6666667f - f12);
        }
        return f10;
    }

    public static Color b(float f10, float f11, float f12) {
        float f13;
        float f14;
        float f15;
        if (f11 == 0.0f) {
            f14 = f15 = f12;
            f13 = f15;
        } else {
            float f16 = (double)f12 < 0.5 ? f12 * (1.0f + f11) : f12 + f11 - f12 * f11;
            float f17 = 2.0f * f12 - f16;
            f13 = Class1418.method_0(f17, f16, f10 + 0.33333334f);
            f14 = Class1418.method_0(f17, f16, f10);
            f15 = Class1418.method_0(f17, f16, f10 - 0.33333334f);
        }
        return new Color(Math.round(f13 * 255.0f), Math.round(f14 * 255.0f), Math.round(f15 * 255.0f));
    }

    public static int a(int n, int n6, boolean bl, double d3) {
        int n10;
        int n11 = bl ? n : n6;
        int n12 = n10 = bl ? n6 : n;
        if (Class35.a(n11, n10) >= d3) {
            return n;
        }
        float[] fArray = new float[3];
        Class35.a(bl ? n11 : n10, fArray);
        float f10 = fArray[2];
        float f11 = 1.0f;
        for (int i = 0; i < 15 && (double)(f11 - f10) > 1.0E-5; ++i) {
            float f12;
            fArray[2] = f12 = (f10 + f11) / 2.0f;
            if (bl) {
                n11 = Class35.a(fArray);
            } else {
                n10 = Class35.a(fArray);
            }
            if (Class35.a(n11, n10) > d3) {
                f11 = f12;
                continue;
            }
            f10 = f12;
        }
        return bl ? n11 : n10;
    }

    public static int b(int n, int n6, boolean bl, double d3) {
        int n10;
        int n11 = bl ? n : n6;
        int n12 = n10 = bl ? n6 : n;
        if (Class35.a(n11, n10) >= d3) {
            return n;
        }
        double[] dArray = new double[3];
        Class35.a(bl ? n11 : n10, dArray);
        double d4 = 0.0;
        double d5 = dArray[0];
        double d6 = dArray[1];
        double d7 = dArray[2];
        for (int i = 0; i < 15 && d5 - d4 > 1.0E-5; ++i) {
            double d8 = (d4 + d5) / 2.0;
            if (bl) {
                n11 = Class35.b(d8, d6, d7);
            } else {
                n10 = Class35.b(d8, d6, d7);
            }
            if (Class35.a(n11, n10) > d3) {
                d4 = d8;
                continue;
            }
            d5 = d8;
        }
        return Class35.b(d4, d6, d7);
    }

    public static Color a(float f10, float f11, float f12) {
        Color color = Color.getHSBColor(f10, f11, f12);
        Color color2 = new Color(Class1418.a(color.getRGB(), new Color(45, 45, 45).getRGB(), false, 4.0));
        return color2;
    }

    public static Color b() {
        return Class1418.a(Class193.a(new Random(), 0.0f, 1.0f), 0.9f, 0.9f);
    }
}

