/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import manthe.Class137;
import manthe.Class1408;
import manthe.Class15;
import manthe.Class150;
import manthe.Class28;
import manthe.Class336;
import manthe.Class363;
import manthe.Class389;
import manthe.Class417;
import manthe.Class426;
import manthe.Class434;
import manthe.Class439;
import manthe.Class455;
import manthe.Class769;
import manthe.Class967;

public class Class1411
extends Class1408 {
    private final HashMap<Class967, Class417> field_0 = new HashMap();
    private final Class150 field_1;
    private final Class150 field_2;
    private final Class137 field_3 = Class137.a(this, "Delay", "#", "", 0.0, 100.0, 200.0);
    private final Class28 field_4 = new Class28();
    private final Map<Integer, Integer> field_5 = new HashMap<Integer, Integer>();
    private boolean field_6;
    private boolean field_7;
    private boolean field_8;
    private Class417 field_9;
    private int field_10;
    private int field_11;

    public Class1411() {
        super("ArmorSwitch", "Switches between armor sets");
        Class967 class967 = new Class967("Diamond");
        Class967 class9672 = new Class967("Gold");
        Class967 class9673 = new Class967("Iron");
        Class967 class9674 = new Class967("Leather");
        Class967 class9675 = new Class967("Chain");
        this.field_0.put(class967, Class417.i());
        this.field_0.put(class9672, Class417.f());
        this.field_0.put(class9673, Class417.j());
        this.field_0.put(class9674, Class417.g());
        this.field_0.put(class9675, Class417.h());
        this.field_1 = Class150.a((Object)this, "Set 1", class967, this.field_0.keySet().toArray(new Class967[this.field_0.size()]));
        this.field_2 = Class150.a((Object)this, "Set 2", class9672, this.field_0.keySet().toArray(new Class967[this.field_0.size()]));
        this.a(this.field_1, this.field_2, this.field_3);
    }

    @Override
    public void b(Class769 class769) {
        Class363 class363 = Class336.k();
        if (class363.d() && class363.a8().g()) {
            this.d(false);
            return;
        }
        if (this.field_6) {
            this.d(false);
            return;
        }
        if (!Class336.x().a(Class15.field_131)) {
            int n = Class336.s().t().i();
            Class389.a(n, true);
            Class389.a(n);
            Class389.a(n, false);
            this.field_7 = true;
            return;
        }
        if (this.field_8 && this.field_4.a(this.field_3.a().longValue())) {
            this.field_4.d();
            int n = this.field_5.get(this.field_10);
            this.method_0(this.field_10, n);
            if (this.field_10 > 8) {
                this.field_6 = true;
            }
            return;
        }
        boolean bl = this.method_1();
        if (this.field_7 && bl && !this.field_8) {
            boolean bl2 = this.field_9.equals(this.field_0.get(this.field_1.v()));
            if (this.method_2(bl2 ? this.field_0.get(this.field_2.v()) : this.field_0.get(this.field_1.v()))) {
                this.field_8 = true;
            } else {
                this.d(false);
            }
        }
        if (!bl) {
            this.d(false);
        }
    }

    private void method_0(int n, int n6) {
        int n10 = n6;
        if (this.field_11 == 1) {
            n10 = n;
        }
        Class336.K().a(Class336.k().aY().g(), n10, 1, 0, Class336.k());
        ++this.field_11;
        if (this.field_11 >= 3) {
            this.field_11 = 0;
            ++this.field_10;
        }
    }

    private boolean method_1() {
        Class363 class363 = Class336.k();
        Class426 class426 = class363.aY();
        List<Class434> list = class426.f();
        int n = 5;
        while (n < 9) {
            Class434 class434 = list.get(n);
            if (class434.h() && class434.f().k().a(Class15.field_104)) {
                Class439 class439 = new Class439(class434.f().k());
                this.field_9 = class439.l();
                return true;
            }
            ++n;
        }
        return false;
    }

    private boolean method_2(Class417 class417) {
        int n = 0;
        int n6 = 0;
        int n10 = 0;
        int n11 = 0;
        Class363 class363 = Class336.k();
        Class426 class426 = class363.aY();
        List<Class434> list = class426.f();
        block6: for (int i = 9; i < 45; ++i) {
            Class439 class439;
            Class455 class455;
            Class434 class434 = list.get(i);
            if (!class434.h() || !(class455 = class434.f().k()).a(Class15.field_104) || !(class439 = new Class439(class455)).l().equals(class417)) continue;
            switch (class439.k()) {
                case 0: {
                    n = i;
                    continue block6;
                }
                case 1: {
                    n6 = i;
                    continue block6;
                }
                case 2: {
                    n10 = i;
                    continue block6;
                }
                case 3: {
                    n11 = i;
                    continue block6;
                }
            }
        }
        this.field_5.put(5, n);
        this.field_5.put(6, n6);
        this.field_5.put(7, n10);
        this.field_5.put(8, n11);
        return n != 0 && n6 != 0 && n10 != 0 && n11 != 0;
    }

    @Override
    public void s() {
        Class363 class363 = Class336.k();
        if (class363.d() && class363.a8().g()) {
            this.d(false);
            return;
        }
        this.field_10 = 5;
        this.field_11 = 0;
        this.field_8 = false;
        this.field_6 = false;
        this.field_7 = false;
    }

    @Override
    public void J() {
        if (Class336.x().a(Class15.field_131)) {
            Class336.k().aX();
        }
    }
}

