/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class658
extends Class489 {
    private final Class228 field_0 = this.a("<init>", false, Void.TYPE, new Class[]{Float.TYPE, Float.TYPE, Boolean.TYPE});

    public Class658() {
        super(Class15.field_220);
    }

    private Object method_0(float f10, float f11, boolean bl) {
        return this.field_0.a(new Object[]{Float.valueOf(f10), Float.valueOf(f11), bl});
    }

    static Object method_1(Class658 class658, float f10, float f11, boolean bl) {
        return class658.method_0(f10, f11, bl);
    }
}

