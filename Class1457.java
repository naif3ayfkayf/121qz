/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class106;
import manthe.Class133;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class193;
import manthe.Class28;
import manthe.Class281;
import manthe.Class336;
import manthe.Class356;
import manthe.Class363;
import manthe.Class389;
import manthe.Class393;
import manthe.Class394;
import manthe.Class404;
import manthe.Class410;
import manthe.Class424;
import manthe.Class427;
import manthe.Class435;
import manthe.Class731;
import manthe.Class762;
import manthe.Class763;
import manthe.Class769;

public class Class1457
extends Class1405 {
    private final Class133 field_0 = Class133.a((Object)this, "Recast Ground", false, "Automatically recasts if the hook hits the ground.");
    private final Class133 field_1 = Class133.a((Object)this, "Recast Caught", false, "Automatically recasts if the hook catches onto an Entity.");
    private final Class133 field_2 = Class133.a((Object)this, "Anti AFK", false, "Strafes and moves your view slightly\nto prevent you from being kicked.");
    private final Class28 field_3 = new Class28();
    private boolean field_4;
    private Object field_5;
    private float field_6;
    private float field_7;
    private static boolean field_8;

    public Class1457() {
        super("AutoFish", 12452021, Class106.field_2, "Automatically fishes for you.");
        this.a(this.field_0, this.field_1, this.field_2);
    }

    @Override
    public boolean n() {
        return true;
    }

    @Override
    public void s() {
        Class363 class363 = Class336.k();
        if (class363.e()) {
            return;
        }
        this.field_6 = class363.U();
        this.field_7 = class363.K();
    }

    @Override
    public void J() {
        if (this.field_2.u().booleanValue()) {
            Class394 class394 = Class336.s();
            Class389.a(class394.g().i(), false);
            Class389.a(class394.g().i());
            Class389.a(class394.n().i(), false);
            Class389.a(class394.n().i());
        }
    }

    @Override
    public void a(Class731 class731) {
        Class393 class393;
        Class424 class424;
        Class281 class281;
        Class281 class2812;
        if (class731.getPacket().a(Class15.field_208) && ((Class356)(class2812 = Class336.k())).a_().d() && ((Class356)class2812).a_().k().a(Class15.field_117) && ((Class356)class2812).aW().d() && ((Class410)(class281 = new Class410(class731.getPacketInstance()))).h() == ((Class356)class2812).aW().q()) {
            int n = ((Class410)class281).j();
            int n6 = ((Class410)class281).g();
            int n10 = ((Class410)class281).i();
            if (n == 0 && n6 < 0 && n10 == 0 && this.field_4) {
                class424 = ((Class356)class2812).a_();
                if (class424.d()) {
                    Class336.K().a((Class356)class2812, ((Class404)class2812).i(), class424);
                }
                this.field_4 = false;
                this.field_3.d();
            }
        }
        if (class731.getPacket().a(Class15.field_209) && !class731.getPacket().a(Class15.field_210)) {
            double d3;
            class2812 = Class336.k();
            class281 = new Class427(class731.getPacketInstance());
            Class404 class404 = ((Class427)class281).a(Class336.t());
            if (class404.d() && class404.equals(((Class356)class2812).aW()) && (d3 = (double)class404.G() / 32.0) < class404.l() - 0.141 && this.field_4) {
                class424 = ((Class356)class2812).a_();
                if (class424.d()) {
                    Class336.K().a((Class356)class2812, ((Class404)class2812).i(), class424);
                }
                this.field_4 = false;
                this.field_3.d();
            }
        }
        if (class731.getPacket().a(Class15.field_207) && ((Class435)(class2812 = new Class435(class731.getPacketInstance()))).g().equals("wake") && ((Class356)(class281 = Class336.k())).aW().d() && !this.field_4 && (class393 = ((Class356)class281).aW()).a(((Class435)class2812).i(), ((Class435)class2812).j(), ((Class435)class2812).h()) < 1.0) {
            this.field_4 = true;
        }
    }

    @Override
    public void a(Class763 class763) {
        if (this.field_2.u().booleanValue() && class763.getEntity().a(Class15.field_4)) {
            Class394 class394 = Class336.s();
            Class363 class363 = new Class363(class763.getEntity().a());
            if (class363.aW() != null && class363.a_().d() && class363.a_().k().a(Class15.field_117)) {
                int n = class363.ad() % 20;
                if (n <= 9) {
                    Class389.a(class394.g().i(), true);
                    Class389.a(class394.g().i());
                    Class389.a(class394.n().i(), false);
                    Class389.a(class394.n().i());
                } else {
                    Class389.a(class394.n().i(), true);
                    Class389.a(class394.n().i());
                    Class389.a(class394.g().i(), false);
                    Class389.a(class394.g().i());
                }
            }
        }
    }

    @Override
    public void a(Class762 class762) {
        if (this.field_2.u().booleanValue()) {
            if (this.field_5 == null || Class336.t().a() != this.field_5) {
                this.field_5 = Class336.t().a();
                if (Class336.t().a() != this.field_5) {
                    this.z();
                    return;
                }
            }
            Class363 class363 = Class336.k();
            if (class762.c() && class363.aW().d() && class363.ad() % 3 == 0) {
                float f10 = Class336.s().r();
                boolean bl = class363.ad() % 2 == 0;
                float f11 = (float)(3.0 * Math.random() * (double)(bl ? -1 : 1));
                float f12 = (float)(3.0 * Math.random() * (double)(bl ? -1 : 1));
                float f13 = f10 * 0.6f + 0.2f;
                float f14 = f13 * f13 * f13 * 8.0f;
                float f15 = f11 * f14;
                float f16 = f12 * f14;
                Class762.setRotationYaw((float)((double)this.field_6 + (double)f15 * 0.15));
                Class762.setRotationPitch(Class193.a((float)((double)this.field_7 - (double)f16 * 0.15), -90.0f, 90.0f));
            }
        }
    }

    @Override
    public void b(Class769 class769) {
        Class281 class281;
        Class363 class363 = Class336.k();
        if (this.field_3.a(1000L) && class363.aW().e() && class363.a_().d() && class363.a_().k().a(Class15.field_117)) {
            class281 = class363.a_();
            if (class281.d()) {
                Class336.K().a(class363, class363.i(), (Class424)class281);
            }
            this.field_4 = false;
            this.field_3.d();
        }
        if (class363.aW().d()) {
            boolean bl;
            class281 = class363.aW();
            boolean bl2 = bl = ((Class404)class281).k() == 0.0 && ((Class404)class281).D() == 0.0 && ((Class404)class281).u() == 0.0;
            if (((Class393)class281).au().d() && this.field_1.u().booleanValue() || bl && this.field_0.u().booleanValue()) {
                Class424 class424 = class363.a_();
                if (class424.d()) {
                    Class336.K().a(class363, class363.i(), class424);
                }
                this.field_4 = false;
                this.field_3.d();
            }
        }
    }

    public static void e(boolean bl) {
        field_8 = bl;
    }

    public static boolean S() {
        return field_8;
    }

    public static boolean T() {
        boolean bl = Class1457.S();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (!Class1457.S()) {
            Class1457.e(true);
        }
    }
}

