/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1032;
import manthe.Class1247;
import manthe.Class981;

class Class874
implements Class1247 {
    final Class1032 field_0;

    Class874(Class1032 class1032) {
        this.field_0 = class1032;
    }

    @Override
    public void a(int n, int n6, int n10) {
        Class1032.method_1(this.field_0).b(true);
        String string = Class1032.method_1(this.field_0).z().E();
        new Class981(this, string).start();
    }
}

