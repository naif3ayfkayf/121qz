/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class624
extends Class489 {
    private final Class64 field_0;
    private final Class228 field_1 = this.a("getStack", true, Class15.field_26, new Class[0]);
    private static String[] field_2;

    public Class624() {
        super(Class15.field_30);
        this.field_0 = this.b("slotNumber", true, Integer.TYPE);
    }

    public Object a(Object object) {
        return this.field_1.e(object, new Object[0]);
    }

    private int method_0(Object object) {
        return this.field_0.c(object);
    }

    static int method_1(Class624 class624, Object object) {
        return class624.method_0(object);
    }

    public static void b(String[] stringArray) {
        field_2 = stringArray;
    }

    public static String[] d() {
        return field_2;
    }

    static {
        if (Class624.d() != null) {
            Class624.b(new String[5]);
        }
    }
}

