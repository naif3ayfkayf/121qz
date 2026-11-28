/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import manthe.CQ;
import manthe.bz_2;
import manthe.nm_0;
import manthe.on;
import manthe.wM;
import manthe.we_0;
import manthe.wz_0;
import manthe.xW;
import manthe.xg_0;
import manthe.y5;
import manthe.zu_0;

/*
 * Renamed from manthe.wy
 */
public class wy_0
extends we_0
implements bz_2 {
    private String aa;
    private CQ Z;
    protected xW Y;
    private boolean V;
    private y5 X;
    private static int[] W;

    public wy_0(CQ cQ) {
        this.aa = cQ.H();
        this.Z = cQ;
        if (cQ.equals(CQ.b)) {
            return;
        }
        this.a(wy_0.b.k);
        this.c(200.0);
        this.a(100.0);
        this.W().e(false);
        this.W().b("wrap");
        this.ap();
        this.a(false);
    }

    public void ap() {
        this.Y = new xW(this, "new" + this.aa.toLowerCase(), this.aa);
        this.a(this.Y);
        ArrayList<y5> arrayList = new ArrayList<y5>(on.p.H().e());
        Collections.sort(arrayList, new nm_0());
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            y5 y52 = (y5)iterator.next();
            if (!y52.Q().equals(this.Z)) continue;
            wz_0 wz_02 = new wz_0(this, y52);
            this.a((wM)wz_02, new Object[0]);
            wz_02.R();
        }
        return;
    }

    public int ao() {
        int n = 0;
        Iterator<wM> iterator = this.w().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                this.M();
                return n;
            }
            wM wM2 = iterator.next();
            if (wM2 instanceof wz_0) {
                boolean bl = ((wz_0)wM2).S().x();
                ((wz_0)wM2).f(false);
                if (!bl) {
                    ++n;
                }
                if (zu_0.E) {
                    wM2.a(true);
                    continue;
                }
                wM2.a(bl);
                continue;
            }
            if (wM2 instanceof xg_0) continue;
            wM2.a(false);
        }
    }

    @Override
    public void a(JsonObject jsonObject) {
        super.a(jsonObject);
        this.a((y5)null);
    }

    @Override
    public void V() {
    }

    @Override
    public void K() {
    }

    public wz_0 b(y5 y52) {
        wM wM2;
        Iterator<wM> iterator = this.w().iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!((wM2 = iterator.next()) instanceof wz_0) || !((wz_0)wM2).S().equals(y52));
        return (wz_0)wM2;
    }

    public y5 ak() {
        return this.X;
    }

    public CQ an() {
        return this.Z;
    }

    public String al() {
        return this.aa;
    }

    public void a(y5 y52) {
        if (this.X != null) {
            this.b(this.X).N();
        }
        this.X = y52;
        if (this.Y == null) {
            return;
        }
        if (y52 == null) {
            this.Y.a((y5)null);
            this.Y.b((y5)null);
            return;
        }
        int n = -1;
        int n6 = -1;
        block0: for (wM wM2 : this.w()) {
            int n10;
            if (!(wM2 instanceof wz_0) || !((wz_0)wM2).S().equals(y52)) continue;
            for (n10 = this.w().indexOf(wM2) - 1; n10 > 0; --n10) {
                if (!(this.w().get(n10) instanceof wz_0) || !((wz_0)this.w().get(n10)).S().x()) continue;
                n6 = n10;
                break;
            }
            for (n10 = this.w().indexOf(wM2) + 1; n10 < this.w().size(); ++n10) {
                if (!(this.w().get(n10) instanceof wz_0) || !((wz_0)this.w().get(n10)).S().x()) continue;
                n = n10;
                break block0;
            }
        }
        this.Y.a(n == -1 ? null : ((wz_0)this.w().get(n)).S());
        this.Y.b(n6 == -1 ? null : ((wz_0)this.w().get(n6)).S());
        this.M();
    }

    @Override
    public String ad() {
        return this.Z.H();
    }

    @Override
    public void n() {
        if (this.Y == null) {
            return;
        }
        this.V = !this.V;
        this.Y.J();
    }

    @Override
    public boolean m() {
        return this.V;
    }

    public static void b(int[] nArray) {
        W = nArray;
    }

    public static int[] am() {
        return W;
    }

    static {
        if (wy_0.am() != null) {
            wy_0.b(new int[3]);
        }
    }
}

