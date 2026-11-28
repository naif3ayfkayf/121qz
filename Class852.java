/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import manthe.Class1086;
import manthe.Class1247;
import manthe.Class967;

class Class852
implements Class1247 {
    final Class967 field_0;
    final Class1086 field_1;

    Class852(Class1086 class1086, Class967 class967) {
        this.field_1 = class1086;
        this.field_0 = class967;
    }

    @Override
    public void a(int n, int n6, int n10) {
        if (n10 == 0 && (Class1.ib() || !this.field_0.c())) {
            this.field_1.f(true);
            this.field_1.a(this.field_0);
        }
    }
}

