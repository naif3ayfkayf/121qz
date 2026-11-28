/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;

public class Class639
extends Class489 {
    private final Class228 field_0 = this.a("getSizeInventory", true, Integer.TYPE, new Class[0]);
    private final Class228 field_1 = this.a("getStackInSlot", true, Class15.field_26, new Class[]{Integer.TYPE});
    private Class228 field_2;
    private Class228 field_3;

    public Class639() {
        super(Class15.field_74);
        if (Class192.c() == 13) {
            this.field_2 = this.a("getInventoryName", true, String.class, new Class[0]);
            this.field_3 = this.a("hasCustomInventoryName", true, Boolean.TYPE, new Class[0]);
        }
    }

    private int method_0(Object object) {
        return this.field_0.o(object, new Object[0]);
    }

    private Object method_1(Object object, int n) {
        return this.field_1.e(object, n);
    }

    private String method_2(Object object) {
        return this.field_2.e(object, new Object[0]).toString();
    }

    private boolean method_3(Object object) {
        return this.field_3.h(object, new Object[0]);
    }

    static String method_4(Class639 class639, Object object) {
        return class639.method_2(object);
    }

    static int method_5(Class639 class639, Object object) {
        return class639.method_0(object);
    }

    static Object method_6(Class639 class639, Object object, int n) {
        return class639.method_1(object, n);
    }

    static boolean method_7(Class639 class639, Object object) {
        return class639.method_3(object);
    }
}

