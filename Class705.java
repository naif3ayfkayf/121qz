/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;

public class Class705
extends Class489 {
    private final Class228 field_0;
    private Class228 field_1;

    public Class705() {
        super(Class15.field_64);
        if (Class192.c() == 13) {
            this.field_1 = this.a("hasPriority", true, Boolean.TYPE, new Class[0]);
        }
        this.field_0 = this.a("processPacket", true, Void.TYPE, new Class[]{Class15.field_70});
    }

    private boolean method_0(Object object) {
        return this.field_1.h(object, new Object[0]);
    }

    private void method_1(Object object, Object object2) {
        this.field_0.p(object, object2);
    }

    static boolean method_2(Class705 class705, Object object) {
        return class705.method_0(object);
    }

    static void method_3(Class705 class705, Object object, Object object2) {
        class705.method_1(object, object2);
    }
}

