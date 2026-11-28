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
import manthe.A5;
import manthe.CQ;
import manthe.DB;
import manthe.DX;
import manthe.V;
import manthe.Y;
import manthe.cb_0;
import manthe.cy_0;
import manthe.dj_0;
import manthe.dl_1;
import manthe.ds_2;
import manthe.dx_2;
import manthe.dy_2;
import manthe.eC;
import manthe.eJ;
import manthe.eg_1;
import manthe.ex_0;
import manthe.fS;
import manthe.g1;
import manthe.gO;
import manthe.gS;
import manthe.kS;
import manthe.kt_0;
import manthe.on;
import manthe.pJ;
import manthe.pb_0;
import manthe.y5;

public class y0
extends y5 {
    private final pb_0 C = new pb_0("Advanced");
    private final pb_0 y = new pb_0("Normal");
    private final DX u = DX.a((Object)this, "Mode", "Advanced - More likely to work on anticheats with complex bots\nNormal - More likely to work on anticheats with basic bots", this.C, this.C, this.y);
    private final DB z = DB.a((Object)this, "Remove Bots", false, "Removes bots");
    private final List<Object> A = new ArrayList<Object>();
    private final Map<Integer, Integer> B = new HashMap<Integer, Integer>();
    private final Map<Integer, Integer> w = new HashMap<Integer, Integer>();
    private Object v;
    private int D = 0;
    private int x = 0;

    public y0() {
        super("AntiBot", -16711707, CQ.f, "Prevents modules from attacking bots");
        this.a(this.u, this.z);
    }

    private void T() {
        if (this.D >= 20) {
            this.D = 0;
        }
        if (this.D++ == 0) {
            this.w.clear();
            gO gO2 = ds_2.t();
            fS fS2 = ds_2.k().bp();
            if (gO2.e() || fS2.e()) {
                return;
            }
            List list = dy_2.f().a(fS2.g());
            List list2 = ds_2.t().j();
            for (Object e10 : list) {
                if (e10 == null) continue;
                eg_1 eg_12 = new eg_1(e10);
                for (Object e11 : list2) {
                    eC eC2 = new eC(e11);
                    if (!eC2.aV().d() || !eC2.aV().equals(eg_12.f())) continue;
                    int n = Math.max(eg_12.g(), 0);
                    this.w.put(eC2.q(), n);
                }
            }
        }
    }

    private int a(eC eC2) {
        return this.w.getOrDefault(eC2.q(), -1);
    }

    public boolean a(ex_0 ex_02) {
        if (this.u.v() == this.C) {
            if (!cb_0.h) {
                return false;
            }
            if (ex_02.a(A5.u)) {
                return false;
            }
            if (ex_02.a(A5.cc)) {
                boolean bl;
                int n;
                eC eC2 = new eC(ex_02);
                if (this.a(ds_2.k()) == 1 && (n = this.a(eC2)) != -1) {
                    boolean bl2;
                    boolean bl3 = bl2 = n == 1;
                    return !bl2;
                }
                String string = eC2.h().f();
                if (this.B.getOrDefault(eC2.q(), 0) < 15) {
                    return true;
                }
                if (eC2.a1()) {
                    return true;
                }
                boolean bl4 = bl = !this.S().contains(eC2.N());
                if (string.equals("\u00a7r" + eC2.S() + "\u00a7r") || string.equals(eC2.S() + "\u00a7r") || string.contains("[NPC]")) {
                    if (bl) {
                        // empty if block
                    }
                    return bl;
                }
            }
        } else if (this.u.v() == this.y && ex_02.a(A5.cc)) {
            eC eC3 = new eC(ex_02);
            eJ eJ2 = ds_2.k();
            boolean bl = false;
            if (cb_0.h) {
                bl = eC3.aD() >= 0.0f;
            }
            return bl || eC3.l() > eJ2.l() + 3.0 && eJ2.a(eC3) < 10.0f && this.B.getOrDefault(eC3.q(), -1) < 20;
        }
        return false;
    }

    @Override
    public void a(kS kS2) {
        if (A5.cc.isAssignableFrom(kS2.getEntity().a().getClass())) {
            ++this.x;
        }
    }

    @Override
    public void b(kt_0 kt_02) {
        block22: {
            Iterator iterator;
            eJ eJ2;
            gO gO2;
            block25: {
                Object object;
                Iterator iterator2;
                boolean bl;
                Object object2;
                Object object3;
                Object object4;
                gO gO3;
                block24: {
                    block23: {
                        this.a(this.u.v().H());
                        this.T();
                        if (this.u.v() != this.C) break block23;
                        if (this.v == null || !ds_2.t().a().equals(this.v)) {
                            this.w.clear();
                            this.B.clear();
                            this.A.clear();
                            this.v = ds_2.t().a();
                        }
                        gO3 = ds_2.t();
                        if (this.D == 1) {
                            try {
                                object4 = this.B.entrySet().iterator();
                                while (object4.hasNext()) {
                                    object3 = (Map.Entry)object4.next();
                                    Integer n = (Integer)object3.getKey();
                                    object2 = ((gS)gO3).a(n);
                                    if (!((cy_0)object2).e()) continue;
                                    object4.remove();
                                }
                                object4 = gO3.k();
                                object3 = this.A.iterator();
                                while (object3.hasNext()) {
                                    if (object4.contains(object3.next())) continue;
                                    object3.remove();
                                }
                            }
                            catch (Exception exception) {
                                on.a(exception);
                            }
                        }
                        object4 = ds_2.k();
                        object3 = this.S();
                        bl = this.a((eC)object4) == 1;
                        object2 = new ArrayList();
                        iterator2 = gO3.j().iterator();
                        break block24;
                    }
                    if (this.u.v() != this.y) break block22;
                    if (this.v == null || !ds_2.t().a().equals(this.v)) {
                        this.B.clear();
                        this.v = ds_2.t().a();
                    }
                    gO2 = ds_2.t();
                    eJ2 = ds_2.k();
                    iterator = gO2.j().iterator();
                    break block25;
                }
                while (iterator2.hasNext()) {
                    boolean bl2;
                    boolean bl3;
                    double d3;
                    double d4;
                    double d5;
                    double d6;
                    eC eC2;
                    object = iterator2.next();
                    if (A5.u.isAssignableFrom(object.getClass()) || this.B.getOrDefault((eC2 = new eC(object)).q(), 0) >= 3000 && eC2.V()) continue;
                    if (((ex_0)object4).ad() > 250 && eC2.ad() <= 2 && !this.A.contains(eC2.a())) {
                        d6 = ((ex_0)object4).z() - eC2.z();
                        d5 = ((ex_0)object4).l() - eC2.g();
                        d4 = ((ex_0)object4).g() - eC2.g();
                        d3 = Y.e(d6 * d6 + d5 * d5 + d4 * d4);
                        String string = eC2.h().f();
                        bl3 = string.endsWith("\u00a7c" + eC2.S() + "\u00a7r");
                        if (Math.abs(d3) > 3.0 && ((ex_0)object4).ad() > 260 && this.x <= 12 && bl3) {
                            this.A.add(eC2.a());
                            this.B.put(eC2.q(), -20);
                        }
                    }
                    if (eC2.ad() <= 150 && ((ex_0)object4).a(eC2) < 50.0f && ((ex_0)object4).ad() > 150 && (d3 = (d6 = eC2.T() - eC2.z()) * d6 + (d5 = eC2.R() - eC2.l()) * d5 + (d4 = eC2.X() - eC2.g()) * d4) > 2.0 && d3 < 400.0 && this.A.contains(eC2.a()) && (!((ex_0)object4).ae() || ((eC)object4).a8().i()) && !eC2.P()) {
                        int n = this.B.getOrDefault(eC2.q(), 0);
                        if (n > -50000 && !eC2.ae() && eC2.h().f().contains("\u00a7c" + eC2.S() + "\u00a7r") && (double)((ex_0)object4).a(eC2) < 7.5) {
                            on.p.r().a("\u00a7cInvalid Player Spawn", eC2.h().f() + " \u00a7fmay be a fake player!", pJ.WARNING, 5000L);
                            this.B.put(eC2.q(), -999999);
                        }
                        this.B.put(eC2.q(), Math.max(n - 50, -50));
                    }
                    if (bl && object3.contains(eC2.N()) && this.a(eC2) == 1 && eC2.V() && this.B.getOrDefault(eC2.q(), 0) > 1500) continue;
                    int n = (int)Math.floor(eC2.z());
                    int n6 = (int)Math.floor(eC2.l() + (double)eC2.am());
                    int n10 = (int)Math.floor(eC2.g());
                    dl_1 dl_12 = null;
                    if (V.c() >= 23) {
                        dl_12 = gO3.a(g1.a(n, n6, n10));
                    }
                    boolean bl4 = !gO3.b(n, n6, n10).a(dl_12);
                    double d7 = eC2.R() - eC2.l();
                    double d8 = Math.abs(eC2.R() - eC2.l());
                    bl3 = this.b(n, (int)(eC2.l() - (d7 < 0.05 ? 0.45 : 0.9)), n10);
                    boolean bl5 = bl2 = bl4 && bl3;
                    if (bl2) {
                        this.B.put(eC2.q(), this.B.getOrDefault(eC2.q(), 0) + (d8 < 0.05 ? (eC2.ae() ? 1 : 3) : 1));
                    } else if (eC2.aN() <= 0 && !eC2.af() && !eC2.P() && d8 > 0.1 || eC2.ae() && (d8 == 0.0 || d8 > 0.5)) {
                        this.B.put(eC2.q(), this.B.getOrDefault(eC2.q(), 0) - (eC2.ae() ? 4 : 1));
                    }
                    String string = eC2.h().f();
                    boolean bl6 = string.endsWith("\u00a7c" + eC2.S() + "\u00a7r");
                    int n11 = this.B.getOrDefault(eC2.q(), 0);
                    if (!this.z.u().booleanValue()) continue;
                    if ((bl6 || string.equals(eC2.S())) && bl6 && !object3.contains(eC2.N()) && n11 < 0 && eC2.ae() && ((ex_0)object4).a(eC2) < 10.0f && eC2.ad() > 45) {
                        object2.add(eC2);
                        continue;
                    }
                    if (eC2.ad() <= 45 || (!eC2.ae() || n11 >= 15 || !bl6 && !string.equals(eC2.S()) && !string.equals(eC2.S() + "\u00a7r")) && eC2.V()) continue;
                    object2.add(eC2);
                }
                this.x = 0;
                if (!this.z.u().booleanValue() || object2.size() <= 0) break block22;
                iterator2 = object2.iterator();
                while (iterator2.hasNext()) {
                    object = (eC)iterator2.next();
                    gO3.a((ex_0)object);
                }
                break block22;
            }
            while (iterator.hasNext()) {
                Object e10 = iterator.next();
                eC eC3 = new eC(e10);
                if (eC3.a(A5.u)) continue;
                if (cb_0.h) {
                    if (Float.isNaN(eC3.aD()) || !(eC3.l() > eJ2.l()) || !(eJ2.a(eC3) < 10.0f)) continue;
                    gO2.a(eC3);
                    break;
                }
                gO gO4 = ds_2.t();
                int n = (int)eC3.z();
                int n12 = (int)eC3.l();
                int n13 = (int)eC3.g();
                dl_1 dl_13 = gO2.a(g1.a(n, n12, n13));
                boolean bl = gO4.b((int)eC3.z(), (int)(eC3.l() + (double)eC3.am()), (int)eC3.g()).a(dl_13);
                boolean bl7 = gO4.a((double)((int)eC3.z()), (double)((int)eC3.l()) - 0.5, (double)((int)eC3.g())).h().equals(dj_0.i());
                if (!bl7 && bl) {
                    this.B.put(eC3.q(), this.B.getOrDefault(eC3.q(), -1) + 1);
                } else {
                    this.B.put(eC3.q(), this.B.getOrDefault(eC3.q(), -1) - 1);
                }
                String string = eC3.h().f();
                if (!(eC3.l() > eJ2.l() + 3.0 && string.endsWith(eC3.S() + cb_0.v + "r") && eJ2.a(eC3) < 7.0f && this.B.getOrDefault(eC3.q(), -1) < 60) && !eC3.ae()) continue;
                if (!this.z.u().booleanValue()) break;
                gO2.a(eC3);
                break;
            }
        }
    }

    @Override
    public void J() {
        this.w.clear();
        this.B.clear();
        this.A.clear();
    }

    public boolean a(double d3, double d4, double d5) {
        gO gO2 = ds_2.t();
        boolean bl = Y.a(d4 - (double)((int)d4), 1) == 0.5;
        dl_1 dl_12 = gO2.a(g1.a(d3, d4 - (bl ? 0.0 : 0.1), d5));
        dx_2 dx_22 = dl_12.f();
        boolean bl2 = bl ? dx_22.h().equals(dj_0.i()) : !dx_22.a(dl_12) || dx_22.h().equals(dj_0.i());
        dl_1 dl_13 = gO2.a(g1.a(d3, d4 + 1.5, d5));
        return !bl2 && !dl_13.f().a(dl_13);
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

    private List<UUID> S() {
        ArrayList<UUID> arrayList = new ArrayList<UUID>();
        fS fS2 = ds_2.k().bp();
        List list = dy_2.f().a(fS2.g());
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            Object e10 = iterator.next();
            eg_1 eg_12 = new eg_1(e10);
            if (!eg_12.d()) continue;
            arrayList.add(eg_12.f().g());
        }
        return arrayList;
    }
}

