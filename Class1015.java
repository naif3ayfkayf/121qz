/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1029;
import manthe.Class1247;
import manthe.Class938;
import manthe.Class977;

class Class1015
implements Class1247 {
    final Class1029 field_0;

    Class1015(Class1029 class1029) {
        this.field_0 = class1029;
    }

    @Override
    public void a(int n, int n6, int n10) {
        String string = Class1029.method_0(this.field_0).C().E();
        if (string.isEmpty()) {
            return;
        }
        String[] stringArray = string.split(" ");
        if (string.contains(":")) {
            stringArray = string.split(":");
        }
        string = stringArray[0];
        String string2 = stringArray.length > 1 ? stringArray[1] : stringArray[0];
        Class1029.method_0(this.field_0).C().a("");
        Class977 class977 = Class938.field_6.b().c(string);
        if (class977 != null) {
            Class938.field_6.b().a(class977);
        }
        class977 = new Class977(string, string2);
        Class938.field_6.b().b(class977);
    }
}

