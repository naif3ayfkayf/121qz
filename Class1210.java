/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1025;
import manthe.Class1159;
import manthe.Class938;
import manthe.Class945;

class Class1210
implements Class1159 {
    final Class1025 field_0;

    Class1210(Class1025 class1025) {
        this.field_0 = class1025;
    }

    public void a(Class945 class945, int n, int n6, int n10) {
        if (n10 == 0) {
            boolean bl = false;
            for (Class1025 class1025 : Class938.field_6.F().d()) {
                if (!class1025.x()) continue;
                bl = true;
            }
            if (!bl) {
                this.field_0.d(true);
                Class938.field_6.F().d().remove(this.field_0);
                Class938.field_6.F().d().add(0, this.field_0);
            }
        } else if (n10 == 1) {
            this.field_0.f(!this.field_0.z());
        }
    }
}

