/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1020;
import manthe.Class1025;
import manthe.Class1030;
import manthe.Class1056;
import manthe.Class1066;
import manthe.Class1067;
import manthe.Class1072;
import manthe.Class1094;
import manthe.Class1117;
import manthe.Class1122;
import manthe.Class1132;
import manthe.Class130;
import manthe.Class136;
import manthe.Class1473;
import manthe.Class184;
import manthe.Class28;
import manthe.Class341;
import manthe.Class843;
import manthe.Class865;
import manthe.Class938;
import manthe.Class945;
import manthe.Class969;

public class Class1036
extends Class1025 {
    private final static double field_0 = 20.0;
    private final static double field_1 = 18.0;
    private final Class1066 field_2;
    private final Class1122 field_3;
    private final Class1072 field_4;
    private final Class1030 field_5;
    private final Class136 field_6;
    private final Class28 field_7 = new Class28();

    public Class1036() {
        super("Search", false);
        this.aj().a(new Class130(0.0, 1.0, 5, 1, new Class969(0, 0, 0, 0)));
        Class1066 class1066 = new Class1066(false);
        class1066.a(new Class130(0.0, 3.0, 5000, 1, new Class969(0, 2, 0, 2)));
        this.d(class1066);
        this.field_2 = new Class1066(false);
        this.field_6 = Class136.a((Object)this, "new block color", Color.RED);
        ((Class1117)this.field_6.c()).c(95.0);
        this.field_6.t();
        class1066.b((Class945)this.field_6.c());
        Class1094 class1094 = new Class1094(Class938.field_6.H().b(Class1473.class));
        class1094.b(14.0);
        class1094.c(95.0);
        class1066.b(class1094);
        Class1067 class1067 = new Class1067("Add", false);
        class1067.b(12.0);
        class1067.c(20.0);
        class1067.a(new Class843(this));
        this.field_3 = new Class1132(this, 64, class1067);
        this.field_3.z().e(0.8);
        this.field_3.b(12.0);
        this.field_3.c(73.0);
        this.field_3.a("<block name>");
        this.field_2.a(new Class130(1.0, 1.0, 1, 2, new Class969(0, 0, 0, 0)));
        this.field_2.b(this.field_3);
        this.field_2.b(class1067);
        class1066.b(this.field_2);
        this.field_4 = new Class1072("", Class865.field_1, 0.8);
        this.field_4.b(10.0);
        this.field_4.c(95.0);
        this.field_4.a(false);
        class1066.b(this.field_4);
        this.field_5 = new Class1030(false);
        this.field_5.b(130.0);
        class1066.b(this.field_5);
        this.c(100.0);
        this.b(20.0);
    }

    private void method_0(String string) {
        String string2 = string.replace(" ", "_");
        if (string2.contains(":")) {
            string2 = string2.split(":")[0];
        }
        Class341 class341 = Class341.a(string2);
        this.field_7.d();
        if (class341 == null) {
            this.field_4.a("Could not find block");
            return;
        }
        Class184 class184 = this.field_6.K();
        this.field_6.t();
        this.field_3.C().a("");
        this.field_4.a("Added " + string);
        this.method_1(string, class184);
    }

    @Override
    public void c() {
        super.c();
        if (this.field_4.e() && this.field_7.a(2000L)) {
            this.field_4.a("");
            this.field_7.d();
        }
        this.field_4.a(!this.field_4.E().isEmpty());
    }

    @Override
    public void c(double d3) {
        super.c(d3);
    }

    private void method_1(String string, Color color) {
        Class1020 class1020 = new Class1020(string, color.getRGB());
        this.a(class1020);
        Class938.field_6.d().a(class1020);
    }

    public void a(Class1020 class1020) {
        Class1066 class1066 = new Class1066(false);
        class1066.c(76.0);
        class1066.a(new Class130(1.0, 1.0, 2, 2, new Class969(0, 0, 0, 0)));
        Class1056 class1056 = new Class1056(class1066, class1020);
        class1020.a(class1056);
        this.field_5.d(class1066);
    }

    public void a(Class1056 class1056) {
        Class1066 class1066 = this.field_5.A();
        class1066.a((Class945)class1056.V());
    }

    static Class1122 method_2(Class1036 class1036) {
        return class1036.field_3;
    }

    static void method_3(Class1036 class1036, String string) {
        class1036.method_0(string);
    }
}

