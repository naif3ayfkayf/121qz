/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.d1_0;
import manthe.ex_0;
import manthe.k_;
import manthe.on;
import manthe.si_0;
import manthe.y5;

public class sC
extends si_0 {
    public sC() {
        super("net/minecraftforge/event/entity/PlaySoundAtEntityEvent", 0);
    }

    @Override
    public void a(Object object) {
        d1_0 d1_02 = new d1_0(object);
        k_ k_2 = new k_(new ex_0(d1_02.g()), d1_02.h());
        Iterator<y5> iterator = on.p.H().e().iterator();
        while (iterator.hasNext()) {
            y5 y52 = iterator.next();
            if (!y52.N()) continue;
            y52.a(k_2);
        }
        return;
    }
}

