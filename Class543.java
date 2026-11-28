/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class543
extends Class489 {
    private final Class64 field_0 = this.b("entityLiving", false, Class15.field_15);
    private static int[] field_1;

    public Class543() {
        super(Class15.field_240);
    }

    public Object a(Object object) {
        return this.field_0.f(object);
    }

    public static void b(int[] nArray) {
        field_1 = nArray;
    }

    public static int[] d() {
        return field_1;
    }

    static {
        if (Class543.d() != null) {
            Class543.b(new int[5]);
        }
    }
}

