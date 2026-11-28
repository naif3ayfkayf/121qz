/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class422;
import manthe.Class424;
import manthe.Class452;
import manthe.Class455;

public class Class878 {
    public static boolean a(Class424 class424) {
        return Class878.a(class424, false);
    }

    public static boolean a(Class424 class424, boolean bl) {
        if (class424.e() || class424.k().e()) {
            return false;
        }
        if (bl && class424.k().a(Class15.field_102)) {
            return true;
        }
        if (!class424.k().a(Class15.field_28)) {
            return false;
        }
        Class452 class452 = new Class452(class424.k().a());
        if (class452.c(class424) == null) {
            return false;
        }
        if (Class452.d(class424)) {
            for (Class422 class422 : class452.f(class424)) {
                if (class422.g() != 6) continue;
                return true;
            }
        }
        return false;
    }

    public static boolean a(Class455 class455) {
        return class455.a(Class15.field_89) || class455.a(Class15.field_90);
    }
}

