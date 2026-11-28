/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import manthe.Class106;
import manthe.Class133;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class154;
import manthe.Class169;
import manthe.Class175;
import manthe.Class192;
import manthe.Class195;
import manthe.Class336;
import manthe.Class346;
import manthe.Class354;
import manthe.Class363;
import manthe.Class366;
import manthe.Class404;
import manthe.Class494;
import manthe.Class498;
import manthe.Class754;
import manthe.Class755;
import manthe.Class971;

public class Class1494
extends Class1405 {
    private final Class175 field_0 = Class175.a((Object)this, "Range", "#.##", "blocks", 3.0, 3.0, 3.2, 6.0, 0.01, "The range in which your reach will be increased to.");
    private final Class133 field_1 = Class133.a((Object)this, "Misplace", false, "Pulls players towards you rather than giving you extra reach distance. Uses the minimum slider value.");
    private final Class133 field_2 = Class133.a((Object)this, "Disadvantage", false, "Moves misplaced players in opposite direction. Useful for framing other players");
    private final Class133 field_3 = Class133.a((Object)this, "Vertical Check", false, "Prevents hitting players which are y0.2 above or below you\nfor more legitimate use");
    private final Class133 field_4 = Class133.a((Object)this, "Only while sprinting", false, "Only give extra reach while sprinting");
    private final Class133 field_5 = Class133.a((Object)this, "Disable in water", false, "Won't give any extra reach while standing in water");
    private final Map<Integer, Class195> field_6 = new HashMap<Integer, Class195>();

    public Class1494() {
        super("Reach", -16711936, Class106.field_1, "Extends attack reach");
        this.field_1.a(new Class169[]{this.field_2});
        this.a(this.field_0, this.field_1, this.field_2, this.field_3, this.field_4, this.field_5);
    }

    public double V() {
        if (!this.N() || this.field_1.x().booleanValue() || this.field_5.u().booleanValue() && (Class336.k().H() || Class336.k().w())) {
            return 3.0;
        }
        if (this.field_4.u().booleanValue() && !Class336.k().C()) {
            return 3.0;
        }
        return this.field_0.t();
    }

    private float method_0(double d3, double d4, double d5, double d6) {
        double d7 = d5 - d3;
        double d8 = d6 - d4;
        float f10 = (float)Math.toDegrees(-Math.atan(d7 / d8));
        if (d8 < 0.0 && d7 < 0.0) {
            f10 = (float)(90.0 + Math.toDegrees(Math.atan(d8 / d7)));
        } else if (d8 < 0.0 && d7 > 0.0) {
            f10 = (float)(-90.0 + Math.toDegrees(Math.atan(d8 / d7)));
        }
        return f10;
    }

    private void method_1(boolean bl) {
        Class494 class494 = Class336.t();
        if (class494.e()) {
            return;
        }
        Iterator iterator = class494.k().iterator();
        while (iterator.hasNext()) {
            Object e10 = iterator.next();
            Class404 class404 = new Class404(e10);
            if (!class404.a(Class15.field_32) || class404.a(Class15.field_4)) continue;
            Class346 class346 = new Class346(e10);
            int n = class404.q();
            double d3 = class404.z();
            double d4 = class404.g();
            Class195 class195 = null;
            if (this.field_6.containsKey(n)) {
                class195 = this.field_6.get(n);
            } else {
                class195 = new Class195();
                class195.field_0 = n;
            }
            this.field_6.put(n, class195);
            class195.field_1 = d3;
            class195.field_2 = d4;
            class195.field_3 = class404.T();
            class195.field_4 = class404.X();
            class195.field_11 = class346.bc();
            class195.field_12 = class346.a3();
            class195.field_15 = class346.a7();
            class195.field_16 = class346.ba();
            if (bl) {
                class346.h(class195.field_5);
                class346.e(class195.field_6);
                class346.b(class195.field_7);
                class346.f(class195.field_8);
                class346.r(class195.field_13);
                class346.o(class195.field_14);
                class346.c(class404.z(), class404.l(), class404.g());
                continue;
            }
            class346.h(class195.field_5);
            class346.e(class195.field_6);
            class346.c(class404.z(), class404.l(), class404.g());
            class346.h(class195.field_1);
            class346.e(class195.field_2);
        }
        return;
    }

    private void method_2() {
        Class494 class494 = Class336.t();
        Class363 class363 = Class336.k();
        if (class494.e()) {
            return;
        }
        float f10 = this.field_2.u() != false ? -90.0f : 90.0f;
        Iterator iterator = class494.k().iterator();
        while (iterator.hasNext()) {
            double d3;
            Object e10 = iterator.next();
            Class404 class404 = new Class404(e10);
            if (!class404.a(Class15.field_32) || class404.a(Class15.field_4)) continue;
            Class346 class346 = new Class346(e10);
            double d4 = this.field_0.s() - 3.0;
            double d5 = Math.hypot(class363.z() - class404.z(), class363.g() - class404.g());
            float f11 = this.method_0(class363.z(), class363.g(), class404.z(), class404.g());
            double d6 = d5 - d4;
            if (d6 < 0.5 && (d4 += (d3 = d6 - 0.5)) < 0.0) {
                d4 = 0.0;
            }
            d3 = Math.cos(Math.toRadians(f11 + f10)) * d4;
            double d7 = Math.sin(Math.toRadians(f11 + f10)) * d4;
            int n = class404.q();
            double d8 = class404.z();
            double d10 = class404.g();
            Class195 class195 = null;
            boolean bl = false;
            if (this.field_6.containsKey(n)) {
                class195 = this.field_6.get(n);
                bl = true;
            } else {
                class195 = new Class195();
                class195.field_0 = n;
            }
            this.field_6.put(n, class195);
            class195.field_1 = d8;
            class195.field_2 = d10;
            class195.field_3 = class404.T();
            class195.field_4 = class404.X();
            class195.field_11 = class346.bc();
            class195.field_12 = class346.a3();
            class195.field_15 = class346.a7();
            class195.field_16 = class346.ba();
            class195.field_5 = class195.field_1 - d3;
            class195.field_6 = class195.field_2 - d7;
            class195.field_7 = class195.field_3 - d3;
            class195.field_8 = class195.field_4 - d7;
            class195.field_13 = class195.field_11 - d3;
            class195.field_14 = class195.field_12 - d7;
            if (!bl) continue;
            class195.field_7 = class195.field_9;
            class195.field_8 = class195.field_10;
        }
        return;
    }

    /*
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void method_3() {
        float f10 = this.field_2.u() != false ? -90.0f : 90.0f;
        double d3 = this.field_0.s() - 3.0;
        Class366 class366 = Class336.y();
        if (class366.e()) {
            return;
        }
        try {
            List<Class354>[][] listArray;
            List<Class354>[][] listArray2 = listArray = class366.f();
            int n = listArray2.length;
            block2: for (int i = 0; i < n; ++i) {
                List<Class354>[] listArray3;
                List<Class354>[] listArray4 = listArray3 = listArray2[i];
                int n6 = listArray4.length;
                int n10 = 0;
                while (true) {
                    if (n10 >= n6) continue block2;
                    List<Class354> list = listArray4[n10];
                    for (Class354 class354 : list) {
                        Class363 class363;
                        if (class354.e() || !class354.a(Class15.field_238) && !class354.a(Class15.field_237) || (class363 = Class336.k()).e() || !((double)class363.a(class354) < this.field_0.w() + 2.0) || !(class354.l() < class363.l() + 2.5) || Class971.c(class363, class354)) continue;
                        float f11 = this.method_0(class363.z(), class363.g(), class354.z(), class354.g());
                        double d4 = Math.cos(Math.toRadians(f11 + f10)) * 130.0;
                        double d5 = Math.sin(Math.toRadians(f11 + f10)) * 130.0;
                        class354.h(class354.z() - d4);
                        class354.e(class354.g() - d5);
                        class354.b(class354.T() - d4);
                        class354.f(class354.X() - d5);
                    }
                    ++n10;
                }
            }
            return;
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void method_4(boolean bl) {
        Class494 class494 = Class336.t();
        if (class494.e()) {
            return;
        }
        Iterator<Map.Entry<Integer, Class195>> iterator = this.field_6.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<Integer, Class195> entry = iterator.next();
            Class195 class195 = entry.getValue();
            Class404 class404 = new Class404(((Class498)class494).a(class195.field_0));
            if (!class404.d() || !class404.a(Class15.field_32)) continue;
            Class346 class346 = new Class346(((Class498)class494).a(class195.field_0));
            if (bl) {
                class195.field_9 = class195.field_5;
                class195.field_10 = class195.field_6;
                class346.h(class195.field_1);
                class346.e(class195.field_2);
                class346.b(class195.field_3);
                class346.f(class195.field_4);
                class346.r(class195.field_11);
                class346.o(class195.field_12);
            }
            class346.c(class346.z(), class346.l(), class346.g());
        }
        return;
    }

    @Override
    public void a(Class755 class755) {
        if (!this.field_1.u().booleanValue()) {
            return;
        }
        this.method_2();
        if (class755.a() == Class154.field_0) {
            this.method_1(false);
        } else {
            this.method_4(false);
            if (Class192.c() <= 15) {
                this.method_3();
            }
        }
    }

    @Override
    public void b(Class754 class754) {
        if (!this.field_1.u().booleanValue()) {
            return;
        }
        this.method_1(true);
    }

    @Override
    public void a(Class754 class754) {
        if (!this.field_1.u().booleanValue()) {
            return;
        }
        this.method_4(true);
    }

    @Override
    public void J() {
        this.field_6.clear();
    }

    public Class133 T() {
        return this.field_1;
    }

    public boolean a(Class404 class404) {
        if (!this.N()) {
            return true;
        }
        Class363 class363 = Class336.k();
        if (class404.e() || class363.e()) {
            return false;
        }
        double d3 = class363.l() - (class404.l() + (double)class404.am());
        return this.field_3.u() == false || !(d3 >= 0.2) && !(d3 <= -0.2);
    }
}

