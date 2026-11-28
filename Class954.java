/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import manthe.Class1025;
import manthe.Class1060;
import manthe.Class1247;
import manthe.Class1516;
import manthe.Class336;
import manthe.Class49;

class Class954
implements Class1247 {
    final Class1516 field_0;
    final Class1060 field_1;

    Class954(Class1060 class1060, Class1516 class1516) {
        this.field_1 = class1060;
        this.field_0 = class1516;
    }

    @Override
    public void a(int n, int n6, int n10) {
        if (n10 == 0) {
            List<Class1025> list = this.field_0.Y();
            list.sort(new Class49(this));
            double d3 = 2.0;
            double d4 = 24.0;
            double d5 = 0.0;
            for (Class1025 class1025 : list) {
                if (class1025.ad() || !class1025.e()) continue;
                if (d3 + class1025.q() > (double)Class336.p().g()) {
                    d3 = 2.0;
                    d4 += d5 + 2.0;
                    d5 = 0.0;
                }
                if (class1025.b() > d5) {
                    d5 = class1025.b();
                }
                class1025.a(d3);
                class1025.d(d4);
                d3 += class1025.q() + 2.0;
            }
        }
    }
}

