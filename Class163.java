/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import manthe.Class28;
import manthe.Class295;
import manthe.Class336;
import manthe.Class895;

public class Class163 {
    private final Class28 field_0 = new Class28();
    private String field_1;
    private String field_2;
    private static String field_3;

    public void a(boolean bl) {
        String string;
        if (!this.field_0.a(1000L)) {
            return;
        }
        this.field_0.d();
        if (!bl) {
            Class1.updc(null, null);
            return;
        }
        Class295 class295 = Class336.g();
        String string2 = "Not in a server";
        if (class295.d()) {
            string2 = "Playing legit on " + class295.f();
        }
        if ((string = Class895.field_12.al()).length() >= 128) {
            string = string.substring(0, 128);
        }
        if (!string2.equals(this.field_1) || !this.field_2.equals(string)) {
            Class1.updc(string2, string);
        }
        this.field_1 = string2;
        this.field_2 = string;
    }

    public static void b(String string) {
        field_3 = string;
    }

    public static String b() {
        return field_3;
    }

    static {
        if (Class163.b() != null) {
            Class163.b("JQYag");
        }
    }
}

