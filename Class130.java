/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1416;
import manthe.Class217;
import manthe.Class224;
import manthe.Class945;
import manthe.Class969;

public class Class130
implements Class224 {
    public final static int field_0 = 5000;
    private final int field_1;
    private final double field_2;
    private final double field_3;
    private final Class969 field_4;
    private int field_5;
    private boolean field_6 = true;
    private boolean field_7 = true;
    private Class1416 field_8;
    private static int field_9;

    public Class130(double d3, double d4, int n, int n6, Class969 class969) {
        this.field_3 = d3;
        this.field_2 = d4;
        this.field_1 = n;
        this.field_5 = n6;
        this.field_4 = class969;
    }

    public int i() {
        return this.field_5;
    }

    public void a(int n) {
        this.field_5 = n;
    }

    public int e() {
        if (this.field_1 == 5000) {
            double d3 = this.field_8.w().size();
            double d4 = this.i();
            return (int)Math.ceil(d3 / d4);
        }
        return this.field_1;
    }

    @Override
    public double c() {
        return this.field_2;
    }

    @Override
    public double a() {
        return this.field_3;
    }

    public Class969 f() {
        return this.field_4;
    }

    @Override
    public void a(Class1416 class1416) {
        this.field_8 = class1416;
    }

    public void h() {
        this.field_6 = false;
    }

    public void g() {
        this.field_7 = false;
    }

    @Override
    public void b() {
        if (this.e() * this.i() < this.field_8.w().size()) {
            throw new Class217("Not enough cells to render all children!");
        }
        Class945[][] class945Array = new Class945[this.i()][this.e()];
        Class945[][] class945Array2 = new Class945[this.e()][this.i()];
        int n = 0;
        int n6 = 0;
        for (Class945 class945 : this.field_8.w()) {
            int n10 = 0;
            if (n != 0 && (n10 = n % this.i()) == 0) {
                ++n6;
            }
            class945Array[n10][n6] = class945;
            class945Array2[n6][n10] = class945;
            ++n;
        }
        if (n > 0) {
            Class945[] class945Array3;
            Object object = new double[this.i()];
            for (int i = 0; i < class945Array.length; ++i) {
                Class945[] class945Array4;
                class945Array3 = class945Array4 = class945Array[i];
                int n11 = class945Array3.length;
                for (int j = 0; j < n11; ++j) {
                    Class945 class945 = class945Array3[j];
                    if (class945 == null || !(class945.q() > object[i])) continue;
                    object[i] = class945.q();
                }
            }
            double[] dArray = new double[this.e()];
            for (int i = 0; i < class945Array2.length; ++i) {
                for (Class945 class945 : class945Array3 = class945Array2[i]) {
                    if (class945 == null || !(class945.q() > dArray[i])) continue;
                    dArray[i] = class945.b();
                }
            }
            double d3 = 0.0;
            for (Object object2 : object) {
                d3 += object2;
            }
            double d4 = 0.0;
            for (double d5 : dArray) {
                d4 += d5;
            }
            int n12 = this.e() - 1;
            int n13 = this.i() - 1;
            double d6 = (double)(this.field_4.field_1 + this.field_4.field_3) + d3 + (double)n13 * this.field_3;
            double d7 = (double)(this.field_4.field_0 + this.field_4.field_2) + d4 + (double)n12 * this.field_2;
            if (this.field_7) {
                this.field_8.m().d(d7);
            }
            if (this.field_6) {
                this.field_8.m().c(d6);
            }
            double d8 = this.field_8.t() + (double)this.field_4.field_1;
            double d10 = this.field_8.k() + (double)this.field_4.field_0;
            for (int i = 0; i < this.e(); ++i) {
                for (int j = 0; j < this.i(); ++j) {
                    Class945 class945 = class945Array2[i][j];
                    if (class945 == null) continue;
                    class945.a(d8);
                    class945.d(d10);
                    d8 += object[j];
                    d8 += this.a();
                }
                d8 = this.field_8.t() + (double)this.field_4.field_1;
                d10 += dArray[i];
                d10 += this.c();
            }
        }
    }

    public static void b(int n) {
        field_9 = n;
    }

    public static int j() {
        return field_9;
    }

    public static int d() {
        int n = Class130.j();
        if (n == 0) {
            return 94;
        }
        return 0;
    }

    private static Class217 method_0(Class217 class217) {
        return class217;
    }

    static {
        if (Class130.d() != 0) {
            Class130.b(62);
        }
    }
}

