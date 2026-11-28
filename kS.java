/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.ex_0;
import manthe.kl_0;
import manthe.on;
import manthe.y5;

public class kS
extends kl_0 {
    private final ex_0 d;

    public kS(ex_0 ex_02) {
        this.d = ex_02;
    }

    @Override
    public boolean fire() {
        Iterator<y5> iterator = on.p.H().e().iterator();
        while (iterator.hasNext()) {
            y5 y52 = iterator.next();
            if (!y52.N()) continue;
            y52.a(this);
        }
        return super.fire();
    }

    public ex_0 getEntity() {
        return this.d;
    }
}

