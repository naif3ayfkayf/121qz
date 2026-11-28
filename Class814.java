/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class336;
import manthe.Class761;
import manthe.Class770;
import manthe.Class773;

public class Class814
extends Class761 {
    private String field_0;

    public Class814(String string) {
        this.field_0 = string;
    }

    @Override
    public boolean fire() {
        if (this.field_0.equals("hand")) {
            float f10 = Class336.O().g();
            Class773 class773 = new Class773(f10);
            boolean bl = class773.fire();
            Class770 class770 = new Class770(f10);
            boolean bl2 = class770.fire();
        }
        return super.fire();
    }
}

