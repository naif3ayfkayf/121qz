/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class150;
import manthe.Class154;
import manthe.Class336;
import manthe.Class424;
import manthe.Class755;
import manthe.Class878;
import manthe.Class967;

public class Class23
extends Class1405 {
    private final Class137 field_0 = Class137.a((Object)this, "Delay", "#", "", 0.0, 1.0, 4.0, 1.0);
    private final Class967 field_1 = new Class967("All");
    private final Class967 field_2 = new Class967("Blocks");
    private final Class967 field_3 = new Class967("Projectiles");
    private final Class150 field_4 = Class150.a((Object)this, "Held Item", "What kind of items should FastPlace function with?\nAll - All items/blocks\nBlocks - All blocks\nProjectiles - Snowballs & Eggs", this.field_1, this.field_1, this.field_2, this.field_3);

    public Class23() {
        super("FastPlace", -16384224, Class106.field_5, "Changes the block place delay.");
        this.a(this.field_4, this.field_0);
    }

    @Override
    public void a(Class755 class755) {
        if (class755.a() != Class154.field_0) {
            return;
        }
        if (Class336.k().e()) {
            return;
        }
        Class424 class424 = Class336.k().a_();
        if (this.field_4.v() == this.field_2 && class424.d() && class424.k().d() && !class424.k().a(Class15.field_86)) {
            return;
        }
        if (this.field_4.v() == this.field_3 && class424.d() && class424.k().d() && !Class878.a(class424.k())) {
            return;
        }
        if ((double)Class336.f() > this.field_0.a()) {
            Class336.a(this.field_0.a().intValue());
        }
    }
}

