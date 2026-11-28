/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class673
extends Class489 {
    private final Class228 field_0 = this.a("<init>", false, Void.TYPE, new Class[]{String.class});
    private final Class64 field_1 = this.b("text", true, String.class);

    public Class673() {
        super(Class15.field_200);
    }

    private Object method_0(String string) {
        return this.field_0.a(string);
    }

    private void method_1(Object object, String string) {
        this.field_1.a(object, string);
    }

    private String method_2(Object object) {
        return this.field_1.f(object).toString();
    }

    static Object method_3(Class673 class673, String string) {
        return class673.method_0(string);
    }

    static String method_4(Class673 class673, Object object) {
        return class673.method_2(object);
    }

    static void method_5(Class673 class673, Object object, String string) {
        class673.method_1(object, string);
    }
}

