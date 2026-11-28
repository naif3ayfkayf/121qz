/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.Class1025;
import manthe.Class1030;
import manthe.Class106;
import manthe.Class1067;
import manthe.Class1094;
import manthe.Class130;
import manthe.Class1405;
import manthe.Class1473;
import manthe.Class169;
import manthe.Class902;
import manthe.Class945;
import manthe.Class969;

public class Class1034
extends Class1025 {
    private final Class106 field_0;
    private final Class1030 field_1;
    private final List<Class1405> field_2 = new ArrayList<Class1405>();
    private final Class1067 field_3 = new Class1067("test", true);
    private double field_4;

    public Class1034(Class106 class106) {
        super(class106.H(), false);
        this.field_0 = class106;
        this.field_1 = new Class1030(false);
        this.field_1.b(250.0);
        this.aj().b(this.field_1);
        this.field_3.b(5.0);
        this.field_3.z().e(0.5);
        this.field_3.a(new Class902(this));
        this.aj().b(this.field_3);
        this.aj().a(new Class130(0.0, 0.0, 5000, 1, new Class969(0, 0, 0, 0)));
        this.c(82.0);
        this.b(20.0);
        this.X().b(class106.d());
    }

    @Override
    public void c(boolean bl) {
        super.c(bl);
        if (this.field_1.z()) {
            this.c(this.field_4 + 5.0);
        } else {
            this.c(this.field_4);
        }
        int n = 0;
        for (Class1405 class1405 : this.field_2) {
            if (class1405.x()) continue;
            ++n;
            if (!class1405.N()) continue;
            class1405.d(false);
        }
        if (n == 0) {
            this.field_3.a(false);
        } else {
            this.field_3.a(true);
            this.field_3.z().a(n + " hidden modules");
        }
        this.field_3.c(this.q() - 3.0);
    }

    public Class106 am() {
        return this.field_0;
    }

    public void a(Class1405 class1405) {
        this.field_2.add(class1405);
    }

    public void al() {
        double d3 = this.q();
        double d4 = 0.0;
        Iterator<Class1405> iterator = this.field_2.iterator();
        while (true) {
            Iterator<Class169> iterator2;
            Class1094 class1094;
            Class1405 class1405;
            if (iterator.hasNext()) {
                class1405 = iterator.next();
                class1094 = new Class1094(class1405);
                class1405.a(class1094);
                class1094.m(class1405.v());
                class1094.k(true);
                class1094.b(14.0);
                double d5 = class1094.q();
                if (d5 > d4) {
                    d4 = d5;
                }
                iterator2 = class1405.r().iterator();
            } else {
                if (d4 > d3) {
                    d3 = d4;
                }
                d3 += 2.0;
                iterator = this.field_2.iterator();
                while (true) {
                    if (!iterator.hasNext()) {
                        this.c(d3);
                        this.field_4 = this.q();
                        return;
                    }
                    class1405 = iterator.next();
                    class1405.l().c(d3 - 4.0);
                }
            }
            while (iterator2.hasNext()) {
                Class169 class169 = iterator2.next();
                if (class169.c() == null) continue;
                class1094.d((Class945)class169.c());
            }
            if (class1405.getClass().equals(Class1473.class)) continue;
            this.field_1.d(class1094);
        }
    }
}

