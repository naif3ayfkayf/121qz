/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import manthe.Class102;
import manthe.Class1050;
import manthe.Class1109;
import manthe.Class1247;
import manthe.Class44;

class Class72
implements Class1247 {
    final Class44 field_0;
    final Class1050 field_1;
    final Class1109 field_2;

    Class72(Class1109 class1109, Class44 class44, Class1050 class1050) {
        this.field_2 = class1109;
        this.field_0 = class44;
        this.field_1 = class1050;
    }

    @Override
    public void a(int n, int n6, int n10) {
        Class1.cpy(this.field_0.l().toString());
        this.field_1.b("Copied!");
        new Class102(this).start();
    }
}

