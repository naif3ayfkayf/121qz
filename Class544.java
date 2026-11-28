/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class544
extends Class489 {
    public final Class228 field_0 = this.b("gc", false, Void.TYPE, new Class[0]);
    private static String[] field_1;

    public Class544() {
        super(Class15.field_278);
    }

    public static void b(String[] stringArray) {
        field_1 = stringArray;
    }

    public static String[] d() {
        return field_1;
    }

    static {
        if (Class544.d() == null) {
            Class544.b(new String[2]);
        }
    }
}

