/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class527
extends Class489 {
    private final Class64 field_0 = this.b("attachedEntity", true, Class15.field_2);
    private final Class64 field_1 = this.b("particleTypes", true, Class15.field_225);
    private static String[] field_2;

    public Class527() {
        super(Class15.field_235);
    }

    private Object method_0(Object object) {
        return this.field_1.f(object);
    }

    private Object method_1(Object object) {
        return this.field_0.f(object);
    }

    private void method_2(Object object, Object object2) {
        this.field_0.a(object, object2);
    }

    static Object method_3(Class527 class527, Object object) {
        return class527.method_0(object);
    }

    static Object method_4(Class527 class527, Object object) {
        return class527.method_1(object);
    }

    static void method_5(Class527 class527, Object object, Object object2) {
        class527.method_2(object, object2);
    }

    public static void b(String[] stringArray) {
        field_2 = stringArray;
    }

    public static String[] d() {
        return field_2;
    }

    static {
        if (Class527.d() != null) {
            Class527.b(new String[2]);
        }
    }
}

