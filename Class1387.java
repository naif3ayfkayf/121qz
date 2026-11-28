/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1297;
import manthe.Class1372;
import manthe.Class859;
import manthe.Class970;

public class Class1387
extends Class1372 {
    private Class1297 field_0;
    private boolean field_1 = false;

    public Class1387(Class1297 class1297, String string) {
        super(string, 0.75);
        this.field_0 = class1297;
    }

    @Override
    public void a() {
        String[] stringArray;
        if (!this.field_1) {
            this.field_0.A();
            return;
        }
        Class859 class859 = this.e(this.z);
        double d3 = class859.a(this.A);
        double d4 = this.c() + 65.0;
        double d5 = 0.0;
        double d6 = 0.0;
        for (String string : stringArray = this.A.split("\n")) {
            double d7 = class859.b(string);
            if (d7 > d6) {
                d6 = d7;
            }
            d5 += class859.a(string) + 3.0;
        }
        Class970.a(this.d() + 10.0, this.c(), d6 + 10.0, d5 + 2.5, Class1387.b.field_13);
        String[] stringArray2 = stringArray;
        int n = stringArray2.length;
        int n6 = 0;
        while (true) {
            String string;
            if (n6 >= n) {
                this.field_1 = false;
                return;
            }
            string = stringArray2[n6];
            class859.a(string, this.d() + 15.0, d4, Class1387.b.field_19);
            d4 += class859.a(string) + 3.0;
            ++n6;
        }
    }

    public Class1297 m() {
        return this.field_0;
    }

    public void f(boolean bl) {
        this.field_1 = bl;
    }
}

