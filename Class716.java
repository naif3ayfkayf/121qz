/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class716
extends Class489 {
    private final Class228 field_0;
    private final Class64 field_1 = Class192.c() == 15 ? this.b("slotId", true, Integer.TYPE) : this.b("field_149615_a", false, Integer.TYPE);

    public Class716() {
        super(Class15.field_193);
        this.field_0 = this.a("<init>", false, Void.TYPE, new Class[]{Integer.TYPE});
    }

    public Object a(int n) {
        return this.field_0.a(n);
    }

    public void a(Object object, int n) {
        this.field_1.a(object, n);
    }

    public int a(Object object) {
        return this.field_1.c(object);
    }
}

