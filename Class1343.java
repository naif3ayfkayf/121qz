/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class136;
import manthe.Class1377;
import manthe.Class1394;
import manthe.Class970;

class Class1343
extends Class1394 {
    final Class1377 field_0;

    Class1343(Class1377 class1377, String string, Class136 class136, Color[] colorArray) {
        this.field_0 = class1377;
        super(string, class136, colorArray);
    }

    @Override
    protected void method_0() {
        Class970.a("teamdot", this.d() + (double)this.J().o().floatValue(), this.S.b() + this.S.c() / 2.0, this.S.d(), this.S.c(), this.P().q());
    }

    @Override
    public boolean U() {
        return false;
    }
}

