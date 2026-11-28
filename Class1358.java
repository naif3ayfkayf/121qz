/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.List;
import manthe.Class1022;
import manthe.Class1217;
import manthe.Class1253;
import manthe.Class1275;
import manthe.Class1277;
import manthe.Class1287;
import manthe.Class1294;
import manthe.Class1296;
import manthe.Class1297;
import manthe.Class1306;
import manthe.Class1313;
import manthe.Class1329;
import manthe.Class1418;
import manthe.Class1516;
import manthe.Class929;
import manthe.Class970;

public class Class1358
extends Class1297 {
    private Class1306 field_0 = new Class1306("newfavorites", 0.8);
    private Class1306 field_1;
    private List<Class929> field_2 = new ArrayList<Class929>();

    public Class1358() {
        this.a(Class1358.b.field_14);
        this.field_1 = new Class1313(this, "newoverlays", 0.6);
        this.field_1.c(new Class1253(this));
        this.field_1.a("Open overlays menu");
        this.field_0.c(new Class1022(this));
        this.field_0.a("Favorites");
        this.a(this.field_0, this.field_1);
        this.field_2.add(new Class929("newtextgui", Class1516.b(Class1296.class), 5));
        this.field_2.add(new Class929("newrearview", Class1516.b(Class1294.class), 6));
        this.field_2.add(new Class929("newduelinfo", Class1516.b(Class1287.class), 6));
        this.field_2.add(new Class929("newtargetinfo", Class1516.b(Class1329.class), 7));
        this.field_2.add(new Class929("newradar", Class1516.b(Class1277.class), 7));
    }

    @Override
    public void a() {
        Class970.c(this.d(), this.c(), this.e(), this.f(), this.I());
        this.field_0.c(this.d() + 5.0);
        this.field_0.a(this.c());
        this.field_0.d(this.f());
        this.field_0.d(Class1516.b(Class1275.class).b() ? (this.field_0.x() ? Class1358.b.field_8 : Class1358.b.field_6) : null);
        this.field_1.c(this.d() + this.e() - 7.5 - 8.0);
        this.field_1.a(this.c());
        this.field_1.d(this.f());
        boolean bl = false;
        double d3 = this.c() + this.f() / 2.0;
        double d4 = (float)(this.d() + this.e() - 17.5 - 8.0);
        for (Class929 class929 : this.field_2) {
            if (!class929.field_1.b()) continue;
            Class970.a(class929.field_0, d4, 130.0, (double)class929.field_2, (double)class929.field_2, Class1358.b.field_9);
            bl = true;
            d4 -= (double)(5.0f + (float)class929.field_2);
        }
        this.field_1.d(bl ? (this.field_1.x() ? Class1418.a(b.e(), 10.0) : b.e()) : null);
    }

    @Override
    public void k() {
    }

    @Override
    public void j() {
    }

    @Override
    public void a(Class1217 class1217) {
    }

    @Override
    public void i() {
    }

    @Override
    public double g() {
        return 110.0;
    }

    @Override
    public double h() {
        return 20.0;
    }
}

