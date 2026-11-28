/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Set;
import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class688
extends Class489 {
    private final Class228 field_0 = this.a("getKeys", true, Set.class, new Class[0]);
    private final Class228 field_1 = this.a("getObject", true, Object.class, new Class[]{Object.class});

    public Class688() {
        super(Class15.field_218);
    }

    public Set a(Object object) {
        return (Set)this.field_0.e(object, new Object[0]);
    }

    private Object method_0(Object object, Object object2) {
        return this.field_1.e(object, object2);
    }

    static Object method_1(Class688 class688, Object object, Object object2) {
        return class688.method_0(object, object2);
    }
}

