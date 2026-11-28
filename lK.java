/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.cv_0;
import manthe.eC;
import manthe.l9;
import manthe.on;
import manthe.y5;

public class lK
extends l9 {
    private final eC f;
    private final float g;

    public lK(cv_0 cv_02, eC eC2, float f10) {
        super(cv_02);
        this.f = eC2;
        this.g = f10;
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

    public eC getClientPlayer() {
        return this.f;
    }

    public float getPartial() {
        return this.g;
    }
}

