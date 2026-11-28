/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.kl_0;
import manthe.on;
import manthe.y5;

public class kN
extends kl_0 {
    private final String d;
    private String e;

    public kN(String string, String string2) {
        this.d = string;
        this.e = string2;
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

    public String getUserName() {
        return this.d;
    }

    public String getDisplayName() {
        return this.e;
    }

    public void setDisplayName(String string) {
        this.e = string;
    }
}

