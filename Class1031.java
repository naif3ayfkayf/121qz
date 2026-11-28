/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1067;
import manthe.Class1072;
import manthe.Class130;
import manthe.Class1418;
import manthe.Class185;
import manthe.Class204;
import manthe.Class253;
import manthe.Class725;
import manthe.Class865;
import manthe.Class869;
import manthe.Class914;
import manthe.Class917;
import manthe.Class938;
import manthe.Class969;

public class Class1031
extends Class1067
implements Class914 {
    private final Class204 field_0;
    private boolean field_1 = true;

    public Class1031(Class253 class253, Class204 class204) {
        super("", true);
        this.field_0 = class204;
        this.a(new Class130(2.0, 10.0, 1, 1, new Class969(0, 0, 0, 0)));
        this.b(12.0);
        this.c(class253.q());
        this.a(new Class869(this));
        Class1067 class1067 = new Class1067("x", true);
        class1067.b(12.0);
        class1067.c(12.0);
        class1067.a(new Class185(this, class204));
        class253.b(this);
        class253.b(class1067);
        Class1072 class1072 = new Class1072("", Class865.field_0, 1.0);
        class1072.b(2.0);
        class253.b(class1072);
    }

    @Override
    public void c(boolean bl) {
        super.c(bl);
        String string = this.field_0.a();
        if (!this.field_0.b().equals(this.field_0.a()) && !this.g()) {
            string = "*" + this.field_0.e();
        }
        Class938.field_6.j().a(string, this.t() + 12.0, this.k() + 3.0, -1);
        Class917.a(this.t() + 2.0, this.k() + 2.0, this.t() + 10.0, this.k() + 10.0, -16777216);
        if (this.field_1) {
            Class917.a(this.t() + 2.0, this.k() + 2.0, this.t() + 10.0, this.k() + 10.0, Class1418.a());
            Class725.a((Color)Class938.field_6.t().field_27.K(), (float)this.t() + 2.0f, (float)this.k() + 2.0f, "check", 8.0f, 8.0f, false);
        }
    }

    @Override
    public void F() {
        this.field_1 = !this.field_1;
        this.field_0.a(this.field_1);
    }

    @Override
    public boolean G() {
        return this.field_1;
    }

    @Override
    public void g(boolean bl) {
    }

    public String H() {
        return this.field_0.a();
    }
}

