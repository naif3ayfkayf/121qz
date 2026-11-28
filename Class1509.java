/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class133;
import manthe.Class1405;
import manthe.Class1475;
import manthe.Class336;
import manthe.Class389;
import manthe.Class441;
import manthe.Class763;
import manthe.Class938;

public class Class1509
extends Class1405 {
    private final Class133 field_0 = Class133.a((Object)this, "Cancel Invis", false, "Does not sprint when you are invisible.\nUseful to prevent sprint particles.");
    private Class1475 field_1;

    public Class1509() {
        super("Sprint", -16711796, Class106.field_1, "Sets your sprinting to true.");
        this.a(this.field_0);
    }

    @Override
    public void a(Class763 class763) {
        if (this.field_1 == null) {
            this.field_1 = Class938.field_6.H().b(Class1475.class);
        }
        if (!Class336.x().e()) {
            return;
        }
        if (this.field_0.u().booleanValue() && Class336.k().a(Class441.a(14)) && !Class336.k().a8().i()) {
            return;
        }
        Class389.a(Class336.s().o().i(), !this.field_1.V() && !Class336.s().o().g() && !Class336.k().C() && !Class336.k().E());
    }

    @Override
    public void J() {
        Class389.a(Class336.s().o().i(), false);
    }
}

