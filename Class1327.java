/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import manthe.Class106;
import manthe.Class1227;
import manthe.Class1280;
import manthe.Class1292;
import manthe.Class1295;
import manthe.Class1297;
import manthe.Class1298;
import manthe.Class1299;
import manthe.Class1303;
import manthe.Class1304;
import manthe.Class1310;
import manthe.Class1311;
import manthe.Class1316;
import manthe.Class1320;
import manthe.Class1325;
import manthe.Class1332;
import manthe.Class1340;
import manthe.Class1349;
import manthe.Class1350;
import manthe.Class1359;
import manthe.Class136;
import manthe.Class1372;
import manthe.Class1383;
import manthe.Class1397;
import manthe.Class1405;
import manthe.Class1441;
import manthe.Class1452;
import manthe.Class1473;
import manthe.Class1516;
import manthe.Class169;
import manthe.Class180;
import manthe.Class202;
import manthe.Class255;
import manthe.Class260;
import manthe.Class336;
import manthe.Class66;
import manthe.Class83;
import manthe.Class895;
import manthe.Class938;
import manthe.Class963;
import manthe.Class965;

public class Class1327
extends Class1316 {
    private Class1350 field_0;

    public Class1327() {
        this.a(Class1327.b.field_14);
        this.W().e(false);
        this.W().b("wrap");
        this.a(new Class1359(this, "newsettings", "Settings").a(new Class180(this)));
        Class255 class255 = Class938.field_6.t();
        Class1441 class1441 = Class938.field_6.D();
        Class1516 class1516 = Class1516.field_2;
        this.a((Class1297)new Class1340(Class1327.b.field_16), new Object[0]);
        this.a((Class1297)new Class1372("MODULE SETTINGS"), new Object[0]);
        this.a((Class1297)new Class1295(class255.field_5), new Object[0]);
        this.a((Class1297)new Class1295(class255.field_6), new Object[0]);
        this.a((Class1297)new Class1303(this, class255.field_7, class255), new Object[0]);
        this.a((Class1297)new Class1299(this, class255.field_25, class255), new Object[0]);
        this.a((Class1297)new Class1383(this, Class136.a((Object)this, "Team Color", new Color(0, 190, 189)), class255), new Object[0]);
        this.a((Class1297)new Class1295(class255.field_28), new Object[0]);
        this.a((Class1297)new Class1295(class255.field_34), new Object[0]);
        this.a((Class1297)new Class1295(class255.field_35), new Object[0]);
        this.a((Class1297)new Class1295(class255.field_31), new Object[0]);
        this.a((Class1297)new Class1310(this, class255.field_29), new Object[0]);
        this.a((Class1297)new Class1325(this, class255.field_32), new Object[0]);
        this.a((Class1297)new Class1320(this, class255.field_33), new Object[0]);
        this.a((Class1297)new Class1295(class255.field_36), new Object[0]);
        this.a((Class1297)new Class1298(this, class255.field_37, class255), new Object[0]);
        this.a((Class1297)new Class1311(this, class255.field_38, class255), new Object[0]);
        this.a((Class1297)new Class1340(Class1327.b.field_16), new Object[0]);
        this.a((Class1297)new Class1372("GENERAL SETTINGS"), new Object[0]);
        this.a(new Class1280(class1516.field_20).a(new Class1227(this, class1516)), new Object[0]);
        this.field_0 = new Class1350(class255.field_27);
        this.a((Class1297)this.field_0, new Object[0]);
        this.a((Class1297)new Class1295(class1441.field_2), new Object[0]);
        this.a((Class1297)new Class1295(class1516.field_8), new Object[0]);
        this.a((Class1297)new Class1295(class1516.field_9), new Object[0]);
        this.a((Class1297)new Class1295(class1516.field_10), new Object[0]);
        this.a((Class1297)new Class1295(class1516.field_11), new Object[0]);
        this.a((Class1297)new Class1295(class1516.field_13), new Object[0]);
        this.a((Class1297)new Class1295(class1516.field_15), new Object[0]);
        this.a((Class1297)new Class1295(class1516.field_16), new Object[0]);
        this.a((Class1297)new Class1292(this, class1516.field_17, class1516), new Object[0]);
        this.a((Class1297)new Class1397(class1516.field_14), new Object[0]);
        this.a(new Class1349("Rebind GUI", class1516).a("Change the bind of the GUI"), new Object[0]);
        this.a(new Class1280(Class1516.field_2.field_24), new Object[0]);
        this.a(new Class1332("Reset current profile", new Class963(this)).a("This will set your current profile to\nthe default settings of Vape"), new Object[0]);
        this.a(new Class1332("Reset GUI positions", new Class202(this)).a("This will reset your GUI back to the default"), new Object[0]);
        this.a(new Class1332("Sort GUI", new Class965(this)).a("Sorts GUI by size"), new Object[0]);
        this.a(new Class1332("Uninject", new Class260(this)).a("Uninjects Vape from your game(Self destruct)\nNote that Vape V4 is not designed to protect against screenshares\nDisinjecting will likely not protect against one"), new Object[0]);
        this.a(false);
        this.j(false);
    }

    private void method_0() {
        int n = 10;
        for (Class1316 class1316 : Class1516.T()) {
            if (class1316 instanceof Class1304) {
                class1316.a(10.0, 20.0);
                continue;
            }
            if (!class1316.ab() || class1316.af()) continue;
            class1316.a(Class1516.b(Class1304.class).e() + 10.0, n += 22);
        }
        Class895.field_13.al();
        Class895.field_13.p(true);
        Iterator<Class1316> iterator = Class1516.T().iterator();
        while (iterator.hasNext()) {
            Class1316 class1316;
            class1316 = iterator.next();
            if (class1316.af() || !class1316.ab()) continue;
            class1316.a(class1316 instanceof Class1304);
        }
        return;
    }

    private void method_1() {
        Class66 class66;
        Iterator<Class66> iterator = Class938.field_6.H().e().iterator();
        block0: while (true) {
            if (iterator.hasNext()) {
                class66 = iterator.next();
                if ((((Class1405)class66).Q() != Class106.field_0 || class66 instanceof Class1473) && ((Class1405)class66).N()) {
                    ((Class1405)class66).d(false);
                }
                ((Class1452)((Object)class66)).c().clear();
                if (((Class1405)class66).P() != 0) {
                    ((Class1452)((Object)class66)).c().add(((Class1405)class66).P());
                }
                if (((Class1405)class66).l() != null && ((Class1405)class66).l().Y() != null) {
                    ((Class1405)class66).l().Y().g(((Class1405)class66).v());
                }
            } else {
                iterator = Class938.field_6.o().a().iterator();
                break;
            }
            Iterator<Class169> iterator2 = ((Class1405)class66).r().iterator();
            while (true) {
                if (!iterator2.hasNext()) continue block0;
                Class169 class169 = iterator2.next();
                if (class169.b() == null) continue;
                class169.q();
            }
            break;
        }
        while (true) {
            if (!iterator.hasNext()) {
                this.field_0.l();
                return;
            }
            class66 = (Class169)iterator.next();
            if (((Class169)class66).b() == null) continue;
            ((Class169)class66).q();
        }
    }

    private void method_2() {
        List<Class1316> list = Class1516.T();
        list.sort(new Class83(this));
        double d3 = 32.0;
        double d4 = 32.0;
        double d5 = 0.0;
        Iterator<Class1316> iterator = list.iterator();
        while (iterator.hasNext()) {
            double d6;
            Class1316 class1316 = iterator.next();
            if (!class1316.b() || class1316.af() || !class1316.ab() || class1316 instanceof Class1304) continue;
            if (130.0 + class1316.e() > (double)Class336.p().g()) {
                d3 = 30.0;
                d4 += d5 + 4.0;
                d5 = 0.0;
            }
            double d7 = d6 = class1316.f() > class1316.L() ? class1316.L() : class1316.f();
            if (d6 > d5) {
                d5 = d6;
            }
            class1316.a(130.0, d4);
            d3 += class1316.e() + 2.0;
        }
        return;
    }

    @Override
    public void V() {
    }

    @Override
    public void K() {
    }

    @Override
    public String ad() {
        return "Settings";
    }

    static void method_3(Class1327 class1327) {
        class1327.method_1();
    }

    static void method_4(Class1327 class1327) {
        class1327.method_0();
    }

    static void method_5(Class1327 class1327) {
        class1327.method_2();
    }
}

