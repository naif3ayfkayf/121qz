/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Collections;
import manthe.A5;
import manthe.AO;
import manthe.CQ;
import manthe.DB;
import manthe.DD;
import manthe.aa_0;
import manthe.df_1;
import manthe.ds_2;
import manthe.dy_0;
import manthe.e5;
import manthe.eJ;
import manthe.eq_0;
import manthe.f3;
import manthe.fE;
import manthe.fG;
import manthe.fI;
import manthe.fV;
import manthe.fb_0;
import manthe.fh_0;
import manthe.gk_0;
import manthe.kt_0;
import manthe.on;
import manthe.pf_0;
import manthe.qk_0;
import manthe.y5;
import manthe.z6;
import manthe.zP;
import manthe.zY;

public class Ag
extends y5 {
    private final int[] w = new int[]{313, 309, 317, 305, 301};
    private final int[] y = new int[]{311, 307, 315, 303, 299};
    private final int[] A = new int[]{310, 306, 314, 302, 298};
    private final int[] E = new int[]{312, 308, 316, 304, 300};
    private final DB z = DB.a((Object)this, "Check in Menu", false, "This will attempt to ignore Menus such as\nServer selectors, and settings inventory menus\nThis may not work 100% on all servers");
    private final DB F = DB.a((Object)this, "Best Only", true, "Only takes an item if it is better than what you have equipped.");
    private final DB G = DB.a((Object)this, "Keep open", false, "Keep chest open after clearing");
    private final DB v = DB.a((Object)this, "Shuffle", false, "Take items in a random order");
    private final dy_0 D = dy_0.a(this, "Click Delay", "#", "", 0.0, 150.0, 200.0, 300.0, 5.0);
    private final DD B = DD.a((Object)this, "cheatsteal-blacklisted", "Blacklisted", DD.n, Collections.emptyList());
    private final AO x = new AO();
    boolean C = false;
    private int u = -1;

    public Ag() {
        super("ChestSteal", -208, CQ.e, "Take items upon opening a chest");
        this.a(this.z, this.F, this.G, this.v, this.D, this.B);
    }

    public boolean U() {
        return this.N() && this.C;
    }

    @Override
    public void b(kt_0 kt_02) {
        if (on.p.H().b(z6.class).S() || on.p.H().b(zY.class).V() || on.p.H().b(zP.class).S() || on.p.t().c()) {
            this.C = false;
            return;
        }
        if (ds_2.x().a(A5.aN)) {
            int n;
            df_1 df_12 = new df_1(ds_2.x());
            if (this.z.u().booleanValue() && !this.a(df_12)) {
                this.C = false;
                return;
            }
            eJ eJ2 = ds_2.k();
            if (!this.G.u().booleanValue() && this.S()) {
                eJ2.aX();
                this.C = false;
                return;
            }
            ArrayList<Integer> arrayList = new ArrayList<Integer>();
            f3 f32 = df_12.r();
            for (n = 0; n < f32.h(); ++n) {
                fG fG2 = f32.a(n);
                if (fG2.e() || fG2.toString().contains("tile.air") || this.B.a(fG2, true) || this.F.u().booleanValue() && this.d(fG2)) continue;
                arrayList.add(n);
            }
            if (!arrayList.isEmpty()) {
                if (this.v.u().booleanValue()) {
                    Collections.shuffle(arrayList);
                    arrayList.sort(new qk_0(this.u));
                }
                n = (Integer)arrayList.get(0);
                int n6 = this.a(this.u, n);
                if (this.x.a(aa_0.a(this.D) + n6)) {
                    this.C = true;
                    ds_2.K().a(df_12.l().g(), n, 0, 1, eJ2);
                    this.u = n;
                    this.x.d();
                }
            } else {
                this.C = false;
                if (!this.G.u().booleanValue() && this.x.a(aa_0.a(this.D))) {
                    eJ2.aX();
                }
            }
        }
    }

    private int a(int n, int n6) {
        int n10 = n6 % 9;
        int n11 = (n6 - n10) / 9;
        int n12 = n % 9;
        int n13 = (n - n12) / 9;
        double d3 = pf_0.a(n10, n11, n12, n13);
        if (d3 < 3.0) {
            d3 = 0.0;
        }
        return (int)(d3 * 30.0);
    }

    private boolean a(df_1 df_12) {
        f3 f32 = df_12.r();
        String string = df_12.r().g();
        String string2 = gk_0.a("container.chest", new Object[0]).g().toLowerCase();
        String string3 = gk_0.a("container.chestDouble", new Object[0]).g().toLowerCase();
        return !f32.f() || string.equalsIgnoreCase(string2) || string.equalsIgnoreCase(string3);
    }

    private boolean d(fG fG2) {
        if (fG2.k().d() && fG2.k().a(A5.bO)) {
            return this.a(fG2) <= this.T();
        }
        if (fG2.k().d() && fG2.k().a(A5.cN)) {
            if (this.b(fG2) == -1) {
                return true;
            }
            if (this.b(fG2) != -1) {
                return !this.a(this.b(fG2), fG2);
            }
        }
        if (fG2.k().d() && fG2.k().a(A5.dx)) {
            return this.c(fG2);
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean a(int n, fG fG2) {
        eJ eJ2 = ds_2.k();
        if (fG2.e()) return false;
        if (fG2.k().e()) {
            return false;
        }
        fV fV2 = new fV(fG2.k().a());
        if (n == 8 && fG2.g().contains("boots")) {
            fG fG3 = new fG(eJ2.aU().g()[0]);
            if (fG3.e()) return true;
            if (this.e(fG2) + (double)fV2.m() > this.e(fG3) + (double)new fV(fG2.k()).m()) return true;
            return false;
        }
        if (n == 7 && fG2.g().contains("leggings")) {
            fG fG4 = new fG(eJ2.aU().g()[1]);
            if (fG4.e()) return true;
            if (this.e(fG2) + (double)fV2.m() > this.e(fG4) + (double)new fV(fG2.k()).m()) return true;
            return false;
        }
        if (n == 6 && fG2.g().contains("chestplate")) {
            fG fG5 = new fG(eJ2.aU().g()[2]);
            if (fG5.e()) return true;
            if (this.e(fG2) + (double)fV2.m() > this.e(fG5) + (double)new fV(fG2.k()).m()) return true;
            return false;
        }
        if (n != 5) return false;
        if (!fG2.g().contains("helmet")) return false;
        fG fG6 = new fG(eJ2.aU().g()[3]);
        if (fG6.e()) return true;
        if (this.e(fG2) + (double)fV2.m() > this.e(fG6) + (double)new fV(fG2.k()).m()) return true;
        return false;
    }

    private int b(fG fG2) {
        for (int n10 : this.w) {
            if (fG2.k().h() != n10) continue;
            return 8;
        }
        for (int n10 : this.E) {
            if (fG2.k().h() != n10) continue;
            return 7;
        }
        for (int n10 : this.y) {
            if (fG2.k().h() != n10) continue;
            return 6;
        }
        int[] nArray = this.A;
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

    private double e(fG fG2) {
        if (fG2.d() && fG2.k().a(A5.cN)) {
            fV fV2 = new fV(fG2.k());
            int n = fV2.m();
            return (double)n + (double)((100 - n * 4) * eq_0.a(0, fG2) * 4) * 0.0075;
        }
        return 0.0;
    }

    private boolean S() {
        fI fI2 = ds_2.k().aY();
        int n = 9;
        while (n <= 44) {
            fG fG2 = fI2.a(n).f();
            if (fG2.e() || fG2.toString().contains("tile.air")) {
                return false;
            }
            ++n;
        }
        return true;
    }

    private float T() {
        eJ eJ2 = ds_2.k();
        float f10 = 0.0f;
        int n = 0;
        while (n < 45) {
            fG fG2;
            if (eJ2.aY().a(n).h() && (fG2 = eJ2.aY().a(n).f()).k().d() && fG2.k().a(A5.bO) && this.a(fG2) > f10) {
                f10 = this.a(fG2);
            }
            ++n;
        }
        return f10;
    }

    private boolean c(fG fG2) {
        if (fG2.k().d() && fG2.k().a(A5.dx)) {
            fh_0 fh_02 = new fh_0(fG2.k().a());
            if (fh_0.d(fG2)) {
                for (Object e10 : fh_02.c(fG2)) {
                    fE fE2 = new fE(e10);
                    if (fE2.g() != 19 && fE2.g() != 7 && fE2.g() != 2 && fE2.g() != 18 && fE2.g() != 15) continue;
                    return true;
                }
            }
        }
        return false;
    }

    private float a(fG fG2) {
        if (!fG2.k().e() && fG2.k().a(A5.bO)) {
            fb_0 fb_02 = new fb_0(fG2.k().a());
            return (float)eq_0.a(e5.f().l(), fG2) * 1.25f + (fb_02.l() + 1.0f) + (float)eq_0.a(e5.g().l(), fG2) * 0.01f;
        }
        return 0.0f;
    }
}

