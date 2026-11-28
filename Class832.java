/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class280;
import manthe.Class315;
import manthe.Class740;
import manthe.Class784;

public class Class832
extends Class784 {
    private Class315 field_0;

    public Class832(Class280 class280, Class315 class315) {
        super(class280);
        this.field_0 = class315;
    }

    public Class315 getGui() {
        return this.field_0;
    }

    public void setGui(Class315 class315) {
        this.field_0 = class315;
    }

    @Override
    public boolean fire() {
        return new Class740(this.field_0.a()).fire();
    }
}

