/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import manthe.Class1020;
import manthe.Class1167;
import manthe.Class137;
import manthe.Class336;
import manthe.Class341;
import manthe.Class363;
import manthe.Class404;
import manthe.Class494;
import manthe.Class938;
import manthe.Class971;

public class Class1114
implements Runnable {
    private final int[][] field_0 = new int[][]{{0, 1, 0}, {0, -1, 0}, {1, 0, 0}, {-1, 0, 0}, {0, 0, 1}, {0, 0, -1}};
    private final List<Integer> field_1 = Arrays.asList(0, 8, 9, 30);
    private final List<Class1167> field_2;
    private final List<Class1020> field_3;
    private final Class137 field_4;
    private boolean field_5;
    private boolean field_6;

    public Class1114(List<Class1167> list, List<Class1020> list2, Class137 class137) {
        this.field_2 = list;
        this.field_3 = list2;
        this.field_4 = class137;
    }

    public Class1167 a(int n, int n6, int n10) {
        Class1167 class1167;
        Iterator<Class1167> iterator = this.field_2.iterator();
        do {
            if (!iterator.hasNext()) {
                return null;
            }
            class1167 = iterator.next();
        } while (class1167.field_0 != n || class1167.field_1 != n6 || class1167.field_2 != n10);
        return class1167;
    }

    public boolean b(int n, int n6, int n10) {
        Class494 class494 = Class336.t();
        int[][] nArray = this.field_0;
        int n11 = nArray.length;
        int n12 = 0;
        while (n12 < n11) {
            int[] nArray2 = nArray[n12];
            Class341 class341 = class494.b(n + nArray2[0], n6 + nArray2[1], n10 + nArray2[2]);
            int n13 = Class341.a(class341);
            if (this.field_1.contains(n13)) {
                return true;
            }
            ++n12;
        }
        return false;
    }

    public Class1020 a(int n, int n6) {
        Class1020 class1020;
        Iterator<Class1020> iterator = this.field_3.iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(class1020 = iterator.next()).a(n, n6));
        return class1020;
    }

    /*
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void run() {
        try {
            block4: while (true) {
                if (!this.field_5) return;
                try {
                    Thread.sleep(50L);
                }
                catch (InterruptedException interruptedException) {
                    // empty catch block
                }
                if (Class336.t().e() || Class336.k().e()) continue;
                Class363 class363 = Class336.k();
                Class494 class494 = Class336.t();
                int n = this.field_4.a().intValue();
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
                            if (!this.field_5) {
                                return;
                            }
                            if (Class336.t().e() || !Class336.t().equals(class494) || Class336.k().e() || !Class336.k().equals(class363)) {
                                this.field_2.clear();
                                continue block4;
                            }
                            int n11 = (int)class363.z() + n6;
                            int n12 = (int)class363.l() + i;
                            int n13 = (int)class363.g() + n10;
                            Class341 class341 = class494.b(n11, n12, n13);
                            int n14 = Class341.a(class341);
                            int n15 = class341.a(n11, n12, n13);
                            Class1167 class1167 = this.a(n11, n12, n13);
                            boolean bl2 = bl = class1167 != null;
                            if (!bl) {
                                Class1020 class1020 = this.a(n14, n15);
                                if (class1020 == null || this.field_6 && !this.b(n11, n12, n13)) continue;
                                this.field_2.add(new Class1167(n11, n12, n13, n14, class1020.b(), class1020.k()));
                                continue;
                            }
                            if (n14 == class1167.field_3 && !(Class971.b((Class404)class363, (double)n11, (double)n12, n13) > 200.0)) continue;
                            this.field_2.remove(class1167);
                        }
                        ++n10;
                    }
                    break;
                }
                break;
            }
        }
        catch (Exception exception) {
            Class938.a(exception);
        }
    }

    public void e() {
        this.field_5 = true;
        new Thread(this).start();
    }

    public void f() {
        this.field_5 = false;
    }

    public boolean a() {
        return this.field_5;
    }

    public Class137 b() {
        return this.field_4;
    }

    public List<Class1167> c() {
        return this.field_2;
    }

    public boolean d() {
        return this.field_6;
    }

    public void a(boolean bl) {
        this.field_6 = bl;
    }
}

