/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Set;
import manthe.Class15;
import manthe.Class228;
import manthe.Class404;
import manthe.Class489;
import manthe.Class64;

public class Class541
extends Class489 {
    private final Class64 field_0 = this.b("entityList", true, Set.class);
    private final Class228 field_1 = this.a("getEntityByID", true, Class15.field_2, new Class[]{Integer.TYPE});
    private final Class228 field_2 = this.a("addEntityToWorld", true, Void.TYPE, new Class[]{Integer.TYPE, Class15.field_2});

    public Class541() {
        super(Class15.field_14);
    }

    public Set a(Object object) {
        return (Set)this.field_0.f(object);
    }

    public Object a(Object object, int n) {
        return this.field_1.e(object, n);
    }

    public void a(Object object, int n, Class404 class404) {
        this.field_2.p(object, n, class404.a());
    }
}

