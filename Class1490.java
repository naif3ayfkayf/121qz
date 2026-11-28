/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class133;
import manthe.Class135;
import manthe.Class1405;
import manthe.Class169;
import manthe.Class842;

public class Class1490
extends Class1405 {
    private final Class133 field_0 = Class133.a((Object)this, "Limit Items", false, "Limits to whitelisted items only.");
    private final Class135 field_1 = Class135.a((Object)this, "noslowdown-whitelist", "Whitelisted", Class135.field_0, new Class842("swords"));
    private boolean field_2;

    public Class1490() {
        super("NoSlowdown", 14828276, Class106.field_4, "Prevents slowing down when\nblocking or using items.");
        this.field_0.a(new Class169[]{this.field_1});
        this.a(this.field_0, this.field_1);
    }
}

