/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import manthe.Class1405;
import manthe.Class1438;
import manthe.Class1521;
import manthe.Class192;
import manthe.Class336;
import manthe.Class363;
import manthe.Class433;
import manthe.Class441;
import manthe.Class762;
import manthe.Class768;

public class Class1403
extends Class1438 {
    private final Class1521 field_0 = (Class1521)this.S();
    private static int[] field_1;

    public Class1403(Class1405 class1405, String string) {
        super(class1405, string);
    }

    @Override
    public void a(Class762 class762) {
        if (this.field_0.field_7 == 3) {
            Class363 class363 = Class336.k();
            double d3 = 0.42f;
            if (class363.a(Class441.k())) {
                d3 = (float)(class363.b(Class441.k()).h() + 1) * 0.1f;
            }
            Class762.setY(Class762.getY() + d3);
        }
    }

    @Override
    public void a(Class768 class768) {
        Class363 class363;
        if (!class768.c()) {
            return;
        }
        if (this.field_0.field_7 < 1) {
            ++this.field_0.field_7;
            this.field_0.field_6 = 0.0;
        }
        if ((class363 = Class336.k()).H()) {
            return;
        }
        if (class363.v() || class363.J() || this.field_0.field_7 == 3) {
            if (!class363.E() && class363.aF() != 0.0f || class363.ay() != 0.0f) {
                if (this.field_0.field_7 == 2) {
                    this.field_0.field_5 *= 2.149;
                    this.field_0.field_7 = 3;
                } else if (this.field_0.field_7 == 3) {
                    this.field_0.field_7 = 2;
                    double d3 = 0.66 * (this.field_0.field_6 - this.field_0.S());
                    this.field_0.field_5 = this.field_0.field_6 - d3;
                } else {
                    Class433 class433 = null;
                    class433 = Class192.c() == 13 ? class363.s().k().b(0.0, class363.D(), 0.0) : class363.s().b(0.0, class363.D(), 0.0);
                    List list = Class336.t().b(class363, class433);
                    if ((list.size() > 0 || class363.J()) && this.field_0.field_7 > 0) {
                        this.field_0.field_7 = 1;
                    }
                }
            }
            this.field_0.field_5 = Math.max(this.field_0.field_5, this.field_0.S());
            this.field_0.a(class768, this.field_0.field_5, class363);
        }
    }

    public static void b(int[] nArray) {
        field_1 = nArray;
    }

    public static int[] T() {
        return field_1;
    }

    static {
        if (Class1403.T() == null) {
            Class1403.b(new int[1]);
        }
    }
}

