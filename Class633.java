/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;

public class Class633
extends Class489 {
    private final Class228 field_0 = this.a("loadRenderers", true, Void.TYPE, new Class[0]);
    public Class228 field_1;
    public Class228 field_2;

    public Class633() {
        super(Class15.field_85);
        if (Class192.c() == 13) {
            this.field_1 = this.a("updateRenderers", true, Boolean.TYPE, new Class[]{Class15.field_15, Boolean.TYPE});
        } else {
            this.field_2 = this.a("updateChunks", true, Void.TYPE, new Class[]{Long.TYPE});
        }
    }

    private void method_0(Object object) {
        this.field_0.p(object, new Object[0]);
    }

    static void method_1(Class633 class633, Object object) {
        class633.method_0(object);
    }
}

