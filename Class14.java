/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class1243;
import manthe.Class133;
import manthe.Class1405;
import manthe.Class336;
import manthe.Class363;
import manthe.Class769;

public class Class14
extends Class1405 {
    private static boolean field_0;
    private final Class133 field_1 = Class133.a(this, "Use buckets", true);
    private final Class133 field_2 = Class133.a(this, "Use cobwebs", true);
    private boolean field_3;
    private boolean field_4;

    public Class14() {
        super("MLG", -16764673, Class106.field_5, "Automatically places water under you when you fall");
        this.a(this.field_1, this.field_2);
    }

    @Override
    public void s() {
    }

    @Override
    public void b(Class769 class769) {
        if (Class336.x().d()) {
            return;
        }
        Class363 class363 = Class336.k();
        if (class363.a8().h()) {
            this.field_3 = false;
            return;
        }
        if (this.field_3 && !class363.v()) {
            this.field_4 = true;
        }
        if (this.field_4 && class363.t() >= 3.0f && !field_0) {
            field_0 = true;
            this.field_4 = false;
            new Thread(new Class1243(this, null)).start();
        }
        if (class363.v()) {
            this.field_4 = false;
        }
        this.field_3 = class363.v();
    }

    static Class133 method_0(Class14 class14) {
        return class14.field_1;
    }

    static Class133 method_1(Class14 class14) {
        return class14.field_2;
    }

    static boolean method_2(boolean bl) {
        field_0 = bl;
        return field_0;
    }
}

