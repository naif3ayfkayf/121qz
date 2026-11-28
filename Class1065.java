/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1025;
import manthe.Class1030;
import manthe.Class1066;
import manthe.Class1067;
import manthe.Class1072;
import manthe.Class1075;
import manthe.Class1094;
import manthe.Class1116;
import manthe.Class1122;
import manthe.Class130;
import manthe.Class1484;
import manthe.Class28;
import manthe.Class842;
import manthe.Class865;
import manthe.Class866;
import manthe.Class938;
import manthe.Class945;
import manthe.Class969;
import manthe.Class98;

public class Class1065
extends Class1025 {
    private final Class1072 field_0;
    private final Class28 field_1 = new Class28();
    private final Class1030 field_2;

    public Class1065() {
        super("InvCleaner", false);
        this.aj().a(new Class130(0.0, 0.0, 5000, 1, new Class969(0, 0, 0, 0)));
        this.c(100.0);
        this.b(20.0);
        Class1484 class1484 = Class938.field_6.H().b(Class1484.class);
        Class1066 class1066 = new Class1066(false);
        class1066.a(new Class130(0.0, 3.0, 5000, 1, new Class969(0, 2, 2, 2)));
        class1066.c(this.q());
        this.d(class1066);
        double d3 = class1066.q() - 0.0;
        class1066.b(new Class1094(Class938.field_6.H().b(Class1484.class))).c(d3);
        Class1122 class1122 = new Class1122(64);
        class1122.c(d3);
        class1122.b(12.0);
        class1122.a("<item name>");
        class1066.b(class1122);
        Class1116 class1116 = new Class1116(10.0, 1.0, "", " stacks", "Allowed Stacks");
        class1116.f(1.0);
        class1116.c(d3);
        class1116.b(8.0);
        class1066.b(class1116);
        Class1066 class10662 = new Class1066(false);
        class10662.j(false);
        class10662.b(c);
        class10662.a(new Class130(2.0, 0.0, 1, 2, new Class969(0, 0, 0, 0)));
        class10662.c(d3);
        class1066.b(class10662);
        Class1067 class1067 = new Class1067("Whitelist", true);
        class1067.c(class10662.q() / 2.0);
        class1067.b(12.0);
        class1067.z().j(false);
        class1067.b("Allow the item to be in your inventory.\nIt will only drop if it exceeds the allowed stack limits.");
        class1067.a(new Class866(this, class1122, class1484, class1116));
        class10662.b(class1067);
        Class1067 class10672 = new Class1067("Blacklist", true);
        class10672.c(class10662.q() / 2.0 - 2.0);
        class10672.b(12.0);
        class10672.z().j(false);
        class10672.b("Always remove this item from your inventory,\nregardless of item stacks");
        class10672.a(new Class98(this, class1122, class1484));
        class10662.b(class10672);
        this.field_2 = new Class1030(false);
        this.field_2.b(80.0);
        this.field_2.c(d3 - 0.0);
        this.d(this.field_2);
        this.field_0 = new Class1072("", Class865.field_1, 0.8);
        this.field_0.c(d3);
        this.field_0.b(15.0);
        this.field_0.a(false);
        this.d(this.field_0);
    }

    @Override
    public void c() {
        super.c();
        if (this.field_0.e() && this.field_1.a(2000L)) {
            this.field_0.a("");
            this.field_1.d();
        }
        this.field_0.a(!this.field_0.E().isEmpty());
    }

    public void a(Class842 class842) {
        double d3 = this.q() - 0.0;
        Class1066 class1066 = new Class1066(false);
        class1066.c(130.0);
        class1066.a(new Class130(1.0, 1.0, 2, 2, new Class969(0, 0, 0, 0)));
        this.field_2.d(class1066);
    }

    public void b(Class842 class842) {
        Class945 class945 = null;
        Iterator<Class945> iterator = this.field_2.A().v().iterator();
        block0: while (true) {
            Class1075 class1075;
            Class945 class9452;
            Class945 class9453;
            if (iterator.hasNext()) {
                class9453 = iterator.next();
                if (!(class9453 instanceof Class1066)) continue;
            } else {
                if (class945 != null) {
                    this.field_2.A().a(class945);
                }
                return;
            }
            Class1066 class1066 = (Class1066)class9453;
            Iterator<Class945> iterator2 = class1066.v().iterator();
            do {
                if (!iterator2.hasNext()) continue block0;
            } while (!((class9452 = iterator2.next()) instanceof Class1075) || !(class1075 = (Class1075)class9452).H().equals(class842) && !class1075.H().d().equalsIgnoreCase(class842.d()));
            class945 = class9453;
        }
    }

    static Class28 method_0(Class1065 class1065) {
        return class1065.field_1;
    }

    static Class1072 method_1(Class1065 class1065) {
        return class1065.field_0;
    }
}

