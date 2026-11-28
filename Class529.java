/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;

public class Class529
extends Class489 {
    private final Class228 field_0 = this.a("getScaleFactor", true, Integer.TYPE, new Class[0]);
    private final Class228 field_1;
    private final Class228 field_2 = this.a("getScaledHeight", true, Integer.TYPE, new Class[0]);
    private Class228 field_3;
    private Class228 field_4;

    public Class529() {
        super(Class15.field_24);
        this.field_1 = this.a("getScaledWidth", true, Integer.TYPE, new Class[0]);
        if (Class192.c() > 13) {
            this.field_4 = this.a("<init>", false, Void.TYPE, new Class[]{Class15.field_1});
        } else {
            this.field_3 = this.a("<init>", false, Void.TYPE, new Class[]{Class15.field_1, Integer.TYPE, Integer.TYPE});
        }
    }

    public int d(Object object) {
        return this.field_0.o(object, new Object[0]);
    }

    public int b(Object object) {
        return this.field_1.o(object, new Object[0]);
    }

    public int c(Object object) {
        return this.field_2.o(object, new Object[0]);
    }

    public Object a(Object object, int n, int n6) {
        return this.field_3.a(new Object[]{object, n, n6});
    }

    public Object a(Object object) {
        return this.field_4.a(object);
    }
}

