/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class192;
import manthe.Class489;
import manthe.Class64;

public class Class647
extends Class489 {
    private final Class64 field_0;
    private final Class64 field_1;

    public Class647() {
        super(Class15.field_80);
        if (Class192.c() >= 23) {
            this.field_0 = this.a("MOVEMENT_SPEED", true, Class15.field_79);
            this.field_1 = this.a("ATTACK_DAMAGE", true, Class15.field_79);
        } else {
            this.field_0 = this.a("movementSpeed", true, Class15.field_79);
            this.field_1 = this.a("attackDamage", true, Class15.field_79);
        }
    }

    public Object e() {
        return this.field_0.f(null);
    }

    public Object d() {
        return this.field_1.f(null);
    }
}

