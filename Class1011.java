/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class971;

class Class1011
implements Comparator {
    private final int field_0;

    public Class1011(int n) {
        this.field_0 = n;
    }

    public int compare(Object object, Object object2) {
        int n = (Integer)object;
        int n6 = (Integer)object2;
        int n10 = this.field_0 % 9;
        int n11 = (this.field_0 - n10) / 9;
        int n12 = n % 9;
        int n13 = (n - n12) / 9;
        double d3 = Class971.a(n12, n13, n10, n11);
        int n14 = n6 % 9;
        int n15 = (n6 - n14) / 9;
        double d4 = Class971.a(n14, n15, n10, n11) + 1.0;
        return Double.compare(d3, d4);
    }
}

