/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1364;
import manthe.Class1405;
import manthe.Class1516;
import manthe.Class154;
import manthe.Class761;
import manthe.Class938;

public class Class754
extends Class761 {
    private final float field_0;

    public Class754(int n, float f10) {
        this.a = n;
        this.field_0 = f10;
    }

    @Override
    public boolean fire() {
        for (Class1405 class1405 : Class938.field_6.H().e()) {
            if (class1405 instanceof Class1516 && this.a() == Class154.field_0) {
                ((Class1516)class1405).c(this);
            }
            if (!class1405.N()) continue;
            if (this.a() == Class154.field_0) {
                class1405.b(this);
                continue;
            }
            class1405.a(this);
        }
        if (this.a() == Class154.field_0 && Class1364.field_0 != null) {
            Class1364.field_0.m();
        }
        return this.d();
    }

    public float getTicks() {
        return this.field_0;
    }
}

