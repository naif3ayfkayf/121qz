/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import manthe.DF;
import manthe.ds_2;
import manthe.dx_2;
import manthe.eJ;
import manthe.ex_0;
import manthe.gO;
import manthe.on;
import manthe.pf_0;
import manthe.qw;
import manthe.tV;

public class sT
implements Runnable {
    private final int[][] f = new int[][]{{0, 1, 0}, {0, -1, 0}, {1, 0, 0}, {-1, 0, 0}, {0, 0, 1}, {0, 0, -1}};
    private final List<Integer> a = Arrays.asList(0, 8, 9, 30);
    private final List<tV> e;
    private final List<qw> c;
    private final DF b;
    private boolean g;
    private boolean d;

    public sT(List<tV> list, List<qw> list2, DF dF) {
        this.e = list;
        this.c = list2;
        this.b = dF;
    }

    public tV a(int n, int n6, int n10) {
        tV tV2;
        Iterator<tV> iterator = this.e.iterator();
        do {
            if (!iterator.hasNext()) {
                return null;
            }
            tV2 = iterator.next();
        } while (tV2.a != n || tV2.b != n6 || tV2.f != n10);
        return tV2;
    }

    public boolean b(int n, int n6, int n10) {
        gO gO2 = ds_2.t();
        int[][] nArray = this.f;
        int n11 = nArray.length;
        int n12 = 0;
        while (n12 < n11) {
            int[] nArray2 = nArray[n12];
            dx_2 dx_22 = gO2.b(n + nArray2[0], n6 + nArray2[1], n10 + nArray2[2]);
            int n13 = dx_2.a(dx_22);
            if (this.a.contains(n13)) {
                return true;
            }
            ++n12;
        }
        return false;
    }

    public qw a(int n, int n6) {
        qw qw2;
        Iterator<qw> iterator = this.c.iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(qw2 = iterator.next()).a(n, n6));
        return qw2;
    }

    /*
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void run() {
        try {
            block4: while (true) {
                if (!this.g) return;
                try {
                    Thread.sleep(50L);
                }
                catch (InterruptedException interruptedException) {
                    // empty catch block
                }
                if (ds_2.t().e() || ds_2.k().e()) continue;
                eJ eJ2 = ds_2.k();
                gO gO2 = ds_2.t();
                int n = this.b.a().intValue();
                this.b(0, 0, 0);
                int n6 = -n;
                block5: while (true) {
                    if (n6 >= n) continue block4;
                    int n10 = -n;
                    while (true) {
                        if (n10 < n) {
                        } else {
                            ++n6;
                            continue block5;
                        }
                        for (int i = -n; i < n; ++i) {
                            boolean bl;
                            if (!this.g) {
                                return;
                            }
                            if (ds_2.t().e() || !ds_2.t().equals(gO2) || ds_2.k().e() || !ds_2.k().equals(eJ2)) {
                                this.e.clear();
                                continue block4;
                            }
                            int n11 = (int)eJ2.z() + n6;
                            int n12 = (int)eJ2.l() + i;
                            int n13 = (int)eJ2.g() + n10;
                            dx_2 dx_22 = gO2.b(n11, n12, n13);
                            int n14 = dx_2.a(dx_22);
                            int n15 = dx_22.a(n11, n12, n13);
                            tV tV2 = this.a(n11, n12, n13);
                            boolean bl2 = bl = tV2 != null;
                            if (!bl) {
                                qw qw2 = this.a(n14, n15);
                                if (qw2 == null || this.d && !this.b(n11, n12, n13)) continue;
                                this.e.add(new tV(n11, n12, n13, n14, qw2.b(), qw2.k()));
                                continue;
                            }
                            if (n14 == tV2.g && !(pf_0.b((ex_0)eJ2, (double)n11, (double)n12, n13) > 200.0)) continue;
                            this.e.remove(tV2);
                        }
                        ++n10;
                    }
                    break;
                }
                break;
            }
        }
        catch (Exception exception) {
            on.a(exception);
        }
    }

    public void e() {
        this.g = true;
        new Thread(this).start();
    }

    public void f() {
        this.g = false;
    }

    public boolean a() {
        return this.g;
    }

    public DF b() {
        return this.b;
    }

    public List<tV> c() {
        return this.e;
    }

    public boolean d() {
        return this.d;
    }

    public void a(boolean bl) {
        this.d = bl;
    }
}

