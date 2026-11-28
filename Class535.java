/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class535
extends Class489 {
    private final Class228 field_0;
    private final Class228 field_1 = this.a("setLivingAnimations", true, Void.TYPE, new Class[]{Class15.field_15, Float.TYPE, Float.TYPE, Float.TYPE});
    private final Class228 field_2;

    public Class535() {
        super(Class15.field_133);
        this.field_0 = this.a("setRotationAngles", true, Void.TYPE, new Class[]{Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Class15.field_2});
        this.field_2 = this.a("render", true, Void.TYPE, new Class[]{Class15.field_2, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE});
    }

    private void method_0(Object object, Object object2, float f10, float f11, float f12, float f13, float f14, float f15) {
        this.field_2.p(object, object2, Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14), Float.valueOf(f15));
    }

    private void method_1(Object object, Object object2, float f10, float f11, float f12) {
        this.field_1.p(object, object2, Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12));
    }

    private void method_2(Object object, float f10, float f11, float f12, float f13, float f14, float f15, Object object2) {
        this.field_0.p(object, Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14), Float.valueOf(f15), object2);
    }

    static void method_3(Class535 class535, Object object, Object object2, float f10, float f11, float f12) {
        class535.method_1(object, object2, f10, f11, f12);
    }

    static void method_4(Class535 class535, Object object, float f10, float f11, float f12, float f13, float f14, float f15, Object object2) {
        class535.method_2(object, f10, f11, f12, f13, f14, f15, object2);
    }

    static void method_5(Class535 class535, Object object, Object object2, float f10, float f11, float f12, float f13, float f14, float f15) {
        class535.method_0(object, object2, f10, f11, f12, f13, f14, f15);
    }
}

