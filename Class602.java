/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class602
extends Class489 {
    private final Class64 field_0 = this.b("slotIndex", true, Integer.TYPE);
    private final Class64 field_1 = this.b("index", true, Integer.TYPE);
    private final Class64 field_2 = this.a("MAINHAND", true, Class15.field_229);

    public Class602() {
        super(Class15.field_229);
    }

    private int method_0(Object object) {
        return this.field_0.c(object);
    }

    private int method_1(Object object) {
        return this.field_1.c(object);
    }

    private Object method_2() {
        return this.field_2.f(null);
    }

    static Object method_3(Class602 class602) {
        return class602.method_2();
    }

    static int method_4(Class602 class602, Object object) {
        return class602.method_0(object);
    }

    static int method_5(Class602 class602, Object object) {
        return class602.method_1(object);
    }
}

