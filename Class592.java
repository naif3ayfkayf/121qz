/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import manthe.Class15;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class592
extends Class489 {
    private final Class228 field_0;
    private final Class228 field_1;
    private final Class228 field_2;
    private final Class64 field_3 = this.b("listShaders", true, List.class);

    public Class592() {
        super(Class15.field_53);
        this.field_0 = this.a("<init>", false, Void.TYPE, new Class[]{Class15.field_49, Class15.field_50, Class15.field_51, Class15.field_52});
        this.field_1 = this.a("createBindFramebuffers", true, Void.TYPE, new Class[]{Integer.TYPE, Integer.TYPE});
        this.field_2 = this.a("deleteShaderGroup", true, Void.TYPE, new Class[0]);
    }

    public Object a(Object object, Object object2, Object object3, Object object4) {
        return this.field_0.a(new Object[]{object, object2, object3, object4});
    }

    public void a(Object object, int n, int n6) {
        this.field_1.p(object, n, n6);
    }

    public void a(Object object) {
        this.field_2.p(object, new Object[0]);
    }

    public List b(Object object) {
        return (List)this.field_3.f(object);
    }
}

