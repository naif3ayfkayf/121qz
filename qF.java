/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.dg_0;
import manthe.on;
import manthe.qE;
import manthe.si_0;
import manthe.y5;
import manthe.zu_0;

public class qF
extends qE {
    private final zu_0 c = on.p.H().b(zu_0.class);

    public qF(si_0 si_02) {
        super(si_02);
    }

    @Override
    public void a(Object object) {
        dg_0 dg_02 = new dg_0(object);
        if (dg_02.f()) {
            return;
        }
        if (dg_02.g()) {
            this.c.W();
            for (y5 y52 : on.p.H().f()) {
                y52.t();
            }
            on.p.r().c();
        }
    }
}

