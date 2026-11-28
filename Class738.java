/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class738
extends Class489 {
    private final Class228 field_0 = this.a("getName", true, String.class, new Class[0]);
    private final Class228 field_1 = this.a("hasCustomName", true, Boolean.TYPE, new Class[0]);
    private final Class228 field_2 = this.a("getDisplayName", true, Class15.field_199, new Class[0]);

    public Class738() {
        super(Class15.field_243);
    }

    public String c(Object object) {
        return this.field_0.e(object, new Object[0]).toString();
    }

    public boolean a(Object object) {
        return this.field_1.h(object, new Object[0]);
    }

    public Object b(Object object) {
        return this.field_2.e(object, new Object[0]);
    }
}

