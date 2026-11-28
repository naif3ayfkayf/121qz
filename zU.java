/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.CQ;
import manthe.ab_0;
import manthe.gV;
import manthe.kK;
import manthe.kN;
import manthe.on;
import manthe.y5;

public class zU
extends y5 {
    public zU() {
        super("Friends", 0, 0, CQ.b, null);
    }

    @Override
    public void k() {
        this.z();
    }

    @Override
    public void a(kN kN2) {
        if (!on.p.N().b.u().booleanValue()) {
            return;
        }
        ab_0 ab_02 = on.p.N().a(kN2.getUserName(), false);
        if (on.p.N().b.u().booleanValue()) {
            if (ab_02 != null && ab_02.c()) {
                kN2.setDisplayName(ab_02.e());
            }
        } else {
            kN2.setDisplayName(kN2.getDisplayName());
        }
    }

    @Override
    public void a(kK kK2) {
        if (!on.p.N().b.u().booleanValue()) {
            return;
        }
        Iterator<ab_0> iterator = on.p.N().e().iterator();
        while (iterator.hasNext()) {
            ab_0 ab_02 = iterator.next();
            if (!ab_02.c() || !kK2.getMessage().g().toLowerCase().contains(ab_02.a().toLowerCase())) continue;
            String string = kK2.getMessage().f();
            int n = string.toLowerCase().indexOf(ab_02.a().toLowerCase());
            while (n >= 0) {
                String string2 = string.substring(n, n + ab_02.a().toLowerCase().length());
                string = string.replaceAll(string2, ab_02.b());
                n = string.toLowerCase().indexOf(ab_02.a());
            }
            kK2.setMessage(gV.b(string));
        }
        return;
    }
}

