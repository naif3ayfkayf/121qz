/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class133;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class1521;
import manthe.Class193;
import manthe.Class255;
import manthe.Class28;
import manthe.Class336;
import manthe.Class363;
import manthe.Class420;
import manthe.Class436;
import manthe.Class438;
import manthe.Class454;
import manthe.Class731;
import manthe.Class769;
import manthe.Class938;

public class Class1506
extends Class1405 {
    private final Class28 field_0 = new Class28();
    private final Class28 field_1 = new Class28();
    private final Class133 field_2 = Class133.a((Object)this, "Disable Speed", false, "Disable Speed when flagging.");
    private int field_3;

    public Class1506() {
        super("NoRotate", -2420426, Class106.field_4, "Prevents the server from\nsetting your view angles.");
        this.a(this.field_2);
    }

    @Override
    public boolean n() {
        return true;
    }

    @Override
    public void a(Class731 class731) {
        Class436 class436 = new Class436(Class336.o());
        Class363 class363 = Class336.k();
        if (class731.getPacket().a(Class15.field_215) && class436.d() && class436.f() && class363.d() && class363.ad() > 20) {
            Class1521 class1521 = Class938.field_6.H().b(Class1521.class);
            class1521.e(-20);
            if (this.field_1.a(2000L)) {
                ++this.field_3;
                Class454 class454 = new Class454(class731.getPacket());
                double d3 = class454.k();
                double d4 = class454.i();
                double d5 = class454.l();
                float f10 = class454.g();
                float f11 = class454.j();
                if (class454.h().contains(Class420.p())) {
                    d3 += class363.z();
                } else {
                    class363.k(0.0);
                }
                if (class454.h().contains(Class420.n())) {
                    d4 += class363.l();
                } else {
                    class363.l(0.0);
                }
                if (class454.h().contains(Class420.m())) {
                    d5 += class363.g();
                } else {
                    class363.d(0.0);
                }
                if (class454.h().contains(Class420.q())) {
                    f11 += class363.K();
                }
                if (class454.h().contains(Class420.o())) {
                    f10 += class363.U();
                }
                class363.f(f10);
                class363.e(f11);
                double d6 = class363.ag() - f10;
                if (d6 < -180.0) {
                    class363.e(class363.ag() + 360.0f);
                }
                if (d6 >= 180.0) {
                    class363.e(class363.ag() - 360.0f);
                }
                float f12 = f10 % 360.0f;
                float f13 = f11 % 360.0f;
                if ((double)class363.t() > 1.25) {
                    class363.k(0.0);
                    class363.d(0.0);
                }
                float f14 = f12 + Class193.a(class363.U() - f12);
                class363.a(d3, d4, d5, f14, class363.K());
                class363.bp().a(Class255.field_1 ? Class438.a(class363.z(), class363.Y().l(), class363.g(), f12, f13, false) : Class438.a(class363.z(), class363.Y().l(), class363.l(), class363.g(), f12, f13, false));
                class731.a(true);
            }
        }
    }

    @Override
    public void b(Class769 class769) {
        if (this.field_0.a(750L) && this.field_3 > 3 && this.field_1.a(2000L)) {
            this.field_1.d();
            this.field_0.d();
            this.field_3 = 0;
            Class1521 class1521 = Class938.field_6.H().b(Class1521.class);
            if (this.field_2.x().booleanValue() && class1521.N()) {
                class1521.z();
            }
        }
    }
}

