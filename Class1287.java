/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import java.awt.Color;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import manthe.Class1309;
import manthe.Class1321;
import manthe.Class1378;
import manthe.Class1381;
import manthe.Class1391;
import manthe.Class15;
import manthe.Class1516;
import manthe.Class336;
import manthe.Class356;
import manthe.Class359;
import manthe.Class363;
import manthe.Class424;
import manthe.Class494;
import manthe.Class498;
import manthe.Class744;
import manthe.Class750;
import manthe.Class751;
import manthe.Class878;
import manthe.Class970;

public class Class1287
extends Class1321 {
    private Class356 field_0;
    private String field_1;
    private int field_2;
    private int field_3;
    private int field_4;
    private int field_5;
    private int field_6;
    private double field_7;
    private double field_8;
    private double field_9;
    private Class498 field_10;
    private Class1391 field_11 = new Class1391(this);
    private Class1378 field_12 = new Class1378("Potions");
    private Class1378 field_13 = new Class1378("Sword Hits");
    private static String[] field_14;

    public Class1287() {
        this.a(new Class1381(this, "newduelinfo", "Duel Info"));
        if (this.m()) {
            this.n();
        }
        this.b(this.field_11, this.field_12, this.field_13);
        this.method_1();
    }

    @Override
    public String ad() {
        return "Duel Info";
    }

    @Override
    public void S() {
        Class363 class363 = Class336.k();
        if (!this.ai() || Class336.k().e()) {
            this.method_1();
            return;
        }
        boolean bl = Math.abs(class363.z() - this.field_7) > 120.0 || Math.abs(class363.l() - this.field_8) > 120.0 || Math.abs(class363.g() - this.field_9) > 120.0;
        this.field_7 = class363.z();
        this.field_8 = class363.l();
        this.field_9 = class363.g();
        if (this.method_2() || bl) {
            this.method_1();
            return;
        }
        if (Class336.t().e()) {
            return;
        }
        if (this.field_0 == null || this.field_0.e()) {
            this.method_0();
        } else {
            if (class363.j() || this.field_0.j()) {
                this.method_1();
                return;
            }
            boolean bl2 = false;
            for (Object e10 : Class336.t().j()) {
                if (this.field_0.a().equals(e10)) {
                    bl2 = true;
                    break;
                }
                Class356 class356 = new Class356(e10);
                if (this.field_0.a().equals(class356.a()) || !this.field_0.S().equalsIgnoreCase(class356.S())) continue;
                this.field_0 = class356;
            }
            if (!bl2) {
                this.field_0 = null;
                this.method_0();
            }
        }
    }

    private void method_0() {
        if (Class336.t().e() || Class336.k().e()) {
            return;
        }
        this.field_1 = "Searching...";
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(Class336.t().j());
        ArrayList<Class356> arrayList = new ArrayList<Class356>();
        for (Object e10 : copyOnWriteArrayList) {
            Class356 class356;
            if (!Class15.field_3.isInstance(e10) || (class356 = new Class356(e10)).ae() || class356.a().equals(Class336.k().a()) || class356.j() || class356.q() == -420) continue;
            arrayList.add(class356);
        }
        if (arrayList.size() > 1) {
            this.field_1 = "More than one target";
        } else if (arrayList.size() == 1) {
            this.field_0 = (Class356)arrayList.get(0);
            this.field_1 = this.field_0.S();
            this.method_3();
        }
    }

    private void method_1() {
        this.field_1 = "Searching...";
        this.field_0 = null;
        this.field_2 = 0;
        this.field_3 = 0;
        this.field_6 = 0;
        this.field_4 = 0;
        this.field_5 = 0;
        this.method_3();
    }

    private boolean method_2() {
        Class494 class494 = Class336.t();
        if (this.field_10 == null) {
            this.field_10 = class494;
            return true;
        }
        boolean bl = class494.d() && !class494.a().equals(this.field_10.a());
        this.field_10 = class494;
        return bl;
    }

    public void a(Class750 class750) {
        if (this.field_0 == null || this.field_1 == null) {
            return;
        }
        if (!class750.getName().equals("game.player.hurt") || Class336.k().a(this.field_0) > 6.0f) {
            return;
        }
        if (class750.getEntity().a().equals(Class336.k().a())) {
            ++this.field_5;
        }
        if (class750.getEntity().a().equals(this.field_0.a())) {
            ++this.field_4;
        }
        this.method_3();
    }

    public void a(Class744 class744) {
        if (this.field_0 == null || this.field_0.e() || Class336.k().e()) {
            return;
        }
        if (!class744.getEntity().a(Class15.field_138)) {
            return;
        }
        Class359 class359 = new Class359(class744.getEntity());
        if (class359.at().e() || !Class878.a(class359.at())) {
            return;
        }
        if (this.field_6 > 0) {
            ++this.field_2;
            --this.field_6;
        } else {
            ++this.field_3;
        }
        this.method_3();
    }

    public void a(Class751 class751) {
        if (this.field_0 == null || this.field_0.e()) {
            return;
        }
        Class424 class424 = class751.getItemStack();
        if (class424.d() && Class15.field_28.isInstance(class424.k().a()) && Class878.a(class424)) {
            ++this.field_6;
        }
    }

    private void method_3() {
        this.field_13.a(this.field_4);
        this.field_13.b(this.field_5);
        this.field_12.a(this.field_3);
        this.field_12.b(this.field_2);
    }

    public Class356 ap() {
        return this.field_0;
    }

    public String ao() {
        return this.field_1;
    }

    @Override
    public void V() {
    }

    @Override
    public void K() {
        double d3 = this.Y().f();
        Color color = new Color(Class1287.b.field_15.getRed(), Class1287.b.field_15.getGreen(), Class1287.b.field_15.getBlue(), 240);
        Class970.a(this.d(), this.c() + d3, this.e(), this.f() - d3, color);
    }

    @Override
    public void a(JsonObject jsonObject) {
        super.a(jsonObject);
        Class1516.b(Class1309.class).ak().f(this.b());
    }

    public static void a(String[] stringArray) {
        field_14 = stringArray;
    }

    public static String[] aq() {
        return field_14;
    }

    static {
        if (Class1287.aq() != null) {
            Class1287.a(new String[5]);
        }
    }
}

