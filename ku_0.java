/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.kl_0;
import manthe.on;
import manthe.y5;

/*
 * Renamed from manthe.ku
 */
public class ku_0
extends kl_0 {
    private final float d;

    public ku_0(float f10) {
        this.d = f10;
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

    public float getTicks() {
        return this.d;
    }
}

