/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import manthe.Class15;
import manthe.Class228;
import manthe.Class489;

public class Class528
extends Class489 {
    public Class228 field_0 = this.a("sortedCopy", false, List.class, new Class[]{Iterable.class});
    private static String field_1;

    public Class528() {
        super(Class15.field_283);
    }

    public List a(Object object, Iterable iterable) {
        return (List)this.field_0.e(object, iterable);
    }

    public static void b(String string) {
        field_1 = string;
    }

    public static String d() {
        return field_1;
    }

    static {
        if (Class528.d() == null) {
            Class528.b("j6jkC");
        }
    }
}

