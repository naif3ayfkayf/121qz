/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class135;
import manthe.Class1405;
import manthe.Class769;
import manthe.Class842;

public class Class27
extends Class1405 {
    private static boolean field_0;
    public Class135 field_1 = Class135.a((Object)this, "clutch-whitelist", "Allowed Blocks", Class135.field_0, new Class842("blocks"));

    public Class27() {
        super("Clutch", -16764673, Class106.field_5, "Automatically attempts to bridge under you if you fall.");
        this.a(this.field_1);
    }

    @Override
    public void t() {
    }

    @Override
    public void b(Class769 class769) {
    }

    static boolean method_0(boolean bl) {
        field_0 = bl;
        return field_0;
    }
}

