/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1069;
import manthe.Class1247;
import manthe.Class1516;
import manthe.Class92;

class Class251
implements Class1247 {
    final Class1516 field_0;
    final Class1069 field_1;

    Class251(Class1069 class1069, Class1516 class1516) {
        this.field_1 = class1069;
        this.field_0 = class1516;
    }

    @Override
    public void a(int n, int n6, int n10) {
        if (n10 != 0) {
            return;
        }
        Class1069.method_0(this.field_1, !Class1069.method_1(this.field_1));
        if (Class1069.method_1(this.field_1)) {
            this.field_1.f(false);
            Class92 class92 = this.field_0.ak();
            class92.a(this.field_1);
            this.field_0.a(this.field_1);
        } else {
            this.field_1.f(true);
            Class92 class92 = this.field_0.ak();
            class92.a(null);
        }
    }
}

