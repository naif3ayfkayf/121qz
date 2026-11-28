/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1342;
import manthe.Class44;
import manthe.Class938;

public class Class1385
extends Class1342 {
    public Class1385(String string) {
        super(string);
        this.e(false);
    }

    @Override
    public double g() {
        return 0.0;
    }

    @Override
    public double h() {
        return 0.0;
    }

    @Override
    public void Q() {
        if (!this.L()) {
            this.c("");
            return;
        }
        Class44 class44 = Class938.field_6.l().a(this.N());
        if (class44 != null) {
            return;
        }
        class44 = new Class44(this.N(), "4.06");
        class44.B();
        Class938.field_6.l().b(class44);
        this.c("");
    }

    @Override
    public double n() {
        return this.e() + 2.5;
    }
}

