/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class261;
import manthe.Class489;
import manthe.Class64;

public class Class709
extends Class489 {
    private Class64 field_0;
    private Class64 field_1;
    private Class64 field_2;
    private Class64 field_3;
    private Class64 field_4;
    private Class64 field_5;
    private Class228 field_6;
    private Class228 field_7;
    private Class228 field_8;
    private Class228 field_9;
    private Class228 field_10;

    public Class709() {
        super(Class15.field_170);
        if (Class192.c() > 13) {
            this.field_8 = this.b("values", false, Class261.b(Class15.field_170), new Class[0]);
            this.field_6 = this.a("getOpposite", true, Class15.field_170, new Class[0]);
            this.field_10 = this.a("ordinal", false, Integer.TYPE, new Class[0]);
            this.field_7 = this.a("getDirectionVec", true, Class15.field_168, new Class[0]);
        } else {
            this.field_0 = this.b("faceList", true, "[Lnet/minecraft/util/EnumFacing;");
            this.field_1 = this.b("order_b", true, Integer.TYPE);
            this.field_2 = this.b("order_a", true, Integer.TYPE);
            this.field_3 = this.b("frontOffsetX", true, Integer.TYPE);
            this.field_4 = this.b("frontOffsetY", true, Integer.TYPE);
            this.field_5 = this.b("frontOffsetZ", true, Integer.TYPE);
        }
    }

    public int d(Object object) {
        return this.field_10.o(object, new Object[0]);
    }

    public Object f(Object object) {
        return this.field_9.e(object, new Object[0]);
    }

    public Object[] e() {
        return this.field_8.g(null, new Object[0]);
    }

    public Object[] d() {
        return this.field_0.e(null);
    }

    public Object h(Object object) {
        return this.field_7.e(object, new Object[0]);
    }

    public Object c(Object object) {
        return this.field_6.e(object, new Object[0]);
    }

    private int method_0(Object object) {
        return this.field_1.c(object);
    }

    private int method_1(Object object) {
        return this.field_2.c(object);
    }

    private int method_2(Object object) {
        return this.field_3.c(object);
    }

    private int method_3(Object object) {
        return this.field_4.c(object);
    }

    private int method_4(Object object) {
        return this.field_5.c(object);
    }

    static int method_5(Class709 class709, Object object) {
        return class709.method_1(object);
    }

    static int method_6(Class709 class709, Object object) {
        return class709.method_0(object);
    }

    static int method_7(Class709 class709, Object object) {
        return class709.method_2(object);
    }

    static int method_8(Class709 class709, Object object) {
        return class709.method_3(object);
    }

    static int method_9(Class709 class709, Object object) {
        return class709.method_4(object);
    }
}

