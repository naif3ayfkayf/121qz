/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class15;
import manthe.Class192;
import manthe.Class489;
import manthe.Class64;

public class Class575
extends Class489 {
    private final Class64 field_0;
    private Class64 field_1;
    private Class64 field_2;
    private Class64 field_3;
    private Class64 field_4;
    private Class64 field_5;
    private Class64 field_6;
    private static boolean field_7;

    public Class575() {
        super(Class15.field_251);
        if (Class192.c() < 23) {
            this.field_1 = this.b("action", false, Class15.field_219);
        }
        if (Class192.c() == 13) {
            this.field_2 = this.b("x", false, Integer.TYPE);
            this.field_3 = this.b("y", false, Integer.TYPE);
            this.field_4 = this.b("z", false, Integer.TYPE);
            this.field_0 = this.b("face", false, Integer.TYPE);
        } else {
            this.field_5 = this.b("pos", false, Class15.field_169);
            this.field_0 = this.b("face", false, Class15.field_170);
        }
    }

    private int method_0(Object object) {
        return this.field_2.c(object);
    }

    private int method_1(Object object) {
        return this.field_3.c(object);
    }

    private int method_2(Object object) {
        return this.field_4.c(object);
    }

    private int method_3(Object object) {
        return this.field_0.c(object);
    }

    private Object method_4(Object object) {
        return this.field_0.f(object);
    }

    private Object method_5(Object object) {
        return this.field_5.f(object);
    }

    private String method_6(Object object) {
        Object object2 = this.field_1.f(object);
        return object2 == null ? "" : object2.toString();
    }

    static int method_7(Class575 class575, Object object) {
        return class575.method_0(object);
    }

    static int method_8(Class575 class575, Object object) {
        return class575.method_1(object);
    }

    static int method_9(Class575 class575, Object object) {
        return class575.method_2(object);
    }

    static int method_10(Class575 class575, Object object) {
        return class575.method_3(object);
    }

    static Object method_11(Class575 class575, Object object) {
        return class575.method_5(object);
    }

    static Object method_12(Class575 class575, Object object) {
        return class575.method_4(object);
    }

    static String method_13(Class575 class575, Object object) {
        return class575.method_6(object);
    }

    public static void b(boolean bl) {
        field_7 = bl;
    }

    public static boolean d() {
        return field_7;
    }

    public static boolean e() {
        boolean bl = Class575.d();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_14(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (!Class575.d()) {
            Class575.b(true);
        }
    }
}

