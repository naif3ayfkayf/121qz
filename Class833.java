/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class749;
import manthe.Class758;
import manthe.Class761;

public class Class833
extends Class761 {
    private final int field_0;
    private final boolean field_1;

    public Class833(int n, boolean bl) {
        this.field_0 = n;
        this.field_1 = bl;
    }

    @Override
    public boolean fire() {
        Class761 class761 = this.field_0 >= 0 ? new Class749(this.field_0, this.field_1) : new Class758(this.field_0 + 100, this.field_1);
        return ((Class761)class761).fire();
    }
}

