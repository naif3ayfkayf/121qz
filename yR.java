/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.DB;
import manthe.on;
import manthe.y5;
import manthe.y8;

public class yR
extends y8 {
    private final DB u = DB.a((Object)this, "Re-enable", false, "Re-enables all previously enabled modules upon pressing bind a second time");
    private final List<y5> w = new ArrayList<y5>();
    private boolean v = false;

    public yR() {
        super("Panic", "Disables all currently enabled modules");
        this.a(this.u);
    }

    @Override
    public void s() {
        this.d(false);
        if (this.u.u().booleanValue()) {
            boolean bl = this.v = !this.v;
            if (!this.v) {
                Iterator<y5> iterator = this.w.iterator();
                while (true) {
                    if (!iterator.hasNext()) {
                        this.w.clear();
                        return;
                    }
                    y5 y52 = iterator.next();
                    y52.d(true);
                }
            }
        } else {
            this.v = false;
        }
        Iterator<y5> iterator = on.p.H().e().iterator();
        while (iterator.hasNext()) {
            y5 y53 = iterator.next();
            if (!y53.N() || y53 == this) continue;
            y53.d(false);
            if (!this.u.u().booleanValue()) continue;
            this.w.add(y53);
        }
        return;
    }

    @Override
    public void a(y5 y52) {
        if (y52 != this) {
            this.v = false;
            this.w.clear();
        }
    }
}

