/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1419;
import manthe.Class205;
import manthe.Class404;
import manthe.Class433;

class Class850 {
    private final boolean field_0;
    private final Color field_1;
    private final Class404 field_2;
    private double field_3;
    private double field_4;
    private double field_5;
    private double field_6;
    final Class1419 field_7;

    Class850(Class1419 class1419, double d3, double d4, double d5, Class433 class433, Class404 class404, Color color) {
        this.field_7 = class1419;
        this.field_3 = -100.0;
        this.field_4 = -100.0;
        this.field_5 = -100.0;
        this.field_6 = -100.0;
        this.field_2 = class404;
        this.field_1 = color;
        double[] dArray = Class205.a(130.0 + class433.f(), d4 + class433.l(), d5 + class433.j());
        double[] dArray2 = Class205.a(130.0 + class433.h(), d4 + class433.l(), d5 + class433.j());
        double[] dArray3 = Class205.a(130.0 + class433.h(), d4 + class433.l(), d5 + class433.i());
        double[] dArray4 = Class205.a(130.0 + class433.f(), d4 + class433.l(), d5 + class433.i());
        double[] dArray5 = Class205.a(130.0 + class433.f(), d4 + class433.g(), d5 + class433.j());
        double[] dArray6 = Class205.a(130.0 + class433.h(), d4 + class433.g(), d5 + class433.j());
        double[] dArray7 = Class205.a(130.0 + class433.h(), d4 + class433.g(), d5 + class433.i());
        double[] dArray8 = Class205.a(130.0 + class433.f(), d4 + class433.g(), d5 + class433.i());
        boolean bl = this.field_0 = dArray != null && dArray[2] >= 0.0 && dArray[2] < 1.0 && dArray2[2] >= 0.0 && dArray2[2] < 1.0 && dArray3[2] >= 0.0 && dArray3[2] < 1.0 && dArray4[2] >= 0.0 && dArray4[2] < 1.0 && dArray5[2] >= 0.0 && dArray5[2] < 1.0 && dArray6[2] >= 0.0 && dArray6[2] < 1.0 && dArray7[2] >= 0.0 && dArray7[2] < 1.0 && dArray8[2] >= 0.0 && dArray8[2] < 1.0;
        if (!this.field_0) {
            return;
        }
        double d6 = dArray[0];
        double d7 = dArray[1];
        double d8 = dArray8[0];
        double d10 = dArray8[1];
        double[] dArray9 = new double[]{dArray[0], dArray2[0], dArray3[0], dArray4[0], dArray5[0], dArray6[0], dArray7[0], dArray8[0]};
        double[] dArray10 = new double[]{dArray[1], dArray2[1], dArray3[1], dArray4[1], dArray5[1], dArray6[1], dArray7[1], dArray8[1]};
        for (double d11 : dArray9) {
            if (!(d11 < d6)) continue;
            d6 = d11;
        }
        for (double d11 : dArray9) {
            if (!(d11 > d8)) continue;
            d8 = d11;
        }
        for (double d11 : dArray10) {
            if (!(d11 < d7)) continue;
            d7 = d11;
        }
        double[] dArray11 = dArray10;
        int n = dArray11.length;
        int n6 = 0;
        while (true) {
            double d11;
            if (n6 >= n) {
                this.field_3 = d6;
                this.field_4 = d7;
                this.field_5 = d8;
                this.field_6 = d10;
                return;
            }
            d11 = dArray11[n6];
            if (d11 > d10) {
                d10 = d11;
            }
            ++n6;
        }
    }

    static boolean method_0(Class850 class850) {
        return class850.field_0;
    }

    static double method_1(Class850 class850) {
        return class850.field_3;
    }

    static double method_2(Class850 class850) {
        return class850.field_5;
    }

    static double method_3(Class850 class850) {
        return class850.field_6;
    }

    static double method_4(Class850 class850) {
        return class850.field_4;
    }

    static Class404 method_5(Class850 class850) {
        return class850.field_2;
    }

    static Color method_6(Class850 class850) {
        return class850.field_1;
    }
}

