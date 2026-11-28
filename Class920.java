/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class490;

public class Class920 {
    public double field_0;
    public double field_1;
    public double field_2;
    private static String[] field_3;

    public Class920() {
        this.field_0 = 0.0;
        this.field_1 = 0.0;
        this.field_2 = 0.0;
    }

    public Class920(Class490 class490) {
        this.field_0 = class490.g();
        this.field_1 = class490.h();
        this.field_2 = class490.f();
    }

    public Class920(double d3, double d4, double d5) {
        this.field_0 = d3;
        this.field_1 = d4;
        this.field_2 = d5;
    }

    public double a() {
        return this.field_0;
    }

    public void b(double d3) {
        this.field_0 = d3;
    }

    public double b() {
        return this.field_1;
    }

    public void a(double d3) {
        this.field_1 = d3;
    }

    public double d() {
        return this.field_2;
    }

    public void c(double d3) {
        this.field_2 = d3;
    }

    public void a(float f10) {
        float f11 = (float)Math.cos(f10);
        float f12 = (float)Math.sin(f10);
        double d3 = this.field_0;
        double d4 = this.field_1 * (double)f11 + this.field_2 * (double)f12;
        double d5 = this.field_2 * (double)f11 - this.field_1 * (double)f12;
        this.field_0 = d3;
        this.field_1 = d4;
        this.field_2 = d5;
    }

    public void b(float f10) {
        float f11 = (float)Math.cos(f10);
        float f12 = (float)Math.sin(f10);
        double d3 = this.field_0 * (double)f11 + this.field_2 * (double)f12;
        double d4 = this.field_1;
        double d5 = this.field_2 * (double)f11 - this.field_0 * (double)f12;
        this.field_0 = d3;
        this.field_1 = d4;
        this.field_2 = d5;
    }

    public static void b(String[] stringArray) {
        field_3 = stringArray;
    }

    public static String[] c() {
        return field_3;
    }

    static {
        if (Class920.c() != null) {
            Class920.b(new String[2]);
        }
    }
}

