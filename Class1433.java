/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class133;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class336;
import manthe.Class363;
import manthe.Class413;
import manthe.Class455;
import manthe.Class735;

public class Class1433
extends Class1405 {
    private final Class133 field_0 = Class133.a((Object)this, "Players only", true, "Only swap when attacking players.");
    private final Class133 field_1 = Class133.a((Object)this, "Hand only", false, "Only swap when holding nothing.");

    public Class1433() {
        super("AutoSword", 6485058, Class106.field_4, "Automatically equips your sword when attacking entities.");
        this.a(this.field_0, this.field_1);
    }

    @Override
    public boolean n() {
        return true;
    }

    @Override
    public void a(Class735 class735) {
        if ((!this.field_0.u().booleanValue() || class735.getTarget().a(Class15.field_32)) && !class735.c() && Class336.x().e()) {
            Class363 class363 = Class336.k();
            if (!this.field_1.u().booleanValue() || class363.a_().e() || class363.a_().k().e()) {
                for (int i = 36; i < 45; ++i) {
                    Class455 class455;
                    if (!class363.aY().a(i).h() || !(class455 = class363.aY().a(i).f().k()).a(Class15.field_43) || class363.aU().i() == i - 36) continue;
                    class363.aU().a(i - 36);
                    class363.bp().a(Class413.a(i - 36));
                    Class336.K().h();
                    break;
                }
            }
        }
    }
}

