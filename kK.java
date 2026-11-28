/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.gQ;
import manthe.kl_0;
import manthe.on;
import manthe.y5;

public class kK
extends kl_0 {
    private gQ d;

    public kK(gQ gQ2) {
        this.d = gQ2;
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

    public gQ getMessage() {
        return this.d;
    }

    public void setMessage(gQ gQ2) {
        this.d = gQ2;
    }
}

