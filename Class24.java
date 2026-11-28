/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class145;
import manthe.Class169;
import manthe.Class189;
import manthe.Class945;

public class Class24
implements Class189 {
    private static String field_0;

    public void a(Class945 class945) {
        if (class945.p() != null && class945.p() instanceof Class145) {
            Class145 class145 = (Class145)class945.p();
            for (Class169 class169 : class145.t()) {
                Class169 class1692 = class169;
                Object c2 = class1692.c();
                if (c2 == null) continue;
                if (!class945.e()) {
                    c2.a(false);
                    continue;
                }
                class1692.c().a(class145.b(class1692));
            }
        }
    }

    public static void b(String string) {
        field_0 = string;
    }

    public static String b() {
        return field_0;
    }

    static {
        if (Class24.b() == null) {
            Class24.b("k4L8Lc");
        }
    }
}

