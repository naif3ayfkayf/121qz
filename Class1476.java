/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import manthe.Class106;
import manthe.Class133;
import manthe.Class135;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class150;
import manthe.Class169;
import manthe.Class175;
import manthe.Class255;
import manthe.Class28;
import manthe.Class281;
import manthe.Class336;
import manthe.Class356;
import manthe.Class363;
import manthe.Class389;
import manthe.Class390;
import manthe.Class404;
import manthe.Class413;
import manthe.Class422;
import manthe.Class424;
import manthe.Class441;
import manthe.Class452;
import manthe.Class455;
import manthe.Class762;
import manthe.Class769;
import manthe.Class842;
import manthe.Class870;
import manthe.Class938;
import manthe.Class967;

public class Class1476
extends Class1405 {
    private final int field_0 = 281;
    private final int field_1 = 282;
    private final int field_2 = 39;
    private final int field_3 = 40;
    private final int field_4 = 397;
    private final Class133 field_5 = Class133.a((Object)this, "Soup", false, "Uses soups to heal.");
    private final Class133 field_6 = Class133.a((Object)this, "Replace", false, "Refills empty slots with healing items.");
    private final Class133 field_7 = Class133.a((Object)this, "Inventory Only", false, "Only refills/crafts when your inventory is open.");
    private final Class133 field_8 = Class133.a((Object)this, "Potions", false, "Uses splash healing potions to heal.").d(true);
    private final Class133 field_9 = Class133.a((Object)this, "Regen", true, "Uses regeneration potions when available.");
    private final Class133 field_10 = Class133.a((Object)this, "Speed", false, "Uses speed potions when available.");
    private final Class133 field_11 = Class133.a((Object)this, "Resistance", false, "Uses resistance potions when available.");
    private final Class133 field_12 = Class133.a((Object)this, "Use Custom Items", false, "Uses other custom healing items.\nUses the same delay as soup/potion.");
    private final Class135 field_13 = Class135.a((Object)this, "autoheal-customitems", "Healing Items", Class135.field_0, new Class842("397:3"));
    private final Class967 field_14 = new Class967("Throw");
    private final Class967 field_15 = new Class967("Stack");
    private final Class967 field_16 = new Class967("None");
    private final Class150 field_17 = Class150.a((Object)this, "Bowl Mode", this.field_15, this.field_15, this.field_14, this.field_16);
    private final Class967 field_18 = new Class967("Silent");
    private final Class967 field_19 = new Class967("Legit");
    private final Class150 field_20 = Class150.a((Object)this, "Mode", this.field_18, this.field_18, this.field_19);
    private final Class175 field_21 = Class175.a((Object)this, "Swap Delay", "#", "ms", 0.0, 75.0, 125.0, 200.0, 5.0, "The delay between using the item and swapping back.");
    private final Class137 field_22 = Class137.a(this, "Delay", "#", "ms", 50.0, 500.0, 1000.0, 50.0, "The delay to wait before healing again.");
    private final Class137 field_23 = Class137.a((Object)this, "Health", "#", "HP", 1.0, 17.0, 20.0, 1.0);
    private final Class137 field_24 = Class137.a(this, "Slot", "#", "", 1.0, 6.0, 9.0, 1.0, "The slot to fill a potion for autopot.");
    private final Class28 field_25 = new Class28();
    private boolean field_26;
    private boolean field_27;
    private int field_28;
    private int field_29;
    private boolean field_30;
    private int field_31 = -1;
    private final Queue<Class870> field_32 = new ConcurrentLinkedQueue<Class870>();
    private boolean field_33;

    public Class1476() {
        super("AutoHeal", 0, 16711819, Class106.field_4, "Automatically heals for you when health is under threshold.");
        this.field_18.a(true);
        this.field_20.a(this.field_18, this.field_8, this.field_17);
        this.field_20.a(this.field_19, this.field_21);
        this.field_12.a(new Class169[]{this.field_13});
        this.field_5.a(new Class169[]{this.field_17});
        this.field_8.d(true);
        this.field_8.a(this.field_9, this.field_10, this.field_11, this.field_24);
        this.a(this.field_20, this.field_5, this.field_17, this.field_8, this.field_9, this.field_10, this.field_11, this.field_24, this.field_12, this.field_13, this.field_6, this.field_23, this.field_22, this.field_21);
    }

    @Override
    public void b(Class769 class769) {
        boolean bl;
        Object object;
        if (!class769.getPlayer().a(Class15.field_4) || Class938.field_6.t().c() || Class336.x().d()) {
            return;
        }
        boolean bl2 = false;
        if (this.field_20.v() == this.field_19) {
            if (this.field_33) {
                if (!Class336.x().e()) {
                    Class336.k().aX();
                }
                this.field_33 = false;
            } else {
                while (!this.field_32.isEmpty()) {
                    object = this.field_32.poll();
                    ((Class870)object).a();
                    bl2 = true;
                }
            }
        }
        if (this.field_26 || this.field_27) {
            return;
        }
        object = Class336.k();
        int n = this.field_23.a().intValue();
        boolean bl3 = bl = ((Class390)object).aD() / Math.max(((Class390)object).at(), 1.0f) <= (float)n / 20.0f && this.field_25.a(this.field_22.a().intValue());
        if (bl) {
            for (int i = 36; i < 45; ++i) {
                Class424 class424;
                if (!((Class356)object).aY().a(i).h() || !this.method_0(class424 = ((Class356)object).aY().a(i).f())) continue;
                if (this.field_20.v() == this.field_19) {
                    this.field_26 = true;
                    this.field_28 = i - 36;
                    this.field_29 = ((Class356)object).aU().i();
                    this.a(bl2 ? 51L : 0L, false);
                } else {
                    this.field_28 = -1;
                    this.field_29 = -1;
                    ((Class363)object).bp().a(Class413.a(i - 36));
                    Class336.K().a((Class356)object, ((Class404)object).i(), ((Class356)object).aY().a(i).f());
                    ((Class363)object).bp().a(Class413.a(((Class356)object).aU().i()));
                }
                this.field_25.d();
                return;
            }
        }
        this.field_28 = -1;
    }

    @Override
    public void q() {
        if (!this.field_26) {
            return;
        }
        try {
            boolean bl;
            int n = Class336.s().s().i();
            Class336.k().aU().a(this.field_28);
            boolean bl2 = bl = Class336.k().bd() && Class255.a(n);
            if (bl) {
                Class389.a(n, false);
                Class389.a(n);
                Thread.sleep(51L);
            }
            Class389.a(n, true);
            Class389.a(n);
            Thread.sleep(51L);
            Class389.a(n, false);
            long l = Math.max((long)this.field_21.t() + (long)(bl ? -35 : 0), 0L);
            Thread.sleep(l);
            Class336.k().aU().a(this.field_29);
            if (Class255.a(n)) {
                Class389.a(n, true);
                Class389.a(n);
            }
        }
        catch (Exception exception) {
            this.field_26 = false;
            this.field_28 = -1;
            this.field_29 = -1;
        }
        this.field_28 = -1;
        this.field_29 = -1;
        this.field_26 = false;
    }

    @Override
    public void a(Class769 class769) {
        if (class769.getPlayer().a(Class15.field_4) && !Class938.field_6.t().c()) {
            this.method_5();
            return;
        }
    }

    @Override
    public void a(Class762 class762) {
        Class363 class363 = Class336.k();
        if (!this.field_8.x().booleanValue()) {
            return;
        }
        if (class762.c()) {
            int n = this.field_23.a().intValue();
            boolean bl = (class363.aD() <= (float)n && (this.field_9.u() == false || !class363.a(Class441.f())) || this.field_10.u() != false && !class363.a(Class441.q()) || this.field_11.u() != false && !class363.a(Class441.l())) && class363.v() && class363.J();
            int n6 = this.method_1();
            if (n6 != -1 && bl && this.field_25.a(this.field_22.a().intValue())) {
                if (this.field_31 == -1) {
                    this.field_30 = true;
                    this.field_31 = n6;
                    Class762.setRotationPitch(88.99f);
                }
            } else {
                this.field_30 = false;
            }
        } else if (this.field_30 && this.field_31 != -1 && this.field_25.a(this.field_22.a().intValue())) {
            Class424 class424 = class363.aY().a(36 + this.field_31).f();
            if (class424.d()) {
                int n = class363.aU().i();
                class363.aU().a(this.field_31);
                class363.bp().a(Class413.a(this.field_31));
                Class336.K().a(class363, class363.i(), class424);
                class363.aU().a(n);
                class363.bp().a(Class413.a(n));
            }
            this.field_25.d();
            this.field_30 = false;
            this.field_31 = -1;
        }
    }

    private boolean method_0(Class424 class424) {
        if (class424.e() || class424.k().e()) {
            return false;
        }
        Class455 class455 = class424.k();
        if (this.field_5.u().booleanValue() && class455.h() == this.field_1) {
            return true;
        }
        return this.field_12.u() != false && this.field_13.a(class424);
    }

    private int method_1() {
        Class363 class363 = Class336.k();
        int n = -1;
        for (int i = 0; i < 45; ++i) {
            Class424 class424;
            if (!class363.aY().a(i).h() || !this.method_4(class424 = class363.aY().a(i).f())) continue;
            if (i < 8) {
                n = i;
                break;
            }
            if (!this.field_6.u().booleanValue()) break;
            this.method_3(i, 36 + this.field_24.a().intValue() - 1);
            n = this.field_24.a().intValue() - 1;
            break;
        }
        return n;
    }

    private void method_2(int n, int n6, int n10, int n11) {
        this.field_32.add(new Class870(n, n6, n10, n11));
    }

    private void method_3(int n, int n6) {
        n6 -= 36;
        if (this.field_20.v() == this.field_19) {
            this.method_2(Class336.k().aY().g(), n, n6, 2);
        } else {
            Class336.K().a(Class336.k().aY().g(), n, n6, 2, Class336.k());
        }
    }

    private boolean method_4(Class424 class424) {
        if (class424.e()) {
            return false;
        }
        if (class424.k().a(Class15.field_28) && Class452.d(class424)) {
            Class363 class363 = Class336.k();
            Class452 class452 = new Class452(class424.k().a());
            if (class452.c(class424) != null) {
                for (Object e10 : class452.c(class424)) {
                    boolean bl;
                    Class422 class422 = new Class422(e10);
                    boolean bl2 = bl = (double)class363.aD() <= this.field_23.a();
                    if (class422.g() == Class441.m().g() && bl) {
                        return true;
                    }
                    if (class422.g() == Class441.q().g() && this.field_10.u().booleanValue() && !class363.a(Class441.q())) {
                        return true;
                    }
                    if (class422.g() != Class441.f().g() || !this.field_9.u().booleanValue() || !bl || class363.a(Class441.f())) continue;
                    return true;
                }
            }
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void method_5() {
        Class281 class281;
        int n;
        if (this.field_7.u().booleanValue() && !Class336.x().a(Class15.field_131)) {
            return;
        }
        if (this.field_26) {
            return;
        }
        Class363 class363 = Class336.k();
        if (!this.field_27 && this.field_5.x().booleanValue() && this.field_17.v() != this.field_16) {
            for (n = 9; n < 45; ++n) {
                boolean bl;
                Class424 class424;
                boolean bl2;
                boolean bl3 = bl2 = n >= 36;
                if (!class363.aY().a(n).h() || !(class281 = (class424 = class363.aY().a(n).f()).k()).d() || ((Class455)class281).h() != 281) continue;
                if (this.field_17.v() == this.field_14) {
                    Class336.K().a(0, n, 1, 4, Class336.k());
                    return;
                }
                if (this.field_17.v() != this.field_15 || n == 17) continue;
                boolean bl4 = bl = !class363.aY().a(17).h();
                if (bl || class363.aY().a(17).f().k().h() != 281) {
                    if (bl2) {
                        this.method_3(17, n);
                        return;
                    }
                    Class336.K().a(0, n, 0, 0, Class336.k());
                    Class336.K().a(0, 17, 0, 0, Class336.k());
                    Class336.K().a(0, n, 0, 0, Class336.k());
                    return;
                }
                if (class363.aY().a(17).f().k().h() != 281) return;
                if (bl2) {
                    Class336.K().a(0, n, 0, 1, Class336.k());
                    return;
                }
                Class336.K().a(0, n, 0, 0, Class336.k());
                Class336.K().a(0, 17, 0, 0, Class336.k());
                return;
            }
        }
        if (this.field_6.u() == false) return;
        n = 9;
        while (true) {
            Class424 class424;
            if (n >= 36) {
                if (!this.field_27) return;
                this.field_27 = false;
                this.field_33 = true;
                return;
            }
            if (class363.aY().a(n).h() && this.method_0(class424 = class363.aY().a(n).f())) {
                for (int i = 36; i < 45; ++i) {
                    class281 = class363.aY().a(i).f();
                    if (!((Class424)class281).e() && !((Class424)class281).k().e()) continue;
                    if (!this.field_27) {
                        int n6 = Class336.s().t().i();
                        Class389.a(n6, true);
                        Class389.a(n6);
                        Class389.a(n6, false);
                        this.field_27 = true;
                        return;
                    }
                    this.field_33 = false;
                    this.method_3(n, i);
                    return;
                }
            }
            ++n;
        }
    }
}

