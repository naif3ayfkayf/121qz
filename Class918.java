/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.Class1487;
import manthe.Class338;
import manthe.Class949;

class Class918 {
    private List<double[]> field_0;
    private int field_1;
    final Class1487 field_2;

    private Class918(Class1487 class1487, double d3, double d4) {
        this.field_2 = class1487;
        this.field_0 = new ArrayList<double[]>();
        this.field_0.add(new double[]{130.0, d4});
    }

    private Class918 method_0(double d3, double d4, int n) {
        if (n - this.field_1 > 5) {
            this.field_0.clear();
        }
        this.field_1 = n;
        this.field_0.add(new double[]{d3, d4});
        if (this.field_0.size() > 6) {
            ArrayList arrayList = new ArrayList(Class338.a(this.field_0));
            this.field_0.clear();
            for (int i = 0; i < 6 && i < arrayList.size(); ++i) {
                this.field_0.add((double[])arrayList.get(i));
            }
            this.field_0 = Class338.a(this.field_0);
        }
        return this;
    }

    private double[] method_1() {
        int n = this.field_0.size();
        double d3 = 0.0;
        double d4 = 0.0;
        Iterator<double[]> iterator = this.field_0.iterator();
        while (iterator.hasNext()) {
            double[] dArray = iterator.next();
            d3 += dArray[0];
            d4 += dArray[1];
        }
        return new double[]{130.0 / (double)n, d4 / (double)n};
    }

    static Class918 method_2(Class918 class918, double d3, double d4, int n) {
        return class918.method_0(d3, d4, n);
    }

    Class918(Class1487 class1487, double d3, double d4, Class949 class949) {
        this(class1487, 130.0, d4);
    }

    static double[] method_3(Class918 class918) {
        return class918.method_1();
    }
}

