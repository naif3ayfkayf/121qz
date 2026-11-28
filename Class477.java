/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class477
extends Class489 {
    private final Class64 field_0 = this.b("button", false, Integer.TYPE);
    private final Class64 field_1 = this.b("buttonstate", false, Boolean.TYPE);

    public Class477() {
        super(Class15.field_47);
    }

    public void a(Object object, int n) {
        this.field_0.a(object, n);
    }

    public int a(Object object) {
        return this.field_0.c(object);
    }

    public void a(Object object, boolean bl) {
        this.field_1.a(object, bl);
    }

    public boolean b(Object object) {
        return this.field_1.d(object);
    }
}

