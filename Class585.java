/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class585
extends Class489 {
    private Class64 field_0 = this.b("capability", true, Integer.TYPE);
    private Class64 field_1 = this.b("currentState", true, Boolean.TYPE);

    public Class585() {
        super(Class15.field_293);
    }

    public int b(Object object) {
        return this.field_0.c(object);
    }

    public boolean a(Object object) {
        return this.field_1.d(object);
    }

    public void a(Object object, boolean bl) {
        this.field_1.a(object, bl);
    }
}

