/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class228;
import manthe.Class281;
import manthe.Class489;

public class Class619
extends Class489 {
    private final Class228 field_0 = this.a("func_148090_a", Class281.field_1, Void.TYPE, new Class[]{Float.TYPE});
    private final Class228 field_1 = this.a("func_148087_a", Class281.field_1, Void.TYPE, new Class[]{Float.TYPE, Float.TYPE});
    private static Class281[] field_2;

    public Class619() {
        super(Class15.field_268);
    }

    public void a(Object object, float f10) {
        this.field_0.p(object, Float.valueOf(f10));
    }

    public void a(Object object, float f10, float f11) {
        this.field_1.p(object, Float.valueOf(f10), Float.valueOf(f11));
    }

    public static void b(Class281[] class281Array) {
        field_2 = class281Array;
    }

    public static Class281[] d() {
        return field_2;
    }

    static {
        if (Class619.d() == null) {
            Class619.b(new Class281[4]);
        }
    }
}

