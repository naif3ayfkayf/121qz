/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import manthe.Class106;
import manthe.Class1068;
import manthe.Class133;
import manthe.Class135;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class150;
import manthe.Class154;
import manthe.Class169;
import manthe.Class175;
import manthe.Class192;
import manthe.Class193;
import manthe.Class220;
import manthe.Class28;
import manthe.Class282;
import manthe.Class301;
import manthe.Class303;
import manthe.Class309;
import manthe.Class336;
import manthe.Class341;
import manthe.Class363;
import manthe.Class389;
import manthe.Class390;
import manthe.Class394;
import manthe.Class424;
import manthe.Class433;
import manthe.Class455;
import manthe.Class461;
import manthe.Class473;
import manthe.Class490;
import manthe.Class494;
import manthe.Class509;
import manthe.Class510;
import manthe.Class755;
import manthe.Class762;
import manthe.Class763;
import manthe.Class768;
import manthe.Class842;
import manthe.Class938;
import manthe.Class967;
import org.lwjgl.util.vector.Vector2f;

public class Class1468
extends Class1405 {
    private final Class967 field_0 = new Class967("Legit");
    private final Class967 field_1 = new Class967("Blatant");
    private final Class133 field_2 = Class133.a((Object)this, "", false, "");
    private final Class133 field_3 = Class133.a((Object)this, "", false, "");
    private final Class133 field_4 = Class133.a((Object)this, "", false, "");
    private final Class133 field_5 = Class133.a((Object)this, "", false, "");
    private final Class133 field_6 = Class133.a((Object)this, "", false, "");
    private final Class133 field_7 = Class133.a((Object)this, "", true, "");
    private final Class137 field_8 = Class137.a(this, "Delay", "#", "ms", 0.0, 100.0, 500.0, 50.0, "Blatant scaffold place delay.");
    private final Class175 field_9 = Class175.a((Object)this, "Sneak delay", "#", "", 0.0, 100.0, 200.0, 500.0, 1.0, "Delay until standing after sneaking");
    private final Class135 field_10 = Class135.a((Object)this, "scaffold-allowedblocks", "Held whitelist", Class135.field_0, new Class842("blocks"));
    private final Class135 field_11 = Class135.a((Object)this, "scaffold-blacklist", "Block blacklist", Class135.field_2, new Class842[0]);
    private final Class150 field_12 = Class150.a((Object)this, "Mode", "Legit - Automatically shifts at edge of block when backwards (fastbridge)\n Blatant - Automatically place blocks under you", this.field_0, this.field_0, this.field_1);
    private final Class28 field_13 = new Class28();
    private final Class28 field_14 = new Class28();
    private final Class28 field_15 = new Class28();
    private final List<Integer> field_16 = Arrays.asList(0, 6, 8, 9, 10, 11, 26, 27, 28, 31, 32, 37, 38, 39, 40, 51, 65, 66, 83, 92, 96, 120, 111, 131, 132, 171, 78, 146, 147, 148, 149, 150, 151, 154, 54, 50, 71, 64, 63, 69, 75, 76, 77, 143);
    private final List<Integer> field_17 = Arrays.asList(23, 25, 30, 46, 52, 116, 85, 84, 103, 137, 145, 102, 160, 101, 79, 174, 145, 152, 14, 15, 16, 21, 73, 74, 163, 72, 70, 138);
    private boolean field_18;
    private long field_19;
    private boolean field_20;
    private Vector2f field_21 = new Vector2f(-1337.0f, -1337.0f);
    private float field_22;
    private int field_23 = -1;

    public Class1468() {
        super("Nofall (Safe)", 49630, Class106.field_4, "Helps you to stop and shif at the edges after explotion");
        this.field_1.a(true);
        this.field_12.a(this.field_8, this.field_9);
        this.field_12.a((Class169)this.field_8, this.field_1);
        this.field_12.a((Class169)this.field_9, this.field_0);
        this.a(this.field_9, this.field_8, this.field_3);
        ((Class1068)this.field_10.c()).b("");
        Iterator<Integer> iterator = this.field_17.iterator();
        while (iterator.hasNext()) {
            int n = iterator.next();
            this.field_11.b(new Class842(n));
        }
        return;
    }

    public boolean V() {
        return this.N() && this.field_5.u() != false && this.field_12.v() == this.field_1;
    }

    public boolean U() {
        return this.field_12.v().equals(this.field_0);
    }

    @Override
    public void t() {
        Object object;
        if (!this.field_3.u().booleanValue()) {
            return;
        }
        Class282 d02 = Class282.a(new Class336(), Class336.F(), Class336.H());
        float f10 = d02.g();
        float f22 = d02.h();
        Class309 dR2 = Class336.m();
        int n = 0;
        int n22 = new Color(255, 0, 0).getRGB();
        if (this.field_12.v().equals(this.field_1)) {
            n = this.method_12();
            if (n >= 128) {
                n22 = new Color(9, 255, 198).getRGB();
            } else if (n >= 64) {
                n22 = new Color(255, 249, 18).getRGB();
            }
        } else {
            Class455 fk2;
            object = Class336.k();
            Class424 fG2 = ((Class390)object).aG();
            if (fG2.d() && (fk2 = fG2.k()).d() && fk2.a(Class15.field_86)) {
                n = fG2.n();
            }
            if (n >= 48) {
                n22 = new Color(9, 255, 198).getRGB();
            } else if (n >= 24) {
                n22 = new Color(255, 249, 18).getRGB();
            }
        }
        object = String.valueOf(n);
        dR2.d((String)object, (double)(f10 / 2.0f - (float)dR2.c((String)object) / 2.0f), (double)(f22 / 2.0f - 20.0f), n22);
    }

    @Override
    public void s() {
        Class938.field_6.t().a(this);
        this.field_21 = new Vector2f(-1337.0f, -1337.0f);
        this.field_13.d();
        this.field_19 = (long)this.field_9.t();
        Class363 eJ2 = Class336.k();
        if (eJ2.e() || !this.field_12.v().equals(this.field_1)) {
            this.field_23 = -1;
            return;
        }
        this.field_23 = eJ2.aU().i();
        if (this.V() && eJ2.C()) {
            eJ2.l(false);
            if (Class336.s().o().h()) {
                Class389.a(Class336.s().o().i(), false);
                Class389.a(Class336.s().o().i());
            }
        }
    }

    @Override
    public void J() {
        Class363 eJ2 = Class336.k();
        if (eJ2.e() || !this.field_12.v().equals(this.field_1)) {
            this.field_23 = -1;
            return;
        }
        if (this.field_23 != -1) {
            eJ2.aU().a(this.field_23);
            Class336.K().h();
            this.field_23 = -1;
        }
    }

    @Override
    public void a(Class763 kn2) {
        if (!this.U()) {
            return;
        }
        if (Class336.x().d()) {
            return;
        }
        if (!this.method_7()) {
            return;
        }
        if (!kn2.getEntity().equals(Class336.k())) {
            return;
        }
        if (!Thread.currentThread().getName().equals("Client thread")) {
            return;
        }
        Class363 eJ2 = Class336.k();
        Class510 gh2 = eJ2.bg();
        Class394 en2 = Class336.s();
        Class389 ei2 = en2.u();
        if (eJ2.aQ()) {
            return;
        }
        this.field_18 = ei2.f();
        boolean bl2 = false;
        boolean bl = gh2.j() <= 0.0f;
        boolean bl3 = bl;
        if (bl) {
            Class433 fP2;
            Class433 fP3;
            if (Class192.c() >= 15) {
                fP3 = eJ2.s();
            } else {
                fP2 = eJ2.s();
                fP3 = fP2.k();
            }
            fP2 = fP3.d(-0.2, 0.0, -0.2).c(eJ2.k(), -1.0, eJ2.u());
            int n = Class336.t().b(eJ2, fP2).size();
            if (n == 0) {
                bl2 = true;
            }
        }
        boolean bl4 = false;
        if (!bl2 && !this.field_15.a(this.field_19) && this.field_19 > 30L) {
            bl2 = true;
            bl4 = true;
        }
        if (bl2 && eJ2.v()) {
            if (!eJ2.af()) {
                this.field_19 = (long)this.field_9.t();
            }
            Class389.a(ei2.i(), true);
            Class389.a(ei2.i());
            if (!bl4) {
                this.field_15.d();
            }
        } else if (!this.field_18) {
            Class389.a(ei2.i(), false);
            Class389.a(ei2.i());
        }
    }

    @Override
    public void a(Class755 kf2) {
        if (!this.U()) {
            return;
        }
        if (kf2.a() != Class154.field_1) {
            return;
        }
        if (Class336.x().d()) {
            return;
        }
        if (!this.method_7()) {
            return;
        }
        Class363 eJ2 = Class336.k();
        if (eJ2.aQ()) {
            return;
        }
        Class394 en2 = Class336.s();
        Class389 ei2 = en2.u();
        Class389.a(ei2.i(), this.field_18);
        Class389.a(ei2.i());
    }

    @Override
    public void a(Class768 ks2) {
        if (!this.method_7()) {
            return;
        }
        if (this.U()) {
            return;
        }
        Class363 eJ2 = Class336.k();
        if (ks2.c()) {
            Class433 fP2;
            this.field_20 = eJ2.bg().g();
            Class433 class433 = fP2 = Class192.c() >= 15 ? eJ2.s() : eJ2.s().k();
            if (eJ2.i().b(eJ2, fP2.d(-0.05, 0.0, -0.05).c(eJ2.k(), -1.0, eJ2.u())).isEmpty()) {
                eJ2.bg().e(true);
            }
        } else {
            eJ2.bg().e(this.field_20);
        }
    }

    @Override
    public void a(Class762 km2) {
        block16: {
            Class363 eJ2;
            block17: {
                Class220 bH2;
                Class394 en2;
                block15: {
                    this.a(this.field_12.v().H());
                    if (!this.field_12.v().equals(this.field_1)) {
                        return;
                    }
                    eJ2 = Class336.k();
                    en2 = Class336.s();
                    bH2 = new Class220(eJ2.z(), eJ2.l() - 1.0, eJ2.g());
                    if (!km2.c()) break block15;
                    if (this.V() && eJ2.C()) {
                        Class389.a(Class336.s().o().i(), false);
                        eJ2.l(false);
                    }
                    Class490 gK2 = this.method_5(bH2);
                    if (this.field_21.x == -1337.0f) {
                        float f10 = Class193.a(eJ2.U());
                        this.field_21.x = eJ2.U();
                        this.field_22 = eJ2.U() + (float)(f10 > 0.0f ? 180 : -180);
                        Class762.setRotationYaw(this.field_22);
                        this.field_21.y = 70.0f;
                        Class762.setRotationPitch(70.0f);
                    }
                    int n = this.method_1();
                    if (gK2 != null && this.e(bH2).f() && n != -1) {
                        float[] fArray = this.method_6(gK2);
                        this.field_22 = fArray[0];
                        this.field_21.y = Math.min(fArray[1], Class336.s().l().h() ? 90.0f : 70.0f);
                        Class762.setRotationPitch(this.field_21.y);
                        this.field_21.y = Class762.getRotationPitch();
                    }
                    if (this.field_21.x != -1337.0f) {
                        float f11 = 35.0f + (float)(10.0 * Math.random());
                        this.field_21.x += Class193.a(Class193.a(this.field_22 - this.field_21.x), -f11, f11);
                        Class762.setRotationYaw(this.field_21.x);
                        Class762.setRotationPitch(this.field_21.y);
                    }
                    if (!this.method_2()) break block16;
                    break block17;
                }
                boolean bl = eJ2.bg().j() == 0.0f && eJ2.bg().h() == 0.0f;
                boolean bl2 = bl;
                if (en2.l().h() && this.method_12() > 0 && this.field_2.u().booleanValue() && this.field_4.u().booleanValue()) {
                    eJ2.h(eJ2.z());
                    eJ2.e(eJ2.g());
                    eJ2.b(eJ2.z());
                    eJ2.f(eJ2.g());
                    eJ2.k(0.0);
                    eJ2.d(0.0);
                }
                if (!bl) {
                    this.field_13.d();
                }
                if (!this.e(bH2).f()) {
                    return;
                }
                int n = this.method_1();
                if (n == -1) {
                    return;
                }
                int n22 = eJ2.aU().i();
                eJ2.aU().a(n);
                if (en2.l().h() && this.field_2.x().booleanValue() && this.method_12() > 0) {
                    if (this.field_4.u().booleanValue()) {
                        eJ2.k(0.0);
                        eJ2.d(0.0);
                    }
                    if (eJ2.l() != (double)(bH2.c() + 1) && !eJ2.i().a((double)bH2.d(), (double)bH2.c() - 0.5, (double)bH2.a()).h().equals(Class301.i()) && bl) {
                        eJ2.l((double)0.42f);
                        eJ2.k(0.0);
                        eJ2.d(0.0);
                        if (this.field_13.a(1000L)) {
                            eJ2.l(-0.28);
                            this.field_13.d();
                        }
                    }
                }
                if (!eJ2.aU().b(n).k().a(Class15.field_86) || this.method_13(eJ2.aU().b(n).k()) || !this.field_14.a(this.field_8.a().longValue()) || eJ2.i().b(bH2.d(), bH2.c(), bH2.a()).a(Class15.field_61)) break block16;
                if (!(this.method_3(bH2) || this.method_3(bH2.a(1, 0, 0)) || this.method_3(bH2.a(0, 0, 1)) || this.method_3(bH2.a(-1, 0, 0)))) {
                    this.method_3(bH2.a(0, 0, -1));
                }
                this.field_14.d();
                break block16;
            }
            for (int i = 9; i < 36; ++i) {
                Class424 fG2;
                if (!eJ2.aY().a(i).h() || !this.method_11(fG2 = eJ2.aY().a(i).f()) || !fG2.k().a(Class15.field_86) || this.method_13(fG2.k())) continue;
                this.method_0(i);
                break;
            }
        }
    }

    private void method_0(int n) {
        Class363 eJ2 = Class336.k();
        Class336.K().a(eJ2.aY().g(), n, 7, 2, eJ2);
    }

    private int method_1() {
        if (this.method_7()) {
            for (int i = 0; i < 9; ++i) {
                Class424 fG2 = Class336.k().aU().b(i);
                if (!this.method_11(fG2) || !this.method_8(fG2) || !fG2.k().a(Class15.field_86) || this.method_13(fG2.k())) continue;
                return i;
            }
        }
        return -1;
    }

    private boolean method_2() {
        Class363 eJ2 = Class336.k();
        int i = 36;
        while (i < 45) {
            if (eJ2.aY().a(i).h()) {
                Class424 fG2 = eJ2.aY().a(i).f();
                Class455 fk2 = fG2.k();
                if (this.method_11(fG2) && fk2.a(Class15.field_86) && !this.method_13(fk2)) {
                    return false;
                }
            }
            ++i;
        }
        return true;
    }

    private boolean method_3(Class220 bH2) {
        Class363 eJ2 = Class336.k();
        Class494 gO2 = Class336.t();
        Class490 gK2 = Class490.b(eJ2.z(), eJ2.l() + (double)eJ2.am(), eJ2.g());
        Class509[] ggArray = Class509.f();
        if (Class192.c() > 13) {
            Class473 g12 = Class473.a(bH2.d(), bH2.c(), bH2.a());
            for (Class509 gg2 : ggArray) {
                Class490 gK3;
                Class473 g13 = g12.a(gg2);
                Class509 gg3 = gg2.g();
                if (!(gK2.b(Class490.b(g12.h(), g12.f(), g12.g()).a(0.5, 0.5, 0.5)) < gK2.b(Class490.b(g13.h(), g13.f(), g13.g()).a(0.5, 0.5, 0.5))) || !this.method_10(new Class220(g13.h(), g13.f(), g13.g())).a(this.method_9(g13), false).booleanValue() || !(gK2.b(gK3 = Class490.b(g13.h(), g13.f(), g13.g()).a(0.5, 0.5, 0.5).c(Class490.b(gg3.l().h(), gg3.l().f(), gg3.l().g()).a(0.5))) <= 18.0)) continue;
                if (Class336.K().a(eJ2, gO2, eJ2.a_(), Class220.a(g13), gg3, gK3)) {
                    eJ2.bp().a(Class461.g());
                    this.field_14.d();
                }
                return true;
            }
        } else {
            for (Class509 gg4 : ggArray) {
                Class490 gK4;
                double d3;
                Class220 bH3 = bH2.a(gg4);
                Class509 gg5 = gg4.g();
                double d22 = gK2.b(Class490.b(bH2.d(), bH2.c(), bH2.a()).a(0.5, 0.5, 0.5));
                double d4 = gK2.b(Class490.b(bH3.d(), bH3.c(), bH3.a()).a(0.5, 0.5, 0.5));
                if (!(d22 < d3) || !(gK2.b(gK4 = Class490.b(bH3.d(), bH3.c(), bH3.a()).a(0.5, 0.5, 0.5).c(Class490.b(gg5.i(), gg5.j(), gg5.k()).a(0.5))) <= 18.0)) continue;
                if (Class336.K().a(eJ2, gO2, eJ2.a_(), bH3, gg5, gK4)) {
                    eJ2.bp().a(Class461.g());
                    this.field_14.d();
                }
                return true;
            }
        }
        return false;
    }

    private Class490 method_4(Class220 bH2) {
        Class363 eJ2 = Class336.k();
        Class490 gK2 = Class490.b(eJ2.z(), eJ2.l() + (double)eJ2.am(), eJ2.g());
        Class509[] ggArray = Class509.f();
        if (Class192.c() > 13) {
            Class473 g12 = Class473.a(bH2.d(), bH2.c(), bH2.a());
            for (Class509 gg2 : ggArray) {
                Class490 gK3;
                Class473 g13 = g12.a(gg2);
                Class509 gg3 = gg2.g();
                if (!(gK2.b(Class490.b(g12.h(), g12.f(), g12.g()).a(0.5, 0.5, 0.5)) < gK2.b(Class490.b(g13.h(), g13.f(), g13.g()).a(0.5, 0.5, 0.5))) || !this.method_10(new Class220(g13.h(), g13.f(), g13.g())).a(this.method_9(g13), false).booleanValue() || !(gK2.b(gK3 = Class490.b(g13.h(), g13.f(), g13.g()).a(0.5, 0.5, 0.5).c(Class490.b(gg3.l().h(), gg3.l().f(), gg3.l().g()))) <= 18.0)) continue;
                return gK3;
            }
        } else {
            for (Class509 gg4 : ggArray) {
                Class490 gK4;
                double d3;
                Class220 bH3 = bH2.a(gg4);
                Class509 gg5 = gg4.g();
                double d22 = gK2.b(Class490.b(bH2.d(), bH2.c(), bH2.a()).a(0.5, 0.5, 0.5));
                double d4 = gK2.b(Class490.b(bH3.d(), bH3.c(), bH3.a()).a(0.5, 0.5, 0.5));
                if (!(d22 < d3) || !(gK2.b(gK4 = Class490.b(bH3.d(), bH3.c(), bH3.a()).a(0.5, 0.5, 0.5).c(Class490.b(gg5.i(), gg5.j(), gg5.k()))) <= 18.0)) continue;
                return gK4;
            }
        }
        return null;
    }

    private Class490 method_5(Class220 bH2) {
        Class490 gK2 = this.method_4(bH2);
        if (gK2 == null && (gK2 = this.method_4(bH2.a(1, 0, 0))) == null && (gK2 = this.method_4(bH2.a(0, 0, 1))) == null && (gK2 = this.method_4(bH2.a(-1, 0, 0))) == null) {
            gK2 = this.method_4(bH2.a(0, 0, -1));
        }
        return gK2;
    }

    private float[] method_6(Class490 gK2) {
        Class363 eJ2 = Class336.k();
        double d3 = gK2.g() - eJ2.z();
        double d22 = gK2.h() - (eJ2.l() + (double)eJ2.am());
        double d32 = gK2.f() - eJ2.g();
        double d4 = Class193.e(d3 * d3 + d32 * d32);
        float f10 = (float)Math.toDegrees(Math.atan2(d32, d3)) - 90.0f;
        float f22 = (float)(-Math.toDegrees(Math.atan2(d22, d4)));
        float f32 = this.field_21.x + Class193.a(f10 - this.field_21.x);
        float f42 = this.field_21.y + Class193.a(f22 - this.field_21.y);
        return new float[]{f32, f42};
    }

    private boolean method_7() {
        return this.field_6.u() == false || Class336.k().aG().d() && this.field_10.a(Class336.k().aG());
    }

    private boolean method_8(Class424 fG2) {
        if (fG2.e() || fG2.k().e()) {
            return false;
        }
        if (fG2.g().equalsIgnoreCase("tile.cactus")) {
            return false;
        }
        return fG2.k().a(Class15.field_86);
    }

    private Class303 method_9(Class473 g12) {
        return Class336.t().a(g12);
    }

    private Class341 method_10(Class220 bH2) {
        return Class336.t().b(bH2.d(), bH2.c(), bH2.a());
    }

    public Class301 e(Class220 bH2) {
        return this.method_10(bH2).h();
    }

    private boolean method_11(Class424 fG2) {
        return fG2.d();
    }

    private int method_12() {
        Class363 eJ2 = Class336.k();
        int n = 0;
        int i = 0;
        while (i < 45) {
            if (eJ2.aY().a(i).h()) {
                Class424 fG2 = eJ2.aY().a(i).f();
                Class455 fk2 = fG2.k();
                if (fG2.k().a(Class15.field_86) && !this.method_13(fk2)) {
                    n += fG2.n();
                }
            }
            ++i;
        }
        return n;
    }

    private boolean method_13(Class455 fk2) {
        if (!this.field_7.u().booleanValue()) {
            return false;
        }
        return this.field_11.c(String.valueOf(fk2.h())) || this.field_16.contains(fk2.h());
    }
}

