/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class659
extends Class489 {
    public Class228 field_0 = this.a("endStartSection", true, Void.TYPE, new Class[]{String.class});
    private static int[] field_1;

    public Class659() {
        super(Class15.field_291);
    }

    public static void b(int[] nArray) {
        field_1 = nArray;
    }

    public static int[] d() {
        return field_1;
    }

    static {
        if (Class659.d() != null) {
            Class659.b(new int[1]);
        }
    }
}

