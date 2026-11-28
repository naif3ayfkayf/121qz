/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1079;
import manthe.Class1122;
import manthe.Class115;
import manthe.Class1247;

class Class16
implements Class1247 {
    final Class1122 field_0;
    final Class1079 field_1;

    Class16(Class1079 class1079, Class1122 class1122) {
        this.field_1 = class1079;
        this.field_0 = class1122;
    }

    @Override
    public void a(int n, int n6, int n10) {
        String string;
        if (n10 == 0 && (string = this.field_0.z().E()).contains(":")) {
            String[] stringArray = string.split(":");
            if (stringArray.length == 2) {
                String string2 = stringArray[0];
                String string3 = stringArray[1];
                this.field_1.a(new Class115(string2, string3));
            }
            this.field_0.z().a("");
        }
    }
}

