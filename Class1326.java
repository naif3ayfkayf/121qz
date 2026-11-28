/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1282;
import manthe.Class1286;
import manthe.Class1431;
import manthe.Class151;
import manthe.Class1516;
import manthe.Class725;
import manthe.Class859;
import manthe.Class970;

public class Class1326
extends Class1282 {
    private Class151 field_0;
    private Class1286 field_1;

    public Class1326(Class151 class151) {
        this.field_0 = class151;
        this.c(new Class1431(this));
        this.field_1 = new Class1286(this);
        Class1516.T().add(this.field_1);
    }

    @Override
    public void a() {
        this.o();
        this.field_1.n();
        Class859 class859 = this.e(0.9);
        Class859 class8592 = this.e(0.75);
        Color color = Class1326.b.field_14;
        Color color2 = this.P() ? Class1326.b.field_18 : (this.O() ? Class1326.b.field_18 : Class1326.b.field_19);
        double d3 = class859.a("Targets");
        double d4 = this.c() + this.f() / 2.0 - d3 / 2.0 - 2.5 - 2.0;
        double d5 = d4 + 7.5 + 1.0;
        Class970.a(this.d() + 5.0, this.c() + 2.5, this.e() - 10.0, this.f() - 5.0, this.O() ? b.e() : this.N().q());
        Class970.a(this.d() + 5.0 + 0.5, this.c() + 2.5 + 0.5, this.e() - 10.0 - 1.0, this.f() - 5.0 - 1.0, color);
        double d6 = this.d() + 10.0 - 2.0;
        float f10 = 6.0f;
        class859.a("Target:", d6, d4 + 1.0, color2);
        d6 += 2.5 + class859.b("Target:");
        if (this.field_0.r().e().u().booleanValue()) {
            Class725.a(color2, (float)d6, (float)d4, "newplayers", f10, f10, false);
            d6 += (double)(2.5f + f10);
        }
        if (this.field_0.r().i().u().booleanValue()) {
            Class725.a(color2, (float)d6, (float)d4, "newmobs", f10, f10, false);
            d6 += (double)(2.5f + f10);
        }
        if (this.field_0.r().b().u().booleanValue()) {
            Class725.a(color2, (float)d6, (float)d4, "newpeaceful", f10, f10, false);
            d6 += (double)(2.5f + f10);
        }
        if (this.field_0.r().h().u().booleanValue()) {
            Class725.a(color2, (float)d6, (float)d4, "newneutral", f10, f10, false);
        }
        StringBuilder stringBuilder = new StringBuilder();
        if (this.field_0.r().d().u().booleanValue()) {
            stringBuilder.append("invisible, ");
        }
        if (this.field_0.r().g().u().booleanValue()) {
            stringBuilder.append("naked, ");
        }
        if (this.field_0.r().a().u().booleanValue()) {
            stringBuilder.append("behind walls, ");
        }
        String string = stringBuilder.length() < 1 ? "none" : stringBuilder.substring(0, stringBuilder.length() - 2);
        class8592.a("Ignore " + string, this.d() + 10.0 - 2.0, d5, Class1326.b.field_19);
    }

    public Class151 Q() {
        return this.field_0;
    }
}

