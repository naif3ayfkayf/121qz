/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.d;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import manthe.A5;
import manthe.CQ;
import manthe.Cp;
import manthe.DB;
import manthe.DE;
import manthe.DF;
import manthe.DU;
import manthe.DX;
import manthe.ae_0;
import manthe.ax_0;
import manthe.bo_0;
import manthe.bz_0;
import manthe.c2_0;
import manthe.d0_0;
import manthe.da_0;
import manthe.dm_0;
import manthe.dr_1;
import manthe.ds_0;
import manthe.ds_2;
import manthe.dx_1;
import manthe.ej_0;
import manthe.ke_0;
import manthe.kf_0;
import manthe.ng;
import manthe.nx_0;
import manthe.o7;
import manthe.on;
import manthe.pb_0;
import manthe.qD;
import manthe.r1;
import manthe.r2;
import manthe.rE;
import manthe.rc_0;
import manthe.rg_0;
import manthe.rl_0;
import manthe.ry_0;
import manthe.rz_0;
import manthe.sb_0;
import manthe.uW;
import manthe.w0;
import manthe.w2;
import manthe.w6;
import manthe.wC;
import manthe.wE;
import manthe.wF;
import manthe.wJ;
import manthe.wL;
import manthe.wM;
import manthe.wP;
import manthe.wT;
import manthe.wX;
import manthe.wY;
import manthe.we_0;
import manthe.wm_0;
import manthe.wp_0;
import manthe.wr_0;
import manthe.wv_0;
import manthe.wy_0;
import manthe.x4;
import manthe.xW;
import manthe.xn_0;
import manthe.y5;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

/*
 * Renamed from manthe.zu
 */
public class zu_0
extends y5 {
    private final static int ai = 2;
    private final static List<Cp> C = new ArrayList<Cp>();
    public static zu_0 T;
    public static Color ae;
    private static boolean N;
    private static rl_0 I;
    private final boolean ac = false;
    public int U = 0;
    public DB G = DB.a((Object)this, "Blur Background", true, "Blur the background of the GUI");
    public DB aa = DB.a((Object)this, "Rescale", true, "Rescales the GUI");
    public DB y = DB.a((Object)this, "Enable Multi-Keybinding", false, "Allows you to set multiple keys to be held together\nto toggle modules");
    public DB w = DB.a((Object)this, "GUI bind indicator", true, "Displays a message indicating your GUI keybind upon injecting.\nI.E. \"Press RSHIFT to open GUI\"");
    public DB af = new dm_0(this, this, "Smooth Font", true);
    public DB v = DB.a((Object)this, "Show Tooltips", true, "Toggles visibility of these");
    public DF X = DF.a(this, "Rainbow speed", "#.#", "", 0.1, 1.0, 10.0, 0.1, "Adjusts the speed of rainbow values");
    public DB an = DB.a(this, "Discord integration", false);
    public DB F = DB.a((Object)this, "Notifications", true, "Shows notifications");
    public DB M = DB.a((Object)this, "Toggle Alert", false, "Notifies you if a module is enabled/disabled.");
    public final pb_0 ao;
    public final pb_0 K;
    public DX aj;
    public final pb_0 O;
    public final pb_0 ad;
    public final pb_0 am;
    public DX R;
    public boolean Q = true;
    private boolean u;
    private int A = -1;
    private boolean J;
    private bz_0 L;
    private bz_0 S;
    public bz_0 B;
    public bz_0 ab;
    private bz_0 Z;
    private bz_0 al;
    private r1 D;
    private r1 x;
    private sb_0 H;
    public static wM W;
    public static xn_0 ah;
    public static boolean E;
    private static List<we_0> V;
    private static we_0 Y;
    private static DU ak;
    private boolean ag = false;
    private static ImmutableList<we_0> P;
    private static String z;

    public static void V() {
        V.clear();
        V.add(new w6());
        V.add(new wT());
        V.add(new wp_0());
        V.add(new wy_0(CQ.c));
        V.add(new wy_0(CQ.f));
        V.add(new wy_0(CQ.d));
        V.add(new wy_0(CQ.a));
        V.add(new wy_0(CQ.e));
        V.add(new wy_0(CQ.h));
        V.add(new w0());
        V.add(new wv_0());
        V.add(new wF());
        V.add(new wX());
        V.add(new wY());
        V.add(new wJ());
        V.add(new wL());
        V.add(new wC());
        V.add(new w2());
        V.add(new wr_0());
        V.add(new wm_0());
        V.add(new wE());
        V.add(new wP());
        P = ImmutableList.copyOf(V);
    }

    public zu_0() {
        super("GUI", 54, 0, CQ.b, "Shift click any module button to bind it to a key.\n(You can shift click this to bind the GUI)\nHold TAB to view modules binds.");
        T = this;
        this.A = ds_2.s().x();
        ((qD)this.af.c()).a(new ax_0(this));
        this.O = new pb_0("Floating", 0.8);
        this.ad = new pb_0("Integrated", 0.8);
        this.am = new pb_0("None", 0.8);
        this.R = DX.a((Object)this, "Search bar style", "Switch between search bar styles", this.O, this.ad, this.am, this.O);
        this.ao = new pb_0("Old theme", 0.8);
        this.K = new pb_0("New theme", 0.8);
        this.aj = DX.a((Object)this, "GUI Theme", "Switch between the old and new gui themes", this.K, this.K, this.ao);
        ((rz_0)this.aj.c()).a(new ae_0(this));
        this.F.a(new ds_0[]{this.M});
        this.a(this.aj, this.G, this.aa, this.y, this.w, this.af, this.v, this.an, this.F, this.M, this.X, this.R);
    }

    public static void a(rl_0 rl_02) {
        I = rl_02;
    }

    public static void b(rl_0 rl_02) {
        if (I != null && I.equals(rl_02)) {
            I.a(false);
            I = null;
        }
    }

    public static void X() {
        if (I != null && zu_0.T.v.u().booleanValue() && I.e()) {
            GL11.glPushMatrix();
            GL11.glTranslated(0.0, 0.0, 300.0);
            o7.b(I.t() - 1.0, I.k() - 2.0, I.t() + I.q() + 4.0, I.k() + I.b() + 2.0, 0.0, 0.0, 0.0, 0.8);
            I.c(true);
            GL11.glPopMatrix();
        }
    }

    public static void a(Cp cp) {
        C.add(cp);
    }

    public void ae() {
        this.a(this.L);
    }

    public void aj() {
        ng.d.an();
        this.a(this.S);
    }

    public void a(ry_0 ry_02) {
        this.a(this.Z);
        ng.h.a(ry_02);
    }

    @Override
    public void z() {
        super.z();
        if (this.N()) {
            if (this.aa.u().booleanValue() && this.Q) {
                this.A = ds_2.s().x();
                ds_2.s().c(2);
            }
            ds_2.a(new dx_1(d.getGuiObject()));
            this.Q = false;
        } else {
            this.Q = true;
            this.g(false);
        }
    }

    public void c(ke_0 ke_02) {
        on.p.t().r.L();
    }

    public void b(kf_0 kf_02) {
        if (ds_2.x().d() && ds_2.x().a(A5.O) && this.d()) {
            this.a(this.ab);
            this.z();
        }
        on.p.I().a(this.an.u());
        on.p.t().g();
        if (W != null && !W.b()) {
            W = null;
        }
        for (we_0 object : V) {
            object.z();
        }
        if (this.aa.u().booleanValue()) {
            if (this.A == -1) {
                this.A = ds_2.s().x();
                ds_2.s().c(2);
            }
        } else if (this.A != -1) {
            ds_2.s().c(this.A);
            this.A = -1;
        }
        if (this.U++ > 20) {
            this.U = 0;
        }
        if (kf_02.a() == da_0.b) {
            for (ds_0 ds_02 : on.p.o().a()) {
                Object object;
                if (!(ds_02 instanceof DE) || !((DE)(object = (DE)ds_02)).J()) continue;
                ((DE)object).y();
            }
            for (y5 y52 : on.p.H().e()) {
                for (ds_0 ds_03 : y52.r()) {
                    DE dE;
                    if (!(ds_03 instanceof DE) || !(dE = (DE)ds_03).J()) continue;
                    dE.y();
                }
            }
        }
    }

    public void W() {
        int n = GL11.glGetInteger(3009);
        float f10 = GL11.glGetFloat(3010);
        GL11.glAlphaFunc(516, 0.0f);
        if (ds_2.x().e() || !ds_2.x().a().getClass().isInstance(d.getGuiObject())) {
            boolean bl = this.aa.u() != false && ng.b.ar.u() != false;
            float f11 = 0.0f;
            if (bl) {
                float f12 = zu_0.ac();
                f11 = 1.0f / f12;
                GL11.glScalef((float)f12, (float)f12, (float)f12);
            }
            this.al();
            if (bl) {
                GL11.glScalef((float)f11, (float)f11, (float)f11);
            }
        }
        GL11.glAlphaFunc((int)n, (float)f10);
    }

    public static float ac() {
        d0_0 d0_02 = d0_0.a(new ds_2(), ds_2.F(), ds_2.H());
        int n = d0_02.f();
        return (float)(n == 5 ? 0.4 : (n == 4 ? 0.5 : (n == 3 ? 0.66666 : (n == 2 ? 1.0 : (n == 1 ? 2.0 : (n == 0 ? 0.5 : 1.0))))));
    }

    public Color a(Object object) {
        if (!A5.cF.isInstance(object)) {
            return null;
        }
        if (object.equals(ds_2.k())) {
            return null;
        }
        ej_0 ej_02 = new ej_0(object);
        float f10 = ej_02.a(ds_2.k());
        if (!A5.L.isInstance(object)) {
            return null;
        }
        if (on.p.N().c(ej_02.S()) && on.p.N().c.u().booleanValue()) {
            return on.p.N().e.K();
        }
        if (on.p.b().a(ej_02.S()) && on.p.b().c.u().booleanValue()) {
            return on.p.b().e.K();
        }
        return Color.WHITE;
    }

    private void al() {
        nx_0.c().d();
        if (this.ab()) {
            for (we_0 we_02 : V) {
                if (!we_02.b() || !we_02.ai()) continue;
                we_02.B();
            }
        } else {
            for (r1 r12 : on.p.F().d()) {
                if (r12.ai()) {
                    r12.c(true);
                    continue;
                }
                if (!(r12 instanceof r2)) continue;
                ((r2)r12).p(true);
            }
        }
    }

    public List<r1> Y() {
        CopyOnWriteArrayList<r1> copyOnWriteArrayList = new CopyOnWriteArrayList<r1>();
        copyOnWriteArrayList.addAll(this.al.a());
        return copyOnWriteArrayList;
    }

    public void a(d0_0 d0_02) {
        if (this.ab()) {
            this.b(d0_02);
        } else {
            this.c(d0_02);
        }
    }

    public void U() {
        double d3 = 32.0;
        double d4 = 32.0;
        double d5 = 0.0;
        UnmodifiableIterator unmodifiableIterator = P.iterator();
        while (unmodifiableIterator.hasNext()) {
            we_0 we_02 = (we_0)unmodifiableIterator.next();
            if (!we_02.ab() || !we_02.ag()) continue;
            if (d3 + we_02.e() > (double)ds_2.p().g()) {
                d3 = 24.0;
                d4 += d5 + 8.0;
                d5 = 0.0;
            }
            if (we_02.f() > d5) {
                d5 = we_02.f();
            }
            we_02.c(d3);
            we_02.a(d4);
            we_02.M();
            d3 += we_02.e() + 2.0;
        }
        return;
    }

    private void b(d0_0 d0_02) {
        we_0 we_02;
        this.af.a((Boolean)true);
        CopyOnWriteArrayList<we_0> copyOnWriteArrayList = new CopyOnWriteArrayList<we_0>();
        copyOnWriteArrayList.addAll(V);
        CopyOnWriteArrayList<we_0> copyOnWriteArrayList2 = new CopyOnWriteArrayList<we_0>();
        copyOnWriteArrayList2.addAll(copyOnWriteArrayList);
        Collections.reverse(copyOnWriteArrayList);
        Iterator iterator = copyOnWriteArrayList2.iterator();
        while (true) {
            block10: {
                we_0 we_03;
                Iterator iterator2;
                boolean bl;
                block11: {
                    block9: {
                        if (!iterator.hasNext()) break block9;
                        we_02 = (we_0)iterator.next();
                        if (!we_02.b()) continue;
                        if (!we_02.x()) break block10;
                        bl = true;
                        iterator2 = copyOnWriteArrayList.iterator();
                        break block11;
                    }
                    if (ah != null) {
                        ah.C();
                    }
                    if (W != null) {
                        boolean bl2 = W.y();
                        W.e(false);
                        W.C();
                        W.e(bl2);
                        if (W.F() != null && W.F().U()) {
                            W.F().Z();
                        }
                    }
                    break;
                }
                while (iterator2.hasNext() && !(we_03 = (we_0)iterator2.next()).equals(we_02)) {
                    if (!we_03.b() || !we_03.x()) continue;
                    bl = false;
                }
                if (bl) {
                    we_02.E();
                }
            }
            we_02.C();
        }
        iterator = copyOnWriteArrayList2.iterator();
        while (iterator.hasNext()) {
            we_02 = (we_0)iterator.next();
            if (we_02.b() && we_02.j(d0_02)) {
                we_02.aj().a(true);
                we_02.aj().C();
                continue;
            }
            we_02.aj().a(false);
        }
        return;
    }

    private void c(d0_0 d0_02) {
        List<r1> list = this.Y();
        ArrayList<rg_0> arrayList = new ArrayList<rg_0>();
        for (r1 qp2 : list) {
            if (!qp2.e()) {
                if (!qp2.ae()) continue;
                qp2.c();
                continue;
            }
            qp2.c();
            qp2.c(false);
            boolean bl = qp2.a(d0_02);
            if (bl && Keyboard.isKeyDown(62)) {
                qp2.i(d0_02);
                qp2.k(d0_02);
            }
            if (!bl) continue;
            boolean bl2 = qp2.h(d0_02);
            boolean bl3 = qp2.d(d0_02);
            String string = qp2.H();
            double d3 = ds_2.m().c(string);
            double d4 = ds_2.m().b(string);
            double d5 = bl2 ? (double)d0_02.g() - d3 : qp2.t();
            double d6 = bl3 ? (double)d0_02.h() - d4 : qp2.k();
            rg_0 rg_02 = qp2.ab();
            rg_02.a(d5 - 4.0);
            rg_02.d(d6);
            rg_02.c(rg_02.z().H() + 4.0);
            rg_02.b(10.0);
            rg_02.a(true);
            arrayList.add(rg_02);
        }
        Iterator<r1> iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            rg_0 rg_03 = (rg_0)((Object)iterator.next());
            rg_03.c();
            rg_03.c(true);
        }
        return;
    }

    public void af() {
        Iterator<we_0> iterator = V.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                zu_0.b(w6.class).aq();
                return;
            }
            we_0 we_02 = iterator.next();
            if (!we_02.af() || !we_02.b()) continue;
            d0_0 d0_02 = ds_2.p();
            we_02.a((double)d0_02.g() / 2.0 - we_02.e() / 2.0, (double)d0_02.h() / 2.0 - we_02.f() / 2.0);
        }
    }

    public void b(Object object) {
        on.p.M().aA.a(object);
        ng.f.al();
        zu_0.b(I);
        if (this.al.equals(this.ab) || this.al.equals(this.B)) {
            this.ae();
        } else if (!this.al.equals(this.L)) {
            this.ae();
            on.p.c(true);
            return;
        }
        if (this.aa.u().booleanValue() && this.A != -1) {
            ds_2.s().c(this.A);
        }
        if (on.p.H().b(zu_0.class).G.u().booleanValue()) {
            nx_0.c().b();
        }
        if (!on.p.s) {
            this.z();
        }
    }

    public boolean ad() {
        return this.Q;
    }

    public boolean Z() {
        return this.J;
    }

    public void g(boolean bl) {
        this.J = bl;
    }

    @Override
    public void k() {
        N = this.af.u();
        this.al = this.L = new bz_0(on.p.F().d());
        this.S = new bz_0(ng.d, ng.p, ng.r);
        this.B = new bz_0(ng.j);
        this.ab = new bz_0(ng.i);
        this.Z = new bz_0(ng.h);
        this.L.a().addAll(ng.a.am());
    }

    public void am() {
        int n = GL11.glGetInteger(3009);
        float f10 = GL11.glGetFloat(3010);
        GL11.glAlphaFunc(516, 0.0f);
        if (this.G.u().booleanValue()) {
            nx_0.c().f();
        } else {
            nx_0.c().b();
        }
        nx_0.c().d();
        d0_0 d0_02 = d0_0.a(new ds_2(), ds_2.F(), ds_2.H());
        dr_1 dr_12 = ds_2.m();
        String string = "v4 Ghost Edition";
        dr_12.d(string, (double)(d0_02.g() - dr_12.c(string) - 10), (double)(d0_02.h() - 10), -1);
        DU dU = new DU(0.0, 0.0, d0_02.g(), d0_02.h());
        if (ak != null && (dU.d() != ak.d() || dU.c() != ak.c())) {
            this.af();
        }
        ak = dU;
        this.a(d0_02);
        ng.f.p(false);
        if (!this.ab()) {
            zu_0.X();
        }
        GL11.glAlphaFunc((int)n, (float)f10);
    }

    public void f(boolean bl) {
        this.u = bl;
    }

    public boolean ah() {
        return this.u;
    }

    public bz_0 ak() {
        return this.al;
    }

    public void a(bz_0 bz_02) {
        if (this.al != bz_02) {
            zu_0.b(I);
        }
        this.al.a(null);
        this.al = bz_02;
    }

    public void a(r1 r12) {
        if (r12 instanceof rE || this.al == null || this.al.a() == null) {
            return;
        }
        List<r1> list = this.al.a();
        if (!list.contains(r12)) {
            return;
        }
        list.remove(r12);
        list.add(r12);
    }

    public void b(r1 r12) {
        this.x = r12;
    }

    public void a(int n, int n6, int n10) {
        block10: {
            Iterator iterator;
            uW uW2;
            block9: {
                block8: {
                    if (!this.ab()) break block8;
                    bo_0 bo_02 = o7.b();
                    uW2 = new uW(bo_02.a, bo_02.b, c2_0.a(n10));
                    if (W != null) {
                        boolean bl = !(W instanceof x4);
                        W.b(uW2);
                        if (bl) {
                            return;
                        }
                    }
                    CopyOnWriteArrayList<we_0> copyOnWriteArrayList = new CopyOnWriteArrayList<we_0>(V);
                    Collections.reverse(copyOnWriteArrayList);
                    for (we_0 we_02 : copyOnWriteArrayList) {
                        if (!we_02.b() || !we_02.aj().b() || !we_02.aj().x()) continue;
                        we_02.aj().J();
                        return;
                    }
                    iterator = copyOnWriteArrayList.iterator();
                    break block9;
                }
                r1 r12 = null;
                List<r1> list = this.Y();
                Collections.reverse(list);
                for (r1 r13 : list) {
                    r13.b(n, n6, n10);
                }
                for (r1 r13 : list) {
                    if (!r13.a(n, n6, n10)) continue;
                    r12 = r13;
                    break;
                }
                if (r12 == null) break block10;
                if (r12 instanceof rc_0 && this.x != null) {
                    this.a(this.x);
                    this.x = null;
                } else {
                    this.a(r12);
                }
                break block10;
            }
            while (iterator.hasNext()) {
                we_0 we_02;
                we_02 = (we_0)iterator.next();
                if (!we_02.b() || !we_02.q().b(uW2.a(), uW2.b())) continue;
                we_02.ac();
                we_02.b(uW2);
                break;
            }
        }
    }

    public static void a(we_0 we_02) {
        V.remove(we_02);
        V.add(we_02);
        Y = we_02;
    }

    public void aa() {
        List<r1> list = this.Y();
        Collections.reverse(list);
        for (r1 r12 : list) {
            if (!r12.e() || !r12.g()) continue;
            this.D = r12;
            break;
        }
    }

    public static List<we_0> T() {
        return V;
    }

    public r1 ao() {
        return this.D;
    }

    public sb_0 S() {
        return this.H;
    }

    public void a(sb_0 sb_02) {
        this.H = sb_02;
    }

    public void a(sb_0 sb_02, boolean bl) {
        if (bl && this.H != null && !this.H.equals(sb_02)) {
            this.H.e(false);
        }
        if (bl) {
            // empty if block
        }
    }

    public static we_0 ap() {
        return Y;
    }

    public static void e(String string) {
        we_0 we_02 = null;
        for (we_0 we_03 : V) {
            if (!(we_03 instanceof wy_0) || !((wy_0)we_03).al().equalsIgnoreCase(string)) continue;
            we_03.a(!we_03.b());
            we_02 = we_03;
        }
        if (we_02 != null) {
            we_02.ac();
        }
    }

    public static void a(Class clazz) {
        Object t = zu_0.b(clazz);
        if (t != null) {
            ((we_0)t).a(!((wM)t).b());
            ((we_0)t).ac();
        }
    }

    public static <T extends we_0> T b(Class<T> clazz) {
        we_0 we_02;
        Iterator<we_0> iterator = V.iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(we_02 = iterator.next()).getClass().getCanonicalName().equals(clazz.getCanonicalName()));
        return (T)we_02;
    }

    public static we_0 f(String string) {
        we_0 we_02;
        Iterator<we_0> iterator = V.iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!((we_02 = iterator.next()) instanceof wy_0) || !((wy_0)we_02).al().equalsIgnoreCase(string));
        return we_02;
    }

    public static void an() {
        Iterator<we_0> iterator = V.iterator();
        while (iterator.hasNext()) {
            we_0 we_02 = iterator.next();
            if (!(we_02 instanceof wy_0) || we_02 instanceof wT) continue;
            int n = ((wy_0)we_02).ao();
            if (!(we_02.Y() instanceof xW)) continue;
            ((xW)we_02.Y()).a(n);
        }
        return;
    }

    public static void a(CQ cQ) {
        Iterator<we_0> iterator = V.iterator();
        while (iterator.hasNext()) {
            we_0 we_02 = iterator.next();
            if (!zu_0.T.R.v().equals(zu_0.T.ad) && we_02 instanceof wT || !(we_02 instanceof wy_0) || !((wy_0)we_02).an().equals(cQ)) continue;
            int n = ((wy_0)we_02).ao();
            if (!(we_02.Y() instanceof xW)) continue;
            ((xW)we_02.Y()).a(n);
        }
        return;
    }

    public static boolean aq() {
        we_0 we_02;
        Iterator<we_0> iterator = V.iterator();
        do {
            if (iterator.hasNext()) continue;
            return false;
        } while (!(we_02 = iterator.next()).af() || !we_02.b());
        return true;
    }

    public boolean ab() {
        if (this.ak() != null && (this.ak().equals(this.ab) || this.ak().equals(this.B))) {
            return false;
        }
        return this.aj == null || this.aj.v().equals(this.K);
    }

    public static boolean ag() {
        return N;
    }

    static boolean e(boolean bl) {
        N = bl;
        return N;
    }

    static boolean a(zu_0 zu_02) {
        return zu_02.ag;
    }

    static boolean a(zu_0 zu_02, boolean bl) {
        zu_02.ag = bl;
        return zu_02.ag;
    }

    static {
        ae = Color.WHITE;
        zu_0.g(null);
        V = new CopyOnWriteArrayList<we_0>();
    }

    public static void g(String string) {
        z = string;
    }

    public static String ai() {
        return z;
    }
}

