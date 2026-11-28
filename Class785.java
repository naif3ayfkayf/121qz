/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class404;
import manthe.Class761;
import manthe.Class763;

public class Class785
extends Class761 {
    private final Object field_0;

    public Class785(Object object) {
        this.field_0 = object;
    }

    @Override
    public boolean fire() {
        return new Class763(new Class404(this.field_0)).fire();
    }
}

