/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.u_;

public class yw
implements Comparator<u_> {
    int a;

    public yw(int n) {
        this.a = n;
    }

    public int a(u_ u_2, u_ u_3) {
        int n = this.a;
        int n6 = u_2.a();
        int n10 = u_3.a();
        int n11 = n6 > n ? n6 - n : n - n6;
        int n12 = n10 > n ? n10 - n : n - n10;
        return n11 < n12 ? -1 : 0;
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((u_)object, (u_)object2);
    }
}

