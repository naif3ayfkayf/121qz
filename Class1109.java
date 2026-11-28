/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1050;
import manthe.Class1066;
import manthe.Class1072;
import manthe.Class1148;
import manthe.Class126;
import manthe.Class142;
import manthe.Class152;
import manthe.Class44;
import manthe.Class72;
import manthe.Class865;
import manthe.Class969;

public class Class1109
extends Class1066 {
    private final Class44 field_0;

    public Class1109(Class44 class44, double d3) {
        super(true);
        this.field_0 = class44;
        this.e(0.5);
        this.a(new Color(40, 40, 40, 100));
        this.a(new Class126(0.0, 0.0, 5000, 1, new Class969(2, 2, 2, 2)));
        this.c(130.0);
        this.b(75.0);
        Class1066 class1066 = new Class1066(false);
        class1066.a(new Class126(0.0, 0.0, 5000, 2, new Class969(0, 0, 0, 1)));
        class1066.b(c);
        class1066.j(false);
        class1066.c(this.q());
        class1066.b(20.0);
        Class1072 class1072 = new Class1072(class44.r(), Class865.field_0, 1.0);
        class1072.c(class1066.q() * 0.75);
        class1072.b(10.0);
        class1072.j(false);
        class1066.b(class1072);
        Class1072 class10722 = new Class1072(class44.m() + "", Class865.field_2, 1.0);
        class10722.b("Total profile usages");
        class10722.c(class1066.q() * 0.25);
        class10722.b(10.0);
        class10722.j(false);
        class10722.a(new Class1148(this, class10722, class44));
        class1066.b(class10722);
        this.b(class1066);
        Class1066 class10662 = new Class1066(false);
        class10662.a(new Class126(0.0, 0.0, 5000, 3, new Class969(0, 0, 0, 0)));
        class10662.b(c);
        class10662.j(false);
        class10662.c(this.q());
        class10662.b(20.0);
        Class1066 class10663 = new Class1066(false);
        class10663.a(new Class126(0.0, 0.0, 5000, 1, new Class969(2, 0, 0, 0)));
        class10663.b(c);
        class10663.j(false);
        class10663.c(this.q());
        class10663.b(20.0);
        class10662.b(class10663);
        Class1050 class1050 = new Class1050("copy", 0.2f, 0.1f, 0.1f, true);
        class1050.b("Copy profile UUID");
        class1050.a(c);
        class1050.c(7.0);
        class1050.b(7.0);
        class1050.j(false);
        class1050.a(new Class72(this, class44, class1050));
        class10663.b(class1050);
        Class1072 class10723 = new Class1072(class44.l().toString(), Class865.field_0, 0.5);
        class10723.c(class10662.q() * 0.8);
        class10723.b(10.0);
        class10723.j(false);
        class10662.b(class10723);
        Class1072 class10724 = new Class1072("", Class865.field_0, 0.5);
        class10724.c(class10662.q() * 0.1);
        class10724.b(10.0);
        class10724.j(false);
        class10662.b(class10724);
        this.b(class10662);
        Class1066 class10664 = new Class1066(false);
        class10664.a(new Class126(0.0, 0.0, 5000, 2, new Class969(0, 0, 0, 0)));
        class10664.b(c);
        class10664.j(false);
        class10664.c(this.q());
        class10664.b(20.0);
        Class1072 class10725 = new Class1072("Updated:", Class865.field_0, 0.7);
        class10725.c(class10664.q() * 0.25);
        class10725.b(10.0);
        class10725.j(false);
        class10664.b(class10725);
        Class1072 class10726 = new Class1072(class44.p().length() > 10 ? class44.p().substring(0, 10) : class44.p(), Class865.field_0, 0.7);
        class10726.c(class10664.q() * 0.75);
        class10726.b(10.0);
        class10726.j(false);
        class10664.b(class10726);
        this.b(class10664);
        this.method_0();
    }

    private void method_0() {
        Class1066 class1066 = new Class1066(false);
        class1066.a(new Class126(2.0, 0.0, 1, 3, new Class969(0, 0, 0, 0)));
        class1066.b(c);
        class1066.c(this.q());
        class1066.b(20.0);
        Class1066 class10662 = new Class1066(true);
        class10662.a(new Class126(0.0, 0.0, 1, 1, new Class969(0, 0, 0, 0)));
        class10662.b(c);
        class10662.c(this.q() / 2.0 - 4.0);
        class10662.b(17.0);
        Class1050 class1050 = new Class1050("download", 0.5f, 20.0f, 0.0f);
        class1050.c(class10662.q());
        class1050.b(17.0);
        class1050.e(0.5);
        class1050.a(new Color(40, 40, 40, 100));
        class1050.a(new Class142(this, class1050));
        class1050.a(new Class152(this));
        class10662.b(class1050);
        class1066.b(class10662);
        this.b(class1066);
    }

    @Override
    public Color f() {
        return c;
    }

    static Class44 method_1(Class1109 class1109) {
        return class1109.field_0;
    }
}

