/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class679
extends Class489 {
    private final Class228 field_0;
    private final Class64 field_1 = this.b("username", true, String.class);

    public Class679() {
        super(Class15.field_9);
        this.field_0 = this.a("<init>", false, Void.TYPE, new Class[]{String.class, String.class, String.class, String.class});
    }

    public String a(Object object) {
        return (String)this.field_1.f(object);
    }

    private Object method_0(String string, String string2, String string3, String string4) {
        return this.field_0.a(new Object[]{string, string2, string3, string4});
    }

    static Object method_1(Class679 class679, String string, String string2, String string3, String string4) {
        return class679.method_0(string, string2, string3, string4);
    }
}

