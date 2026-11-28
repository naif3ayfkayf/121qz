/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class686
extends Class489 {
    private final Class228 field_0 = Class192.c() >= 23 ? this.a("<init>", false, Void.TYPE, new Class[]{Class15.field_2}) : this.a("<init>", false, Void.TYPE, new Class[]{Class15.field_2, Class15.field_197});
    private final Class64 field_1;
    private final Class64 field_2;
    private Class228 field_3;
    private Class64 field_4;

    public Class686() {
        super(Class15.field_190);
        if (Class192.c() >= 15) {
            this.field_1 = this.b("action", true, Class15.field_197);
            this.field_2 = this.b("entityId", true, Integer.TYPE);
        } else {
            this.field_1 = this.b("field_149566_b", false, Class15.field_197);
            this.field_2 = this.b("field_149567_a", false, Integer.TYPE);
        }
    }

    private Object method_0(Object object, Object object2) {
        return this.field_0.a(new Object[]{object, object2});
    }

    private Object method_1(Object object) {
        return this.field_0.a(object);
    }

    private Object method_2(Object object) {
        return this.field_1.f(object);
    }

    int method_3(Object object) {
        return this.field_2.c(object);
    }

    static Object method_4(Class686 class686, Object object, Object object2) {
        return class686.method_0(object, object2);
    }

    static Object method_5(Class686 class686, Object object) {
        return class686.method_1(object);
    }

    static Object method_6(Class686 class686, Object object) {
        return class686.method_2(object);
    }
}

