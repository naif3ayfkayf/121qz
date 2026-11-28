/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import manthe.A5;
import manthe.U;
import manthe.V;
import manthe.fG;
import manthe.fk_0;
import manthe.g9;
import manthe.ga;
import manthe.gz_0;
import manthe.wE;
import manthe.wM;
import manthe.wt_0;
import manthe.wx_0;

public class wA
extends wx_0 {
    private final List<fG> W = Arrays.asList(new U(276).a(), new U(278).a(), new U(279).a(), new U(261).a(), new U(364).a(), new U(368).a(), new U(332).a(), new U(344).a(), new U(346).a(), new U(322).a(), new U(322).a(1).a(), new U(326).a(), new U(327).a(), new U(373).a(16421).a(), new U(373).a(16449).a(), new U(373).a(8258).a(), new U(373).a(8259).a(), new U(373).a(16388).a(), new U(282).a(), new U(1).a());
    private List<fG> X = new ArrayList<fG>();
    private wE V;

    public wA(wE wE2) {
        this.V = wE2;
        this.P = false;
        this.W().e(false);
        this.W().c(false);
        this.W().b(false);
        this.a(false);
        this.ak();
        this.m();
    }

    /*
     * Unable to fully structure code
     */
    private void ak() {
        var1_1 = fk_0.j().f().iterator();
        block0: while (true) {
            if (!var1_1.hasNext()) {
                return;
            }
            var2_2 = var1_1.next();
            if (manthe.V.c() == 13) {
                var3_3 = fk_0.j().a(var2_2);
            } else {
                var4_4 = new gz_0(var2_2);
                var3_3 = fk_0.j().a(var4_4.a());
            }
            if (!A5.cg.isInstance(var3_3)) continue;
            var4_4 = new fk_0(var3_3);
            var5_5 = new ArrayList<E>();
            if (manthe.V.c() >= 23) {
                var5_5 = (List)g9.f().a();
            }
            var4_4.a((fk_0)var4_4, var5_5);
            var6_6 = var5_5.iterator();
            while (true) {
                if (var6_6.hasNext()) ** break;
                continue block0;
                var7_7 = var6_6.next();
                var8_8 = new fG(var7_7);
                if (var8_8.k().h() == 62) continue;
                this.X.add(var8_8);
            }
            break;
        }
    }

    public void m() {
        this.J();
        List<fG> list = this.V.n() != null && this.V.n().length() > 0 ? this.n() : this.W;
        int n = 0;
        while (n < list.size()) {
            int n6 = n;
            this.a((wM)new wt_0(wA.b.m, wA.b.y, list.get(n)).c(new ga(this, list, n6)), n > 0 && (n + 1) % 9 == 0 ? "wrap" : "");
            ++n;
        }
        return;
    }

    public List<fG> n() {
        ArrayList<fG> arrayList = new ArrayList<fG>();
        Iterator<fG> iterator = this.X.iterator();
        while (iterator.hasNext()) {
            fG fG2 = iterator.next();
            if (!fG2.j().toLowerCase(Locale.ROOT).contains(this.V.n().toLowerCase(Locale.ROOT))) continue;
            arrayList.add(fG2);
        }
        return arrayList;
    }

    @Override
    public void V() {
    }

    @Override
    public void K() {
    }

    @Override
    public String ad() {
        return "hotbarbrowser";
    }

    static wE a(wA wA2) {
        return wA2.V;
    }
}

