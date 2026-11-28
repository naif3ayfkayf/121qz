/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1129;
import manthe.Class281;

public abstract class Class992 {
    private final Class1129 field_0;
    private static Class281[] field_1;

    public Class992(Class1129 class1129) {
        this.field_0 = class1129;
    }

    public abstract void a(Object var1);

    public Class1129 a() {
        return this.field_0;
    }

    public static void b(Class281[] class281Array) {
        field_1 = class281Array;
    }

    public static Class281[] b() {
        return field_1;
    }

    static {
        if (Class992.b() != null) {
            Class992.b(new Class281[1]);
        }
    }
}

