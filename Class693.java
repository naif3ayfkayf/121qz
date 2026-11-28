/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;

public class Class693
extends Class489 {
    private Class228 field_0;
    private Class228 field_1;

    public Class693() {
        super(Class15.field_99);
        if (Class192.c() >= 23) {
            this.field_1 = this.a("getCachedEntity", true, Class15.field_2, new Class[0]);
        } else {
            this.field_0 = this.a("getEntityNameToSpawn", true, String.class, new Class[0]);
        }
    }

    private String method_0(Object object) {
        return (String)this.field_0.e(object, new Object[0]);
    }

    private Object method_1(Object object) {
        return this.field_1.e(object, new Object[0]);
    }

    static Object method_2(Class693 class693, Object object) {
        return class693.method_1(object);
    }

    static String method_3(Class693 class693, Object object) {
        return class693.method_0(object);
    }
}

