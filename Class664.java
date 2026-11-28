/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class255;
import manthe.Class489;
import manthe.Class64;

public class Class664
extends Class489 {
    private final Class64 field_0 = this.b(Class255.field_1 ? "lidAngle" : "field_145972_a", true, Float.TYPE);
    private final Class64 field_1 = this.b(Class255.field_1 ? "numPlayersUsing" : "field_145973_j", true, Integer.TYPE);

    public Class664() {
        super(Class15.field_93);
    }

    public float a(Object object) {
        return this.field_0.b(object);
    }

    public int b(Object object) {
        return this.field_1.c(object);
    }
}

