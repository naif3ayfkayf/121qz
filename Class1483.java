/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.List;
import manthe.Class105;
import manthe.Class106;
import manthe.Class1187;
import manthe.Class133;
import manthe.Class137;
import manthe.Class1395;
import manthe.Class1405;
import manthe.Class150;
import manthe.Class214;
import manthe.Class404;
import manthe.Class433;
import manthe.Class490;
import manthe.Class507;
import manthe.Class924;
import manthe.Class938;
import manthe.Class967;

public class Class1483
extends Class1405 {
    private final Class137 field_0 = Class137.a((Object)this, "Expand amount", "#.##", "", 0.0, 0.35, 1.0, 0.01);
    public final Class133 field_1 = Class133.a((Object)this, "Sort Targets", false, "Allows you to sort the hitboxes over your crosshair.\n\u00a7cMay not bypass anti-cheats!");
    private final Class137 field_2 = Class137.a((Object)this, "Minimum Size", "#", "ppl", 2.0, 2.0, 10.0, 1.0);
    public final Class133 field_3 = Class133.a((Object)this, "Weigh Health", false, "Will weigh Health into your target mode.\nIf two players have the same weights, the lowest health will be prioritized.");
    private final Class967 field_4 = new Class967("Distance");
    public final Class967 field_5 = new Class967("Yaw");
    public final Class967 field_6 = new Class967("Armor");
    public final Class967 field_7 = new Class967("Threat");
    public final Class967 field_8 = new Class967("Health");
    public Class150 field_9 = Class150.a((Object)this, "Target Mode", "How targets should be filtered.\nArmor/Threat will default to Distance for non player targets.", this.field_4, this.field_4, this.field_5, this.field_6, this.field_7, this.field_8);
    private static String[] field_10;

    public Class1483() {
        super("HitBoxes", -16711707, Class106.field_4, "Expands entities hitboxes");
        this.a(this.field_0);
        this.field_1.a(this.field_9, this.field_3, this.field_2);
        this.a(this.field_1, this.field_9, this.field_3, this.field_2);
    }

    public float S() {
        if (!this.N()) {
            return 0.0f;
        }
        return this.field_0.a().floatValue();
    }

    public List a(List list, Class490 class490, Class490 class4902) {
        if ((double)list.size() < this.field_2.a()) {
            return list;
        }
        ArrayList<Class404> arrayList = new ArrayList<Class404>();
        for (int i = 0; i < list.size(); ++i) {
            Class404 class404 = new Class404(list.get(i));
            if (!class404.V() || !Class938.field_6.t().a(class404, false)) continue;
            float f10 = class404.r() + this.S();
            Class433 class433 = class404.s().d(f10, f10, f10);
            Class507 class507 = class433.a(class490, class4902);
            if (class433.a(class490)) {
                arrayList.add(class404);
                continue;
            }
            if (!class507.d()) continue;
            arrayList.add(class404);
        }
        if ((double)arrayList.size() < this.field_2.a()) {
            return list;
        }
        if (this.field_9.v() == this.field_5) {
            arrayList.sort(new Class924(this, null));
        } else if (this.field_9.v() == this.field_4) {
            arrayList.sort(new Class105(this, null));
        } else if (this.field_9.v() == this.field_7) {
            arrayList.sort(new Class1395(this, null));
        } else if (this.field_9.v() == this.field_6) {
            arrayList.sort(new Class214(this, null));
        } else if (this.field_9.v() == this.field_8) {
            arrayList.sort(new Class1187(this, null));
        }
        ArrayList<Object> arrayList2 = new ArrayList<Object>();
        arrayList2.add(((Class404)arrayList.get(0)).a());
        return arrayList2;
    }

    public static void b(String[] stringArray) {
        field_10 = stringArray;
    }

    public static String[] T() {
        return field_10;
    }

    static {
        if (Class1483.T() != null) {
            Class1483.b(new String[4]);
        }
    }
}

