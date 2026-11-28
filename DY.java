/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.aj_2;
import manthe.ds_0;
import manthe.ex_0;
import manthe.rT;
import manthe.rh_0;
import manthe.y5;

public class DY
extends ds_0<aj_2, rh_0> {
    private aj_2 l = new aj_2(this, true, false, false, false, false, false, false);

    public DY(Object object, String string, rh_0 rh_02) {
        super(object, string, rh_02);
    }

    public static DY a(y5 y52) {
        rh_0 rh_02 = new rh_0("Targets");
        rh_02.b(10.0);
        DY dY = new DY((Object)y52, "Target Settings " + y52.H(), rh_02);
        rh_02.a(dY);
        rT rT2 = new rT(dY);
        rh_02.a(rT2);
        return dY;
    }

    public boolean a(ex_0 ex_02) {
        return this.r().a(ex_02);
    }

    public aj_2 r() {
        return this.l;
    }

    @Override
    public void a(aj_2 aj_22) {
        this.l = aj_22;
    }

    @Override
    public void a(String string) {
        this.r().a(string);
    }

    @Override
    public void b(Object object) {
        this.a((aj_2)object);
    }

    @Override
    public Object n() {
        return this.r();
    }
}

