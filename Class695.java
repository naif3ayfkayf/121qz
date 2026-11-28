/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class437;
import manthe.Class489;
import manthe.Class64;

public class Class695
extends Class489 {
    private Class64 field_0;
    private Class64 field_1;
    private Class64 field_2;
    private Class64 field_3;

    public Class695() {
        super(Class15.field_91);
        Class437.method_0(Class192.c() == 13);
        if (Class192.c() == 13) {
            this.field_0 = this.b("xCoord", true, Integer.TYPE);
            this.field_1 = this.b("yCoord", true, Integer.TYPE);
            this.field_2 = this.b("zCoord", true, Integer.TYPE);
        } else {
            this.field_3 = this.b("pos", true, Class15.field_169);
        }
    }

    public int c(Object object) {
        return this.field_0.c(object);
    }

    public int b(Object object) {
        return this.field_1.c(object);
    }

    public int d(Object object) {
        return this.field_2.c(object);
    }

    public Object a(Object object) {
        return this.field_3.f(object);
    }
}

