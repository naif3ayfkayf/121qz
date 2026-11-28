/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import manthe.Class133;
import manthe.Class135;
import manthe.Class1408;
import manthe.Class15;
import manthe.Class150;
import manthe.Class169;
import manthe.Class175;
import manthe.Class296;
import manthe.Class336;
import manthe.Class389;
import manthe.Class424;
import manthe.Class434;
import manthe.Class455;
import manthe.Class769;
import manthe.Class870;
import manthe.Class878;
import manthe.Class967;

public class Class1432
extends Class1408 {
    private final Class967 field_0 = new Class967("Both");
    private final Class967 field_1 = new Class967("Pots");
    private final Class967 field_2 = new Class967("Soup");
    private final Class150 field_3 = Class150.a((Object)this, "Type", this.field_0, this.field_0, this.field_1, this.field_2);
    private final Class135 field_4 = Class135.a((Object)this, "refill-alloweditems", "Non Junk Items", Class135.field_0, Collections.emptyList());
    private final Class133 field_5 = Class133.a(this, "Vertical", false);
    private final Class133 field_6 = Class133.a(this, "Scatter", false);
    private final Class133 field_7 = Class133.a((Object)this, "Hotbar clear", false, "Clears junk from your hotbar to refill.\nWhitelisted items will not be considered junk\nOnly one stack of each non-junk item is kept");
    private final Class175 field_8 = Class175.a(this, "Delay", "#", "ms", 0.0, 75.0, 125.0, 200.0, 5.0);
    private final Queue<Class870> field_9 = new ConcurrentLinkedQueue<Class870>();
    private final Random field_10 = new Random();
    private Class296 field_11;
    private boolean field_12;

    public Class1432() {
        super("Refill", "Refills your hotbar with healing items.");
        this.field_7.a(new Class169[]{this.field_4});
        this.a(this.field_5, this.field_6, this.field_7, this.field_4, this.field_8, this.field_3);
    }

    @Override
    public void s() {
        if (this.method_2().size() == 0) {
            this.d(false);
            return;
        }
        if (!this.method_1()) {
            this.d(false);
            return;
        }
        int n = Class336.s().t().i();
        Class389.a(n, true);
        Class389.a(n);
        Class389.a(n, false);
        this.a(0L, false);
    }

    private void method_0(int n, int n6, int n10, int n11) {
        this.field_9.add(new Class870(n, n6, n10, n11));
    }

    @Override
    public void q() {
        try {
            block17: {
                int n = 0;
                do {
                    Thread.sleep(10L);
                    if (++n > 5) break block17;
                } while (!Class336.x().a(Class15.field_29));
                this.field_11 = new Class296(Class336.x().a());
            }
            if (!Class336.x().a(Class15.field_29)) {
                this.field_12 = true;
                return;
            }
            ArrayList<Integer> arrayList = new ArrayList<Integer>();
            ArrayList arrayList2 = new ArrayList();
            int n = 0;
            List<Integer> list = this.method_2();
            int n6 = 9;
            while (n6 < 36) {
                Class455 class455;
                Class434 class434 = this.field_11.l().f().get(n6);
                Object object = class434.f();
                if (!((Class424)object).e() && !(class455 = ((Class424)object).k()).e() && Class878.a((Class424)object, this.field_3.v().equals(this.field_2) || this.field_3.v().equals(this.field_0))) {
                    arrayList.add(n6);
                }
                if (this.field_5.u().booleanValue()) {
                    n6 += 9;
                    if (++n != 3) continue;
                    n6 -= 26;
                    n = 0;
                    continue;
                }
                ++n6;
            }
            if (arrayList.isEmpty()) {
                this.field_12 = true;
                return;
            }
            if (this.field_6.u().booleanValue()) {
                Collections.shuffle(arrayList);
            }
            for (n6 = 0; n6 < list.size() && n6 < arrayList.size(); ++n6) {
                arrayList2.add(arrayList.get(n6));
            }
            n6 = 0;
            for (Object object : arrayList2) {
                if (this.field_11.e() || !Class336.x().equals(this.field_11)) {
                    this.field_12 = true;
                    return;
                }
                boolean bl = false;
                int n10 = 0;
                if (this.field_7.u().booleanValue()) {
                    Class455 class455;
                    n10 = list.get(n6);
                    Class424 class424 = Class336.k().aU().b(n10);
                    if (class424.d() && (class455 = class424.k()).d()) {
                        bl = true;
                    }
                }
                if (bl) {
                    this.method_0(this.field_11.l().g(), (Integer)object, 0, 0);
                    Thread.sleep((long)this.field_8.t());
                    this.method_0(this.field_11.l().g(), 36 + n10, 0, 0);
                    Thread.sleep((long)this.field_8.t());
                    this.method_0(this.field_11.l().g(), (Integer)object, 0, 0);
                    Thread.sleep((long)this.field_8.t());
                } else {
                    Thread.sleep((long)this.field_8.t() + (long)this.field_10.nextInt(10));
                    this.method_0(this.field_11.l().g(), (Integer)object, 0, 1);
                }
                ++n6;
            }
            while (!this.field_9.isEmpty()) {
                Thread.sleep(5L);
            }
            this.field_12 = true;
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    @Override
    public void b(Class769 class769) {
        if (this.field_12) {
            if (!Class336.x().e()) {
                Class336.k().aX();
            }
            this.field_12 = false;
            this.d(false);
        } else {
            while (!this.field_9.isEmpty()) {
                Class870 class870 = this.field_9.poll();
                class870.a();
            }
        }
    }

    private boolean method_1() {
        boolean bl = false;
        int n = 9;
        while (n < 36) {
            Class455 class455;
            Class424 class424 = Class336.k().aU().b(n);
            if (!class424.e() && !(class455 = class424.k()).e() && Class878.a(class424, this.field_3.v().equals(this.field_2) || this.field_3.v().equals(this.field_0))) {
                bl = true;
            }
            ++n;
        }
        return bl;
    }

    private List<Integer> method_2() {
        ArrayList<Class424> arrayList = new ArrayList<Class424>();
        ArrayList<Integer> arrayList2 = new ArrayList<Integer>();
        Object[] objectArray = Class336.k().aU().h();
        int n = 0;
        while (n < 9) {
            Class424 class424 = new Class424(objectArray[n]);
            if (class424.e()) {
                arrayList2.add(n);
            } else if (this.field_7.u().booleanValue()) {
                if (this.method_4(class424.k(), class424, arrayList)) {
                    arrayList2.add(n);
                }
            } else if (class424.toString().contains("tile.air")) {
                arrayList2.add(n);
            }
            ++n;
        }
        return arrayList2;
    }

    private boolean method_3(Class424 class424, List<Class424> list) {
        Class424 class4242;
        Iterator<Class424> iterator = list.iterator();
        do {
            if (iterator.hasNext()) continue;
            return false;
        } while (class424.equals(class4242 = iterator.next()) || !class424.k().a().getClass().isInstance(class4242.k().a()));
        return true;
    }

    private boolean method_4(Class455 class455, Class424 class424, List<Class424> list) {
        if (Class878.a(class424, this.field_3.v().equals(this.field_2) || this.field_3.v().equals(this.field_0))) {
            return false;
        }
        if (!this.field_4.a(class424)) {
            return true;
        }
        if (!this.method_3(class424, list)) {
            list.add(class424);
            return false;
        }
        return true;
    }
}

