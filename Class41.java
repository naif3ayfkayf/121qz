/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Collections;
import manthe.Class1011;
import manthe.Class106;
import manthe.Class133;
import manthe.Class135;
import manthe.Class1405;
import manthe.Class1465;
import manthe.Class1484;
import manthe.Class1493;
import manthe.Class15;
import manthe.Class175;
import manthe.Class194;
import manthe.Class28;
import manthe.Class297;
import manthe.Class336;
import manthe.Class349;
import manthe.Class363;
import manthe.Class397;
import manthe.Class411;
import manthe.Class422;
import manthe.Class424;
import manthe.Class426;
import manthe.Class439;
import manthe.Class446;
import manthe.Class452;
import manthe.Class513;
import manthe.Class769;
import manthe.Class938;
import manthe.Class971;

public class Class41
extends Class1405 {
    private final int[] field_0 = new int[]{313, 309, 317, 305, 301};
    private final int[] field_1 = new int[]{311, 307, 315, 303, 299};
    private final int[] field_2 = new int[]{310, 306, 314, 302, 298};
    private final int[] field_3 = new int[]{312, 308, 316, 304, 300};
    private final Class133 field_4 = Class133.a((Object)this, "Check in Menu", false, "This will attempt to ignore Menus such as\nServer selectors, and settings inventory menus\nThis may not work 100% on all servers");
    private final Class133 field_5 = Class133.a((Object)this, "Best Only", true, "Only takes an item if it is better than what you have equipped.");
    private final Class133 field_6 = Class133.a((Object)this, "Keep open", false, "Keep chest open after clearing");
    private final Class133 field_7 = Class133.a((Object)this, "Shuffle", false, "Take items in a random order");
    private final Class175 field_8 = Class175.a(this, "Click Delay", "#", "", 0.0, 150.0, 200.0, 300.0, 5.0);
    private final Class135 field_9 = Class135.a((Object)this, "cheatsteal-blacklisted", "Blacklisted", Class135.field_2, Collections.emptyList());
    private final Class28 field_10 = new Class28();
    boolean field_11 = false;
    private int field_12 = -1;

    public Class41() {
        super("ChestSteal", -208, Class106.field_5, "Take items upon opening a chest");
        this.a(this.field_4, this.field_5, this.field_6, this.field_7, this.field_8, this.field_9);
    }

    public boolean U() {
        return this.N() && this.field_11;
    }

    @Override
    public void b(Class769 class769) {
        if (Class938.field_6.H().b(Class1465.class).S() || Class938.field_6.H().b(Class1493.class).V() || Class938.field_6.H().b(Class1484.class).S() || Class938.field_6.t().c()) {
            this.field_11 = false;
            return;
        }
        if (Class336.x().a(Class15.field_73)) {
            int n;
            Class297 class297 = new Class297(Class336.x());
            if (this.field_4.u().booleanValue() && !this.method_1(class297)) {
                this.field_11 = false;
                return;
            }
            Class363 class363 = Class336.k();
            if (!this.field_6.u().booleanValue() && this.method_6()) {
                class363.aX();
                this.field_11 = false;
                return;
            }
            ArrayList<Integer> arrayList = new ArrayList<Integer>();
            Class411 class411 = class297.r();
            for (n = 0; n < class411.h(); ++n) {
                Class424 class424 = class411.a(n);
                if (class424.e() || class424.toString().contains("tile.air") || this.field_9.a(class424, true) || this.field_5.u().booleanValue() && this.method_2(class424)) continue;
                arrayList.add(n);
            }
            if (!arrayList.isEmpty()) {
                if (this.field_7.u().booleanValue()) {
                    Collections.shuffle(arrayList);
                    arrayList.sort(new Class1011(this.field_12));
                }
                n = (Integer)arrayList.get(0);
                int n6 = this.method_0(this.field_12, n);
                if (this.field_10.a(Class194.a(this.field_8) + n6)) {
                    this.field_11 = true;
                    Class336.K().a(class297.l().g(), n, 0, 1, class363);
                    this.field_12 = n;
                    this.field_10.d();
                }
            } else {
                this.field_11 = false;
                if (!this.field_6.u().booleanValue() && this.field_10.a(Class194.a(this.field_8))) {
                    class363.aX();
                }
            }
        }
    }

    private int method_0(int n, int n6) {
        int n10 = n6 % 9;
        int n11 = (n6 - n10) / 9;
        int n12 = n % 9;
        int n13 = (n - n12) / 9;
        double d3 = Class971.a(n10, n11, n12, n13);
        if (d3 < 3.0) {
            d3 = 0.0;
        }
        return (int)(d3 * 30.0);
    }

    private boolean method_1(Class297 class297) {
        Class411 class411 = class297.r();
        String string = class297.r().g();
        String string2 = Class513.a("container.chest", new Object[0]).g().toLowerCase();
        String string3 = Class513.a("container.chestDouble", new Object[0]).g().toLowerCase();
        return !class411.f() || string.equalsIgnoreCase(string2) || string.equalsIgnoreCase(string3);
    }

    private boolean method_2(Class424 class424) {
        if (class424.k().d() && class424.k().a(Class15.field_43)) {
            return this.method_9(class424) <= this.method_7();
        }
        if (class424.k().d() && class424.k().a(Class15.field_104)) {
            if (this.method_4(class424) == -1) {
                return true;
            }
            if (this.method_4(class424) != -1) {
                return !this.method_3(this.method_4(class424), class424);
            }
        }
        if (class424.k().d() && class424.k().a(Class15.field_28)) {
            return this.method_8(class424);
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean method_3(int n, Class424 class424) {
        Class363 class363 = Class336.k();
        if (class424.e()) return false;
        if (class424.k().e()) {
            return false;
        }
        Class439 class439 = new Class439(class424.k().a());
        if (n == 8 && class424.g().contains("boots")) {
            Class424 class4242 = new Class424(class363.aU().g()[0]);
            if (class4242.e()) return true;
            if (this.method_5(class424) + (double)class439.m() > this.method_5(class4242) + (double)new Class439(class424.k()).m()) return true;
            return false;
        }
        if (n == 7 && class424.g().contains("leggings")) {
            Class424 class4243 = new Class424(class363.aU().g()[1]);
            if (class4243.e()) return true;
            if (this.method_5(class424) + (double)class439.m() > this.method_5(class4243) + (double)new Class439(class424.k()).m()) return true;
            return false;
        }
        if (n == 6 && class424.g().contains("chestplate")) {
            Class424 class4244 = new Class424(class363.aU().g()[2]);
            if (class4244.e()) return true;
            if (this.method_5(class424) + (double)class439.m() > this.method_5(class4244) + (double)new Class439(class424.k()).m()) return true;
            return false;
        }
        if (n != 5) return false;
        if (!class424.g().contains("helmet")) return false;
        Class424 class4245 = new Class424(class363.aU().g()[3]);
        if (class4245.e()) return true;
        if (this.method_5(class424) + (double)class439.m() > this.method_5(class4245) + (double)new Class439(class424.k()).m()) return true;
        return false;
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
            Class439 class439 = new Class439(class424.k());
            int n = class439.m();
            return (double)n + (double)((100 - n * 4) * Class397.a(0, class424) * 4) * 0.0075;
        }
        return 0.0;
    }

    private boolean method_6() {
        Class426 class426 = Class336.k().aY();
        int n = 9;
        while (n <= 44) {
            Class424 class424 = class426.a(n).f();
            if (class424.e() || class424.toString().contains("tile.air")) {
                return false;
            }
            ++n;
        }
        return true;
    }

    private float method_7() {
        Class363 class363 = Class336.k();
        float f10 = 0.0f;
        int n = 0;
        while (n < 45) {
            Class424 class424;
            if (class363.aY().a(n).h() && (class424 = class363.aY().a(n).f()).k().d() && class424.k().a(Class15.field_43) && this.method_9(class424) > f10) {
                f10 = this.method_9(class424);
            }
            ++n;
        }
        return f10;
    }

    private boolean method_8(Class424 class424) {
        if (class424.k().d() && class424.k().a(Class15.field_28)) {
            Class452 class452 = new Class452(class424.k().a());
            if (Class452.d(class424)) {
                for (Object e10 : class452.c(class424)) {
                    Class422 class422 = new Class422(e10);
                    if (class422.g() != 19 && class422.g() != 7 && class422.g() != 2 && class422.g() != 18 && class422.g() != 15) continue;
                    return true;
                }
            }
        }
        return false;
    }

    private float method_9(Class424 class424) {
        if (!class424.k().e() && class424.k().a(Class15.field_43)) {
            Class446 class446 = new Class446(class424.k().a());
            return (float)Class397.a(Class349.f().l(), class424) * 1.25f + (class446.l() + 1.0f) + (float)Class397.a(Class349.g().l(), class424) * 0.01f;
        }
        return 0.0f;
    }
}

