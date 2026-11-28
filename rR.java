/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.A5;
import manthe.D7;
import manthe.U;
import manthe.V;
import manthe.d0_0;
import manthe.ds_2;
import manthe.fG;
import manthe.fk_0;
import manthe.g9;
import manthe.gz_0;
import manthe.my_0;
import manthe.nj_0;
import manthe.pd;
import manthe.r1;
import manthe.r6;
import manthe.rM;
import manthe.rf_0;
import manthe.rg_0;
import manthe.rl_0;
import manthe.ry_0;
import manthe.s1;
import manthe.sb_0;
import manthe.uA;
import manthe.vx_0;

public class rR
extends r1 {
    private final HashMap<rM, rf_0> ai = new HashMap();
    private final List<rM> as = new ArrayList<rM>();
    private final rf_0 ar = new rf_0(false);
    private final HashMap<String, rM> ap = new HashMap();
    private final List<U> ag = Arrays.asList(new U(276), new U(278), new U(279), new U(261), new U(364), new U(368), new U(332), new U(344), new U(346), new U(322), new U(322).a(1), new U(326), new U(327), new U(373).a(16421), new U(373).a(16449), new U(373).a(8258), new U(373).a(8259), new U(373).a(16388), new U(282), new U(1));
    rl_0 ak;
    private rf_0 al;
    private rf_0 am;
    private rf_0 aq;
    private rf_0 ae;
    private rf_0 ah;
    private rM ao;
    private int aj = 0;
    private sb_0 an;
    private ry_0 at;
    private static int af;

    public rR() {
        super("Hotbar editor", false);
        this.aj().b(new Color(45, 45, 45, 200));
        this.aj().a(new D7(0.0, 5.0, 5000, 1, new pd(5, 5, 5, 5)));
        this.aj().b(145.0);
        this.c(300.0);
        this.b(20.0);
        this.am();
        this.as();
        this.al();
        this.at();
    }

    private void ao() {
        this.ar.J();
        Iterator<U> iterator = this.ag.iterator();
        while (iterator.hasNext()) {
            U u = iterator.next();
            rM rM2 = this.c(0);
            rM2.a(u);
            this.ar.b(rM2);
        }
        return;
    }

    public void a(ry_0 ry_02) {
        this.at = ry_02;
        this.ar();
        List<U> list = ry_02.a();
        if (list.size() == 9) {
            for (int i = 0; i < this.as.size(); ++i) {
                rM rM2 = this.as.get(i);
                U u = list.get(i);
                rM2.a(u);
            }
        }
        this.d(0);
    }

    private void ar() {
        int n = 0;
        while (n < this.as.size()) {
            rM rM2 = this.as.get(n);
            rM2.B();
            ++n;
        }
        return;
    }

    /*
     * Unable to fully structure code
     */
    private void at() {
        var1_1 = fk_0.j().f().iterator();
        block0: while (true) {
            if (!var1_1.hasNext()) {
                return;
            }
            if (V.c() == 13) {
                var3_3 = (String)var1_1.next();
                var2_2 = fk_0.j().a(var3_3);
            } else {
                var3_3 = new gz_0(var1_1.next());
                var2_2 = fk_0.j().a(var3_3.a());
            }
            if (!A5.cg.isInstance(var2_2)) continue;
            var3_3 = new fk_0(var2_2);
            var4_4 = new ArrayList<E>();
            if (V.c() >= 23) {
                var4_4 = (List)g9.f().a();
            }
            var3_3.a((fk_0)var3_3, var4_4);
            var5_5 = var4_4.iterator();
            while (true) {
                if (var5_5.hasNext()) ** break;
                continue block0;
                var6_6 = var5_5.next();
                var7_7 = this.c(var3_3.h());
                var8_8 = new fG(var6_6);
                var7_7.a(var8_8);
                var9_9 = var7_7.C().j().toLowerCase();
                this.ap.put(var9_9, var7_7);
            }
            break;
        }
    }

    private void as() {
        this.al = new rf_0(true);
        this.al.a(new D7(2.0, 0.0, 1, 9, new pd(2, 2, 2, 2)));
        this.al.j(false);
        this.al.b(new Color(45, 45, 45, 240));
        this.al.b(35.0);
        this.al.c(305.0);
        int n = 0;
        while (true) {
            if (n >= 9) {
                this.d(0);
                this.d(this.al);
                return;
            }
            rM rM2 = new rM(0, true);
            rM2.j(false);
            rM2.b(22.0);
            rM2.c(22.0);
            rM2.b(Color.BLACK);
            rf_0 rf_02 = new rf_0(false);
            rf_02.a(new D7(0.0, 0.0, 1, 1, new pd(0, 0, 0, 0)));
            rf_02.b(22.0);
            rf_02.c(22.0);
            rf_02.b(rM2);
            this.ai.put(rM2, rf_02);
            this.al.b(rf_02);
            this.as.add(rM2);
            int n6 = n++;
            rM2.a(new vx_0(this, n6, rM2));
        }
    }

    private void al() {
        rf_0 rf_02 = new rf_0(false);
        rf_02.a(new D7(2.0, 0.0, 1, 2, new pd(0, 60, 0, 0)));
        rf_02.c(305.0);
        rf_02.b(20.0);
        rg_0 rg_02 = new rg_0("Save & Exit", true);
        rg_02.c(100.0);
        rg_02.b(20.0);
        rg_02.j(false);
        rf_02.b(rg_02);
        rg_02.a(new nj_0(this));
        this.d(rf_02);
    }

    private rM c(int n) {
        rM rM2 = new rM(n, true);
        rM2.j(false);
        rM2.b(22.0);
        rM2.c(22.0);
        rM2.b(Color.BLACK);
        rM2.a(new uA(this, rM2));
        return rM2;
    }

    private void a(String string) {
        if ((string = string.toLowerCase()).equals("")) {
            this.ao();
            return;
        }
        this.ar.J();
        Iterator<Map.Entry<String, rM>> iterator = this.ap.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, rM> entry = iterator.next();
            String string2 = entry.getKey();
            if (!string2.contains(string)) continue;
            this.ar.b(entry.getValue());
        }
        return;
    }

    private void aq() {
        this.ae = new rf_0(true);
        this.ae.a(new D7(0.0, 0.0, 5000, 1, new pd(0, 0, 0, 0)));
        this.ae.j(false);
        this.ae.b(new Color(45, 45, 45, 240));
        this.ae.b(100.0);
        this.ae.c(150.0);
        rf_0 rf_02 = new rf_0(false);
        rf_02.a(new D7(2.0, 0.0, 1, 2, new pd(0, 0, 0, 0)));
        this.an = new s1(this);
        this.an.c(100.0);
        this.an.b(12.0);
        this.an.a("Search item name");
        rf_02.b(this.an);
        this.ae.b(rf_02);
        r6 r62 = new r6(false);
        r62.b(88.0);
        this.ar.a(new D7(2.0, 2.0, 5000, 6, new pd(2, 2, 2, 2)));
        r62.d(this.ar);
        this.ae.b(r62);
        this.ao();
    }

    private void ap() {
        this.aq = new rf_0(true);
        this.aq.a(new D7(0.0, 0.0, 2, 1, new pd(0, 0, 0, 0)));
        this.aq.j(false);
        this.aq.b(new Color(45, 45, 45, 240));
        this.aq.b(100.0);
        this.aq.c(68.0);
        this.ak = new rl_0("", my_0.c, 1.0);
        this.ak.b(12.0);
        this.ak.c(68.0);
        this.aq.b(this.ak);
        this.ah = new rf_0(false);
        this.ah.a(new D7(0.0, 0.0, 1, 1, new pd(0, 0, 0, 0)));
        this.aq.b(this.ah);
    }

    private void e(int n) {
        if (this.at == null) {
            return;
        }
        List<U> list = this.at.a();
        U u = list.get(n);
        this.ak.a("Slot " + (n + 1));
        this.ah.J();
        this.ah.b(u.d());
    }

    private void am() {
        this.am = new rf_0(false);
        this.am.b(150.0);
        this.am.c(300.0);
        this.am.a(new D7(5.0, 0.0, 1, 2, new pd(0, 0, 0, 0)));
        this.ap();
        this.aq();
        this.am.b(this.aq);
        this.am.b(this.ae);
        this.d(this.am);
    }

    private void d(int n) {
        this.aj = n;
        this.ao = this.as.get(n);
        int n6 = 0;
        while (true) {
            if (n6 >= this.as.size()) {
                this.e(n);
                return;
            }
            rM rM2 = this.as.get(n6);
            if (n6 != n) {
                rM2.e(0.0);
                rM2.a(a);
            } else {
                rM2.a(Color.BLACK);
            }
            ++n6;
        }
    }

    @Override
    public void c() {
        this.al.b(new Color(45, 45, 45, 150));
        this.d(false);
        this.f(false);
        this.Z().a(false);
        d0_0 d0_02 = ds_2.p();
        this.a((double)(d0_02.g() / 2) - this.q() / 2.0);
        this.d((double)(d0_02.h() / 2) - this.b() / 2.0);
        this.am.b(100.0);
        this.am.c(222.0);
        this.ak.c(68.0);
        super.c();
    }

    @Override
    public void c(boolean bl) {
        super.c(false);
    }

    static void b(rR rR2, int n) {
        rR2.d(n);
    }

    static ry_0 e(rR rR2) {
        return rR2.at;
    }

    static void b(rR rR2) {
        rR2.ar();
    }

    static rM d(rR rR2) {
        return rR2.ao;
    }

    static int a(rR rR2) {
        return rR2.aj;
    }

    static void a(rR rR2, int n) {
        rR2.e(n);
    }

    static sb_0 c(rR rR2) {
        return rR2.an;
    }

    static void a(rR rR2, String string) {
        rR2.a(string);
    }

    public static void b(int n) {
        af = n;
    }

    public static int an() {
        return af;
    }

    public static int au() {
        int n = rR.an();
        if (n == 0) {
            return 24;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException a(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (rR.au() != 0) {
            rR.b(68);
        }
    }
}

