/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1066;
import manthe.Class1067;
import manthe.Class1072;
import manthe.Class1084;
import manthe.Class1232;
import manthe.Class130;
import manthe.Class1430;
import manthe.Class1436;
import manthe.Class512;
import manthe.Class865;
import manthe.Class912;
import manthe.Class914;
import manthe.Class969;
import manthe.Class996;

public class Class1055
extends Class1067
implements Class914 {
    public Class1055(Class1066 class1066, Class1084 class1084, Class1436 class1436) {
        super("", true);
        class1436.a(class1066);
        this.a(new Class130(0.0, 0.0, 5000, 1, new Class969(0, 0, 0, 0)));
        this.c(class1066.q());
        Class1072 class1072 = new Class1072("", Class865.field_0, 1.0);
        class1072.b(2.0);
        class1066.b(class1072);
        this.a(new Class512(this, class1084, class1436));
        Class1072 class10722 = new Class1072(class1436.l(), Class865.field_0, 0.8);
        double d3 = this.q() - 5.0 - 0.0;
        class10722.b(Color.WHITE);
        class10722.j(false);
        class10722.b(8.0);
        class10722.c(d3);
        this.b(class10722);
        Class1072 class10723 = new Class1072("", Class865.field_0, 0.8);
        class10723.b(Color.LIGHT_GRAY);
        class10723.j(false);
        class10723.b(6.0);
        class10723.c(d3);
        class10723.a(new Class1232(this, class1436, class10723));
        this.b(class10723);
        Class1072 class10724 = new Class1072("", Class865.field_0, 0.8);
        class10724.b(Color.LIGHT_GRAY);
        class10724.j(false);
        class10724.b(6.0);
        class10724.c(d3);
        class10724.a(new Class996(this, class10724, class1436));
        if (!(class1436 instanceof Class1430)) {
            this.b(class10724);
        }
        Class1072 class10725 = new Class1072("", Class865.field_0, 0.8);
        class10725.b(Color.LIGHT_GRAY);
        class10725.j(false);
        class10725.b(6.0);
        class10725.c(d3);
        class10725.a(new Class912(this, class10725, class1436));
        if (!(class1436 instanceof Class1430)) {
            this.b(class10725);
        }
        class1066.b(this);
    }

    @Override
    public void c(boolean bl) {
        super.c(bl);
    }

    @Override
    public void F() {
    }

    @Override
    public boolean G() {
        return false;
    }

    @Override
    public void g(boolean bl) {
    }
}

