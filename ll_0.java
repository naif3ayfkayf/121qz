/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.cv_0;
import manthe.ex_0;
import manthe.l9;
import manthe.on;
import manthe.y5;

/*
 * Renamed from manthe.ll
 */
public class ll_0
extends l9 {
    private ex_0 f;

    public ll_0(cv_0 cv_02, ex_0 ex_02) {
        super(cv_02);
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

    public ex_0 getEntity() {
        return this.f;
    }
}

