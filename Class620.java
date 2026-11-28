/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;

public class Class620
extends Class489 {
    private final Class228 field_0 = Class192.c() >= 23 ? this.b(Class15.field_230, "getEffectsFromStack", true, List.class, new Class[]{Class15.field_26}) : this.a("getEffects", true, List.class, new Class[]{Class15.field_26});
    private final Class228 field_1 = this.a("getItemStackDisplayName", true, String.class, new Class[]{Class15.field_26});

    public Class620() {
        super(Class15.field_28);
    }

    private List method_0(Object object, Object object2) {
        return (List)this.field_0.e(object, object2);
    }

    private String method_1(Object object, Object object2) {
        return (String)this.field_1.e(object, object2);
    }

    static List method_2(Class620 class620, Object object, Object object2) {
        return class620.method_0(object, object2);
    }

    static String method_3(Class620 class620, Object object, Object object2) {
        return class620.method_1(object, object2);
    }
}

