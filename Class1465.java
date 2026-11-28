/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import manthe.Class106;
import manthe.Class113;
import manthe.Class133;
import manthe.Class1405;
import manthe.Class1484;
import manthe.Class1493;
import manthe.Class15;
import manthe.Class175;
import manthe.Class28;
import manthe.Class336;
import manthe.Class349;
import manthe.Class356;
import manthe.Class363;
import manthe.Class389;
import manthe.Class397;
import manthe.Class41;
import manthe.Class424;
import manthe.Class439;
import manthe.Class769;
import manthe.Class870;
import manthe.Class938;

public class Class1465
extends Class1405 {
    private final int[] field_0 = new int[]{313, 309, 317, 305, 301};
    private final int[] field_1 = new int[]{311, 307, 315, 303, 299};
    private final int[] field_2 = new int[]{310, 306, 314, 302, 298};
    private final int[] field_3 = new int[]{312, 308, 316, 304, 300};
    private final Class133 field_4 = Class133.a((Object)this, "Open Inventory", true, "Opens your inventory when you can equip armor.");
    private final Class133 field_5 = Class133.a((Object)this, "Inventory Only", false, "Only equip armor when in inventory.");
    private final Class133 field_6 = Class133.a((Object)this, "Check Durability", true, "Always puts on the armor with the highest durability.");
    private final Class133 field_7 = Class133.a((Object)this, "Drop Equipped", false, "Drops worse equipped armor for better armor when active.");
    private final Class133 field_8 = Class133.a((Object)this, "Combat check", false, "Won't equip armor while in combat");
    private final Class175 field_9 = Class175.a(this, "Delay", "#", "", 1.0, 100.0, 120.0, 200.0, 1.0);
    private final int field_10 = 4;
    private final Class28 field_11 = new Class28();
    private final Class28 field_12 = new Class28();
    private final Class113 field_13 = new Class113(20);
    private final Queue<Class870> field_14 = new ConcurrentLinkedQueue<Class870>();
    private boolean field_15;
    private boolean field_16;

    public Class1465() {
        super("AutoArmor", -12399628, Class106.field_2, "Automatically equips armor when needed.");
        this.a(this.field_4, this.field_5, this.field_6, this.field_7, this.field_8, this.field_9);
    }

    private void method_0(int n, int n6, int n10, int n11) {
        this.field_14.add(new Class870(n, n6, n10, n11));
    }

    public boolean S() {
        return this.N() && this.field_14.size() > 0;
    }

    @Override
    public void J() {
        super.J();
        this.field_16 = false;
        this.field_15 = false;
    }

    @Override
    public void b(Class769 class769) {
        if (Class938.field_6.H().b(Class41.class).U() || Class938.field_6.H().b(Class1493.class).V() || Class938.field_6.H().b(Class1484.class).S() || Class938.field_6.t().c()) {
            this.field_14.clear();
            return;
        }
        Class363 class363 = Class336.k();
        if (!class363.bf().e() && class363.bf().g() != 0) {
            return;
        }
        if (this.field_4.u().booleanValue() && !Class336.x().a(Class15.field_131) && !Class336.x().a(Class15.field_159)) {
            this.field_14.clear();
        }
        if (!this.field_14.isEmpty()) {
            if (this.field_11.a((long)this.field_9.t())) {
                Class870 class870 = this.field_14.poll();
                class870.a();
                this.field_11.d();
            }
            return;
        }
        if (!this.method_1(class363)) {
            if (this.field_16) {
                class363.aX();
                this.field_15 = false;
                this.field_16 = false;
            }
            if (this.field_15) {
                this.field_16 = true;
            }
            return;
        }
        if (this.field_8.u().booleanValue()) {
            this.field_13.a(class363);
            if (this.field_13.a()) {
                this.field_12.d();
                return;
            }
        }
        int n = 5;
        while (n < 9) {
            int n6 = this.method_3(n, this.field_6.u());
            if (n6 != -1) {
                if (this.field_4.u().booleanValue() && !Class336.x().a(Class15.field_131) && this.field_12.a(1000L)) {
                    int n10 = Class336.s().t().i();
                    Class389.a(n10, true);
                    Class389.a(n10);
                    Class389.a(n10, false);
                    this.field_15 = true;
                    this.field_12.d();
                    return;
                }
                if (this.field_5.u().booleanValue() && !Class336.x().a(Class15.field_131)) {
                    return;
                }
                if (class363.aY().a(n6).f().d()) {
                    if (this.field_7.u().booleanValue()) {
                        this.method_0(class363.aY().g(), n, 0, 0);
                        this.method_0(class363.aY().g(), -999, 0, 0);
                    } else {
                        this.method_0(class363.aY().g(), n, 0, 1);
                    }
                }
                this.method_0(class363.aY().g(), n6, 0, 1);
                if (this.field_15) {
                    this.field_16 = true;
                }
            }
            ++n;
        }
        return;
    }

    private boolean method_1(Class356 class356) {
        int n = 5;
        while (n <= 8) {
            for (int i = 9; i < 45; ++i) {
                Class424 class424;
                if (!class356.aY().a(i).f().d() || this.method_4(class424 = class356.aY().a(i).f()) == -1 || this.method_4(class424) != n || this.method_3(n, false) == -1) continue;
                return true;
            }
            ++n;
        }
        return false;
    }

    private int method_2(int n) {
        Class363 class363 = Class336.k();
        return class363.aY().a(n).f().d() ? class363.aY().a(n).f().m() : 999;
    }

    private int method_3(int n, boolean bl) {
        int n6 = -1;
        Class363 class363 = Class336.k();
        Class424 class424 = class363.aY().a(n).f();
        double d3 = 0.0;
        double d4 = 999.0;
        if (class424.d()) {
            d3 = this.method_5(class424);
            d4 = this.method_2(n);
        }
        double d5 = d3;
        double d6 = d4;
        int n10 = 9;
        while (n10 < 45) {
            Class424 class4242;
            if (class363.aY().a(n10).f().d() && this.method_4(class4242 = class363.aY().a(n10).f()) != -1 && this.method_4(class4242) == n) {
                double d7 = this.method_5(class4242);
                double d8 = this.method_2(n10);
                if (d7 > d5) {
                    d5 = d7;
                    n6 = n10;
                    d6 = d8;
                } else if (bl && d7 == d5 && d8 < d6) {
                    d6 = d8;
                    n6 = n10;
                }
            }
            ++n10;
        }
        return n6;
    }

    private int method_4(Class424 class424) {
        for (int n10 : this.field_0) {
            if (class424.k().h() != n10) continue;
            return 8;
        }
        for (int n10 : this.field_3) {
            if (class424.k().h() != n10) continue;
            return 7;
        }
        for (int n10 : this.field_1) {
            if (class424.k().h() != n10) continue;
            return 6;
        }
        int[] nArray = this.field_2;
        int n = nArray.length;
        int n6 = 0;
        while (n6 < n) {
            int n10;
            n10 = nArray[n6];
            if (class424.k().h() == n10) {
                return 5;
            }
            ++n6;
        }
        return -1;
    }

    private double method_5(Class424 class424) {
        if (class424.d() && class424.k().a(Class15.field_104)) {
            int n;
            int n6;
            Class439 class439 = new Class439(class424.k());
            double d3 = class439.m();
            int n10 = Class397.a(Class349.i().l(), class424);
            if (n10 > 0) {
                d3 += (double)n10 * 0.1;
            }
            if ((n6 = Class397.a(Class349.j().l(), class424)) > 0) {
                d3 += (double)n6 * 0.1;
            }
            if ((n = Class397.a(Class349.n().l(), class424)) > 0) {
                d3 += (double)n * 0.1;
            }
            return d3 + (100.0 - d3 * 4.0) * (double)Class397.a(0, class424) * 4.0 * 0.0075;
        }
        return 0.0;
    }
}

