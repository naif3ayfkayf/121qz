/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1025;
import manthe.Class1030;
import manthe.Class1050;
import manthe.Class1066;
import manthe.Class1067;
import manthe.Class1072;
import manthe.Class1076;
import manthe.Class1122;
import manthe.Class1134;
import manthe.Class1142;
import manthe.Class1198;
import manthe.Class130;
import manthe.Class44;
import manthe.Class945;
import manthe.Class969;
import manthe.Class985;
import manthe.Class986;

public class Class1064
extends Class1025 {
    private final static double field_0 = 20.0;
    private final static double field_1 = 14.0;
    private final static double field_2 = 12.0;
    public final Class1030 field_3;
    private final Class1122 field_4;

    public Class1064() {
        super("Profiles", false);
        this.aj().a(new Class130(0.0, 0.0, 5000, 1, new Class969(0, 0, 0, 0)));
        Class1066 class1066 = new Class1066(false);
        class1066.a(new Class130(0.0, 3.0, 5000, 1, new Class969(0, 2, 2, 2)));
        class1066.c(120.0);
        this.d(class1066);
        Class1076 class1076 = new Class1076(this, false);
        Class1067 class1067 = new Class1067("Add", false);
        class1067.b(12.0);
        class1067.c(20.0);
        class1067.a(new Class1198(this));
        this.field_4 = new Class1142(this, 16, class1067);
        this.field_4.b(12.0);
        this.field_4.a("<name>");
        Class1050 class1050 = new Class1050("world", 0.3f, 1.0f, 1.0f);
        class1050.b("Open public profiles");
        class1050.b(12.0);
        class1050.c(12.0);
        class1050.a(new Class986(this));
        class1076.a(new Class130(1.0, 0.0, 1, 3, new Class969(0, 0, 0, 0)));
        class1076.b(class1050);
        class1076.b(this.field_4);
        class1076.b(class1067);
        class1066.b(class1076);
        this.field_3 = new Class1030(false);
        this.field_3.b(150.0);
        class1066.b(this.field_3);
        this.c(120.0);
        this.b(20.0);
        this.X().b("A profile is a configuration which allows you to have multiple sets of different settings\n\nAdding a profile will make a copy of your current settings and save them into a new profile");
    }

    @Override
    public void c(double d3) {
        super.c(d3 + 7.0);
        double d4 = (d3 -= 12.0) - 0.0;
        double d5 = d3 - 0.0;
        this.field_3.c(d4);
        this.field_4.c(d4 - 20.0);
        Iterator<Class945> iterator = this.field_3.A().v().iterator();
        while (iterator.hasNext()) {
            Class945 class945 = iterator.next();
            Class1066 class1066 = (Class1066)class945;
            Class945 class9452 = class1066.v().get(0);
            Class945 class9453 = class1066.v().get(1);
            class9452.c(d5 - 14.0 - 5.0 - 20.0);
            class9453.c(-6.0);
        }
        return;
    }

    public void a(Class44 class44) {
        Class1134 class1134 = new Class1134(class44);
        class1134.b(10.0);
        class1134.c(120.0);
        this.field_3.d(class1134);
        this.field_3.c();
    }

    private void method_0(Class1072 class1072, String string, String string2, long l) {
        new Class985(this, class1072, string, l, string2).start();
    }

    public void b(Class44 class44) {
        Class1134 class1134 = null;
        Class1066 class1066 = this.field_3.A();
        for (Class945 class945 : class1066.v()) {
            Class1134 class11342;
            if (!(class945 instanceof Class1134) || !(class11342 = (Class1134)class945).x().equals(class44)) continue;
            class1134 = class11342;
            break;
        }
        if (class1134 != null) {
            class1066.a((Class945)class1134);
            class1066.c();
        }
    }

    static Class1122 method_1(Class1064 class1064) {
        return class1064.field_4;
    }
}

