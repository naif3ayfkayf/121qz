/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class668
extends Class489 {
    private final Class228 field_0 = this.a("getFormattedText", true, String.class, new Class[0]);
    private final Class228 field_1 = this.a("getUnformattedText", true, String.class, new Class[0]);

    public Class668() {
        super(Class15.field_199);
    }

    private String method_0(Object object) {
        return (String)this.field_0.e(object, new Object[0]);
    }

    private String method_1(Object object) {
        return (String)this.field_1.e(object, new Object[0]);
    }

    static String method_2(Class668 class668, Object object) {
        return class668.method_0(object);
    }

    static String method_3(Class668 class668, Object object) {
        return class668.method_1(object);
    }
}

