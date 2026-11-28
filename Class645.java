/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import manthe.Class15;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class645
extends Class489 {
    private final Class64 field_0 = this.b("inventorySlots", true, List.class);
    private final Class64 field_1 = this.b("windowId", true, Integer.TYPE);
    private final Class228 field_2 = this.a("getSlot", true, Class15.field_30, new Class[]{Integer.TYPE});

    public Class645() {
        super(Class15.field_31);
    }

    public List a(Object object) {
        return (List)this.field_0.f(object);
    }

    public int b(Object object) {
        return this.field_1.c(object);
    }

    private Object method_0(Object object, int n) {
        return this.field_2.e(object, n);
    }

    static Object method_1(Class645 class645, Object object, int n) {
        return class645.method_0(object, n);
    }
}

