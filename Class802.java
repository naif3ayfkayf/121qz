/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1084;
import manthe.Class1247;
import manthe.Class1430;
import manthe.Class1436;
import manthe.Class1453;
import manthe.Class938;

class Class802
implements Class1247 {
    final Class1084 field_0;

    Class802(Class1084 class1084) {
        this.field_0 = class1084;
    }

    @Override
    public void a(int n, int n6, int n10) {
        String string = Class1084.method_3(this.field_0).C().E();
        if (string.isEmpty() || Class938.field_6.f().a(string) != null) {
            return;
        }
        Class1084.method_3(this.field_0).C().a("");
        if (string.startsWith("/")) {
            Class1084.method_4(this.field_0, new Class1430(string));
            Class1084.method_5(this.field_0, false);
        } else if (string.equalsIgnoreCase("fishing rod")) {
            Class1084.method_6(this.field_0, new Class1453(string));
            Class1084.method_5(this.field_0, true);
        } else {
            Class1084.method_6(this.field_0, new Class1436(string));
            Class1084.method_5(this.field_0, true);
        }
    }
}

