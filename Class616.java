/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class281;
import manthe.Class489;
import manthe.Class64;

public class Class616
extends Class489 {
    private final Class64 field_0 = this.a("GOLD", Class281.field_1, Class15.field_156);
    private static int[] field_1;

    public Class616() {
        super(Class15.field_156);
    }

    private Object method_0() {
        return this.field_0.f(null);
    }

    static Object method_1(Class616 class616) {
        return class616.method_0();
    }

    public static void b(int[] nArray) {
        field_1 = nArray;
    }

    public static int[] e() {
        return field_1;
    }

    static {
        if (Class616.e() != null) {
            Class616.b(new int[5]);
        }
    }
}

