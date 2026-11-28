/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import manthe.Class106;
import manthe.Class1086;
import manthe.Class1116;
import manthe.Class1221;
import manthe.Class1230;
import manthe.Class1318;
import manthe.Class133;
import manthe.Class135;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class1440;
import manthe.Class1456;
import manthe.Class15;
import manthe.Class150;
import manthe.Class151;
import manthe.Class157;
import manthe.Class169;
import manthe.Class175;
import manthe.Class192;
import manthe.Class193;
import manthe.Class204;
import manthe.Class205;
import manthe.Class255;
import manthe.Class278;
import manthe.Class28;
import manthe.Class281;
import manthe.Class331;
import manthe.Class336;
import manthe.Class356;
import manthe.Class363;
import manthe.Class390;
import manthe.Class404;
import manthe.Class424;
import manthe.Class455;
import manthe.Class740;
import manthe.Class762;
import manthe.Class769;
import manthe.Class773;
import manthe.Class774;
import manthe.Class78;
import manthe.Class903;
import manthe.Class938;
import manthe.Class947;
import manthe.Class967;
import manthe.Class971;

public class Class1462
extends Class1405 {
    public final Class151 field_0 = Class151.a(this);
    public final Class137 field_1 = Class137.a(this, "Swing range", "#.#", "", 0.0, 4.0, 6.0);
    public final Class137 field_2 = Class137.a(this, "Attack range", "#.#", "", 0.0, 3.5, 6.0);
    public final Class137 field_3 = Class137.a((Object)this, "Switch Delay", "#", "", 50.0, 400.0, 1000.0, 50.0);
    public final Class133 field_4 = Class133.a(this, "Require mouse down", false);
    public final Class133 field_5 = Class133.a(this, "Disable on Death", false);
    public final Class133 field_6 = Class133.a(this, "Show target", false);
    public final Class133 field_7 = Class133.a((Object)this, "Limit to items", false, "Killaura functions only while holding selected items");
    public final Class133 field_8 = Class133.a((Object)this, "AutoBlock", false, "Automatically blocks").d(true);
    public final Class133 field_9 = Class133.a((Object)this, "GUI Check", true, "Does not attack when inside of a GUI.");
    public final Class133 field_10 = Class133.a((Object)this, "Legit Aura", false, "Use Legit Aura instead of Blatant Aura when blatant is enabled.").d(true);
    public final Class133 field_11 = Class133.a((Object)this, "No Swing", false, "Prevents you from swinging server side.").d(true);
    public final Class133 field_12 = Class133.a((Object)this, "Perfect Swing", false, "Attacks perfectly on 1.9+ combat servers.\n(1.12.2 Only)");
    public final Class175 field_13 = Class175.a(this, "Attacks per Second", "#.#", "", 1.0, 6.0, 13.0, 20.0);
    public final Class137 field_14 = Class137.a((Object)this, "Max angle", "#", "", 1.0, 90.0, 360.0, 5.0);
    public final Class137 field_15 = Class137.a((Object)this, "Max targets", "#", "", 1.0, 1.0, 6.0, 1.0);
    private final Class947 field_16 = new Class947("Switch", new Class1456(this, "Switch"));
    private final Class947 field_17 = new Class947("Normal", new Class1440(this, "Normal"));
    private final Class150 field_18 = Class150.a((Object)this, "Blatant Mode", "Killaura mode when blatant is enabled.\nSwitch - NCP switch killaura\nNormal - Vanilla Killaura (attacks multiple entities at once)", (Class967)this.field_16, this.field_16, this.field_17);
    private final Class967 field_19 = new Class967("Distance");
    public final Class967 field_20 = new Class967("Yaw");
    public final Class967 field_21 = new Class967("Armor");
    public final Class967 field_22 = new Class967("Threat");
    public final Class967 field_23 = new Class967("Health");
    private final Class135 field_24 = Class135.a((Object)this, "killaura-alloweditems", "Allowed Items", Class135.field_0, Collections.emptyList());
    private final Random field_25 = new Random();
    private final Random field_26 = new Random();
    private final Random field_27 = new Random();
    private final Random field_28 = new Random();
    private final Color field_29 = new Color(255, 0, 0, 100);
    private final Color field_30 = new Color(255, 112, 112, 100);
    public Class967 field_31 = new Class967("Lock View");
    public Class967 field_32 = new Class967("Anti-Cheat");
    public Class967 field_33 = new Class967("Silent");
    public Class967 field_34 = new Class967("None");
    public Class150 field_35 = Class150.a((Object)this, "Aim Mode", "Aim Mode when blatant is enabled.\nSilent - Aims silently for you (server side)\nAnti-Cheat - Silent aim but bypasses\nLock View - Locks your view client side to server side angles\nNone - Does not manipulate your view angles", this.field_33, this.field_33, this.field_32, this.field_31, this.field_34);
    public Class28 field_36 = new Class28();
    public Class28 field_37 = new Class28();
    public List<Class390> field_38 = new CopyOnWriteArrayList<Class390>();
    public int field_39;
    public Class150 field_40 = Class150.a((Object)this, "Target Mode", "How Killaura should prioritize targets.\nArmor/Threat will default to Distance for non player targets.", this.field_19, this.field_19, this.field_20, this.field_21, this.field_22, this.field_23);
    private long field_41;
    private int field_42;
    private boolean field_43;
    private int field_44;
    private boolean field_45 = false;
    private static Class281[] field_46;

    public Class1462() {
        super("Killaura", -2420426, Class106.field_4, "Attack players around you\nwithout aiming at them.");
        ((Class1086)this.field_18.c()).a(new Class1230(this));
        this.field_18.a(this.field_16, this.field_11, this.field_8, this.field_3);
        this.a(this.field_0, this.field_13, this.field_3, this.field_1, this.field_2, this.field_14, this.field_15, this.field_18, this.field_40, this.field_35);
        if (Class192.c() <= 15) {
            this.a(this.field_8);
        } else {
            this.a(this.field_12);
        }
        this.a(this.field_5, this.field_4, this.field_9, this.field_6, this.field_10, this.field_11, this.field_7.a(new Class169[]{this.field_24}), this.field_24);
        ((Class1116)this.field_1.c()).a(new Class278(this));
    }

    public Class390 S() {
        if (!this.field_38.isEmpty() && this.field_38.size() - 1 >= this.field_39) {
            return this.field_38.get(this.field_39);
        }
        return null;
    }

    @Override
    public void s() {
        super.s();
        this.field_38.clear();
    }

    @Override
    public void J() {
        super.J();
        this.field_38.clear();
    }

    private boolean method_0() {
        return this.field_10.x() != false || Class336.k().d() && Class336.k().P();
    }

    @Override
    public void a(Class740 class740) {
        ((Class1405)((Class947)this.field_18.v()).f()).a(class740);
    }

    @Override
    public void b(Class769 class769) {
        boolean bl;
        Object object;
        if (this.field_1.a() < this.field_2.a()) {
            this.field_1.b(this.field_2.a() + 0.1);
        }
        if (this.field_5.u().booleanValue()) {
            if (Class336.k().j() || Class336.k().aD() <= 0.0f) {
                this.z();
                return;
            }
            Class331 class331 = Class336.i();
            if (class331.d()) {
                object = class331.f();
                if (!this.field_45 && object != null && (((String)object).toLowerCase().contains("died") || ((String)object).toLowerCase().contains("dead"))) {
                    this.field_45 = true;
                    this.z();
                    return;
                }
                if (object == null || ((String)object).equals("")) {
                    this.field_45 = false;
                }
            }
        }
        if (!this.method_0() && Class1.ib()) {
            return;
        }
        if (this.field_9.u().booleanValue() && Class336.x().d()) {
            return;
        }
        if (Class336.t().e()) {
            return;
        }
        if (this.field_4.u().booleanValue() && !Class255.f()) {
            this.field_38.clear();
            return;
        }
        boolean bl2 = Class192.c() < 23;
        object = Class336.k();
        boolean bl3 = Class192.c() > 15 && this.field_12.u().booleanValue() ? ((Class356)object).s(0.5f) == 1.0f : (bl = this.field_37.a(this.U()));
        if (!bl) {
            return;
        }
        this.T();
        Iterator<Class390> iterator = this.field_38.iterator();
        while (true) {
            double d3;
            if (!iterator.hasNext()) {
                this.field_37.d();
                return;
            }
            Class390 class390 = iterator.next();
            if (!this.a(class390) || !((d3 = (double)((Class404)object).a(class390)) <= this.field_1.a())) continue;
            if (bl2) {
                ((Class390)object).aO();
            }
            if (d3 <= this.field_2.a()) {
                Class336.K().a((Class356)object, class390);
                if (bl2) continue;
                ((Class390)object).aO();
                continue;
            }
            if (bl2) continue;
            ((Class390)object).aO();
            ((Class356)object).a4();
        }
    }

    @Override
    public void a(Class773 class773) {
        this.a(this.field_18.v().H());
        if (this.field_6.u().booleanValue() && !this.field_38.isEmpty()) {
            Class363 class363 = Class336.k();
            for (Class390 class390 : this.field_38) {
                Class390 class3902 = this.S();
                if ((double)class363.a(class390) <= this.field_2.a() && (!Class1.ib() || class3902 != null && class3902.equals(class390))) {
                    Class205.a(class390, 0.0, null, this.field_29, class773.getTicks());
                    continue;
                }
                Class205.a(class390, 0.0, null, this.field_30, class773.getTicks());
            }
        }
    }

    @Override
    public void a(Class762 class762) {
        if (this.method_0()) {
            return;
        }
        ((Class1405)((Class947)this.field_18.v()).f()).a(class762);
    }

    @Override
    public void a(Class774 class774) {
        if (this.method_0()) {
            return;
        }
        ((Class1405)((Class947)this.field_18.v()).f()).a(class774);
    }

    public long U() {
        int n;
        int n6;
        int n10 = this.field_13.v()[0].intValue();
        int n11 = n10 - (n6 = this.field_13.v()[1].intValue());
        int n12 = n = n11 <= 0 ? n6 : this.field_25.nextInt(n11) + n6 + 1;
        if (n == 0) {
            n = 1;
        }
        if (!this.field_43) {
            this.field_41 = 1000 / n;
            if (this.field_28.nextInt(4) == 1) {
                this.field_43 = true;
                this.field_44 = 1 + this.field_28.nextInt(5);
            } else if (this.field_28.nextInt(10) != 1 && this.field_28.nextInt(10) == 1) {
                this.field_43 = true;
                this.field_44 = 5 + this.field_28.nextInt(10);
            }
        }
        if (this.field_43) {
            ++this.field_42;
            if (this.field_42 >= this.field_44) {
                this.field_42 = 0;
                this.field_43 = false;
            }
        }
        boolean bl = true;
        if (this.field_26.nextInt(48) % (!bl ? 4 : 10) == 0 && !this.field_43) {
            n6 = !bl ? 50 : 25;
            n10 = !bl ? 120 : 70;
            n11 = n10 - n6;
            this.field_41 += (long)(this.field_27.nextInt(n11) + n6);
        }
        return this.field_41;
    }

    public void T() {
        this.field_38.clear();
        ArrayList arrayList = new ArrayList(Class336.t().k());
        for (Object e10 : arrayList) {
            Class390 class390;
            Class404 class404 = new Class404(e10);
            if (Class255.field_1 && class404.a(Class15.field_176) || !class404.a(Class15.field_15) || !this.a(class390 = new Class390(e10))) continue;
            this.field_38.add(class390);
        }
        if (this.field_40.v() == this.field_20) {
            this.field_38.sort(new Class1318(this, null));
        } else if (this.field_40.v() == this.field_19) {
            this.field_38.sort(new Class903(this, null));
        } else if (this.field_40.v() == this.field_22) {
            this.field_38.sort(new Class157(this, null));
        } else if (this.field_40.v() == this.field_21) {
            this.field_38.sort(new Class1221(this, null));
        } else if (this.field_40.v() == this.field_23) {
            this.field_38.sort(new Class78(this, null));
        }
        ArrayList<Class390> arrayList2 = new ArrayList<Class390>(this.field_38);
        this.field_38.clear();
        for (int i = 0; i < this.field_15.a().intValue() && i < arrayList2.size(); ++i) {
            this.field_38.add((Class390)arrayList2.get(i));
        }
    }

    private boolean method_1(Class390 class390) {
        if (!this.field_7.u().booleanValue()) {
            return this.field_0.a(class390);
        }
        Class424 class424 = Class336.k().a_();
        if (class424.e()) {
            return false;
        }
        Class455 class455 = class424.k();
        if (class455.e()) {
            return false;
        }
        return this.field_24.a(class424, true) && this.field_0.a(class390);
    }

    public boolean a(Class390 class390) {
        if (class390.e()) {
            return false;
        }
        if (class390.equals(Class336.k())) {
            return false;
        }
        if (!this.method_1(class390)) {
            return false;
        }
        if (class390.aD() <= 0.0f || class390.j()) {
            return false;
        }
        if ((double)Class336.k().a(class390) >= this.field_1.a()) {
            return false;
        }
        if (Class971.b(Class336.k(), class390) > this.field_14.a().intValue() / 2) {
            return false;
        }
        Class204 class204 = Class938.field_6.N().b(class390.S());
        if (class204 != null && !class204.c()) {
            return false;
        }
        return !class390.equals(Class336.k().m());
    }

    private float[] method_2(double d3, double d4, double d5) {
        Class363 class363 = Class336.k();
        double d6 = d3 - class363.z();
        double d7 = d4 - class363.g();
        double d8 = d5 - class363.s().l() - 1.2;
        double d10 = Class193.e(d6 * d6 + d7 * d7);
        float f10 = (float)(Math.atan2(d7, d6) * 180.0 / Math.PI) - 90.0f;
        float f11 = (float)(-(Math.atan2(d8, d10) * 180.0 / Math.PI));
        return new float[]{f10, f11};
    }

    public float[] c(Class390 class390) {
        double d3 = class390.z();
        double d4 = class390.g();
        double d5 = class390.s().l() + (double)(class390.am() / 2.0f);
        return this.method_2(130.0, d4, d5);
    }

    public float a(double d3, double d4, float f10) {
        Class363 class363 = Class336.k();
        double d5 = d3 - class363.z();
        double d6 = d4 - class363.g();
        double d7 = d6 < 0.0 && d5 < 0.0 ? 90.0 + Math.toDegrees(Math.atan(d6 / d5)) : (d6 < 0.0 && d5 > 0.0 ? -90.0 + Math.toDegrees(Math.atan(d6 / d5)) : Math.toDegrees(-Math.atan(d5 / d6)));
        return Class193.a(-(f10 - (float)d7));
    }

    static Class150 method_3(Class1462 class1462) {
        return class1462.field_18;
    }

    public static void a(Class281[] class281Array) {
        field_46 = class281Array;
    }

    public static Class281[] W() {
        return field_46;
    }

    static {
        if (Class1462.W() != null) {
            Class1462.a(new Class281[3]);
        }
    }
}

