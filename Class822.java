/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class424;
import manthe.Class751;
import manthe.Class761;

public class Class822
extends Class761 {
    private final Object field_0;

    public Class822(Object object) {
        this.field_0 = object;
    }

    @Override
    public boolean fire() {
        return new Class751(new Class424(this.field_0)).fire();
    }
}

