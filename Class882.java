/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1284;
import manthe.Class1290;
import manthe.Class1436;
import manthe.Class968;

class Class882
implements Class968 {
    final Class1290 field_0;
    final Class1284 field_1;
    final Class1436 field_2;
    final Class1284 field_3;

    Class882(Class1284 class1284, Class1290 class1290, Class1284 class12842, Class1436 class1436) {
        this.field_3 = class1284;
        this.field_0 = class1290;
        this.field_1 = class12842;
        this.field_2 = class1436;
    }

    @Override
    public void b() {
        Class1284.method_0(this.field_3, !Class1284.method_1(this.field_3));
        if (Class1284.method_1(this.field_3)) {
            this.field_0.a(this.field_1);
            Class1284.method_2(this.field_3, new Class1436(this.field_2.l()).a(this.field_2.r()));
            Class1284.method_3(this.field_3).a(true);
            Class1284.method_4(this.field_3).a(true);
            Class1284.method_5(this.field_3).a(true);
            Class1284.method_6(this.field_3).a(true);
            Class1284.method_7(this.field_3).a(true);
            Class1284.method_8(this.field_3).a(true);
            Class1284.method_9(this.field_3).a(false);
        } else {
            this.field_0.a((Class1284)null);
            Class1284.method_3(this.field_3).a(false);
            Class1284.method_4(this.field_3).a(false);
            Class1284.method_5(this.field_3).a(false);
            Class1284.method_6(this.field_3).a(false);
            Class1284.method_7(this.field_3).a(false);
            Class1284.method_8(this.field_3).a(false);
            Class1284.method_9(this.field_3).a(true);
        }
        this.field_0.M();
    }
}

