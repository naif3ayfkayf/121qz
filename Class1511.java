/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class1274;
import manthe.Class133;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class169;
import manthe.Class192;
import manthe.Class193;
import manthe.Class28;
import manthe.Class336;
import manthe.Class355;
import manthe.Class363;
import manthe.Class404;
import manthe.Class762;
import manthe.Class769;

public class Class1511
extends Class1405 {
    private Class137 field_0 = Class137.a((Object)this, "Angle Limit", "#", "", 1.0, 45.0, 180.0, 5.0);
    public Class137 field_1 = Class137.a((Object)this, "Angle Speed", "#", "", 10.0, 15.0, 50.0, 1.0);
    public Class133 field_2 = Class133.a((Object)this, "Stop Movement", false, "Forces you to stand when attacking fireball.");
    public Class133 field_3 = Class133.a((Object)this, "Move on Finish", false, "Will repress your movement keys after attacking.");
    private Class133 field_4 = Class133.a((Object)this, "Silent", false, "Silently attacks nearby fireballs.\nWARNING: DOES NOT USE AIM SMOOTHING");
    private Class28 field_5 = new Class28();
    private static boolean field_6;
    private Class355 field_7;

    public Class1511() {
        super("AntiFireball", 0xCD4C4C, Class106.field_2, "Aims and swings at a fireball to reflect it.\nBy default will only attack fireballs heading towards you.");
        this.field_4.d(true);
        this.field_2.a(new Class169[]{this.field_3});
        this.a(this.field_0, this.field_1, this.field_2, this.field_3, this.field_4);
    }

    @Override
    public void a(Class762 class762) {
        if (!this.field_4.x().booleanValue()) {
            return;
        }
        Class363 class363 = Class336.k();
        if (class363.e()) {
            return;
        }
        if (class762.c()) {
            if (this.field_7 == null && this.field_5.a(500L)) {
                for (Object e10 : Class336.t().k()) {
                    Class355 class355;
                    if (!e10.getClass().isAssignableFrom(Class15.field_137) || !((double)class363.a(class355 = new Class355(e10)) <= 4.5)) continue;
                    float[] fArray = this.a(class355);
                    float f10 = Math.abs(Class193.a(-(class363.U() - fArray[0])));
                    float f11 = class363.K() - fArray[1];
                    if (!((double)f10 <= this.field_0.a()) || !((double)f11 <= this.field_0.a() / 2.0)) continue;
                    Class762.setRotationYaw(class363.U() + Class193.a(-(class363.U() - fArray[0])));
                    Class762.setRotationPitch(fArray[1]);
                    this.field_7 = class355;
                }
            }
        } else if (this.field_7 != null) {
            boolean bl;
            boolean bl2 = bl = Class192.c() < 23;
            if (bl) {
                class363.aO();
            }
            Class336.K().a(class363, this.field_7);
            if (!bl) {
                class363.aO();
                class363.a4();
            }
            this.field_5.d();
            this.field_7 = null;
        }
    }

    public float[] a(Class404 class404) {
        Class363 class363 = Class336.k();
        double d3 = class404.z() + class404.k() * 1.805 - class363.z();
        double d4 = class404.g() + class404.u() * 1.805 - class363.g();
        double d5 = class404.s().l() + class404.D() * 1.805 + (double)(class404.am() / 3.0f) - class363.s().l() - 1.2;
        float f10 = d4 < 0.0 && d3 < 0.0 ? (float)(90.0 + Math.toDegrees(Math.atan(d4 / d3))) : (d4 < 0.0 && d3 > 0.0 ? (float)(-90.0 + Math.toDegrees(Math.atan(d4 / d3))) : (float)Math.toDegrees(-Math.atan(d3 / d4)));
        double d6 = Class193.e(d3 * d3 + d4 * d4);
        float f11 = (float)(-(Math.atan2(d5, d6) * 180.0 / Math.PI));
        return new float[]{f10, f11};
    }

    @Override
    public void b(Class769 class769) {
        Class363 class363 = Class336.k();
        if (class363.e() || this.field_4.x().booleanValue()) {
            return;
        }
        if (this.field_7 == null && this.field_5.a(500L)) {
            for (Object e10 : Class336.t().k()) {
                Class355 class355;
                if (!e10.getClass().isAssignableFrom(Class15.field_137) || !(class363.a(class355 = new Class355(e10)) <= 6.0f)) continue;
                float[] fArray = this.a(class355);
                float f10 = Math.abs(Class193.a(-(class363.U() - fArray[0])));
                float f11 = class363.K() - fArray[1];
                if (!((double)f10 <= this.field_0.a()) || !((double)f11 <= this.field_0.a() / 2.0) || field_6) continue;
                field_6 = true;
                this.field_7 = class355;
                new Thread(new Class1274(this)).start();
                return;
            }
        }
    }

    static Class355 method_0(Class1511 class1511) {
        return class1511.field_7;
    }

    static Class28 method_1(Class1511 class1511) {
        return class1511.field_5;
    }

    static Class355 method_2(Class1511 class1511, Class355 class355) {
        class1511.field_7 = class355;
        return class1511.field_7;
    }

    static boolean method_3(boolean bl) {
        field_6 = bl;
        return field_6;
    }
}

