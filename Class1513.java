/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class1086;
import manthe.Class1405;
import manthe.Class150;
import manthe.Class235;
import manthe.Class336;
import manthe.Class422;
import manthe.Class769;
import manthe.Class967;

public class Class1513
extends Class1405 {
    private final Class967 field_0 = new Class967("Night Vision");
    private final Class967 field_1 = new Class967("Gamma");
    private final Class150 field_2 = Class150.a((Object)this, "Mode", this.field_0, this.field_0, this.field_1);
    private float field_3 = -1.0f;

    public Class1513() {
        super("Fullbright", -256, Class106.field_3);
        this.a(this.field_2);
        ((Class1086)this.field_2.c()).a(new Class235(this));
    }

    @Override
    public void b(Class769 class769) {
        if (this.field_2.v().equals(this.field_0)) {
            Class336.k().a(Class422.a(16, 5220, 0));
        } else {
            Class336.s().b(100.0f);
        }
    }

    @Override
    public void s() {
        this.field_3 = Class336.s().p();
    }

    @Override
    public void J() {
        if (this.field_2.v().equals(this.field_0)) {
            if (Class336.k().d()) {
                Class336.k().f(16);
            }
        } else {
            Class336.s().b(this.field_3);
        }
    }

    static Class967 method_0(Class1513 class1513) {
        return class1513.field_1;
    }

    static Class150 method_1(Class1513 class1513) {
        return class1513.field_2;
    }

    static float method_2(Class1513 class1513) {
        return class1513.field_3;
    }
}

