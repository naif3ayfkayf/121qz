/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import manthe.Class106;
import manthe.Class1155;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class287;
import manthe.Class336;
import manthe.Class350;
import manthe.Class356;
import manthe.Class359;
import manthe.Class397;
import manthe.Class404;
import manthe.Class405;
import manthe.Class422;
import manthe.Class424;
import manthe.Class439;
import manthe.Class441;
import manthe.Class452;
import manthe.Class460;
import manthe.Class494;
import manthe.Class498;
import manthe.Class735;
import manthe.Class744;
import manthe.Class750;
import manthe.Class755;
import manthe.Class878;
import manthe.Class938;

public class Class1515
extends Class1405 {
    private HashMap<Integer, Class1155> field_0 = new HashMap();
    private List<Class359> field_1 = new ArrayList<Class359>();
    private Object field_2;

    public Class1515() {
        super("CombatPrediction", 0, 0, Class106.field_0, "Estimates player health on pvp servers\nBy default attacks and health pots will be estimated\nNOTE: This feature may not always be accurate!");
    }

    public boolean S() {
        return Class938.field_6.t().field_37.u();
    }

    public boolean T() {
        return Class938.field_6.t().field_38.u();
    }

    @Override
    public boolean N() {
        return Class938.field_6.t().field_36.u();
    }

    @Override
    public void a(Class755 class755) {
        if (class755.c()) {
            return;
        }
        Class494 class494 = Class336.t();
        if (class494.e()) {
            return;
        }
        if (this.field_2 == null) {
            this.field_2 = class494.a();
        }
        if (!class494.a().equals(this.field_2)) {
            this.field_1.clear();
            this.field_0.clear();
            this.field_2 = class494.a();
        }
        for (Object object : class494.k()) {
            if (!Class15.field_3.isAssignableFrom(object.getClass()) || Class15.field_4.isAssignableFrom(object.getClass())) continue;
            Class356 class404 = new Class356(object);
            if (this.field_0.containsKey(class404.q())) {
                Class1155 class1155 = this.field_0.get(class404.q());
                class1155.a();
                continue;
            }
            this.field_0.put(class404.q(), new Class1155(class404));
        }
        ArrayList arrayList = new ArrayList();
        for (Class359 class359 : this.field_1) {
            if (class494.k().contains(class359.a())) continue;
            double d3 = class359.z();
            double d4 = class359.l();
            double d5 = class359.g();
            for (Map.Entry<Integer, Class1155> entry : this.field_0.entrySet()) {
                Class404 class404 = ((Class498)class494).a(entry.getKey());
                if (!class404.d() || !class404.a(Class15.field_3)) continue;
                boolean bl = false;
                if (class359.l() > class404.l() + 0.5 && (double)class404.a(class359) < 2.2 && class359.ad() >= 5) {
                    bl = true;
                }
                float f10 = Class1515.method_0(new Class356(class404.a()), class359.at(), d3, d4, d5, bl);
                Class1155 class1155 = entry.getValue();
                Class1155.method_2(class1155, Class1155.method_1(class1155) + f10);
            }
            arrayList.add(class359);
        }
        if (arrayList.size() > 0) {
            this.field_1.removeAll(arrayList);
        }
    }

    @Override
    public void a(Class735 class735) {
        Class1155 class1155;
        if (class735.getTarget().a(Class15.field_3) && (class1155 = (Class1155)this.field_0.getOrDefault(class735.getTarget().q(), null)) != null) {
            Class1155.method_3(class1155, new Class356(class735.getTarget().a()).aT());
            Class1155.method_4(class1155, 0);
            Class1155.method_5(class1155, true);
            Class1155.method_6(class1155, Class336.k().aG());
        }
    }

    @Override
    public void a(Class744 class744) {
        if (class744.getEntity().a(Class15.field_3)) {
            Class1155 class1155 = this.field_0.getOrDefault(class744.getEntity().q(), new Class1155(new Class356(class744.getEntity())));
            if (class1155 != null) {
                Class1155.method_7(class1155, new Class356(class744.getEntity().a()));
                if (Class1155.method_8(class1155).a(10000L)) {
                    Class1155.method_2(class1155, 20.0f);
                    Class1155.method_9(class1155, 20);
                    Class1155.method_10(class1155, 0);
                    Class1155.method_11(class1155, 0.0f);
                    Class1155.method_12(class1155, 5.0f);
                    Class1155.method_6(class1155, null);
                    Class1155.method_5(class1155, false);
                    Class1155.method_8(class1155).d();
                }
            }
            return;
        }
        if (!class744.getEntity().a(Class15.field_138)) {
            return;
        }
        if (Class336.k().e()) {
            return;
        }
        Class359 class359 = new Class359(class744.getEntity());
        if (class359.at().e()) {
            return;
        }
        boolean bl = Class878.a(class359.at());
        if (!bl) {
            return;
        }
        this.field_1.add(new Class359(class744.getEntity().a()));
    }

    @Override
    public void a(Class750 class750) {
        Class1155 class1155;
        if (!class750.getName().equals("game.player.hurt")) {
            return;
        }
        if (class750.getEntity().a(Class15.field_3) && Class336.k().a(class750.getEntity()) < 6.0f && (class1155 = (Class1155)this.field_0.getOrDefault(class750.getEntity().q(), null)) != null) {
            Class1155.method_13(class1155, true);
        }
    }

    public float b(Class356 class356) {
        Class1155 class1155 = this.field_0.getOrDefault(class356.q(), null);
        return !this.N() || class1155 == null ? class356.aD() : Class1155.method_1(class1155);
    }

    private static float method_0(Class356 class356, Class424 class424, double d3, double d4, double d5, boolean bl) {
        Class452 class452;
        double d6 = Class1515.method_2(class356, 130.0, d4, d5);
        int n = 0;
        if (class424.k().a(Class15.field_28) && (class452 = new Class452(class424.k().a())).c(class424) != null && Class452.d(class424)) {
            for (Class422 class422 : class452.f(class424)) {
                if (class422.g() != 6) continue;
                n = class422.h();
            }
        }
        if (!(d6 < 16.0)) {
            return 0.0f;
        }
        double d7 = 1.0 - Math.sqrt(d6) / 4.0;
        if (bl) {
            d7 = 1.0;
        }
        return Class1515.method_1(n, d7);
    }

    private static float method_1(int n, double d3) {
        return (int)(d3 * (double)(4 << n) + 0.5);
    }

    private static double method_2(Class404 class404, double d3, double d4, double d5) {
        double d6 = class404.z() - d3;
        double d7 = class404.l() - d4;
        double d8 = class404.g() - d5;
        return d6 * d6 + d7 * d7 + d8 * d8;
    }

    private static float method_3(Class424 class424, Class356 class356, boolean bl, boolean bl2) {
        Class287 class287;
        float f10 = 1.0f;
        if (class424.d() && (class287 = class424.f()).f() > 0) {
            Class350 class350 = new Class350(class287.g().toArray()[0]);
            f10 += (float)class350.g();
        }
        float f11 = 0.0f;
        f11 = Class397.b(class424, Class405.f());
        if (!(f10 > 0.0f) && !(f11 > 0.0f)) {
            return 0.0f;
        }
        if (bl2 && f10 > 0.0f) {
            f10 *= 1.5f;
        }
        float f12 = Class1515.method_4(class356, bl, f10 += f11);
        return f12;
    }

    private static float method_4(Class356 class356, boolean bl, float f10) {
        if (bl && f10 > 0.0f) {
            f10 = (1.0f + f10) * 0.5f;
        }
        f10 = Class1515.method_5(class356, f10);
        f10 = Class1515.method_7(class356, f10);
        return f10;
    }

    private static float method_5(Class356 class356, float f10) {
        int n = 25 - Class1515.method_6(class356);
        float f11 = f10 * (float)n;
        f10 = f11 / 25.0f;
        return f10;
    }

    private static int method_6(Class356 class356) {
        int n = 0;
        Object[] objectArray = class356.aU().g();
        int n6 = objectArray.length;
        int n10 = 0;
        while (n10 < n6) {
            Object object = objectArray[n10];
            Class424 class424 = new Class424(object);
            if (class424.d() && class424.k().a(Class15.field_104)) {
                Class439 class439 = new Class439(class424.k().a());
                int n11 = class439.m();
                n += n11;
            }
            ++n10;
        }
        return n;
    }

    private static float method_7(Class356 class356, float f10) {
        if (class356.a(Class441.l())) {
            int n = (class356.b(Class441.l()).h() + 1) * 5;
            int n6 = 25 - n;
            float f11 = f10 * (float)n6;
            f10 = f11 / 25.0f;
        }
        if (f10 <= 0.0f) {
            return 0.0f;
        }
        ArrayList<Class424> arrayList = new ArrayList<Class424>();
        for (Object object : class356.aU().g()) {
            arrayList.add(new Class424(object));
        }
        int n = Class1515.method_8(arrayList.toArray(new Class424[0]), Class460.a(Class336.k()));
        if (n > 20) {
            n = 20;
        }
        if (n > 0) {
            int n10 = 25 - n;
            float f12 = f10 * (float)n10;
            f10 = f12 / 25.0f;
        }
        return f10;
    }

    private static int method_8(Class424[] class424Array, Class460 class460) {
        Class397.f().a(0);
        Class397.f().a(class460);
        Class397.a(Class397.f(), class424Array);
        if (Class397.f().g() > 25) {
            Class397.f().a(25);
        } else if (Class397.f().g() < 0) {
            Class397.f().a(0);
        }
        return (Class397.f().g() + 1 >> 1) + ((Class397.f().g() >> 1) + 1) / 2;
    }

    static float method_9(Class424 class424, Class356 class356, boolean bl, boolean bl2) {
        return Class1515.method_3(class424, class356, bl, bl2);
    }

    static float method_10(Class356 class356, boolean bl, float f10) {
        return Class1515.method_4(class356, bl, f10);
    }
}

