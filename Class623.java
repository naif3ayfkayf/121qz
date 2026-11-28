/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class281;
import manthe.Class489;
import manthe.Class64;

public class Class623
extends Class489 {
    public Class228 field_0;
    private Class64 field_1;
    private Class228 field_2;
    private static Class281[] field_3;

    public Class623() {
        super(Class15.field_135);
        if (Class192.c() > 13) {
            this.field_2 = this.a("getMainModel", true, Class15.field_180, new Class[0]);
        } else {
            this.field_1 = this.b("modelBipedMain", true, Class15.field_134);
        }
        this.field_0 = this.a("doRender", true, Void.TYPE, new Class[]{Class15.field_262, Double.TYPE, Double.TYPE, Double.TYPE, Float.TYPE, Float.TYPE});
    }

    private Object method_0(Object object) {
        if (Class192.c() > 13) {
            return this.field_2.e(object, new Object[0]);
        }
        return this.field_1.f(object);
    }

    static Object method_1(Class623 class623, Object object) {
        return class623.method_0(object);
    }

    public static void b(Class281[] class281Array) {
        field_3 = class281Array;
    }

    public static Class281[] d() {
        return field_3;
    }

    static {
        if (Class623.d() == null) {
            Class623.b(new Class281[1]);
        }
    }
}

