/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class707
extends Class489 {
    private final Class228 field_0 = this.a("isSameTeam", true, Boolean.TYPE, new Class[]{Class15.field_83});
    private static String[] field_1;

    public Class707() {
        super(Class15.field_83);
    }

    private boolean method_0(Object object, Object object2) {
        return this.field_0.h(object, object2);
    }

    static boolean method_1(Class707 class707, Object object, Object object2) {
        return class707.method_0(object, object2);
    }

    public static void b(String[] stringArray) {
        field_1 = stringArray;
    }

    public static String[] d() {
        return field_1;
    }

    static {
        if (Class707.d() == null) {
            Class707.b(new String[5]);
        }
    }
}

