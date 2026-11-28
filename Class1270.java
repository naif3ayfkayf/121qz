/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import manthe.Class1073;
import manthe.Class1122;
import manthe.Class1247;
import manthe.Class33;

class Class1270
implements Class1247 {
    final Class1122 field_0;
    final Class1073 field_1;

    Class1270(Class1073 class1073, Class1122 class1122) {
        this.field_1 = class1073;
        this.field_0 = class1122;
    }

    @Override
    public void a(int n, int n6, int n10) {
        if (this.field_0.C().E().length() > 0) {
            ArrayList arrayList = new ArrayList(Class1073.method_1(this.field_1));
            Iterator iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                Class33 class33 = (Class33)iterator.next();
                String string = this.field_0.C().E().toLowerCase();
                if (class33.r().toLowerCase().contains(string) || class33.l().toString().toLowerCase().contains(string)) continue;
                iterator.remove();
            }
            if (arrayList.isEmpty()) {
                Class1073.method_2(this.field_1).a(false);
                Class1073.method_3(this.field_1).a(false);
                Class1073.method_4(this.field_1).a(false);
                Class1073.method_5(this.field_1).a(false);
            } else {
                Class1073.method_6(this.field_1, arrayList, Class1073.method_4(this.field_1), Class1073.method_5(this.field_1));
                Class1073.method_2(this.field_1).a(false);
                Class1073.method_3(this.field_1).a(false);
                Class1073.method_4(this.field_1).a(true);
                Class1073.method_5(this.field_1).a(true);
            }
        } else {
            Class1073.method_2(this.field_1).a(true);
            Class1073.method_3(this.field_1).a(true);
            Class1073.method_4(this.field_1).a(false);
            Class1073.method_5(this.field_1).a(false);
        }
    }
}

