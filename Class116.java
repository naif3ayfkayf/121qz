/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1443;
import manthe.Class432;
import manthe.Class436;
import manthe.Class458;

class Class116 {
    private Class458 field_0;
    private boolean field_1;
    private Class432 field_2;

    private Class116(Class458 class458, boolean bl, Class432 class432) {
        this.field_0 = class458;
        this.field_1 = bl;
        this.field_2 = class432;
    }

    public Class458 b() {
        return this.field_0;
    }

    public boolean a() {
        return this.field_1;
    }

    public void a(Class436 class436) {
        if (this.a()) {
            class436.a(this.field_0);
        } else {
            this.field_0.a(this.field_2.k());
        }
    }

    Class116(Class458 class458, boolean bl, Class432 class432, Class1443 class1443) {
        this(class458, bl, class432);
    }
}

