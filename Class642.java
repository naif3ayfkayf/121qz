/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Map;
import java.util.Set;
import manthe.Class15;
import manthe.Class281;
import manthe.Class489;
import manthe.Class64;

public class Class642
extends Class489 {
    private final Class64 field_0 = this.a(Class15.field_153, "classLoader", false, Class15.field_152);
    private final Class64 field_1 = this.b("cachedClasses", false, Map.class);
    private final Class64 field_2 = this.b("invalidClasses", false, Set.class);
    private static Class281[] field_3;

    public Class642() {
        super(Class15.field_152);
    }

    public Object e() {
        return this.field_0.f(null);
    }

    public Map a(Object object) {
        return (Map)this.field_1.f(object);
    }

    private Set method_0(Object object) {
        return (Set)this.field_2.f(object);
    }

    static Set method_1(Class642 class642, Object object) {
        return class642.method_0(object);
    }

    public static void b(Class281[] class281Array) {
        field_3 = class281Array;
    }

    public static Class281[] d() {
        return field_3;
    }

    static {
        if (Class642.d() != null) {
            Class642.b(new Class281[3]);
        }
    }
}

