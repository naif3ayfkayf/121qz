/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.List;
import manthe.Class1046;
import manthe.Class1067;
import manthe.Class1085;
import manthe.Class191;
import manthe.Class938;

class Class1027
extends Class1067 {
    final List field_0;
    final Class1085 field_1;

    Class1027(Class1085 class1085, boolean bl, List list) {
        this.field_1 = class1085;
        this.field_0 = list;
        super(bl);
    }

    @Override
    public void c(boolean bl) {
        Class191 class191;
        int n;
        super.c(bl);
        if (Class1085.method_2(this.field_1)) {
            this.a(g);
            this.e(1.0);
            this.c(new Color(65, 65, 65));
        } else {
            this.a(g);
            this.e(0.0);
        }
        boolean bl2 = true;
        for (n = 0; n < 9; ++n) {
            class191 = (Class191)this.field_0.get(n);
            if (class191.c() == 0) continue;
            bl2 = false;
        }
        if (!bl2) {
            for (n = 0; n < 9; ++n) {
                class191 = (Class191)this.field_0.get(n);
                Class1046 class1046 = new Class1046(class191.c(), false);
                class1046.b(5.0);
                class1046.a(class191);
                class1046.a(-2.0 + this.t() + (double)(n * 7));
                class1046.d(this.k() - 2.0);
                class1046.a(0.5f);
                class1046.c(false);
            }
        } else if (this.g()) {
            Class938.field_6.E().c("Click to configure", this.t() + 2.0, this.k() + 2.5, -1);
        }
    }
}

