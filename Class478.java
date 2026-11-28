/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class281;
import manthe.Class703;

public class Class478
extends Class281 {
    private static Class478 field_0;
    private static Class478 field_1;

    public Class478(Object object) {
        super(object);
    }

    public static Class478 g() {
        if (field_0 == null) {
            field_0 = new Class478(Class703.method_2(Class478.a.M().field_183));
        }
        return field_0;
    }

    public static Class478 f() {
        if (field_1 == null) {
            field_1 = new Class478(Class703.method_3(Class478.a.M().field_183));
        }
        return field_1;
    }
}

