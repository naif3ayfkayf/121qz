/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Collection;
import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class661
extends Class489 {
    private final Class64 field_0 = this.b("doneLoadingTerrain", true, Boolean.TYPE);
    private final Class228 field_1 = Class192.c() >= 23 ? this.a("sendPacket", true, Void.TYPE, new Class[]{Class15.field_64}) : this.a("addToSendQueue", true, Void.TYPE, new Class[]{Class15.field_64});
    private Class228 field_2;

    public Class661() {
        super(Class15.field_63);
        if (Class192.c() > 13) {
            this.field_2 = this.a("getPlayerInfoMap", true, Collection.class, new Class[0]);
        }
    }

    private boolean method_0(Object object) {
        return this.field_0.d(object);
    }

    private void method_1(Object object, Object object2) {
        this.field_1.p(object, object2);
    }

    private Collection method_2(Object object) {
        return (Collection)this.field_2.e(object, new Object[0]);
    }

    static boolean method_3(Class661 class661, Object object) {
        return class661.method_0(object);
    }

    static void method_4(Class661 class661, Object object, Object object2) {
        class661.method_1(object, object2);
    }

    static Collection method_5(Class661 class661, Object object) {
        return class661.method_2(object);
    }
}

