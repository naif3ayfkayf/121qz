/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class489;
import manthe.Class64;

public class Class691
extends Class489 {
    private final Class64 field_0;
    private final Class64 field_1;
    private final Class64 field_2;
    private Class64 field_3;
    private Class64 field_4;
    private static String field_5;

    public Class691() {
        super(Class15.field_207);
        if (Class192.c() >= 15) {
            this.field_3 = this.b("particleType", true, Class15.field_225);
            this.field_0 = this.b("xCoord", true, Float.TYPE);
            this.field_1 = this.b("yCoord", true, Float.TYPE);
            this.field_2 = this.b("zCoord", true, Float.TYPE);
        } else {
            this.field_4 = this.b("field_149236_a", false, String.class);
            this.field_0 = this.b("field_149234_b", false, Float.TYPE);
            this.field_1 = this.b("field_149235_c", false, Float.TYPE);
            this.field_2 = this.b("field_149232_d", false, Float.TYPE);
        }
    }

    private Object method_0(Object object) {
        return this.field_3.f(object);
    }

    private float method_1(Object object) {
        return this.field_0.b(object);
    }

    private float method_2(Object object) {
        return this.field_1.b(object);
    }

    private float method_3(Object object) {
        return this.field_2.b(object);
    }

    private String method_4(Object object) {
        return (String)this.field_4.f(object);
    }

    static Object method_5(Class691 class691, Object object) {
        return class691.method_0(object);
    }

    static String method_6(Class691 class691, Object object) {
        return class691.method_4(object);
    }

    static float method_7(Class691 class691, Object object) {
        return class691.method_1(object);
    }

    static float method_8(Class691 class691, Object object) {
        return class691.method_2(object);
    }

    static float method_9(Class691 class691, Object object) {
        return class691.method_3(object);
    }

    public static void b(String string) {
        field_5 = string;
    }

    public static String d() {
        return field_5;
    }

    static {
        if (Class691.d() != null) {
            Class691.b("T4WYxb");
        }
    }
}

