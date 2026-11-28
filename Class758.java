/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1405;
import manthe.Class1436;
import manthe.Class1464;
import manthe.Class44;
import manthe.Class761;
import manthe.Class938;
import manthe.Class971;

public class Class758
extends Class761 {
    private final int field_0;
    private final boolean field_1;

    public Class758(int n, boolean bl) {
        this.field_0 = n;
        this.field_1 = bl;
    }

    @Override
    public boolean fire() {
        int n = -100 + this.getButton();
        if (!this.getButtonState()) {
            return this.d();
        }
        if (!Class938.field_6.h()) {
            Class971.a();
        }
        if (Class938.field_6.t().field_28.u().booleanValue() && this.getButton() == 2) {
            Class938.field_6.N().f();
        }
        for (Class44 class1452 : Class938.field_6.l().d()) {
            if (!class1452.a(n)) continue;
            return this.d();
        }
        for (Class1405 class1405 : Class938.field_6.H().e()) {
            if (!class1405.c().isEmpty()) {
                class1405.a(n);
            }
            if (!class1405.N()) continue;
            class1405.a(this);
        }
        if (this.getButtonState()) {
            Class1436 class1436 = Class938.field_6.f().b(n);
            if (class1436 == null) {
                return this.d();
            }
            Class938.field_6.H().b(Class1464.class).a(class1436);
        }
        return this.d();
    }

    public boolean getButtonState() {
        return this.field_1;
    }

    public int getButton() {
        return this.field_0;
    }
}

