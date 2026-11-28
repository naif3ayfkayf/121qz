/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import manthe.CQ;
import manthe.on;
import manthe.wM;
import manthe.wy_0;
import manthe.wz_0;
import manthe.xW;
import manthe.y5;

public class w0
extends wy_0 {
    private static w0 ab;

    public w0() {
        super(CQ.g);
        ab = this;
    }

    @Override
    public void ap() {
        this.Y = new xW(this, "newfavorites", "Favorites");
        this.a(this.Y);
    }

    @Override
    public void V() {
    }

    @Override
    public void K() {
    }

    public static void ar() {
        ab.J();
        CopyOnWriteArrayList<y5> copyOnWriteArrayList = new CopyOnWriteArrayList<y5>(on.p.A().b());
        Iterator iterator = copyOnWriteArrayList.iterator();
        while (iterator.hasNext()) {
            y5 y52 = (y5)iterator.next();
            wz_0 wz_02 = new wz_0(ab, y52);
            ab.a((wM)wz_02, new Object[0]);
            wz_02.R();
        }
        return;
    }

    public static wz_0 c(y5 y52) {
        wM wM2;
        Iterator<wM> iterator = ab.w().iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!((wM2 = iterator.next()) instanceof wz_0) || !((wz_0)wM2).S().equals(y52));
        return (wz_0)wM2;
    }

    public static w0 aq() {
        return ab;
    }
}

