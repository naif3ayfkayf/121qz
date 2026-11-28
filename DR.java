/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import manthe.AJ;
import manthe.cy_0;
import manthe.ds_0;
import manthe.p1;

public abstract class DR<K, C extends p1>
extends ds_0<K, C> {
    private final List<ds_0> m = new ArrayList<ds_0>();
    private static cy_0[] l;

    public DR(Object object, String string, C c2) {
        super(object, string, c2);
        this.c().j().add(new AJ());
    }

    public List<ds_0> t() {
        return this.m;
    }

    public ds_0 r() {
        ds_0 ds_02;
        Iterator<ds_0> iterator = this.t().iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(ds_02 = iterator.next()).equals(this.t().get(this.t().size() - 1)));
        if (!(ds_02 instanceof DR)) {
            return ds_02;
        }
        DR dR = (DR)ds_02;
        if (!dR.t().isEmpty() && dR.s()) {
            ds_0 ds_03 = dR.t().get(dR.t().size() - 1);
            if (!dR.t().isEmpty()) {
                return dR.r();
            }
            return ds_03;
        }
        return ds_02;
    }

    public DR a(ds_0 ... ds_0Array) {
        ds_0[] ds_0Array2 = ds_0Array;
        int n = ds_0Array2.length;
        int n6 = 0;
        while (true) {
            if (n6 >= n) {
                this.m.addAll(Arrays.asList(ds_0Array));
                return this;
            }
            ds_0 ds_02 = ds_0Array2[n6];
            ds_02.a(this);
            ++n6;
        }
    }

    public abstract boolean s();

    public abstract boolean b(ds_0 var1);

    public static void b(cy_0[] cy_0Array) {
        l = cy_0Array;
    }

    public static cy_0[] a() {
        return l;
    }

    static {
        if (DR.a() == null) {
            DR.b(new cy_0[5]);
        }
    }
}

