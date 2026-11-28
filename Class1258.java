/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class1351;
import manthe.Class1405;
import manthe.Class859;

class Class1258
implements Comparator<Class1405> {
    final Class859 field_0;
    final Class1351 field_1;

    Class1258(Class1351 class1351, Class859 class859) {
        this.field_1 = class1351;
        this.field_0 = class859;
    }

    public int a(Class1405 class1405, Class1405 class14052) {
        return Double.compare(this.field_0.b(class14052.H() + class14052.w()), this.field_0.b(class1405.H() + class1405.w()));
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Class1405)object, (Class1405)object2);
    }
}

