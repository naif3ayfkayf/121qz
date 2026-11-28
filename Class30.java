/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import manthe.Class106;
import manthe.Class1405;
import manthe.Class192;
import manthe.Class336;
import manthe.Class363;
import manthe.Class389;
import manthe.Class433;
import manthe.Class510;
import manthe.Class769;

public class Class30
extends Class1405 {
    private boolean field_0;
    private boolean field_1;

    public Class30() {
        super("Parkour", -7719233, Class106.field_5, "Jumps for you at the edge of blocks.");
    }

    @Override
    public void b(Class769 class769) {
        boolean bl;
        Class389 class389 = Class336.s().l();
        Class363 class363 = Class336.k();
        if (this.field_1) {
            if (!this.field_0) {
                Class389.a(class389.i(), false);
            }
            this.field_1 = false;
            this.field_0 = false;
            return;
        }
        if (class389.f()) {
            return;
        }
        Class510 class510 = class363.bg();
        boolean bl2 = bl = class510.j() > 0.0f;
        if (bl && class363.v()) {
            Class433 class433;
            if (Class192.c() >= 15) {
                class433 = class363.s();
            } else {
                Class433 class4332 = class363.s();
                class433 = class4332.k();
            }
            double d3 = 0.0;
            double d4 = class363.U();
            double d5 = 90.0;
            double d6 = Math.cos(Math.toRadians(d4 + d5)) * d3;
            double d7 = Math.sin(Math.toRadians(d4 + d5)) * d3;
            Class433 class4333 = class433.c(d6, -0.1, d7);
            List list = Class336.t().b(class363, class4333);
            d3 = 1.0;
            d6 = Math.cos(Math.toRadians(d4 + d5)) * d3;
            d7 = Math.sin(Math.toRadians(d4 + d5)) * d3;
            class4333 = class433.c(d6, -2.0, d7);
            List list2 = Class336.t().b(class363, class4333);
            int n = list.size();
            if (n == 0 && list2.size() == 0) {
                this.field_0 = class389.h();
                Class389.a(class389.i(), true);
                Class389.a(class389.i());
                this.field_1 = true;
            }
        }
    }
}

