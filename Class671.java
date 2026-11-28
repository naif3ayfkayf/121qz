/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class671
extends Class489 {
    private final Class228 field_0 = this.a("<init>", false, Void.TYPE, new Class[]{Class15.field_103});
    private static int[] field_1;

    public Class671() {
        super(Class15.field_194);
    }

    private Object method_0(Object object) {
        return this.field_0.a(object);
    }

    static Object method_1(Class671 class671, Object object) {
        return class671.method_0(object);
    }

    public static void b(int[] nArray) {
        field_1 = nArray;
    }

    public static int[] d() {
        return field_1;
    }

    static {
        if (Class671.d() == null) {
            Class671.b(new int[1]);
        }
    }
}

