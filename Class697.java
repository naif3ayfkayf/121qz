/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Map;
import manthe.Class15;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class697
extends Class489 {
    private final Class64 field_0 = this.b("tagMap", true, Map.class);
    private final Class228 field_1 = this.a("getShort", true, Short.TYPE, new Class[]{String.class});
    private final Class228 field_2 = this.a("getTag", true, Class15.field_109, new Class[]{String.class});

    public Class697() {
        super(Class15.field_111);
    }

    private Object method_0(Object object, String string) {
        return this.field_2.e(object, string);
    }

    private Map method_1(Object object) {
        return (Map)this.field_0.f(object);
    }

    private short method_2(Object object, String string) {
        return this.field_1.b(object, string);
    }

    static short method_3(Class697 class697, Object object, String string) {
        return class697.method_2(object, string);
    }

    static Map method_4(Class697 class697, Object object) {
        return class697.method_1(object);
    }

    static Object method_5(Class697 class697, Object object, String string) {
        return class697.method_0(object, string);
    }
}

