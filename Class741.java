/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class281;
import manthe.Class341;
import manthe.Class382;
import manthe.Class48;
import manthe.Class761;
import manthe.Class938;

public class Class741
extends Class761 {
    private final Class382 field_0;
    private final Class341 field_1;
    private static Class281[] field_2;

    public Class741(Object object) {
        this.field_1 = new Class341(object);
        this.field_0 = Class382.f();
    }

    public Class382 getTessellator() {
        return this.field_0;
    }

    public Class341 getBlock() {
        return this.field_1;
    }

    @Override
    public boolean fire() {
        Class48 class48 = Class938.field_6.H().b(Class48.class);
        if (class48.N() && !class48.a(this.field_1) && this.field_0.g()) {
            this.field_0.a(255, 255, 255, class48.S());
        }
        return super.fire();
    }

    public static void a(Class281[] class281Array) {
        field_2 = class281Array;
    }

    public static Class281[] e() {
        return field_2;
    }

    static {
        if (Class741.e() != null) {
            Class741.a(new Class281[2]);
        }
    }
}

