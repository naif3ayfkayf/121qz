/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class761;
import manthe.Class770;
import manthe.Class773;

public class Class794
extends Class761 {
    private final float field_0;

    public Class794(float f10) {
        this.field_0 = f10;
    }

    @Override
    public boolean fire() {
        Class773 class773 = new Class773(this.field_0);
        boolean bl = class773.fire();
        Class770 class770 = new Class770(this.field_0);
        boolean bl2 = class770.fire();
        return bl || bl2;
    }
}

