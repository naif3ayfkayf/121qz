/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import manthe.A5;
import manthe.AO;
import manthe.Ag;
import manthe.CQ;
import manthe.DB;
import manthe.cg_0;
import manthe.ds_2;
import manthe.dy_0;
import manthe.e5;
import manthe.eC;
import manthe.eJ;
import manthe.ei_0;
import manthe.eq_0;
import manthe.fG;
import manthe.fV;
import manthe.kt_0;
import manthe.n3;
import manthe.on;
import manthe.y5;
import manthe.zP;
import manthe.zY;

public class z6
extends y5 {
    private final int[] y = new int[]{313, 309, 317, 305, 301};
    private final int[] A = new int[]{311, 307, 315, 303, 299};
    private final int[] H = new int[]{310, 306, 314, 302, 298};
    private final int[] u = new int[]{312, 308, 316, 304, 300};
    private final DB J = DB.a((Object)this, "Open Inventory", true, "Opens your inventory when you can equip armor.");
    private final DB E = DB.a((Object)this, "Inventory Only", false, "Only equip armor when in inventory.");
    private final DB I = DB.a((Object)this, "Check Durability", true, "Always puts on the armor with the highest durability.");
    private final DB D = DB.a((Object)this, "Drop Equipped", false, "Drops worse equipped armor for better armor when active.");
    private final DB w = DB.a((Object)this, "Combat check", false, "Won't equip armor while in combat");
    private final dy_0 B = dy_0.a(this, "Delay", "#", "", 1.0, 100.0, 120.0, 200.0, 1.0);
    private final int x = 4;
    private final AO G = new AO();
    private final AO K = new AO();
    private final cg_0 v = new cg_0(20);
    private final Queue<n3> C = new ConcurrentLinkedQueue<n3>();
    private boolean F;
    private boolean z;

    public z6() {
        super("AutoArmor", -12399628, CQ.a, "Automatically equips armor when needed.");
        this.a(this.J, this.E, this.I, this.D, this.w, this.B);
    }

    private void a(int n, int n6, int n10, int n11) {
        this.C.add(new n3(n, n6, n10, n11));
    }

    public boolean S() {
        return this.N() && this.C.size() > 0;
    }

    @Override
    public void J() {
        super.J();
        this.z = false;
        this.F = false;
    }

    @Override
    public void b(kt_0 kt_02) {
        if (on.p.H().b(Ag.class).U() || on.p.H().b(zY.class).V() || on.p.H().b(zP.class).S() || on.p.t().c()) {
            this.C.clear();
            return;
        }
        eJ eJ2 = ds_2.k();
        if (!eJ2.bf().e() && eJ2.bf().g() != 0) {
            return;
        }
        if (this.J.u().booleanValue() && !ds_2.x().a(A5.ag) && !ds_2.x().a(A5.S)) {
            this.C.clear();
        }
        if (!this.C.isEmpty()) {
            if (this.G.a((long)this.B.t())) {
                n3 n32 = this.C.poll();
                n32.a();
                this.G.d();
            }
            return;
        }
        if (!this.a(eJ2)) {
            if (this.z) {
                eJ2.aX();
                this.F = false;
                this.z = false;
            }
            if (this.F) {
                this.z = true;
            }
            return;
        }
        if (this.w.u().booleanValue()) {
            this.v.a(eJ2);
            if (this.v.a()) {
                this.K.d();
                return;
            }
        }
        int n = 5;
        while (n < 9) {
            int n6 = this.a(n, (boolean)this.I.u());
            if (n6 != -1) {
                if (this.J.u().booleanValue() && !ds_2.x().a(A5.ag) && this.K.a(1000L)) {
                    int n10 = ds_2.s().t().i();
                    ei_0.a(n10, true);
                    ei_0.a(n10);
                    ei_0.a(n10, false);
                    this.F = true;
                    this.K.d();
                    return;
                }
                if (this.E.u().booleanValue() && !ds_2.x().a(A5.ag)) {
                    return;
                }
                if (eJ2.aY().a(n6).f().d()) {
                    if (this.D.u().booleanValue()) {
                        this.a(eJ2.aY().g(), n, 0, 0);
                        this.a(eJ2.aY().g(), -999, 0, 0);
                    } else {
                        this.a(eJ2.aY().g(), n, 0, 1);
                    }
                }
                this.a(eJ2.aY().g(), n6, 0, 1);
                if (this.F) {
                    this.z = true;
                }
            }
            ++n;
        }
        return;
    }

    private boolean a(eC eC2) {
        int n = 5;
        while (n <= 8) {
            for (int i = 9; i < 45; ++i) {
                fG fG2;
                if (!eC2.aY().a(i).f().d() || this.a(fG2 = eC2.aY().a(i).f()) == -1 || this.a(fG2) != n || this.a(n, false) == -1) continue;
                return true;
            }
            ++n;
        }
        return false;
    }

    private int e(int n) {
        eJ eJ2 = ds_2.k();
        return eJ2.aY().a(n).f().d() ? eJ2.aY().a(n).f().m() : 999;
    }

    private int a(int n, boolean bl) {
        int n6 = -1;
        eJ eJ2 = ds_2.k();
        fG fG2 = eJ2.aY().a(n).f();
        double d3 = 0.0;
        double d4 = 999.0;
        if (fG2.d()) {
            d3 = this.b(fG2);
            d4 = this.e(n);
        }
        double d5 = d3;
        double d6 = d4;
        int n10 = 9;
        while (n10 < 45) {
            fG fG3;
            if (eJ2.aY().a(n10).f().d() && this.a(fG3 = eJ2.aY().a(n10).f()) != -1 && this.a(fG3) == n) {
                double d7 = this.b(fG3);
                double d8 = this.e(n10);
                if (d7 > d5) {
                    d5 = d7;
                    n6 = n10;
                    d6 = d8;
                } else if (bl && d7 == d5 && d8 < d6) {
                    d6 = d8;
                    n6 = n10;
                }
            }
            ++n10;
        }
        return n6;
    }

    private int a(fG fG2) {
        for (int n10 : this.y) {
            if (fG2.k().h() != n10) continue;
            return 8;
        }
        for (int n10 : this.u) {
            if (fG2.k().h() != n10) continue;
            return 7;
        }
        for (int n10 : this.A) {
            if (fG2.k().h() != n10) continue;
            return 6;
        }
        int[] nArray = this.H;
        int n = nArray.length;
        int n6 = 0;
        while (n6 < n) {
            int n10;
            n10 = nArray[n6];
            if (fG2.k().h() == n10) {
                return 5;
            }
            ++n6;
        }
        return -1;
    }

    private double b(fG fG2) {
        if (fG2.d() && fG2.k().a(A5.cN)) {
            int n;
            int n6;
            fV fV2 = new fV(fG2.k());
            double d3 = fV2.m();
            int n10 = eq_0.a(e5.i().l(), fG2);
            if (n10 > 0) {
                d3 += (double)n10 * 0.1;
            }
            if ((n6 = eq_0.a(e5.j().l(), fG2)) > 0) {
                d3 += (double)n6 * 0.1;
            }
            if ((n = eq_0.a(e5.n().l(), fG2)) > 0) {
                d3 += (double)n * 0.1;
            }
            return d3 + (100.0 - d3 * 4.0) * (double)eq_0.a(0, fG2) * 4.0 * 0.0075;
        }
        return 0.0;
    }
}

