/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class641
extends Class489 {
    public final Class228 field_0 = this.a("doRender", true, Void.TYPE, new Class[]{Class15.field_2, Double.TYPE, Double.TYPE, Double.TYPE, Float.TYPE, Float.TYPE});

    public Class641() {
        super(Class15.field_132);
    }

    private void method_0(Object object, Object object2, double d3, double d4, double d5, float f10, float f11) {
        this.field_0.p(object, object2, d3, d4, d5, Float.valueOf(f10), Float.valueOf(f11));
    }

    static void method_1(Class641 class641, Object object, Object object2, double d3, double d4, double d5, float f10, float f11) {
        class641.method_0(object, object2, d3, d4, d5, f10, f11);
    }
}

