/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class336;
import manthe.Class769;

public class Class1479
extends Class1405 {
    private final Class137 field_0 = Class137.a((Object)this, "Speed", "#.##", "", 0.1, 1.07, 2.0, 0.01);
    private boolean field_1;

    public Class1479() {
        super("Timer", 0xFF1010, Class106.field_4, "Modifies game timer");
        this.a(this.field_0);
    }

    @Override
    public void b(Class769 class769) {
        this.field_1 = !this.field_1;
        Class336.O().a(this.field_1 ? 1.0f : this.field_0.a().floatValue());
    }

    @Override
    public void J() {
        Class336.O().a(1.0f);
    }
}

