/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.dh_1;
import manthe.ex_0;
import manthe.l9;
import manthe.on;
import manthe.y5;

public class l1
extends l9 {
    private final dh_1 f;

    public l1(dh_1 dh_12) {
        super(dh_12);
        this.f = dh_12;
    }

    public ex_0 getEntity() {
        return this.f.g();
    }

    public double getX() {
        return this.f.k();
    }

    public double getY() {
        return this.f.h();
    }

    public double getZ() {
        return this.f.i();
    }

    @Override
    public boolean fire() {
        Iterator<y5> iterator = on.p.H().f().iterator();
        while (iterator.hasNext()) {
            y5 y52 = iterator.next();
            y52.a(this);
        }
        return this.d();
    }
}

