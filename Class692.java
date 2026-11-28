/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;

public class Class692
extends Class489 {
    private Class228 field_0;
    private Class228 field_1;

    public Class692() {
        super(Class15.field_221);
        if (Class192.c() > 13) {
            this.field_1 = this.a("<init>", false, Void.TYPE, new Class[]{Double.TYPE, Double.TYPE, Double.TYPE, Boolean.TYPE});
        } else {
            this.field_0 = this.a("<init>", false, Void.TYPE, new Class[]{Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Boolean.TYPE});
        }
    }

    public Object a(double d3, double d4, double d5, double d6, boolean bl) {
        return this.field_0.a(new Object[]{d3, d4, d5, d6, bl});
    }

    private Object method_0(double d3, double d4, double d5, boolean bl) {
        return this.field_1.a(new Object[]{d3, d4, d5, bl});
    }

    static Object method_1(Class692 class692, double d3, double d4, double d5, boolean bl) {
        return class692.method_0(d3, d4, d5, bl);
    }
}

