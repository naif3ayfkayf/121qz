/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.HashMap;
import java.util.Map;
import manthe.AJ;
import manthe.DR;
import manthe.ds_0;
import manthe.pb_0;
import manthe.rz_0;

public class DX
extends DR<pb_0, rz_0<pb_0>> {
    private final Map<ds_0, pb_0> o = new HashMap<ds_0, pb_0>();
    private pb_0[] p;
    private final String n;

    public DX(Object object, String string, String string2, rz_0<pb_0> rz_02) {
        super(object, string, rz_02);
        this.n = string2;
    }

    public static DX a(Object object, String string, String string2, String string3, pb_0 pb_02, int n, pb_0[] pb_0Array) {
        rz_0 rz_02 = new rz_0(string2, n, pb_0Array);
        rz_02.b(10.0);
        DX dX = new DX(object, string, string2, rz_02);
        ((rz_0)dX.c()).b(string3);
        dX.a(pb_02);
        rz_02.a(dX);
        rz_02.j().add(new AJ());
        pb_0[] pb_0Array2 = pb_0Array;
        int n6 = pb_0Array2.length;
        int n10 = 0;
        while (true) {
            if (n10 >= n6) {
                dX.p = pb_0Array;
                rz_02.a(pb_02);
                return dX;
            }
            pb_0 pb_03 = pb_0Array2[n10];
            pb_03.a(dX);
            ++n10;
        }
    }

    public static DX a(Object object, String string, String string2, String string3, pb_0 pb_02, pb_0 ... pb_0Array) {
        return DX.a(object, string, string2, string3, pb_02, 1, pb_0Array);
    }

    public static DX a(Object object, String string, String string2, pb_0 pb_02, pb_0 ... pb_0Array) {
        return DX.a(object, string, string, string2, pb_02, 1, pb_0Array);
    }

    public static DX a(Object object, String string, String string2, pb_0 pb_02, int n, pb_0 ... pb_0Array) {
        return DX.a(object, string, string, string2, pb_02, n, pb_0Array);
    }

    public static DX a(Object object, String string, pb_0 pb_02, pb_0 ... pb_0Array) {
        return DX.a(object, string, string, pb_02, pb_0Array);
    }

    public pb_0[] u() {
        return this.p;
    }

    public pb_0 v() {
        return ((rz_0)this.c()).a();
    }

    @Override
    public void a(pb_0 pb_02) {
        if (this.v().equals(pb_02)) {
            return;
        }
        if (this.b() == null) {
            this.a(pb_02);
        }
        ((rz_0)this.c()).a(pb_02);
    }

    @Override
    public void a(int n) {
        this.a(this.u()[n]);
    }

    public int w() {
        int n = 0;
        while (n < this.u().length) {
            if (this.v().equals(this.u()[n])) {
                return n;
            }
            ++n;
        }
        return 0;
    }

    @Override
    public void a(String string) {
        DX dX = this.v().e();
        if (dX == null) {
            return;
        }
        pb_0 pb_02 = pb_0.a(dX, string);
        if (pb_02 == null) {
            return;
        }
        this.a(pb_02);
    }

    @Override
    public boolean s() {
        return true;
    }

    @Override
    public boolean b(ds_0 ds_02) {
        return !this.o.containsKey(ds_02) || this.v().equals(this.o.get(ds_02));
    }

    public void a(ds_0 ds_02, pb_0 pb_02) {
        this.o.put(ds_02, pb_02);
    }

    public void a(pb_0 pb_02, ds_0 ... ds_0Array) {
        this.a(ds_0Array);
        ds_0[] ds_0Array2 = ds_0Array;
        int n = ds_0Array2.length;
        int n6 = 0;
        while (n6 < n) {
            ds_0 ds_02 = ds_0Array2[n6];
            this.o.put(ds_02, pb_02);
            ++n6;
        }
        return;
    }

    @Override
    public String H() {
        return this.n;
    }

    @Override
    public void b(Object object) {
        this.a((pb_0)object);
    }

    @Override
    public Object n() {
        return this.v();
    }
}

