/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1014;
import manthe.Class1067;
import manthe.Class1069;
import manthe.Class1094;
import manthe.Class1268;
import manthe.Class130;
import manthe.Class1516;
import manthe.Class162;
import manthe.Class169;
import manthe.Class757;
import manthe.Class865;
import manthe.Class938;
import manthe.Class945;
import manthe.Class954;
import manthe.Class960;
import manthe.Class969;

public class Class1060
extends Class1069 {
    public Class1060() {
        super("Settings", 16, 16);
        this.f(true);
        Class1516 class1516 = Class938.field_6.H().b(Class1516.class);
        Class130 class130 = new Class130(0.0, 1.0, 5000, 1, new Class969(0, 2, 2, 2));
        this.aj().a(class130);
        this.aj().b((Class945)Class938.field_6.D().field_2.c());
        Object object = class1516.r().iterator();
        while (true) {
            Object object2;
            if (!object.hasNext()) {
                object = this.method_0("Reset current profile");
                ((Class1014)object).b("This will set your current profile to\nthe default settings of Vape");
                ((Class1067)object).a(new Class960(this));
                object2 = this.method_0("Reset GUI positions");
                ((Class1014)object2).b("This will reset your GUI back to the default");
                ((Class1067)object2).a(new Class1268(this));
                Class1067 class1067 = this.method_0("Sort GUI");
                class1067.b("Sorts GUI by size");
                class1067.a(new Class954(this, class1516));
                Class1067 class10672 = this.method_0("Edit GUI");
                class10672.b("Allows you to hide or show certain components of the GUI");
                class10672.a(new Class162(this, class1516));
                Class1516 class15162 = Class938.field_6.H().b(Class1516.class);
                Class1094 class1094 = new Class1094(class15162);
                class1094.a("Rebind GUI");
                class1094.W().e(0.5);
                class1094.b(10.0);
                class1094.c(96.0);
                class1094.ab().J();
                class1094.W().a(new Class757(this, class1094));
                this.aj().b((Class945)object);
                this.aj().b((Class945)object2);
                this.aj().b(class1067);
                this.aj().b(class10672);
                this.aj().b(class1094);
                this.k(true);
                this.aj().b(new Color(45, 45, 45, 255));
                return;
            }
            object2 = object.next();
            if (((Class169)object2).c() == null) continue;
            this.aj().b((Class945)((Class169)object2).c());
        }
    }

    private Class1067 method_0(String string) {
        int n = 80;
        Class1067 class1067 = new Class1067(string, true);
        class1067.z().b(Class865.field_0);
        class1067.e(0.5);
        class1067.c(e);
        class1067.z().e(0.75);
        ((Class130)class1067.u()).f().field_1 = 2;
        class1067.b(10.0);
        class1067.c(n);
        class1067.a(new Color(128, 128, 128, 32));
        return class1067;
    }
}

