/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class1405;
import manthe.Class1422;
import manthe.Class859;
import manthe.Class938;

class Class233
implements Comparator<Class1405> {
    private Class233() {
    }

    public int a(Class1405 class1405, Class1405 class14052) {
        Class859 class859 = Class938.field_6.j();
        return Double.compare(class859.b(class14052.H() + class14052.w()), class859.b(class1405.H() + class1405.w()));
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Class1405)object, (Class1405)object2);
    }

    Class233(Class1422 class1422) {
        this();
    }
}

