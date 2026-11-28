/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import manthe.Class1219;
import manthe.Class133;
import manthe.Class137;
import manthe.Class1408;
import manthe.Class15;
import manthe.Class150;
import manthe.Class169;
import manthe.Class175;
import manthe.Class336;
import manthe.Class363;
import manthe.Class369;
import manthe.Class389;
import manthe.Class424;
import manthe.Class452;
import manthe.Class455;
import manthe.Class755;
import manthe.Class967;

public class Class1414
extends Class1408 {
    private final CopyOnWriteArrayList<Class1219> field_0 = new CopyOnWriteArrayList();
    private final Class967 field_1 = new Class967("All");
    private final Class967 field_2 = new Class967("One of each");
    private final Class967 field_3 = new Class967("First");
    private final Class150 field_4 = Class150.a((Object)this, "Mode", "All - Throws all debuffs on hotbar\nOne of each - Throws one of each debuff\nFirst - Throws only first debuff on hotbar", this.field_2, this.field_1, this.field_2, this.field_3);
    private final Class133[] field_5 = new Class133[]{Class133.a(this, "Harming", true), Class133.a(this, "Weakness", true), Class133.a(this, "Poison", true), Class133.a(this, "Slowness", true)};
    private final Class175 field_6 = Class175.a(this, "Delay", "#.#", "", 0.0, 70.0, 120.0, 200.0);
    private final Class133 field_7 = Class133.a(this, "Scroll", false);
    private final Class137 field_8 = Class137.a(this, "Scroll delay", "#", "ms", 0.0, 100.0, 200.0);
    private boolean field_9;

    public Class1414() {
        super("ThrowDebuff");
        this.a(this.field_4);
        Class133[] class133Array = this.field_5;
        int n = class133Array.length;
        int n6 = 0;
        while (true) {
            if (n6 >= n) {
                this.a(this.field_6);
                this.field_7.a(new Class169[]{this.field_8});
                this.a(this.field_7);
                this.a(this.field_8);
                return;
            }
            Class133 class133 = class133Array[n6];
            this.a(class133);
            ++n6;
        }
    }

    private void method_0(int n) {
        if (!this.field_7.u().booleanValue()) {
            Class336.k().aU().a(n);
            return;
        }
        int n6 = Class336.k().aU().i();
        while (true) {
            Class336.k().aU().a(n6);
            try {
                Thread.sleep(this.field_8.a().longValue());
            }
            catch (InterruptedException interruptedException) {
                // empty catch block
            }
            if (n > n6) {
                ++n6;
                continue;
            }
            if (n >= n6) {
                return;
            }
            --n6;
        }
    }

    private boolean method_1() {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (int i = 0; i < 9; ++i) {
            arrayList.add(i);
        }
        Object[] objectArray = Class336.k().aU().h();
        ArrayList<Class133> arrayList2 = new ArrayList<Class133>();
        block1: for (Integer n : arrayList) {
            Class455 class455;
            Class424 class424 = new Class424(objectArray[n]);
            if (class424.e() || (class455 = class424.k()).e() || !Class15.field_28.isInstance(class455.a())) continue;
            Class452 class452 = new Class452(class455.a());
            for (Class133 class133 : this.field_5) {
                if (this.field_4.v().equals(this.field_2) && arrayList2.contains(class133)) continue;
                String string = class452.a(class424).toLowerCase();
                String string2 = class133.H().toLowerCase();
                if (!class133.u().booleanValue() || !string.contains(string2)) continue;
                this.field_0.add(new Class1219(n, class424));
                arrayList2.add(class133);
                if (!this.field_4.v().equals(this.field_3)) continue block1;
                break block1;
            }
        }
        return !this.field_0.isEmpty();
    }

    @Override
    public void q() {
        Class363 class363 = Class336.k();
        Class369 class369 = class363.aU();
        int n = class369.i();
        Iterator<Class1219> iterator = this.field_0.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                this.method_0(n);
                this.field_9 = false;
                return;
            }
            Class1219 class1219 = iterator.next();
            try {
                this.method_0(class1219.a());
                int n6 = Class336.s().s().i();
                Class389.a(n6, true);
                Class389.a(n6);
                Thread.sleep(51L);
                Class389.a(n6, false);
                Thread.sleep((long)this.field_6.t());
            }
            catch (Exception exception) {
            }
        }
    }

    @Override
    public void a(Class755 class755) {
        if (!this.field_9 && this.N()) {
            this.d(false);
        }
    }

    @Override
    public void s() {
        if (this.method_1()) {
            this.field_9 = true;
            this.a(0L, false);
        } else {
            this.d(false);
        }
    }

    @Override
    public void J() {
        this.field_0.clear();
    }
}

