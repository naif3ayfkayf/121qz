/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1050;
import manthe.Class1109;
import manthe.Class189;
import manthe.Class938;
import manthe.Class945;

class Class142
implements Class189 {
    final Class1050 field_0;
    final Class1109 field_1;

    Class142(Class1109 class1109, Class1050 class1050) {
        this.field_1 = class1109;
        this.field_0 = class1050;
    }

    public void a(Class945 class945) {
        if (Class938.field_6.l().a(Class1109.method_1(this.field_1).l()) != null) {
            this.field_0.b("Update this profile");
            this.field_0.x().a("sync");
        } else {
            this.field_0.b("Download this profile");
            this.field_0.x().a("download");
        }
    }
}

