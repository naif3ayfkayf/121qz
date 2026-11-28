/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class690
extends Class489 {
    private Class228 field_0;
    private Class228 field_1;
    private Class64 field_2;
    private Class64 field_3;
    private Class64 field_4;

    public Class690() {
        super(Class15.field_213);
        if (Class192.c() > 13) {
            this.field_1 = this.a("getBlockState", true, Class15.field_171, new Class[0]);
            this.field_0 = this.a("getBlockPosition", true, Class15.field_169, new Class[0]);
        } else {
            this.field_2 = this.b("field_148887_a", false, Integer.TYPE);
            this.field_3 = this.b("field_148885_b", false, Integer.TYPE);
            this.field_4 = this.b("field_148886_c", false, Integer.TYPE);
        }
    }

    public int c(Object object) {
        return this.field_2.c(object);
    }

    public int e(Object object) {
        return this.field_3.c(object);
    }

    public int d(Object object) {
        return this.field_4.c(object);
    }

    public Object a(Object object) {
        return this.field_1.e(object, new Object[0]);
    }

    public Object b(Object object) {
        return this.field_0.e(object, new Object[0]);
    }
}

