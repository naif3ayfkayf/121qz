/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1405;
import manthe.Class15;
import manthe.Class1516;
import manthe.Class255;
import manthe.Class315;
import manthe.Class761;
import manthe.Class938;

public class Class740
extends Class761 {
    private Class315 field_0;

    public Class740(Object object) {
        this.field_0 = new Class315(object);
    }

    public Class315 getGuiScreen() {
        return this.field_0;
    }

    public void setGuiScreen(Class315 class315) {
        this.field_0 = class315;
    }

    public Object getGuiScreenObject() {
        return this.field_0.a();
    }

    @Override
    public boolean fire() {
        for (Class1405 object : Class938.field_6.H().e()) {
            if (!object.N()) continue;
            object.a(this);
        }
        if (Class255.field_2 && Class938.field_6.t().field_35.u().booleanValue()) {
            boolean bl = false;
            if (this.field_0.a(Class15.field_261) || this.field_0.a(Class15.field_259) || this.field_0.a(Class15.field_260)) {
                for (Class1405 class1405 : Class938.field_6.H().e()) {
                    if (!class1405.N() || class1405.getClass().equals(Class1516.class)) continue;
                    class1405.d(false);
                    bl = true;
                }
            }
            if (bl) {
                Class938.field_6.r().a("Sanity Check", "All modules have been disabled!", 5000L);
            }
        }
        return super.fire();
    }
}

