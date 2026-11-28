/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.UUID;
import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class596
extends Class489 {
    private final Class228 field_0 = this.a("getID", true, UUID.class, new Class[0]);
    private final Class228 field_1 = this.a("getAmount", true, Double.TYPE, new Class[0]);

    public Class596() {
        super(Class15.field_78);
    }

    private UUID method_0(Object object) {
        return (UUID)this.field_0.e(object, new Object[0]);
    }

    public double a(Object object) {
        return this.field_1.m(object, new Object[0]);
    }

    static UUID method_1(Class596 class596, Object object) {
        return class596.method_0(object);
    }
}

