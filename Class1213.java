/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Comparator;
import manthe.Class1337;

class Class1213
implements Comparator<Class1337> {
    final Class1337 field_0;

    Class1213(Class1337 class1337) {
        this.field_0 = class1337;
    }

    public int a(Class1337 class1337, Class1337 class13372) {
        return (int)class1337.c() - (int)class13372.c();
    }

    @Override
    public int compare(Object object, Object object2) {
        return this.a((Class1337)object, (Class1337)object2);
    }
}

