/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.ex_0;
import manthe.kl_0;
import manthe.on;
import manthe.y5;

public class kT
extends kl_0 {
    private final ex_0 e;
    private final boolean d;

    public kT(Object object, boolean bl) {
        this.e = new ex_0(object);
        this.d = bl;
    }

    public ex_0 getEntity() {
        return this.e;
    }

    public boolean isNewStateSprinting() {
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

