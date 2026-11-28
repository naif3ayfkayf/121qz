/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1354;
import manthe.Class1397;
import manthe.Class1516;
import manthe.Class859;
import manthe.Class970;

public class Class1361
extends Class1354 {
    private Class1397 field_0;

    public Class1361(Class1397 class1397) {
        this.field_0 = class1397;
        this.I.a(false);
    }

    @Override
    public void a() {
        String string;
        Class859 class859 = this.e(0.75);
        String string2 = this.S() ? this.N() : (string = this.M ? "" + this.field_0.O().a() : this.field_0.O().a() + " " + this.field_0.P());
        if (!this.S() && !this.M && this.field_0.P().length() <= 1) {
            string = "" + this.field_0.O().a();
        }
        class859.a(string, this.d() + (this.l() - class859.b(string)), this.c(), Class1361.b.field_19);
        if (this.J()) {
            this.J = string.length();
            this.a(class859, this.d() + this.l(), this.c());
        }
        Class970.c(this.d(), this.c() + class859.a(string) + 2.0, this.e(), 1.0, this.T());
    }

    @Override
    public void Q() {
        try {
            double d3 = Double.parseDouble(this.N());
            this.field_0.O().a(d3);
        }
        catch (Exception exception) {
            // empty catch block
        }
        Class1516.field_38 = null;
    }

    @Override
    public void R() {
        this.c(this.field_0.O().a().toString());
    }
}

