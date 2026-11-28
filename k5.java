/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.ex_0;
import manthe.kl_0;
import manthe.on;
import manthe.y5;

public class k5
extends kl_0 {
    private ex_0 d;

    public k5(Object object) {
        this.d = new ex_0(object);
    }

    @Override
    public boolean fire() {
        Iterator<y5> iterator = on.p.H().f().iterator();
        while (iterator.hasNext()) {
            y5 y52 = iterator.next();
            y52.a(this);
        }
        return super.fire();
    }

    public ex_0 getEntity() {
        return this.d;
    }
}

