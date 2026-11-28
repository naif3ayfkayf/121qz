/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.ds_2;
import manthe.fG;
import manthe.ka_0;
import manthe.kl_0;
import manthe.on;
import manthe.y5;

public class lB
extends kl_0 {
    @Override
    public boolean fire() {
        fG fG2 = ds_2.k().aG();
        ka_0 ka_02 = new ka_0(fG2);
        Iterator<y5> iterator = on.p.H().e().iterator();
        while (iterator.hasNext()) {
            y5 y52 = iterator.next();
            if (!y52.N()) continue;
            y52.a(ka_02);
        }
        return super.fire();
    }
}

