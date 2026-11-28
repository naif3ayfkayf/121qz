/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1026;
import manthe.Class1067;
import manthe.Class189;
import manthe.Class945;

class Class32
implements Class189 {
    final Class1067 field_0;
    final Class1026 field_1;

    Class32(Class1026 class1026, Class1067 class1067) {
        this.field_1 = class1026;
        this.field_0 = class1067;
    }

    public void a(Class945 class945) {
        long l = Class1026.method_0(this.field_1) - System.currentTimeMillis();
        if (l > 0L) {
            if (l >= 57000L) {
                this.field_0.z().a("Saved!");
            } else {
                this.field_0.z().a("Wait " + l / 1000L + " second" + (l >= 1000L && l < 2000L ? "" : "s"));
            }
        } else {
            this.field_0.z().a("Sync Settings");
        }
    }
}

