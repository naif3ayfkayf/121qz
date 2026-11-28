/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1065;
import manthe.Class1116;
import manthe.Class1122;
import manthe.Class1247;
import manthe.Class1484;

class Class866
implements Class1247 {
    final Class1122 field_0;
    final Class1484 field_1;
    final Class1116 field_2;
    final Class1065 field_3;

    Class866(Class1065 class1065, Class1122 class1122, Class1484 class1484, Class1116 class1116) {
        this.field_3 = class1065;
        this.field_0 = class1122;
        this.field_1 = class1484;
        this.field_2 = class1116;
    }

    @Override
    public void a(int n, int n6, int n10) {
        String string = this.field_0.C().E();
        if (!this.field_1.X().c(string) && !this.field_1.U().c(string)) {
            this.field_0.C().a("");
            this.field_1.X().b(string, this.field_2.B().intValue());
            return;
        }
        Class1065.method_0(this.field_3).d();
        Class1065.method_1(this.field_3).a("This item already exists.");
    }
}

