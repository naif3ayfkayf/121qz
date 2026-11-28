/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.ex_0;
import manthe.kl_0;
import manthe.on;
import manthe.y5;

public class kJ
extends kl_0 {
    private final ex_0 d;

    public kJ(Object object, int n) {
        this.d = new ex_0(object);
        this.a = n;
    }

    public ex_0 getTarget() {
        return this.d;
    }

    @Override
    public boolean fire() {
        Iterator<y5> iterator = on.p.H().e().iterator();
        while (iterator.hasNext()) {
            y5 y52 = iterator.next();
            if (!y52.N()) continue;
            y52.a(this);
        }
        return this.d();
    }
}

