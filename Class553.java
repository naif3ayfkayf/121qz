/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class553
extends Class489 {
    private final Class228 field_0 = this.a("isCancelable", false, Boolean.TYPE, new Class[0]);
    private final Class228 field_1 = this.a("setCanceled", false, Void.TYPE, new Class[]{Boolean.TYPE});

    public Class553() {
        super(Class15.field_45);
    }

    public boolean a(Object object) {
        return this.field_0.h(object, new Object[0]);
    }

    public void a(Object object, boolean bl) {
        this.field_1.p(object, bl);
    }
}

