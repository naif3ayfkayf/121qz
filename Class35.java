/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;

class Class35 {
    private final static double field_0 = 95.047;
    private final static double field_1 = 100.0;
    private final static double field_2 = 108.883;
    private final static double field_3 = 0.008856;
    private final static double field_4 = 903.3;
    private final static int field_5 = 10;
    private final static int field_6 = 1;
    private final static ThreadLocal<double[]> field_7 = new ThreadLocal();

    private Class35() {
    }

    public static int c(int n, int n6) {
        int n10 = 255;
        int n11 = 255;
        int n12 = Class35.method_0(n11, n10);
        Color color = new Color(n);
        Color color2 = new Color(n6);
        int n13 = Class35.method_1(color.getRed(), n11, color2.getRed(), n10, n12);
        int n14 = Class35.method_1(color.getGreen(), n11, color2.getGreen(), n10, n12);
        int n15 = Class35.method_1(color.getBlue(), n11, color2.getBlue(), n10, n12);
        return new Color(n13, n14, n15).getRGB();
    }

    private static int method_0(int n, int n6) {
        return 255 - (255 - n6) * (255 - n) / 255;
    }

    private static int method_1(int n, int n6, int n10, int n11, int n12) {
        if (n12 == 0) {
            return 0;
        }
        return (255 * n * n6 + n10 * n11 * (255 - n6)) / (n12 * 255);
    }

    public static void a(int n, float[] fArray) {
        Color color = new Color(n);
        Class35.a(color.getRed(), color.getGreen(), color.getBlue(), fArray);
    }

    public static void a(int n, int n6, int n10, float[] fArray) {
        float f10;
        float f11;
        float f12 = (float)n / 255.0f;
        float f13 = (float)n6 / 255.0f;
        float f14 = (float)n10 / 255.0f;
        float f15 = Math.max(f12, Math.max(f13, f14));
        float f16 = Math.min(f12, Math.min(f13, f14));
        float f17 = f15 - f16;
        float f18 = (f15 + f16) / 2.0f;
        if (f15 == f16) {
            f11 = 0.0f;
            f10 = 0.0f;
        } else {
            f10 = f15 == f12 ? (f13 - f14) / f17 % 6.0f : (f15 == f13 ? (f14 - f12) / f17 + 2.0f : (f12 - f13) / f17 + 4.0f);
            f11 = f17 / (1.0f - Math.abs(2.0f * f18 - 1.0f));
        }
        f10 = f10 * 60.0f % 360.0f;
        if (f10 < 0.0f) {
            f10 += 360.0f;
        }
        fArray[0] = Class35.method_3(f10, 0.0f, 360.0f);
        fArray[1] = Class35.method_3(f11, 0.0f, 1.0f);
        fArray[2] = Class35.method_3(f18, 0.0f, 1.0f);
    }

    public static double a(int n) {
        double[] dArray = Class35.a();
        Class35.b(n, dArray);
        return dArray[1] / 100.0;
    }

    public static double a(int n, int n6) {
        n = Class35.c(n, n6);
        double d3 = Class35.a(n) + 0.05;
        double d4 = Class35.a(n6) + 0.05;
        return Math.max(130.0, d4) / Math.min(130.0, d4);
    }

    public static void a(int n, double[] dArray) {
        Color color = new Color(n);
        Class35.a(color.getRed(), color.getGreen(), color.getBlue(), dArray);
    }

    public static void a(int n, int n6, int n10, double[] dArray) {
        Class35.b(n, n6, n10, dArray);
        Class35.a(dArray[0], dArray[1], dArray[2], dArray);
    }

    public static void b(int n, double[] dArray) {
        Color color = new Color(n);
        Class35.b(color.getRed(), color.getGreen(), color.getBlue(), dArray);
    }

    public static void b(int n, int n6, int n10, double[] dArray) {
        if (dArray.length != 3) {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d3 = (double)n / 255.0;
        d3 = d3 < 0.04045 ? d3 / 12.92 : Math.pow((d3 + 0.055) / 1.055, 2.4);
        double d4 = (double)n6 / 255.0;
        d4 = d4 < 0.04045 ? d4 / 12.92 : Math.pow((d4 + 0.055) / 1.055, 2.4);
        double d5 = (double)n10 / 255.0;
        d5 = d5 < 0.04045 ? d5 / 12.92 : Math.pow((d5 + 0.055) / 1.055, 2.4);
        dArray[0] = 100.0 * (d3 * 0.4124 + d4 * 0.3576 + d5 * 0.1805);
        dArray[1] = 100.0 * (d3 * 0.2126 + d4 * 0.7152 + d5 * 0.0722);
        dArray[2] = 100.0 * (d3 * 0.0193 + d4 * 0.1192 + d5 * 0.9505);
    }

    public static void a(double d3, double d4, double d5, double[] dArray) {
        if (dArray.length != 3) {
            throw new IllegalArgumentException("outLab must have a length of 3.");
        }
        d3 = Class35.method_4(d3 / 95.047);
        d4 = Class35.method_4(d4 / 100.0);
        d5 = Class35.method_4(d5 / 108.883);
        dArray[0] = Math.max(0.0, 116.0 * d4 - 16.0);
        dArray[1] = 500.0 * (d3 - d4);
        dArray[2] = 200.0 * (d4 - d5);
    }

    public static void b(double d3, double d4, double d5, double[] dArray) {
        double d6 = (d3 + 16.0) / 116.0;
        double d7 = d4 / 500.0 + d6;
        double d8 = d6 - d5 / 200.0;
        double d10 = Math.pow(d7, 3.0);
        double d11 = d10 > 0.008856 ? d10 : (116.0 * d7 - 16.0) / 903.3;
        double d12 = d3 > 7.9996247999999985 ? Math.pow(d6, 3.0) : d3 / 903.3;
        d10 = Math.pow(d8, 3.0);
        double d13 = d10 > 0.008856 ? d10 : (116.0 * d8 - 16.0) / 903.3;
        dArray[0] = d11 * 95.047;
        dArray[1] = d12 * 100.0;
        dArray[2] = d13 * 108.883;
    }

    public static int a(double d3, double d4, double d5) {
        double d6 = (d3 * 3.2406 + d4 * -1.5372 + d5 * -0.4986) / 100.0;
        double d7 = (d3 * -0.9689 + d4 * 1.8758 + d5 * 0.0415) / 100.0;
        double d8 = (d3 * 0.0557 + d4 * -0.204 + d5 * 1.057) / 100.0;
        d6 = d6 > 0.0031308 ? 1.055 * Math.pow(d6, 0.4166666666666667) - 0.055 : 12.92 * d6;
        d7 = d7 > 0.0031308 ? 1.055 * Math.pow(d7, 0.4166666666666667) - 0.055 : 12.92 * d7;
        d8 = d8 > 0.0031308 ? 1.055 * Math.pow(d8, 0.4166666666666667) - 0.055 : 12.92 * d8;
        return new Color(Class35.method_2((int)Math.round(d6 * 255.0), 0, 255), Class35.method_2((int)Math.round(d7 * 255.0), 0, 255), Class35.method_2((int)Math.round(d8 * 255.0), 0, 255)).getRGB();
    }

    public static int b(double d3, double d4, double d5) {
        double[] dArray = Class35.a();
        Class35.b(d3, d4, d5, dArray);
        return Class35.a(dArray[0], dArray[1], dArray[2]);
    }

    private static int method_2(int n, int n6, int n10) {
        return n < n6 ? n6 : (n > n10 ? n10 : n);
    }

    private static float method_3(float f10, float f11, float f12) {
        return f10 < f11 ? f11 : (f10 > f12 ? f12 : f10);
    }

    private static double method_4(double d3) {
        return d3 > 0.008856 ? Math.pow(d3, 0.3333333333333333) : (903.3 * d3 + 16.0) / 116.0;
    }

    public static double[] a() {
        double[] dArray = field_7.get();
        if (dArray == null) {
            dArray = new double[3];
            field_7.set(dArray);
        }
        return dArray;
    }

    public static int a(float[] fArray) {
        float f10 = fArray[0];
        float f11 = fArray[1];
        float f12 = fArray[2];
        float f13 = (1.0f - Math.abs(2.0f * f12 - 1.0f)) * f11;
        float f14 = f12 - 0.5f * f13;
        float f15 = f13 * (1.0f - Math.abs(f10 / 60.0f % 2.0f - 1.0f));
        int n = (int)f10 / 60;
        int n6 = 0;
        int n10 = 0;
        int n11 = 0;
        switch (n) {
            case 0: {
                n6 = Math.round(255.0f * (f13 + f14));
                n10 = Math.round(255.0f * (f15 + f14));
                n11 = Math.round(255.0f * f14);
                break;
            }
            case 1: {
                n6 = Math.round(255.0f * (f15 + f14));
                n10 = Math.round(255.0f * (f13 + f14));
                n11 = Math.round(255.0f * f14);
                break;
            }
            case 2: {
                n6 = Math.round(255.0f * f14);
                n10 = Math.round(255.0f * (f13 + f14));
                n11 = Math.round(255.0f * (f15 + f14));
                break;
            }
            case 3: {
                n6 = Math.round(255.0f * f14);
                n10 = Math.round(255.0f * (f15 + f14));
                n11 = Math.round(255.0f * (f13 + f14));
                break;
            }
            case 4: {
                n6 = Math.round(255.0f * (f15 + f14));
                n10 = Math.round(255.0f * f14);
                n11 = Math.round(255.0f * (f13 + f14));
                break;
            }
            case 5: 
            case 6: {
                n6 = Math.round(255.0f * (f13 + f14));
                n10 = Math.round(255.0f * f14);
                n11 = Math.round(255.0f * (f15 + f14));
                break;
            }
        }
        n6 = Class35.method_2(n6, 0, 255);
        n10 = Class35.method_2(n10, 0, 255);
        n11 = Class35.method_2(n11, 0, 255);
        return new Color(n6, n10, n11).getRGB();
    }
}

