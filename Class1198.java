/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1064;
import manthe.Class1247;
import manthe.Class44;
import manthe.Class938;

class Class1198
implements Class1247 {
    final Class1064 field_0;

    Class1198(Class1064 class1064) {
        this.field_0 = class1064;
    }

    @Override
    public void a(int n, int n6, int n10) {
        String string = Class1064.method_1(this.field_0).C().E();
        if (string.isEmpty()) {
            return;
        }
        Class44 class44 = Class938.field_6.l().a(string);
        if (class44 != null) {
            return;
        }
        Class1064.method_1(this.field_0).C().a("");
        class44 = new Class44(string, "4.06");
        class44.B();
        Class938.field_6.l().b(class44);
    }
}

