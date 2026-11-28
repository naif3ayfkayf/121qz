/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1316;
import manthe.Class1341;
import manthe.Class248;
import manthe.Class968;

class Class13
implements Class968 {
    final Class1316 field_0;
    final Class1341 field_1;

    Class13(Class1341 class1341, Class1316 class1316) {
        this.field_1 = class1341;
        this.field_0 = class1316;
    }

    @Override
    public void b() {
        if (this.field_0 instanceof Class248) {
            ((Class248)((Object)this.field_0)).n();
            Class1341.method_0(this.field_1, ((Class248)((Object)this.field_0)).m());
        }
    }
}

