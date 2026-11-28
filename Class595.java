/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class595
extends Class489 {
    private final Class228 field_0 = this.a("getTexture", true, Class15.field_129, new Class[]{Class15.field_52});
    public Class228 field_1 = this.a("bindTexture", true, Void.TYPE, new Class[]{Class15.field_52});
    private static String[] field_2;

    public Class595() {
        super(Class15.field_49);
    }

    private Object method_0(Object object, Object object2) {
        return this.field_0.e(object, object2);
    }

    private void method_1(Object object, Object object2) {
        this.field_1.p(object, object2);
    }

    static Object method_2(Class595 class595, Object object, Object object2) {
        return class595.method_0(object, object2);
    }

    static void method_3(Class595 class595, Object object, Object object2) {
        class595.method_1(object, object2);
    }

    public static void b(String[] stringArray) {
        field_2 = stringArray;
    }

    public static String[] d() {
        return field_2;
    }

    static {
        if (Class595.d() != null) {
            Class595.b(new String[4]);
        }
    }
}

