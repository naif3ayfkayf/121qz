/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class281;
import manthe.Class489;
import manthe.Class64;

public class Class634
extends Class489 {
    public Class228 field_0;
    private Class64 field_1;
    private Class64 field_2;
    private Class228 field_3;
    private Class228 field_4;
    private Class228 field_5;

    public Class634() {
        super(Class15.field_216);
        if (Class192.c() == 13) {
            this.field_1 = this.b("mainModel", true, Class15.field_133);
        } else {
            this.field_3 = this.a("getMainModel", true, Class15.field_133, new Class[0]);
            this.field_2 = this.b("field_177097_h", Class281.field_1, List.class);
            this.field_4 = this.a("unsetBrightness", true, Void.TYPE, new Class[0]);
            this.field_5 = this.a("setBrightness", true, Boolean.TYPE, new Class[]{Class15.field_15, Float.TYPE, Boolean.TYPE});
            this.field_0 = this.a("renderName", true, Void.TYPE, new Class[]{Class15.field_15, Double.TYPE, Double.TYPE, Double.TYPE});
        }
    }

    boolean method_0(Object object, Object object2, float f10, boolean bl) {
        return this.field_5.h(object, object2, Float.valueOf(f10), bl);
    }

    private Object method_1(Object object) {
        return this.field_2.f(object);
    }

    private Object method_2(Object object) {
        if (Class192.c() == 13) {
            return this.field_1.f(object);
        }
        return this.field_3.e(object, new Object[0]);
    }

    private void method_3(Object object, Object object2) {
        this.field_2.a(object, object2);
    }

    private void method_4(Object object) {
        this.field_4.p(object, new Object[0]);
    }

    static Object method_5(Class634 class634, Object object) {
        return class634.method_2(object);
    }

    static Object method_6(Class634 class634, Object object) {
        return class634.method_1(object);
    }

    static void method_7(Class634 class634, Object object, Object object2) {
        class634.method_3(object, object2);
    }

    static void method_8(Class634 class634, Object object) {
        class634.method_4(object);
    }
}

