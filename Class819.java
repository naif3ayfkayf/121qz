/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class404;
import manthe.Class750;
import manthe.Class761;

public class Class819
extends Class761 {
    private final Object field_0;
    private final String field_1;

    public Class819(Object object, String string) {
        this.field_0 = object;
        this.field_1 = string;
    }

    @Override
    public boolean fire() {
        return new Class750(new Class404(this.field_0), this.field_1).fire();
    }
}

