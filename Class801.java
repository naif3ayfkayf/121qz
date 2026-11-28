/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class317;
import manthe.Class766;
import manthe.Class784;

public class Class801
extends Class784 {
    private final Class317 field_0;

    public Class801(Class317 class317) {
        super(class317);
        this.field_0 = class317;
    }

    @Override
    public boolean fire() {
        return new Class766(this.field_0.m().a(), this.field_0.h().a(), this.field_0.k()).fire();
    }
}

