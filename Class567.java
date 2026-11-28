/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class567
extends Class489 {
    public Class228 field_0;
    public final Class64 field_1;

    public Class567() {
        super(Class15.field_258);
        if (Class192.c() >= 15) {
            this.field_0 = this.a("renderGameOverlay", true, Void.TYPE, new Class[]{Float.TYPE});
        }
        this.field_1 = this.b("displayedTitle", true, String.class);
    }

    public Object a(Object object) {
        return this.field_1.f(object);
    }
}

