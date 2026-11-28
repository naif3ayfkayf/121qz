/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1077;
import manthe.Class1247;
import manthe.Class204;
import manthe.Class938;

class Class1000
implements Class1247 {
    final Class1077 field_0;

    Class1000(Class1077 class1077) {
        this.field_0 = class1077;
    }

    @Override
    public void a(int n, int n6, int n10) {
        String string = Class1077.method_0(this.field_0).C().E();
        if (string.isEmpty()) {
            return;
        }
        String[] stringArray = string.split(" ");
        if (string.contains(":")) {
            stringArray = string.split(":");
        }
        string = stringArray[0];
        String string2 = stringArray.length > 1 ? stringArray[1] : stringArray[0];
        Class1077.method_0(this.field_0).C().a("");
        Class204 class204 = Class938.field_6.N().a(string);
        if (class204 != null) {
            Class938.field_6.N().a(class204);
        }
        class204 = new Class204(string, string2);
        Class938.field_6.N().b(class204);
    }
}

