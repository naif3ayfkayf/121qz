/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.regex.Pattern;
import manthe.Class1025;
import manthe.Class1066;
import manthe.Class1067;
import manthe.Class1072;
import manthe.Class1107;
import manthe.Class1122;
import manthe.Class126;
import manthe.Class130;
import manthe.Class282;
import manthe.Class336;
import manthe.Class865;
import manthe.Class874;
import manthe.Class906;
import manthe.Class938;
import manthe.Class945;
import manthe.Class969;

public class Class1032
extends Class1025 {
    private final Class1066 field_0 = new Class1066(false);
    private final int field_1 = 200;
    public Class1122 field_2;
    private Class1067 field_3;
    private final Pattern field_4 = Pattern.compile("api-\\w{4}-\\w{4}-\\w{4}$");

    public Class1032() {
        super("TheAltening", false);
        this.aj().e(1.0);
        this.aj().c(new Color(100, 100, 100, 40));
        this.aj().a(new Class126(0.0, 0.0, 5000, 1, new Class969(0, 0, 0, 0)));
        Class1066 class1066 = new Class1066(false);
        class1066.c(this.q());
        class1066.b(20.0);
        class1066.a(new Class126(2.0, 0.0, 5000, 2, new Class969(2, 2, 0, 0)));
        Class1072 class1072 = new Class1072("Altening", Class865.field_0, 1.25);
        class1072.c(66.0);
        class1072.b(20.0);
        class1072.j(false);
        class1066.b(class1072);
        this.aj().b(class1066);
        this.method_0();
    }

    private void method_0() {
        this.field_0.a(new Class130(2.0, 2.0, 5000, 1, new Class969(2, 2, 2, 2)));
        Class1066 class1066 = new Class1066(false);
        class1066.a(new Class130(2.0, 2.0, 3, 1, new Class969(0, 0, 0, 0)));
        this.field_2 = new Class1107(this, 18);
        this.field_2.c(199.0);
        this.field_2.b(15.0);
        this.field_2.a(this.field_4);
        this.field_2.a("Altening API Key");
        this.field_2.e(1.0);
        this.field_2.c(new Color(100, 100, 100, 40));
        class1066.b(this.field_2);
        class1066.b((Class945)Class938.field_6.D().field_0.c());
        this.field_3 = new Class1067(Class938.field_6.w() == null ? "Login to Altening" : "Generate Alt", true);
        this.field_3.b(18.0);
        this.field_3.c(199.0);
        this.field_3.a(new Class874(this));
        class1066.b(this.field_3);
        this.field_0.b(class1066);
        Class1067 class1067 = new Class1067("Return to Alt Manager", true);
        class1067.b(18.0);
        class1067.c(199.0);
        class1067.a(new Class906(this));
        this.field_0.b(class1067);
        this.aj().b(this.field_0);
    }

    @Override
    public void c() {
        this.d(false);
        this.f(false);
        this.Z().a(false);
        Class282 class282 = Class336.p();
        this.a((double)(class282.g() / 2) - this.q() / 2.0);
        this.d(class282.h() / 2 - 100);
        super.c();
    }

    @Override
    public void c(boolean bl) {
        Class336.x().i();
        super.c(false);
    }

    static Class1067 method_1(Class1032 class1032) {
        return class1032.field_3;
    }

    static Pattern method_2(Class1032 class1032) {
        return class1032.field_4;
    }
}

