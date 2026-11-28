/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1020;
import manthe.Class1302;
import manthe.Class1342;
import manthe.Class1418;
import manthe.Class938;

public class Class1357
extends Class1342 {
    private boolean field_0 = false;

    public Class1357(String string) {
        super(string);
        this.e(false);
    }

    @Override
    public void i() {
        if (this.field_0) {
            this.K.c();
            this.field_0 = false;
        }
        super.i();
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 20.0;
    }

    @Override
    public void Q() {
        if (!this.L()) {
            this.c("");
            return;
        }
        Class1020 class1020 = new Class1020(this.N(), Class1418.b().getRGB());
        Class938.field_6.d().a(class1020);
        ((Class1302)this.F()).ak();
        this.c("");
    }

    @Override
    public double n() {
        return 110.0;
    }
}

