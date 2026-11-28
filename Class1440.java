/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1405;
import manthe.Class1425;
import manthe.Class1438;
import manthe.Class1449;
import manthe.Class1462;
import manthe.Class192;
import manthe.Class255;
import manthe.Class336;
import manthe.Class363;
import manthe.Class390;
import manthe.Class762;
import manthe.Class938;

public class Class1440
extends Class1438 {
    private final Class1462 field_0 = (Class1462)this.S();

    public Class1440(Class1405 class1405, String string) {
        super(class1405, string);
    }

    @Override
    public void a(Class762 class762) {
        if (class762.c()) {
            if (this.field_0.field_9.u().booleanValue() && Class336.x().d()) {
                return;
            }
            if (Class336.t().e()) {
                return;
            }
            if (this.field_0.field_4.u().booleanValue() && !Class255.f()) {
                this.field_0.field_38.clear();
                return;
            }
            boolean bl = Class192.c() < 23;
            Class363 class363 = Class336.k();
            boolean bl2 = Class192.c() > 15 && this.field_0.field_12.u().booleanValue() ? class363.s(0.5f) == 1.0f : this.field_0.field_37.a(this.field_0.U());
            this.field_0.T();
            boolean bl3 = false;
            boolean bl4 = false;
            Class1425 class1425 = Class938.field_6.H().b(Class1425.class);
            for (Class390 class390 : this.field_0.field_38) {
                boolean bl5;
                double d3;
                if (!this.field_0.a(class390) || !((d3 = (double)class363.a(class390)) <= this.field_0.field_1.a())) continue;
                boolean bl6 = bl5 = this.field_0.field_35.v() == this.field_0.field_31;
                if (!Class1449.field_0.V() && this.field_0.field_35.v() != this.field_0.field_34) {
                    float[] fArray = this.field_0.c(class390);
                    float f10 = this.field_0.a(class390.z(), class390.g(), Class762.getRotationYaw());
                    float f11 = fArray[1];
                    if (this.field_0.field_35.v() == this.field_0.field_32) {
                        float f12 = Class336.s().r();
                        float f13 = f12 * 0.6f + 0.2f;
                        float f14 = f13 * f13 * f13 * 8.0f;
                        int n = Math.round(f10 / f14);
                        int n6 = Math.round((f11 - Class762.getRotationPitch()) / f14);
                        float f15 = (float)n * f14;
                        float f16 = (float)n6 * f14;
                        Class762.setRotationYaw(Class762.getRotationYaw() + f15);
                        Class762.setRotationPitch(Class762.getRotationPitch() + f16);
                    } else {
                        Class762.setRotationYaw(Class762.getRotationYaw() + f10);
                        Class762.setRotationPitch(f11);
                    }
                    if (bl5) {
                        class363.i(Class762.getRotationYaw());
                        class363.d(Class762.getRotationPitch());
                    }
                }
                if (!bl2) continue;
                bl3 = true;
                if (bl) {
                    class363.aO();
                }
                if (d3 <= this.field_0.field_2.a()) {
                    Class336.K().a(class363, class390);
                    if (!bl) {
                        class363.aO();
                        class363.a4();
                    }
                    if (bl4 || !class1425.N()) continue;
                    bl4 = true;
                    class1425.e(true);
                    continue;
                }
                if (bl) continue;
                class363.aO();
                class363.a4();
            }
            if (bl4) {
                class1425.e(false);
            }
            if (bl3) {
                this.field_0.field_37.d();
            }
        }
    }
}

