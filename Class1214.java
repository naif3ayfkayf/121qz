/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1336;
import manthe.Class1337;
import manthe.Class1405;
import manthe.Class968;

class Class1214
implements Class968 {
    final Class1336 field_0;
    final Class1337 field_1;

    Class1214(Class1337 class1337, Class1336 class1336) {
        this.field_1 = class1337;
        this.field_0 = class1336;
    }

    @Override
    public void b() {
        Class1337.method_7(this.field_1, !Class1337.method_8(this.field_1));
        if (Class1337.method_8(this.field_1)) {
            this.field_0.a(this.field_1.S());
            this.field_1.Q();
        } else {
            this.field_0.a((Class1405)null);
            this.field_1.N();
        }
        this.field_0.M();
    }

    @Override
    public void a() {
        this.b();
    }
}

