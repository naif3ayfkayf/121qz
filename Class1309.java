/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1119;
import manthe.Class1217;
import manthe.Class1277;
import manthe.Class1287;
import manthe.Class1294;
import manthe.Class1296;
import manthe.Class1297;
import manthe.Class1304;
import manthe.Class1316;
import manthe.Class1317;
import manthe.Class1329;
import manthe.Class1340;
import manthe.Class1359;
import manthe.Class148;
import manthe.Class1516;
import manthe.Class590;
import manthe.Class970;

public class Class1309
extends Class1316 {
    private Class590 field_0 = new Class590(0.15, 0.0, 100.0);
    private Class590 field_1 = new Class590(0.15, 0.0, 1.0);
    private Class1317 field_2 = new Class1317("Text GUI", "newtextgui", 0.9, 6);
    private Class1317 field_3 = new Class1317("Rearview", "newrearview", 0.9, 7);
    private Class1317 field_4 = new Class1317("Duel Info", "newduelinfo", 0.9, 7);
    private Class1317 field_5 = new Class1317("Target Info", "newtargetinfo", 0.9, 7);
    private Class1317 field_6 = new Class1317("Radar", "newradar", 0.9, 7);
    private int field_7;

    public Class1309() {
        this.P = false;
        this.g(false);
        this.a(Class1309.b.field_14);
        this.W().e(false);
        this.W().b("wrap");
        Class1359 class1359 = new Class1359(this, "newoverlays", "Overlays", 0.7);
        class1359.n().m();
        class1359.n().c(new Class1119(this));
        this.field_2.a(Class1296.class);
        this.field_3.a(Class1294.class);
        this.field_4.a(Class1287.class);
        this.field_5.a(Class1329.class);
        this.field_6.a(Class1277.class);
        this.a(class1359);
        this.a((Class1297)new Class1340(Class1309.b.field_16), new Object[0]);
        this.a(this.field_2, this.field_3, this.field_4, this.field_5, this.field_6);
        this.a(false);
        this.j(false);
    }

    @Override
    public void V() {
        Class1304 class1304 = Class1516.b(Class1304.class);
        if (class1304 == null) {
            return;
        }
        if (this.field_7 == 1) {
            this.field_7 = 2;
            this.field_0.c();
            this.field_1.c();
        }
        if (this.field_7 == 3) {
            this.field_7 = 4;
            this.field_0.c();
            this.field_1.c();
        }
        if (this.field_7 == 4 && this.field_0.o().doubleValue() == this.field_0.p()) {
            this.field_7 = 0;
            this.a(false);
            return;
        }
        if (this.field_1.o().doubleValue() != this.field_1.n()) {
            this.g(true);
            this.a(new Class148(class1304.d(), class1304.c(), class1304.e(), class1304.f()));
            this.c(class1304.d());
            this.a(class1304.c() + class1304.f() - 2.0 - this.f() * this.field_1.o());
            this.M();
        }
        if (this.d() != class1304.d() || this.c() != class1304.c()) {
            this.a(class1304.d(), class1304.c() + class1304.f() - 2.0 - this.f() * this.field_1.o());
        }
        this.a(class1304.c() + class1304.f() - 2.0 - this.f() * this.field_1.o());
        Class970.a(class1304.d(), class1304.c(), class1304.e(), class1304.f(), new Color(0, 0, 0, this.field_0.o().intValue()));
    }

    @Override
    public void Z() {
    }

    @Override
    public String ad() {
        return "Overlays";
    }

    @Override
    public void a(Class1217 class1217) {
        if (!this.x()) {
            this.field_7 = 3;
        }
    }

    @Override
    public void K() {
    }

    public Class1317 al() {
        return this.field_2;
    }

    public Class1317 am() {
        return this.field_3;
    }

    public Class1317 ak() {
        return this.field_4;
    }

    public Class1317 n() {
        return this.field_6;
    }

    public int m() {
        return this.field_7;
    }

    public void a(int n) {
        this.field_7 = n;
    }

    static int method_0(Class1309 class1309, int n) {
        class1309.field_7 = n;
        return class1309.field_7;
    }
}

