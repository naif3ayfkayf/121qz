/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class281;
import manthe.Class489;
import manthe.Class64;

public class Class650
extends Class489 {
    private final Class64 field_0 = this.b("fuse", true, Integer.TYPE);
    private static Class281[] field_1;

    public Class650() {
        super(Class15.field_142);
    }

    public int a(Object object) {
        return this.field_0.c(object);
    }

    public static void b(Class281[] class281Array) {
        field_1 = class281Array;
    }

    public static Class281[] d() {
        return field_1;
    }

    static {
        if (Class650.d() == null) {
            Class650.b(new Class281[4]);
        }
    }
}

