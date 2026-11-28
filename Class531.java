/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class489;
import manthe.Class64;

public class Class531
extends Class489 {
    private final Class64 field_0 = Class192.c() >= 23 ? this.b("name", false, Class15.field_223) : this.b("name", false, String.class);

    public Class531() {
        super(Class15.field_254);
    }

    public String a(Object object) {
        return this.field_0.f(object).toString();
    }
}

