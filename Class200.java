/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class15;
import manthe.Class192;
import manthe.Class281;
import manthe.Class349;
import manthe.Class397;
import manthe.Class412;
import manthe.Class424;
import manthe.Class439;
import manthe.Class446;
import manthe.Class455;
import manthe.Class525;

public class Class200 {
    public static Class455 a(String string) {
        Class281 class281;
        Iterator iterator = Class455.j().f().iterator();
        String string2 = "";
        while (true) {
            Object object;
            if (!iterator.hasNext()) {
                return null;
            }
            if (Class192.c() == 13) {
                string2 = (String)iterator.next();
                object = Class455.j().a(string2);
            } else {
                class281 = new Class525(iterator.next());
                string2 = class281.f();
                object = Class455.j().a(class281.a());
            }
            string2 = string2.replace("minecraft:", "");
            string2 = string2.toLowerCase();
            if (!Class15.field_27.isInstance(object)) continue;
            class281 = new Class455(object);
            if (string2.equalsIgnoreCase(string)) break;
        }
        return class281;
    }

    public static double a(Class424 class424) {
        if (class424.d() && class424.k().a(Class15.field_104)) {
            Class439 class439 = new Class439(class424.k());
            int n = class439.m();
            return (double)n + (double)((100 - n * 4) * Class397.a(0, class424) * 4) * 0.0075;
        }
        return 0.0;
    }

    public static float b(Class424 class424) {
        float f10;
        if (class424 == null || !class424.k().a(Class15.field_43) && !class424.k().a(Class15.field_116)) {
            return 0.0f;
        }
        if (class424.k().a(Class15.field_43)) {
            Class446 class446 = new Class446(class424.k().a());
            f10 = class446.l();
        } else {
            Class412 class412 = new Class412(class424.k().a());
            f10 = class412.k();
        }
        return (float)Class397.a(Class349.f().l(), class424) * 1.25f + f10 + (float)Class397.a(Class349.g().l(), class424) * 0.01f;
    }
}

