/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import manthe.Class1014;
import manthe.Class1072;
import manthe.Class1094;

class Class1044
extends Class1072 {
    final Class1014 field_0;

    Class1044(Class1014 class1014, String string, int n, double d3) {
        this.field_0 = class1014;
        super(string, n, d3);
    }

    @Override
    public String E() {
        boolean bl = Class1.ib();
        if (this.field_0 instanceof Class1094) {
            Class1094 class1094 = (Class1094)this.field_0;
            if (class1094.ad() != null && class1094.ad().n() && !bl) {
                return "not Working";
            }
            if (class1094.ad() != null && class1094.ad().p() && class1094.ad().c().isEmpty()) {
                return "Do not touch";
            }
        }
        if (this.field_0.N() && !bl) {
            return "Not Working";
        }
        return super.E();
    }
}

