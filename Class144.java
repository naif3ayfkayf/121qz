/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import manthe.Class1030;
import manthe.Class1068;
import manthe.Class169;

public abstract class Class144<C>
extends Class169<List<C>, Class1068> {
    private static String field_0;

    public Class144(Object object, String string, Class1068 class1068) {
        super(object, string, class1068);
    }

    public abstract C a(String var1, int var2);

    @Override
    public abstract void a(Class1030 var1);

    public static void b(String string) {
        field_0 = string;
    }

    public static String a() {
        return field_0;
    }

    static {
        if (Class144.a() != null) {
            Class144.b("fjCwNc");
        }
    }
}

