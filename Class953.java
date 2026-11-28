/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1072;
import manthe.Class189;
import manthe.Class191;
import manthe.Class424;
import manthe.Class455;
import manthe.Class938;
import manthe.Class945;

class Class953
implements Class189 {
    final Class1072 field_0;
    final Class191 field_1;

    Class953(Class191 class191, Class1072 class1072) {
        this.field_1 = class191;
        this.field_0 = class1072;
    }

    public void a(Class945 class945) {
        Class191.method_2(this.field_1).e(true);
        this.field_0.d(Class191.method_2(this.field_1));
        Class455 class455 = this.field_1.g();
        if (class455.e()) {
            this.field_0.a("Empty");
            return;
        }
        Class424 class424 = Class424.a(class455);
        class424.a(Class191.method_3(this.field_1));
        String string = class424.j();
        double d3 = Class938.field_6.a(0.75).b(string);
        if (d3 > 65.0 && string.contains(" ")) {
            StringBuilder stringBuilder = new StringBuilder(string);
            int n = string.lastIndexOf(" ");
            stringBuilder.setCharAt(n, '\n');
            string = stringBuilder.toString();
        }
        Class191.method_2(this.field_1).a(class424);
        this.field_0.a(string);
    }
}

