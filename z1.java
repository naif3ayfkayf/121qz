/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import manthe.A5;
import manthe.CQ;
import manthe.DB;
import manthe.DD;
import manthe.V;
import manthe.b2;
import manthe.cb_0;
import manthe.de_1;
import manthe.ds_2;
import manthe.dx_1;
import manthe.dy_0;
import manthe.ei_0;
import manthe.fG;
import manthe.fQ;
import manthe.g4;
import manthe.gb_0;
import manthe.kf_0;
import manthe.kt_0;
import manthe.mD;
import manthe.nQ;
import manthe.oG;
import manthe.u5;
import manthe.uu_0;
import manthe.y5;
import org.lwjgl.input.Mouse;

public class z1
extends y5 {
    private final dy_0 N = dy_0.a(this, "LeftClicker CPS", "#.#", "", 10.0, 14.0, 17.0, 20.0);
    private final DB C = DB.a((Object)this, "Hitselect", false, "upper hand in fights");
    private final DB R = DB.a((Object)this, "Combo Mode", false, "best with the wtap");
    private final dy_0 O = dy_0.a((Object)this, "delay (Ms)", "#.#", "", 0.0, 1.0, 3.5, 6.0, 0.1, "Combo will function only if targets distance is between these values");
    private final DB M = DB.a((Object)this, "Disable click delay", true, "Disables Minecraft's delay between attacks upon missing hits");
    private final DB G = DB.a((Object)this, "Limit to items", false, "AutoClicker functions only while holding selected items");
    private final DB I = DB.a((Object)this, "Limit to items", false, "AutoClicker functions only while holding selected items");
    private final DD v = DD.a((Object)this, "autoclicker-alloweditems", "Allowed Items", DD.m, new mD("swords"));
    private final DD E = DD.a((Object)this, "autoclicker-alloweditems-right", "Allowed Items", DD.m, new mD("blocks"));
    private final dy_0 U = dy_0.a((Object)this, "Active distance", "#.#", "", 0.0, 1.0, 3.5, 6.0, 0.1, "Combo will work only if targets distance is between these values");
    private final DB H = DB.a((Object)this, "Inventory Fill", false, "AutoClicker functions while in inventory for refilling items");
    private final uu_0 w = new uu_0(this, 0, true, true);
    private final uu_0 D = new uu_0(this, 1, false, false);
    private final Queue<nQ> L = new ConcurrentLinkedQueue<nQ>();
    boolean J = false;
    boolean z = false;
    int K;
    private int u;
    private boolean A;
    private boolean F = false;

    public z1() {
        super("AutoClicker", -62703, CQ.c, "Hold attack button to automatically click \n the AC is whiteListed");
        this.R.a(this.U, this.O);
        this.a(this.R, this.U, this.O, this.C, this.N);
        if (V.c() >= 15) {
            this.a(this.M);
        }
    }

    private List<Integer> X() {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        Object[] objectArray = ds_2.k().aU().h();
        int i = 0;
        while (i < 9) {
            fG fG2 = new fG(objectArray[i]);
            if (fG2.e()) {
                arrayList.add(i);
            }
            ++i;
        }
        return arrayList;
    }

    @Override
    public void a(kf_0 kf2) {
        if (V.c() >= 15 && this.M.u().booleanValue() && cb_0.f() && ds_2.x().e()) {
            ds_2.b(0);
        }
        if (this.C.u().booleanValue() && ds_2.x().e() && ds_2.k().a8().m()) {
            gb_0 gb2 = ds_2.I();
            if (gb2.d() && gb2.g().equals(g4.f())) {
                if (cb_0.f()) {
                    ei_0 ei2 = ds_2.s().m();
                    if (!ei2.h()) {
                        uu_0.a(this.w);
                    }
                    if (this.z) {
                        uu_0.b(this.w);
                        this.z = false;
                    }
                }
                if (!this.H.u().booleanValue() || !ds_2.x().a(A5.bt)) {
                    this.J = true;
                    return;
                }
            } else if (cb_0.f()) {
                ei_0 ei3 = ds_2.s().m();
                this.z = ei3.h();
            }
        }
        this.J = false;
    }

    private boolean W() {
        return this.J;
    }

    @Override
    public void J() {
        ei_0 ei2 = ds_2.s().m();
        ei_0 ei3 = ds_2.s().s();
        ei_0.a(ei2.i(), cb_0.f());
        if (cb_0.d()) {
            uu_0.a(this.D);
        }
    }

    @Override
    public void s() {
        if (!this.A) {
            this.A = true;
            new oG(this).start();
            new b2(this).start();
        }
    }

    private boolean V() {
        if (ds_2.x().d()) {
            return true;
        }
        if (!this.U()) {
            return true;
        }
        fG fG2 = ds_2.k().a_();
        return this.v.a(fG2, true);
    }

    private boolean U() {
        return this.I.u();
    }

    public boolean T() {
        if (ds_2.k().e()) {
            return false;
        }
        return this.V();
    }

    private boolean S() {
        if (ds_2.k().e()) {
            return false;
        }
        if (!this.G.u().booleanValue()) {
            return true;
        }
        fG fG2 = ds_2.k().a_();
        return this.E.a(fG2, true);
    }

    private void b(de_1 dE2) {
        int n = Mouse.getEventX() * dE2.h() / ds_2.F();
        int n22 = dE2.f() - Mouse.getEventY() * dE2.f() / ds_2.H() - 1;
        this.L.add(new nQ(n, n22, null));
    }

    @Override
    public void b(kt_0 kt2) {
        try {
            dx_1 dX2 = ds_2.x();
            if (!dX2.a(A5.bt)) {
                return;
            }
            if (!this.L.isEmpty()) {
                nQ nQ2 = this.L.poll();
                de_1 dE2 = new de_1(dX2);
                this.a(dE2);
                this.L.clear();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void a(de_1 dE2) {
        boolean bl;
        int n = -1;
        int n22 = Mouse.getEventX() * dE2.h() / ds_2.F();
        int n32 = dE2.f() - Mouse.getEventY() * dE2.f() / ds_2.H() - 1;
        fQ fQ2 = dE2.a(n22, n32);
        int n42 = dE2.m();
        int n52 = dE2.p();
        boolean bl2 = bl = n22 < n42 || n32 < n52 || n22 >= n42 + dE2.n() || n32 >= n52 + dE2.j();
        if (fQ2.d()) {
            n = fQ2.g();
        }
        if (bl) {
            n = -1;
        }
        if (n >= 0) {
            boolean bl3 = false;
            fG fG2 = ds_2.k().aU().f();
            if (fG2.e()) {
                bl3 = true;
            }
            if (bl3) {
                int n6 = this.X().size();
                if (this.K != n && (n6 > 0 || n >= 36)) {
                    u5.a();
                    u5.d();
                    this.K = n;
                }
            }
        }
    }

    static boolean a(z1 z12) {
        return z12.W();
    }

    static boolean f(z1 z12) {
        return z12.U();
    }

    static boolean l(z1 z12) {
        return z12.V();
    }

    static boolean c(z1 z12) {
        return z12.F;
    }

    static boolean a(z1 z12, boolean bl) {
        z12.F = bl;
        return z12.F;
    }

    static DB j(z1 z12) {
        return z12.H;
    }

    static uu_0 b(z1 z12) {
        return z12.w;
    }

    static DB h(z1 z12) {
        return z12.R;
    }

    static uu_0 k(z1 z12) {
        return z12.D;
    }

    static boolean g(z1 z12) {
        return z12.S();
    }

    static List i(z1 z12) {
        return z12.X();
    }

    static void a(z1 z12, de_1 dE2) {
        z12.b(dE2);
    }

    static DB m(z1 z12) {
        return z12.R;
    }

    static dy_0 d(z1 z12) {
        return z12.N;
    }

    static dy_0 e(z1 z12) {
        return z12.O;
    }
}

