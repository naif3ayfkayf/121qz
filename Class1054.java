/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import manthe.Class1025;
import manthe.Class1050;
import manthe.Class1066;
import manthe.Class1072;
import manthe.Class1128;
import manthe.Class130;
import manthe.Class1445;
import manthe.Class15;
import manthe.Class247;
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
import manthe.Class865;
import manthe.Class878;
import manthe.Class945;
import manthe.Class969;

public class Class1054
extends Class1025 {
    private final Class1072 field_0;
    private final Class1128 field_1;
    private final Class1128 field_2;
    double field_3;
    double field_4;
    double field_5;
    private Class498 field_6;
    private int field_7;
    private int field_8;
    private int field_9;
    private int field_10;
    private int field_11;
    private Class356 field_12;

    public Class1054() {
        super("Duel Info", true);
        this.aj().a(new Class130(0.0, 2.0, 5000, 1, new Class969(2, 2, 2, 2)));
        this.c(130.0);
        double d3 = this.q() - 0.0;
        Class1066 class1066 = new Class1066(true);
        class1066.a(new Class130(0.0, 0.0, 5000, 2, new Class969(0, 0, 0, 0)));
        class1066.b(a);
        class1066.j(false);
        class1066.b(15.0);
        Class1050 class1050 = new Class1050("di_target", 0.45f, 0.0f, 0.0f);
        class1050.b("Current target");
        class1050.e(true);
        class1050.b(15.0);
        class1050.c(15.0);
        class1066.b(class1050);
        this.field_0 = new Class1072("Archyb0t", Class865.field_1, 1.0);
        this.field_0.b(15.0);
        this.field_0.c(d3 - class1050.q());
        this.field_0.j(false);
        class1066.b(this.field_0);
        this.d(class1066);
        Class1066 class10662 = new Class1066(true);
        class10662.a(new Class130(0.0, 0.0, 5000, 2, new Class969(0, 0, 0, 0)));
        class10662.b(a);
        class10662.j(false);
        class10662.b(15.0);
        Class1050 class10502 = new Class1050("di_pot", 0.45f, 0.0f, 0.0f);
        class10502.b("Difference of potions used");
        class10502.e(true);
        class10502.b(15.0);
        class10502.c(15.0);
        class10662.b(class10502);
        Class1066 class10663 = new Class1066(false);
        class10663.a(new Class130(0.0, 0.0, 5000, 1, new Class969(0, 2, 0, 2)));
        this.field_1 = new Class1128();
        class10663.b(this.field_1);
        this.field_1.c(d3 - class10502.q() - 4.0);
        this.field_1.b(15.0);
        this.field_1.j(false);
        this.field_1.f(true);
        this.field_1.a(new Class1445(this, class10662));
        class10662.b(class10663);
        this.d(class10662);
        Class1066 class10664 = new Class1066(true);
        class10664.a(new Class130(0.0, 0.0, 5000, 2, new Class969(0, 0, 0, 0)));
        class10664.b(a);
        class10664.j(false);
        class10664.b(15.0);
        Class1050 class10503 = new Class1050("di_hit", 0.45f, 0.0f, 0.0f);
        class10503.b("Difference of hits landed");
        class10503.e(true);
        class10503.b(15.0);
        class10503.c(15.0);
        class10664.b(class10503);
        class10663 = new Class1066(false);
        class10663.a(new Class130(0.0, 0.0, 5000, 1, new Class969(0, 2, 0, 2)));
        this.field_2 = new Class1128();
        class10663.b(this.field_2);
        this.field_2.c(d3 - class10503.q() - 4.0);
        this.field_2.b(15.0);
        this.field_2.j(false);
        this.field_2.a(new Class247(this, class10664));
        class10664.b(class10663);
        this.d(class10664);
        this.method_1();
        this.c(135.0);
        this.b(21.0);
        this.o(false);
    }

    @Override
    public void c(double d3) {
        super.c(d3);
        Iterator<Class945> iterator = this.aj().v().iterator();
        while (iterator.hasNext()) {
            Class945 class945 = iterator.next();
            class945.c(d3 - 0.0);
        }
        return;
    }

    private boolean method_0() {
        Class494 class494 = Class336.t();
        if (this.field_6 == null) {
            this.field_6 = class494;
            return true;
        }
        boolean bl = class494.d() && !class494.a().equals(this.field_6.a());
        this.field_6 = class494;
        return bl;
    }

    private void method_1() {
        this.field_0.a("Searching...");
        this.field_12 = null;
        this.field_7 = 0;
        this.field_8 = 0;
        this.field_11 = 0;
        this.field_9 = 0;
        this.field_10 = 0;
        this.field_1.b(0, 0);
        this.field_1.b((Color)null);
        this.field_2.b(0, 0);
        this.field_2.b((Color)null);
    }

    private void method_2() {
        this.field_1.b(this.field_7, this.field_8);
        this.field_2.b(this.field_9, this.field_10);
    }

    private void method_3() {
        if (Class336.t().e()) {
            return;
        }
        if (Class336.k().e()) {
            return;
        }
        this.field_0.a("Searching...");
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(Class336.t().j());
        ArrayList<Class356> arrayList = new ArrayList<Class356>();
        for (Object e10 : copyOnWriteArrayList) {
            Class356 class356;
            if (!Class15.field_3.isInstance(e10) || (class356 = new Class356(e10)).ae() || class356.a().equals(Class336.k().a()) || class356.j() || class356.q() == -420) continue;
            arrayList.add(class356);
        }
        if (arrayList.size() > 1) {
            this.field_0.a("More than one target");
        } else if (arrayList.size() == 1) {
            this.field_12 = (Class356)arrayList.get(0);
            this.field_0.a(this.field_12.S());
            this.method_2();
        }
    }

    public void a(Class750 class750) {
        if (this.field_12 == null || this.field_12.e()) {
            return;
        }
        if (!class750.getName().equals("game.player.hurt")) {
            return;
        }
        if (Class336.k().a(this.field_12) > 6.0f) {
            return;
        }
        if (class750.getEntity().a().equals(Class336.k().a())) {
            ++this.field_10;
        }
        if (class750.getEntity().a().equals(this.field_12.a())) {
            ++this.field_9;
        }
        this.method_2();
    }

    public void a(Class744 class744) {
        if (!class744.getEntity().a(Class15.field_138)) {
            return;
        }
        if (this.field_12 == null || this.field_12.e()) {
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
        if (this.field_11 > 0) {
            ++this.field_7;
            --this.field_11;
        } else {
            ++this.field_8;
        }
        this.method_2();
    }

    public void a(Class751 class751) {
        if (this.field_12 == null || this.field_12.e()) {
            return;
        }
        Class424 class424 = class751.getItemStack();
        if (class424.d() && Class15.field_28.isInstance(class424.k().a()) && Class878.a(class424)) {
            ++this.field_11;
        }
    }

    @Override
    public void c() {
        super.c();
        this.b(20.0);
    }

    @Override
    public void W() {
        try {
            Class363 class363 = Class336.k();
            if (!this.ai() || this.z()) {
                this.method_1();
                return;
            }
            if (Class336.k().e()) {
                return;
            }
            boolean bl = Math.abs(class363.z() - this.field_3) > 120.0 || Math.abs(class363.l() - this.field_4) > 120.0 || Math.abs(class363.g() - this.field_5) > 120.0;
            this.field_3 = class363.z();
            this.field_4 = class363.l();
            this.field_5 = class363.g();
            if (this.method_0() || bl) {
                this.method_1();
                return;
            }
            if (Class336.t().e()) {
                return;
            }
            if (this.field_12 == null || this.field_12.e()) {
                this.method_3();
            } else {
                if (class363.j() || this.field_12.j()) {
                    this.method_1();
                    return;
                }
                boolean bl2 = false;
                for (Object e10 : Class336.t().j()) {
                    if (this.field_12.a().equals(e10)) {
                        bl2 = true;
                        break;
                    }
                    Class356 class356 = new Class356(e10);
                    if (this.field_12.a().equals(class356.a()) || !this.field_12.S().equalsIgnoreCase(class356.S())) continue;
                    this.field_12 = class356;
                }
                if (!bl2) {
                    this.field_12 = null;
                    this.method_3();
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    static Class1128 method_4(Class1054 class1054) {
        return class1054.field_1;
    }

    static Class1128 method_5(Class1054 class1054) {
        return class1054.field_2;
    }
}

