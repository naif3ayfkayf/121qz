/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import manthe.Class15;
import manthe.Class192;
import manthe.Class489;
import manthe.Class64;

public class Class588
extends Class489 {
    private final Class64 field_0;
    private Class64 field_1;

    public Class588() {
        super(Class15.field_234);
        if (Class192.c() > 13) {
            this.field_1 = this.b("particleEmitters", true, List.class);
            this.field_0 = this.a("fxLayers", true, "[[Ljava/util/List;");
        } else {
            this.field_0 = this.a("fxLayers", true, "[Ljava/util/List;");
        }
    }

    public List c(Object object) {
        return (List)this.field_1.f(object);
    }

    private List[][] method_0(Object object) {
        if (object != null && this.field_0 != null && !this.field_0.d()) {
            return (List[][])this.field_0.e(object);
        }
        return new List[0][];
    }

    private List[] method_1(Object object) {
        return (List[])this.field_0.e(object);
    }

    static List[][] method_2(Class588 class588, Object object) {
        return class588.method_0(object);
    }

    static List[] method_3(Class588 class588, Object object) {
        return class588.method_1(object);
    }
}

