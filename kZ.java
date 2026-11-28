/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.ak_0;
import manthe.ds_2;
import manthe.kl_0;
import manthe.on;
import manthe.y5;
import manthe.yt_0;

public class kZ
extends kl_0 {
    private final int e;
    private final boolean d;

    public kZ(int n, boolean bl) {
        this.e = n;
        this.d = bl;
    }

    public boolean isDown() {
        return this.d;
    }

    public int getKey() {
        return this.e;
    }

    @Override
    public boolean fire() {
        if (this.e > 0 && this.d && ds_2.x().a() == null) {
            for (ak_0 yt_02 : on.p.l().d()) {
                if (yt_02.a(this.e)) continue;
            }
        }
        Iterator<yt_0> iterator = on.p.H().e().iterator();
        while (iterator.hasNext()) {
            y5 y52 = iterator.next();
            y52.a(this);
        }
        return this.d();
    }
}

