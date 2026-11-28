/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class720
extends Class489 {
    private final Class64 field_0;
    private final Class228 field_1 = Class192.c() == 13 ? this.a("getEntitiesWithinAABBForEntity", true, Void.TYPE, new Class[]{Class15.field_2, Class15.field_182, List.class, Class15.field_179}) : this.a("getEntitiesWithinAABBForEntity", true, Void.TYPE, new Class[]{Class15.field_2, Class15.field_182, List.class, Class15.field_284});

    public Class720() {
        super(Class15.field_127);
        this.field_0 = this.b("isChunkLoaded", true, Boolean.TYPE);
    }

    public void a(Object object, Object object2, Object object3, List list, Object object4) {
        this.field_1.p(object, object2, object3, list, object4);
    }

    public boolean a(Object object) {
        return this.field_0.d(object);
    }
}

