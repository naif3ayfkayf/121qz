/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.r5;
import manthe.sb_0;

class s9
extends sb_0 {
    final r5 S;

    s9(r5 r52, int n) {
        this.S = r52;
        super(n);
    }

    @Override
    public boolean a(char c2, int n) {
        if (this.y() && n == 28) {
            r5.b(this.S).a().a(0, 0, 0);
            return true;
        }
        return super.a(c2, n);
    }
}

