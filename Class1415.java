/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.CopyOnWriteArrayList;
import manthe.Class1219;
import manthe.Class133;
import manthe.Class137;
import manthe.Class1408;
import manthe.Class1455;
import manthe.Class15;
import manthe.Class150;
import manthe.Class169;
import manthe.Class175;
import manthe.Class336;
import manthe.Class369;
import manthe.Class389;
import manthe.Class424;
import manthe.Class452;
import manthe.Class455;
import manthe.Class755;
import manthe.Class878;
import manthe.Class967;

public class Class1415
extends Class1408 {
    private final Class967 field_0 = new Class967("Both");
    private final Class967 field_1 = new Class967("Pots");
    private final Class967 field_2 = new Class967("Soup");
    private final Class150 field_3 = Class150.a((Object)this, "Type", this.field_0, this.field_0, this.field_1, this.field_2);
    private final Class967 field_4 = new Class967("Dynamic");
    private final Class967 field_5 = new Class967("Single");
    private final Class150 field_6 = Class150.a((Object)this, "Mode", "Dynamic - uses only as many items as needed to heal as much as possible without over-healing\nSingle - Always uses one item, regardless of health", this.field_4, this.field_4, this.field_5);
    private final Class137 field_7 = Class137.a(this, "Scroll delay", "#", "ms", 0.0, 100.0, 200.0);
    private final Class175 field_8 = Class175.a(this, "Delay", "#", "ms", 0.0, 80.0, 115.0, 200.0, 1.0);
    private final Class133 field_9 = Class133.a(this, "Scroll", false);
    private final Class133 field_10 = Class133.a(this, "Random", false);
    private final Class133 field_11 = Class133.a((Object)this, "Throw bowls", true, "Throws soup bowls after consuming");
    private final CopyOnWriteArrayList<Class1219> field_12 = new CopyOnWriteArrayList();
    private int field_13;
    private boolean field_14;

    public Class1415() {
        super("Throwpot", "Throws or consumes healing items upon pressing keybind");
        this.field_9.a(new Class169[]{this.field_7});
        this.a(this.field_3, this.field_6, this.field_8, this.field_9, this.field_7, this.field_10, this.field_11);
    }

    @Override
    public void s() {
        if (this.field_14) {
            this.d(false);
            return;
        }
        Class369 class369 = Class336.k().aU();
        this.field_13 = class369.i();
        if (this.method_1()) {
            this.field_14 = true;
            this.a(0L, false);
        } else {
            this.d(false);
        }
    }

    @Override
    public void J() {
        this.field_12.clear();
    }

    private void method_0(int n) {
        if (!this.field_9.u().booleanValue()) {
            Class336.k().aU().a(n);
            return;
        }
        int n6 = Class336.k().aU().i();
        while (true) {
            Class336.k().aU().a(n6);
            try {
                Thread.sleep(this.field_7.a().longValue());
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

    @Override
    public void q() {
        if (!this.field_14) {
            return;
        }
        try {
            int n = Class336.s().s().i();
            int n6 = Class336.s().y().i();
            this.field_12.sort(new Class1455(this.field_13));
            for (Class1219 class1219 : this.field_12) {
                this.method_0(class1219.a());
                Class389.a(n, true);
                Class389.a(n);
                Thread.sleep(51L);
                Class389.a(n, false);
                if (this.field_11.u().booleanValue() && class1219.c().k().a(Class15.field_102)) {
                    Class389.a(n6, true);
                    Class389.a(n6);
                    Thread.sleep(51L);
                    Class389.a(n6, false);
                }
                Thread.sleep((long)this.field_8.t());
            }
            this.method_0(this.field_13);
        }
        catch (Exception exception) {
            this.field_14 = false;
            exception.printStackTrace();
        }
        this.field_14 = false;
    }

    @Override
    public void a(Class755 class755) {
        if (!this.field_14 && this.N()) {
            this.d(false);
        }
    }

    private boolean method_1() {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (int i = 0; i < 9; ++i) {
            arrayList.add(i);
        }
        if (this.field_10.u().booleanValue()) {
            Collections.shuffle(arrayList);
        }
        Object[] objectArray = Class336.k().aU().h();
        int n = 0;
        for (Integer n6 : arrayList) {
            boolean bl;
            Class455 class455;
            Class424 class424 = new Class424(objectArray[n6]);
            if (class424.e() || (class455 = class424.k()).e()) continue;
            boolean bl2 = this.field_3.v().equals(this.field_2) || this.field_3.v().equals(this.field_0);
            boolean bl3 = bl = this.field_3.v().equals(this.field_1) || this.field_3.v().equals(this.field_0);
            if (Class15.field_102.isInstance(class455.a()) && bl2) {
                if (this.field_6.v().equals(this.field_5)) {
                    this.field_12.add(new Class1219(n6, class424));
                    break;
                }
                int n10 = 8;
                if ((double)(n + n10) + Math.floor(Class336.k().aD()) > (double)Class336.k().at()) continue;
                n += n10;
                this.field_12.add(new Class1219(n6, class424));
            }
            if (!Class15.field_28.isInstance(class455.a()) || !bl) continue;
            if (this.field_6.v().equals(this.field_5)) {
                this.field_12.add(new Class1219(n6, class424));
                break;
            }
            Class452 class452 = new Class452(class455.a());
            if (!Class878.a(class424)) continue;
            int n11 = 0;
            n11 = class452.c(class424).get(0).toString().contains(" x ") ? (n11 += 4 * Integer.parseInt(class452.c(class424).get(0).toString().split(" x ")[1].split(",")[0])) : (n11 += 4);
            if ((double)(n + n11) + Math.floor(Class336.k().aD()) > (double)Class336.k().at()) continue;
            n += n11;
            this.field_12.add(new Class1219(n6, class424));
        }
        return !this.field_12.isEmpty();
    }
}

