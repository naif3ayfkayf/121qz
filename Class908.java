/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1284;
import manthe.Class1290;
import manthe.Class1396;
import manthe.Class143;
import manthe.Class1436;
import manthe.Class1516;
import manthe.Class938;

class Class908
implements Class143 {
    final Class1290 field_0;
    final Class1396 field_1;

    Class908(Class1396 class1396, Class1290 class1290) {
        this.field_1 = class1396;
        this.field_0 = class1290;
    }

    @Override
    public void a(char c2, int n) {
        if (Class1396.method_0(this.field_1) && n != 28) {
            this.field_1.Q();
            if (Class1396.method_1(this.field_1) != null) {
                Class1436 class1436 = new Class1436(Class1396.method_1(this.field_1));
                if (Class938.field_6.f().a(Class1396.method_1(this.field_1)) != null) {
                    this.field_1.c("");
                    Class1516.field_38 = null;
                    return;
                }
                class1436.d(n);
                class1436.c(n);
                Class1516.field_38 = null;
                Class1396.method_2(this.field_1, new Class1284(this.field_0, class1436));
                Class1396.method_3(this.field_1).O();
                this.field_1.a(Class1396.method_3(this.field_1));
            }
            this.field_1.c("");
        }
    }
}

