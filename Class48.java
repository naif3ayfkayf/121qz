/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.Class106;
import manthe.Class1200;
import manthe.Class133;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class166;
import manthe.Class336;
import manthe.Class341;
import manthe.Class363;
import manthe.Class478;
import manthe.Class748;
import manthe.Class755;
import manthe.Class771;
import manthe.Class779;
import manthe.Class780;
import manthe.Class799;
import manthe.Class811;
import manthe.Class817;
import manthe.Class824;
import manthe.Class938;

public class Class48
extends Class1405 {
    private final Class166 field_0 = Class166.a((Object)this, "xray-blocks", "Xray Blocks", Class166.field_0, "Gold Ore", "Iron Ore", "Diamond Ore", "Emerald Ore", "Lapis Lazuli Ore", "Gold Block", "Iron Block", "Diamond Block", "Emerald Block");
    private final Class137 field_1 = Class137.a((Object)this, "Opacity", "#", "", 0.0, 60.0, 255.0, 1.0);
    private final Class133 field_2 = Class133.a((Object)this, "Cave Mode", false, "Only shows ores that are exposed to air.");
    private float field_3 = 1.0f;
    private double field_4 = 0.0;
    private final List<Integer> field_5 = new ArrayList<Integer>();
    private static int[] field_6;

    public Class48() {
        super("Xray", 65535, Class106.field_5, "Renders whitelisted blocks through walls.");
        this.a(this.field_1, this.field_2, this.field_0);
        this.field_1.a(new Class1200(this));
    }

    @Override
    public boolean n() {
        return true;
    }

    private void method_0() {
        if (!Class336.k().e() && this.field_1.a() != this.field_4) {
            int n = 4000;
            Class363 class363 = Class336.k();
            int n6 = (int)class363.z();
            int n10 = (int)class363.g();
            Class336.t().a(n6 - n, 0, n10 - n, n6 + n, 300, n10 + n);
            this.field_4 = this.field_1.a();
            return;
        }
    }

    @Override
    public void a(Class755 class755) {
        this.field_5.clear();
        Iterator<String> iterator = this.field_0.s().iterator();
        while (iterator.hasNext()) {
            String string = iterator.next();
            Class341 class341 = Class341.a(string.replace(" ", "_").toLowerCase());
            if (class341 == null || this.field_5.contains(Class341.a(class341))) continue;
            this.field_5.add(Class341.a(class341));
        }
        return;
    }

    @Override
    public void s() {
        if (!Class938.field_6.s().d()) {
            Class938.field_6.s().e();
        }
        Class336.G().f();
        this.field_3 = Class336.s().p();
        Class336.s().b(10.0f);
        this.method_0();
    }

    @Override
    public void J() {
        Class336.G().f();
        Class336.s().b(this.field_3);
    }

    public int S() {
        return this.field_1.a().intValue();
    }

    public boolean a(Class341 class341) {
        return this.field_5.contains(Class341.a(class341));
    }

    public void a(Class780 class780) {
        if (!this.N()) {
            return;
        }
        if (this.a(class780.getBlock())) {
            class780.a(this.field_2.u() == false);
        }
    }

    public void a(Class811 class811) {
        if (!this.N()) {
            return;
        }
        class811.a(true);
    }

    public void a(Class824 class824) {
        if (!this.N()) {
            return;
        }
        class824.a(true);
        if (this.a(class824.getBlock())) {
            class824.setShouldRender(true);
        }
    }

    public void a(Class817 class817) {
        class817.setOpacity(this.field_1.a().intValue());
    }

    public void a(Class799 class799) {
        if (this.a(class799.getBlock())) {
            class799.a(true);
            if (class799.getEnumWorldBlockLayer().equals(Class478.g())) {
                class799.setShouldRender(true);
            } else {
                class799.setShouldRender(false);
            }
        }
    }

    public void a(Class748 class748) {
        if (!this.N()) {
            return;
        }
        class748.a(true);
    }

    public void a(Class779 class779) {
        if (!this.N()) {
            return;
        }
        class779.a(true);
    }

    public void a(Class771 class771) {
        if (!this.N()) {
            return;
        }
        class771.getRenderBlocks().a(this.a(class771.getBlock()));
    }

    static void method_1(Class48 class48) {
        class48.method_0();
    }

    public static void b(int[] nArray) {
        field_6 = nArray;
    }

    public static int[] T() {
        return field_6;
    }

    static {
        if (Class48.T() == null) {
            Class48.b(new int[5]);
        }
    }
}

