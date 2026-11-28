/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class404;
import manthe.Class744;
import manthe.Class761;

public class Class813
extends Class761 {
    private final Object field_0;

    public Class813(Object object) {
        this.field_0 = object;
    }

    @Override
    public boolean fire() {
        Class744 class744 = new Class744(new Class404(this.field_0));
        class744.fire();
        return super.fire();
    }
}

