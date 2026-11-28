/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class121;
import manthe.Class336;
import manthe.Class523;
import manthe.Class70;
import manthe.Class946;
import manthe.Class989;

public class Class18
implements Runnable {
    private final Class946 field_0;
    private final Class70 field_1;
    private final boolean field_2;
    private final Object field_3;
    private Class523 field_4;

    public Class18(String string, String string2, boolean bl, Object object) {
        this.field_0 = new Class989(string, string2);
        this.field_1 = new Class70();
        this.field_2 = bl;
        this.field_3 = object;
    }

    @Override
    public void run() {
        Class121 class121 = this.field_1.a("authenticate", this.field_0, Class121.class);
        if (class121 == null) {
            return;
        }
        if (class121.h() != null) {
            return;
        }
        this.field_4 = Class523.a(class121.b().a(), class121.b().b(), class121.d(), class121.b().c() ? "legacy" : "mojang");
        if (this.field_2) {
            Class336.a(this.field_4);
        }
    }

    public Class523 a() {
        return this.field_4;
    }
}

