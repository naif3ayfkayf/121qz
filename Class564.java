/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class281;
import manthe.Class489;

public class Class564
extends Class489 {
    private static Class281[] field_0;

    public Class564() {
        super(Class15.field_287);
    }

    public static void b(Class281[] class281Array) {
        field_0 = class281Array;
    }

    public static Class281[] d() {
        return field_0;
    }

    static {
        if (Class564.d() == null) {
            Class564.b(new Class281[1]);
        }
    }
}

