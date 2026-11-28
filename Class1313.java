/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1306;
import manthe.Class1358;
import manthe.Class970;

class Class1313
extends Class1306 {
    final Class1358 field_0;

    Class1313(Class1358 class1358, String string, double d3) {
        this.field_0 = class1358;
        super(string, d3);
    }

    @Override
    public void a() {
        if (this.x()) {
            Class970.b(this.d() + 1.5, this.c() + 4.5, 11.0, 1.0, new Color(255, 255, 255, 15));
        }
        super.a();
    }
}

