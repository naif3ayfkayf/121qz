/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.net.URL;
import manthe.Class15;
import manthe.Class489;
import manthe.Class64;

public class Class491
extends Class489 {
    public final Class64 field_0 = this.a("BASE_URL", false, String.class);
    public final Class64 field_1 = this.a("JOIN_URL", false, URL.class);
    public final Class64 field_2 = this.a("CHECK_URL", false, URL.class);
    public final Class64 field_3 = this.a("WHITELISTED_DOMAINS", false, String[].class);
    private static int[] field_4;

    public Class491() {
        super(Class15.field_87);
    }

    public static void b(int[] nArray) {
        field_4 = nArray;
    }

    public static int[] d() {
        return field_4;
    }

    static {
        if (Class491.d() == null) {
            Class491.b(new int[3]);
        }
    }
}

