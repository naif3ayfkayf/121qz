/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class280;
import manthe.Class329;
import manthe.Class758;
import manthe.Class784;

public class Class808
extends Class784 {
    private final Class329 field_0;

    public Class808(Class280 class280) {
        super(class280);
        this.field_0 = new Class329(class280);
    }

    @Override
    public boolean fire() {
        return new Class758(this.field_0.g(), this.field_0.i()).fire();
    }
}

