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
import manthe.Class768;

public class Class1412
extends Class1438 {
    private final Class1521 field_0 = (Class1521)this.S();

    public Class1412(Class1405 class1405, String string) {
        super(class1405, string);
    }

    @Override
    public void a(Class768 class768) {
        if (!class768.c()) {
            return;
        }
        Class363 class363 = Class336.k();
        if (class363.H()) {
            return;
        }
        if (class363.aF() == 0.0f && class363.ay() == 0.0f) {
            this.field_0.field_5 = this.field_0.S();
        }
        if (this.field_0.field_7 == 1 && class363.J() && (class363.aF() != 0.0f || class363.ay() != 0.0f)) {
            this.field_0.field_5 = 0.25 + this.field_0.S() - 0.01;
        }
        if (this.field_0.field_7 == 2 && (class363.aF() != 0.0f || class363.ay() != 0.0f) && class363.v()) {
            double d3 = 0.42f;
            if (class363.a(Class441.k())) {
                d3 += (double)((float)(class363.b(Class441.k()).h() + 1) * 0.1f);
            }
            class768.setY(d3);
            class363.l(d3);
            this.field_0.field_5 *= 2.149;
        } else if (this.field_0.field_7 == 3) {
            double d4 = 0.66 * (this.field_0.field_6 - this.field_0.S());
            this.field_0.field_5 = this.field_0.field_6 - d4;
        } else {
            Class433 class433 = null;
            class433 = Class192.c() == 13 ? class363.s().k().b(0.0, class363.D(), 0.0) : class363.s().b(0.0, class363.D(), 0.0);
            List list = Class336.t().b(class363, class433);
            if ((list.size() > 0 || class363.J()) && this.field_0.field_7 > 0) {
                this.field_0.field_7 = 1.35 * this.field_0.S() - 0.01 > this.field_0.field_5 ? 0 : (class363.aF() != 0.0f || class363.ay() != 0.0f ? 1 : 0);
            }
            this.field_0.field_5 = this.field_0.field_6 - this.field_0.field_6 / 159.0;
        }
        if (this.field_0.field_7 > 0) {
            this.field_0.field_5 = Math.max(this.field_0.field_5, this.field_0.S());
            this.field_0.a(class768, this.field_0.field_5, class363);
        }
        if (class363.aF() != 0.0f || class363.ay() != 0.0f) {
            ++this.field_0.field_7;
        }
    }
}

