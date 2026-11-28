/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;
import manthe.Class508;

public class Class193 {
    private final static int[] field_0;
    private final static float[] field_1;

    public static final float f(float f10) {
        return field_1[(int)(f10 * 10430.378f) & 0xFFFF];
    }

    public static final float d(float f10) {
        return field_1[(int)(f10 * 10430.378f + 16384.0f) & 0xFFFF];
    }

    public static final float g(float f10) {
        return (float)Math.sqrt(f10);
    }

    public static final float e(double d3) {
        return (float)Math.sqrt(d3);
    }

    public static int b(float f10) {
        int n = (int)f10;
        return f10 < (float)n ? n - 1 : n;
    }

    public static int b(double d3) {
        return (int)(d3 + 1024.0) - 1024;
    }

    public static int c(double d3) {
        int n = (int)d3;
        return d3 < (double)n ? n - 1 : n;
    }

    public static long g(double d3) {
        long l = (long)d3;
        return d3 < (double)l ? l - 1L : l;
    }

    public static int f(double d3) {
        return (int)(d3 >= 0.0 ? d3 : -d3 + 1.0);
    }

    public static float c(float f10) {
        return f10 >= 0.0f ? f10 : -f10;
    }

    public static int b(int n) {
        return n >= 0 ? n : -n;
    }

    public static int e(float f10) {
        int n = (int)f10;
        return f10 > (float)n ? n + 1 : n;
    }

    public static int d(double d3) {
        int n = (int)d3;
        return d3 > (double)n ? n + 1 : n;
    }

    public static int b(int n, int n6, int n10) {
        return n < n6 ? n6 : (n > n10 ? n10 : n);
    }

    public static float a(float f10, float f11, float f12) {
        return f10 < f11 ? f11 : (f10 > f12 ? f12 : f10);
    }

    public static double a(double d3, double d4, double d5) {
        return d3 < d4 ? d4 : (d3 > d5 ? d5 : d3);
    }

    public static double b(double d3, double d4, double d5) {
        return d5 < 0.0 ? d3 : (d5 > 1.0 ? d4 : d3 + (d4 - d3) * d5);
    }

    public static double c(double d3, double d4) {
        if (d3 < 0.0) {
            d3 = -d3;
        }
        if (d4 < 0.0) {
            d4 = -d4;
        }
        return d3 > d4 ? d3 : d4;
    }

    public static int b(int n, int n6) {
        return n < 0 ? -((-n - 1) / n6) - 1 : n / n6;
    }

    public static boolean a(String string) {
        return string == null || string.length() == 0;
    }

    public static int b(Random random, int n, int n6) {
        return n >= n6 ? n : random.nextInt(n6 - n + 1) + n;
    }

    public static float a(Random random, float f10, float f11) {
        return f10 >= f11 ? f10 : random.nextFloat() * (f11 - f10) + f10;
    }

    public static double b(Random random, double d3, double d4) {
        return d3 >= d4 ? d3 : random.nextDouble() * (d4 - d3) + d3;
    }

    public static double a(long[] lArray) {
        long l = 0L;
        long[] lArray2 = lArray;
        int n = lArray.length;
        int n6 = 0;
        while (n6 < n) {
            long l6 = lArray2[n6];
            l += l6;
            ++n6;
        }
        return (double)l / (double)lArray.length;
    }

    public static float a(float f10) {
        if ((f10 %= 360.0f) >= 180.0f) {
            f10 -= 360.0f;
        }
        if (f10 < -180.0f) {
            f10 += 360.0f;
        }
        return f10;
    }

    public static double a(double d3) {
        if ((d3 %= 360.0) >= 180.0) {
            d3 -= 360.0;
        }
        if (d3 < -180.0) {
            d3 += 360.0;
        }
        return d3;
    }

    public static int a(String string, int n) {
        int n6 = n;
        try {
            n6 = Integer.parseInt(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return n6;
    }

    public static int a(String string, int n, int n6) {
        int n10 = n;
        try {
            n10 = Integer.parseInt(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (n10 < n6) {
            n10 = n6;
        }
        return n10;
    }

    public static double a(String string, double d3) {
        double d4 = d3;
        try {
            d4 = Double.parseDouble(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return d4;
    }

    public static double a(String string, double d3, double d4) {
        double d5 = d3;
        try {
            d5 = Double.parseDouble(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (d5 < d4) {
            d5 = d4;
        }
        return d5;
    }

    public static int a(int n) {
        int n6 = n - 1;
        n6 |= n6 >> 1;
        n6 |= n6 >> 2;
        n6 |= n6 >> 4;
        n6 |= n6 >> 8;
        n6 |= n6 >> 16;
        return n6 + 1;
    }

    private static boolean method_0(int n) {
        return n != 0 && (n & n - 1) == 0;
    }

    private static int method_1(int n) {
        n = Class193.method_0(n) ? n : Class193.a(n);
        return field_0[(int)((long)n * 125613361L >> 27) & 0x1F];
    }

    public static int d(int n) {
        return Class193.method_1(n) - (Class193.method_0(n) ? 0 : 1);
    }

    public static int a(int n, int n6) {
        int n10;
        if (n6 == 0) {
            return 0;
        }
        if (n < 0) {
            n6 *= -1;
        }
        return (n10 = n % n6) == 0 ? n : n + n6 - n10;
    }

    public static double d(double d3, double d4) {
        double d5 = d3;
        d5 = d5 > 0.0 ? (d5 += Math.abs(d4)) : (d5 -= Math.abs(d4));
        return d5;
    }

    public static int c(int n, int n6) {
        int n10 = n;
        n10 = n10 > 0 ? (n10 += Math.abs(n6)) : (n10 -= Math.abs(n6));
        return n10;
    }

    public static double b(double d3, double d4) {
        double d5 = d3;
        if (d5 > 0.0) {
            if (d5 < d4) {
                d5 += d4;
            }
        } else if (d5 > -d4) {
            d5 -= d4;
        }
        return d5;
    }

    public static long a(Class508 class508) {
        return Class193.a(class508.h(), class508.f(), class508.g());
    }

    public static long a(int n, int n6, int n10) {
        long l = (long)(n * 3129871) ^ (long)n10 * 116129781L ^ (long)n6;
        l = l * l * 42317861L + l * 11L;
        return l;
    }

    public static int a(Random random, int n, int n6) {
        return random.nextInt(n6 - n) + n;
    }

    public static double a(Random random, double d3, double d4) {
        return d3 + (d4 - d3) * random.nextDouble();
    }

    public static double a(double d3, double d4) {
        double d5 = 1.0 / d4;
        return (double)Math.round(d3 * d5) / d5;
    }

    public static double a(double d3, int n) {
        if (n < 0) {
            return d3;
        }
        BigDecimal bigDecimal = new BigDecimal(d3);
        bigDecimal = bigDecimal.setScale(n, RoundingMode.HALF_UP);
        return bigDecimal.doubleValue();
    }

    static {
        field_1 = new float[65536];
        int n = 0;
        while (true) {
            if (n >= 65536) {
                field_0 = new int[]{0, 1, 28, 2, 29, 14, 24, 3, 30, 22, 20, 15, 25, 17, 4, 8, 31, 27, 13, 23, 21, 19, 16, 7, 26, 12, 18, 6, 11, 5, 10, 9};
                return;
            }
            Class193.field_1[n] = (float)Math.sin((double)n * Math.PI * 2.0 / 65536.0);
            ++n;
        }
    }
}

