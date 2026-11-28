/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.UUID;
import manthe.Class281;
import manthe.Class519;

public class Class249
extends Class281 {
    public Class249(Object object) {
        super(object);
    }

    public static Class249 a(UUID uUID, String string) {
        return new Class249(Class519.method_3(Class249.a.M().field_95, uUID, string));
    }

    public UUID g() {
        return Class519.method_4(Class249.a.M().field_95, this.b);
    }

    public String f() {
        return Class519.method_5(Class249.a.M().field_95, this.b);
    }
}

