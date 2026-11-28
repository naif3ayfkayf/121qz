/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import manthe.Class106;
import manthe.Class133;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class150;
import manthe.Class192;
import manthe.Class193;
import manthe.Class255;
import manthe.Class281;
import manthe.Class301;
import manthe.Class303;
import manthe.Class336;
import manthe.Class341;
import manthe.Class342;
import manthe.Class356;
import manthe.Class363;
import manthe.Class387;
import manthe.Class404;
import manthe.Class436;
import manthe.Class473;
import manthe.Class494;
import manthe.Class498;
import manthe.Class744;
import manthe.Class769;
import manthe.Class938;
import manthe.Class956;
import manthe.Class967;

public class Class1401
extends Class1405 {
    private final Class967 field_0 = new Class967("Advanced");
    private final Class967 field_1 = new Class967("Normal");
    private final Class150 field_2 = Class150.a((Object)this, "Mode", "Advanced - More likely to work on anticheats with complex bots\nNormal - More likely to work on anticheats with basic bots", this.field_0, this.field_0, this.field_1);
    private final Class133 field_3 = Class133.a((Object)this, "Remove Bots", false, "Removes bots");
    private final List<Object> field_4 = new ArrayList<Object>();
    private final Map<Integer, Integer> field_5 = new HashMap<Integer, Integer>();
    private final Map<Integer, Integer> field_6 = new HashMap<Integer, Integer>();
    private Object field_7;
    private int field_8 = 0;
    private int field_9 = 0;

    public Class1401() {
        super("AntiBot", -16711707, Class106.field_4, "Prevents modules from attacking bots");
        this.a(this.field_2, this.field_3);
    }

    private void method_0() {
        if (this.field_8 >= 20) {
            this.field_8 = 0;
        }
        if (this.field_8++ == 0) {
            this.field_6.clear();
            Class494 class494 = Class336.t();
            Class436 class436 = Class336.k().bp();
            if (class494.e() || class436.e()) {
                return;
            }
            List list = Class342.f().a(class436.g());
            List list2 = Class336.t().j();
            for (Object e10 : list) {
                if (e10 == null) continue;
                Class387 class387 = new Class387(e10);
                for (Object e11 : list2) {
                    Class356 class356 = new Class356(e11);
                    if (!class356.aV().d() || !class356.aV().equals(class387.f())) continue;
                    int n = Math.max(class387.g(), 0);
                    this.field_6.put(class356.q(), n);
                }
            }
        }
    }

    private int method_1(Class356 class356) {
        return this.field_6.getOrDefault(class356.q(), -1);
    }

    public boolean a(Class404 class404) {
        if (this.field_2.v() == this.field_0) {
            if (!Class255.field_1) {
                return false;
            }
            if (class404.a(Class15.field_4)) {
                return false;
            }
            if (class404.a(Class15.field_3)) {
                boolean bl;
                int n;
                Class356 class356 = new Class356(class404);
                if (this.method_1(Class336.k()) == 1 && (n = this.method_1(class356)) != -1) {
                    boolean bl2;
                    boolean bl3 = bl2 = n == 1;
                    return !bl2;
                }
                String string = class356.h().f();
                if (this.field_5.getOrDefault(class356.q(), 0) < 15) {
                    return true;
                }
                if (class356.a1()) {
                    return true;
                }
                boolean bl4 = bl = !this.method_2().contains(class356.N());
                if (string.equals("\u00a7r" + class356.S() + "\u00a7r") || string.equals(class356.S() + "\u00a7r") || string.contains("[NPC]")) {
                    if (bl) {
                        // empty if block
                    }
                    return bl;
                }
            }
        } else if (this.field_2.v() == this.field_1 && class404.a(Class15.field_3)) {
            Class356 class356 = new Class356(class404);
            Class363 class363 = Class336.k();
            boolean bl = false;
            if (Class255.field_1) {
                bl = class356.aD() >= 0.0f;
            }
            return bl || class356.l() > class363.l() + 3.0 && class363.a(class356) < 10.0f && this.field_5.getOrDefault(class356.q(), -1) < 20;
        }
        return false;
    }

    @Override
    public void a(Class744 class744) {
        if (Class15.field_3.isAssignableFrom(class744.getEntity().a().getClass())) {
            ++this.field_9;
        }
    }

    @Override
    public void b(Class769 class769) {
        block22: {
            Iterator iterator;
            Class363 class363;
            Class494 class494;
            block25: {
                Object object;
                Iterator iterator2;
                boolean bl;
                Object object2;
                Object object3;
                Object object4;
                Class494 class4942;
                block24: {
                    block23: {
                        this.a(this.field_2.v().H());
                        this.method_0();
                        if (this.field_2.v() != this.field_0) break block23;
                        if (this.field_7 == null || !Class336.t().a().equals(this.field_7)) {
                            this.field_6.clear();
                            this.field_5.clear();
                            this.field_4.clear();
                            this.field_7 = Class336.t().a();
                        }
                        class4942 = Class336.t();
                        if (this.field_8 == 1) {
                            try {
                                object4 = this.field_5.entrySet().iterator();
                                while (object4.hasNext()) {
                                    object3 = (Map.Entry)object4.next();
                                    Integer n = (Integer)object3.getKey();
                                    object2 = ((Class498)class4942).a(n);
                                    if (!((Class281)object2).e()) continue;
                                    object4.remove();
                                }
                                object4 = class4942.k();
                                object3 = this.field_4.iterator();
                                while (object3.hasNext()) {
                                    if (object4.contains(object3.next())) continue;
                                    object3.remove();
                                }
                            }
                            catch (Exception exception) {
                                Class938.a(exception);
                            }
                        }
                        object4 = Class336.k();
                        object3 = this.method_2();
                        bl = this.method_1((Class356)object4) == 1;
                        object2 = new ArrayList();
                        iterator2 = class4942.j().iterator();
                        break block24;
                    }
                    if (this.field_2.v() != this.field_1) break block22;
                    if (this.field_7 == null || !Class336.t().a().equals(this.field_7)) {
                        this.field_5.clear();
                        this.field_7 = Class336.t().a();
                    }
                    class494 = Class336.t();
                    class363 = Class336.k();
                    iterator = class494.j().iterator();
                    break block25;
                }
                while (iterator2.hasNext()) {
                    boolean bl2;
                    boolean bl3;
                    double d3;
                    double d4;
                    double d5;
                    double d6;
                    Class356 class356;
                    object = iterator2.next();
                    if (Class15.field_4.isAssignableFrom(object.getClass()) || this.field_5.getOrDefault((class356 = new Class356(object)).q(), 0) >= 3000 && class356.V()) continue;
                    if (((Class404)object4).ad() > 250 && class356.ad() <= 2 && !this.field_4.contains(class356.a())) {
                        d6 = ((Class404)object4).z() - class356.z();
                        d5 = ((Class404)object4).l() - class356.g();
                        d4 = ((Class404)object4).g() - class356.g();
                        d3 = Class193.e(d6 * d6 + d5 * d5 + d4 * d4);
                        String string = class356.h().f();
                        bl3 = string.endsWith("\u00a7c" + class356.S() + "\u00a7r");
                        if (Math.abs(d3) > 3.0 && ((Class404)object4).ad() > 260 && this.field_9 <= 12 && bl3) {
                            this.field_4.add(class356.a());
                            this.field_5.put(class356.q(), -20);
                        }
                    }
                    if (class356.ad() <= 150 && ((Class404)object4).a(class356) < 50.0f && ((Class404)object4).ad() > 150 && (d3 = (d6 = class356.T() - class356.z()) * d6 + (d5 = class356.R() - class356.l()) * d5 + (d4 = class356.X() - class356.g()) * d4) > 2.0 && d3 < 400.0 && this.field_4.contains(class356.a()) && (!((Class404)object4).ae() || ((Class356)object4).a8().i()) && !class356.P()) {
                        int n = this.field_5.getOrDefault(class356.q(), 0);
                        if (n > -50000 && !class356.ae() && class356.h().f().contains("\u00a7c" + class356.S() + "\u00a7r") && (double)((Class404)object4).a(class356) < 7.5) {
                            Class938.field_6.r().a("\u00a7cInvalid Player Spawn", class356.h().f() + " \u00a7fmay be a fake player!", Class956.WARNING, 5000L);
                            this.field_5.put(class356.q(), -999999);
                        }
                        this.field_5.put(class356.q(), Math.max(n - 50, -50));
                    }
                    if (bl && object3.contains(class356.N()) && this.method_1(class356) == 1 && class356.V() && this.field_5.getOrDefault(class356.q(), 0) > 1500) continue;
                    int n = (int)Math.floor(class356.z());
                    int n6 = (int)Math.floor(class356.l() + (double)class356.am());
                    int n10 = (int)Math.floor(class356.g());
                    Class303 class303 = null;
                    if (Class192.c() >= 23) {
                        class303 = class4942.a(Class473.a(n, n6, n10));
                    }
                    boolean bl4 = !class4942.b(n, n6, n10).a(class303);
                    double d7 = class356.R() - class356.l();
                    double d8 = Math.abs(class356.R() - class356.l());
                    bl3 = this.b(n, (int)(class356.l() - (d7 < 0.05 ? 0.45 : 0.9)), n10);
                    boolean bl5 = bl2 = bl4 && bl3;
                    if (bl2) {
                        this.field_5.put(class356.q(), this.field_5.getOrDefault(class356.q(), 0) + (d8 < 0.05 ? (class356.ae() ? 1 : 3) : 1));
                    } else if (class356.aN() <= 0 && !class356.af() && !class356.P() && d8 > 0.1 || class356.ae() && (d8 == 0.0 || d8 > 0.5)) {
                        this.field_5.put(class356.q(), this.field_5.getOrDefault(class356.q(), 0) - (class356.ae() ? 4 : 1));
                    }
                    String string = class356.h().f();
                    boolean bl6 = string.endsWith("\u00a7c" + class356.S() + "\u00a7r");
                    int n11 = this.field_5.getOrDefault(class356.q(), 0);
                    if (!this.field_3.u().booleanValue()) continue;
                    if ((bl6 || string.equals(class356.S())) && bl6 && !object3.contains(class356.N()) && n11 < 0 && class356.ae() && ((Class404)object4).a(class356) < 10.0f && class356.ad() > 45) {
                        object2.add(class356);
                        continue;
                    }
                    if (class356.ad() <= 45 || (!class356.ae() || n11 >= 15 || !bl6 && !string.equals(class356.S()) && !string.equals(class356.S() + "\u00a7r")) && class356.V()) continue;
                    object2.add(class356);
                }
                this.field_9 = 0;
                if (!this.field_3.u().booleanValue() || object2.size() <= 0) break block22;
                iterator2 = object2.iterator();
                while (iterator2.hasNext()) {
                    object = (Class356)iterator2.next();
                    class4942.a((Class404)object);
                }
                break block22;
            }
            while (iterator.hasNext()) {
                Object e10 = iterator.next();
                Class356 class356 = new Class356(e10);
                if (class356.a(Class15.field_4)) continue;
                if (Class255.field_1) {
                    if (Float.isNaN(class356.aD()) || !(class356.l() > class363.l()) || !(class363.a(class356) < 10.0f)) continue;
                    class494.a(class356);
                    break;
                }
                Class494 class4943 = Class336.t();
                int n = (int)class356.z();
                int n12 = (int)class356.l();
                int n13 = (int)class356.g();
                Class303 class303 = class494.a(Class473.a(n, n12, n13));
                boolean bl = class4943.b((int)class356.z(), (int)(class356.l() + (double)class356.am()), (int)class356.g()).a(class303);
                boolean bl7 = class4943.a((double)((int)class356.z()), (double)((int)class356.l()) - 0.5, (double)((int)class356.g())).h().equals(Class301.i());
                if (!bl7 && bl) {
                    this.field_5.put(class356.q(), this.field_5.getOrDefault(class356.q(), -1) + 1);
                } else {
                    this.field_5.put(class356.q(), this.field_5.getOrDefault(class356.q(), -1) - 1);
                }
                String string = class356.h().f();
                if (!(class356.l() > class363.l() + 3.0 && string.endsWith(class356.S() + Class255.field_3 + "r") && class363.a(class356) < 7.0f && this.field_5.getOrDefault(class356.q(), -1) < 60) && !class356.ae()) continue;
                if (!this.field_3.u().booleanValue()) break;
                class494.a(class356);
                break;
            }
        }
    }

    @Override
    public void J() {
        this.field_6.clear();
        this.field_5.clear();
        this.field_4.clear();
    }

    public boolean a(double d3, double d4, double d5) {
        Class494 class494 = Class336.t();
        boolean bl = Class193.a(d4 - (double)((int)d4), 1) == 0.5;
        Class303 class303 = class494.a(Class473.a(d3, d4 - (bl ? 0.0 : 0.1), d5));
        Class341 class341 = class303.f();
        boolean bl2 = bl ? class341.h().equals(Class301.i()) : !class341.a(class303) || class341.h().equals(Class301.i());
        Class303 class3032 = class494.a(Class473.a(d3, d4 + 1.5, d5));
        return !bl2 && !class3032.f().a(class3032);
    }

    public boolean b(double d3, double d4, double d5) {
        double[][] dArrayArray;
        boolean bl = false;
        for (double[] dArray : dArrayArray = new double[][]{{0.0, 0.0}, {-0.35, -0.35}, {-0.35, 0.35}, {0.35, 0.35}, {0.35, -0.35}}) {
            double d6 = dArray[0];
            double d7 = d6 + d3;
            double d8 = dArray[1];
            double d10 = d8 + d5;
            if (!this.a(d7, d4, d10)) continue;
            bl = true;
            break;
        }
        return bl;
    }

    private List<UUID> method_2() {
        ArrayList<UUID> arrayList = new ArrayList<UUID>();
        Class436 class436 = Class336.k().bp();
        List list = Class342.f().a(class436.g());
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            Object e10 = iterator.next();
            Class387 class387 = new Class387(e10);
            if (!class387.d()) continue;
            arrayList.add(class387.f().g());
        }
        return arrayList;
    }
}

