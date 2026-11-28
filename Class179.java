/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1305;
import manthe.Class1333;
import manthe.Class968;

class Class179
implements Class968 {
    final Class1333 field_0;
    final Class1305 field_1;
    final Class1305 field_2;

    Class179(Class1305 class1305, Class1333 class1333, Class1305 class13052) {
        this.field_2 = class1305;
        this.field_0 = class1333;
        this.field_1 = class13052;
    }

    @Override
    public void b() {
        Class1305.method_2(this.field_2, !Class1305.method_3(this.field_2));
        if (Class1305.method_3(this.field_2)) {
            this.field_0.a(this.field_1);
            Class1305.method_4(this.field_2).a(true);
            Class1305.method_5(this.field_2).a(true);
            Class1305.method_6(this.field_2).a(true);
        } else {
            this.field_0.a((Class1305)null);
            Class1305.method_4(this.field_2).a(false);
            Class1305.method_5(this.field_2).a(false);
            Class1305.method_6(this.field_2).a(false);
        }
        this.field_0.M();
    }
}

