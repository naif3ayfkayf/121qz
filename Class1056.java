/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1020;
import manthe.Class1023;
import manthe.Class1067;
import manthe.Class1072;
import manthe.Class1195;
import manthe.Class130;
import manthe.Class1418;
import manthe.Class253;
import manthe.Class725;
import manthe.Class865;
import manthe.Class914;
import manthe.Class917;
import manthe.Class938;
import manthe.Class969;

public class Class1056
extends Class1067
implements Class914 {
    private final String field_0;
    private final Color field_1;
    private final Class253 field_2;
    private final Class1020 field_3;

    public Class1056(Class253 class253, Class1020 class1020) {
        super("", true);
        this.field_2 = class253;
        this.field_0 = class1020.i();
        this.field_1 = class1020.b();
        this.field_3 = class1020;
        this.a(this.field_1);
        this.a(new Class130(2.0, 10.0, 1, 1, new Class969(0, 0, 0, 0)));
        this.b(12.0);
        this.c(class253.q());
        this.a(new Class1195(this));
        Class1067 class1067 = new Class1067("x", true);
        class1067.b(12.0);
        class1067.c(12.0);
        Class1056 class1056 = this;
        class1067.a(new Class1023(this, class1056, class1020));
        class253.b(this);
        class253.b(class1067);
        Class1072 class1072 = new Class1072("", Class865.field_0, 1.0);
        class1072.b(2.0);
        class253.b(class1072);
    }

    @Override
    public void c(boolean bl) {
        super.c(bl);
        Class938.field_6.j().a(this.field_0, this.t() + 12.0, this.k() + 2.5, Class1418.a(this.field_1, 0, 240, true));
        Class917.a(this.t() + 2.0, this.k() + 2.0, this.t() + 10.0, this.k() + 10.0, -16777216);
        if (this.field_3.a()) {
            Color color = Class1418.a(this.field_1, 20, 240);
            Class917.a(this.t() + 2.0, this.k() + 2.0, this.t() + 10.0, this.k() + 10.0, Class1418.a(color, 20, 240, true));
            Class725.a(color, (float)this.t() + 2.0f, (float)this.k() + 2.0f, "check", 8.0f, 8.0f, false);
        }
    }

    @Override
    public void F() {
        this.field_3.c(!this.field_3.a());
    }

    @Override
    public boolean G() {
        return false;
    }

    @Override
    public void g(boolean bl) {
    }

    public Class253 V() {
        return this.field_2;
    }

    public Class1020 H() {
        return this.field_3;
    }
}

