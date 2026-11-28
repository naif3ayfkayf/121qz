/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class133;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class169;
import manthe.Class255;
import manthe.Class28;
import manthe.Class336;
import manthe.Class412;
import manthe.Class424;
import manthe.Class426;
import manthe.Class455;
import manthe.Class470;
import manthe.Class476;
import manthe.Class507;

public class Class1472
extends Class1405 {
    private final Class133 field_0 = Class133.a((Object)this, "Swap Weapon", false, "Swaps to the strongest weapon on your hotbar.");
    private final Class137 field_1 = Class137.a(this, "Wait Delay", "#", "ms", 0.0, 0.0, 500.0, 50.0, "How long to wait before swapping to tool.");
    private final Class133 field_2 = Class133.a((Object)this, "Swap Back", false, "Swaps back to your original item\nwhen not hovering over blocks.");
    private final Class137 field_3 = Class137.a(this, "Swap Delay", "#", "ms", 50.0, 350.0, 1000.0, 50.0, "How long to wait before swapping back.");
    private final Class133 field_4 = Class133.a((Object)this, "Tool Hover Check", false, "Only swaps if you were hovering over the block.\nHelps prevent accidentally swapping during combat.");
    private final Class137 field_5 = Class137.a(this, "Hover Delay", "#", "ms", 50.0, 550.0, 1500.0, 50.0, "Automatically AutoTools if looking at\na block for the set delay amount.");
    private int field_6 = -1;
    private boolean field_7;
    private boolean field_8;
    private final Class28 field_9 = new Class28();
    private final Class28 field_10 = new Class28();
    private final Class28 field_11 = new Class28();

    public Class1472() {
        super("AutoTool", 6485058, Class106.field_5, "Automatically swaps your hand to the appropriate tool.");
        this.field_2.a(new Class169[]{this.field_3});
        this.field_4.a(new Class169[]{this.field_5});
        this.a(this.field_0, this.field_1, this.field_2, this.field_3, this.field_4, this.field_5);
    }

    @Override
    public void q() {
        Class507 class507;
        boolean bl;
        block16: {
            Class426 class426;
            int n;
            float f10;
            block18: {
                Class426 class4262;
                int n6;
                float f11;
                block17: {
                    block14: {
                        block15: {
                            if (Class336.k().e() || Class336.x().d()) {
                                return;
                            }
                            bl = Class255.f();
                            class507 = Class336.I();
                            if (!bl) break block14;
                            if (!class507.h().e() || class507.g().equals(Class476.g())) break block15;
                            if (this.field_4.u().booleanValue() && !this.field_7) break block16;
                            f11 = 1.0f;
                            n6 = -1;
                            class4262 = Class336.k().aY();
                            break block17;
                        }
                        if (!class507.h().d() || !this.field_0.u().booleanValue()) break block16;
                        f10 = 1.0f;
                        n = -1;
                        class426 = Class336.k().aY();
                        break block18;
                    }
                    this.field_9.d();
                    break block16;
                }
                for (int i = 44; i >= 9; --i) {
                    Class412 class412;
                    Class424 class424 = class4262.a(i).f();
                    if (class424.e()) continue;
                    float f12 = class424.a(class507.l(), class507.m(), class507.j());
                    Class455 class455 = class424.k();
                    if (class455.d() && class455.a(Class15.field_116) && (class412 = new Class412(class455)).m().equals(Class470.f())) {
                        f12 = 1.5f;
                    }
                    if (!(f12 > f11)) continue;
                    f11 = f12;
                    n6 = i;
                }
                if (n6 >= 36 && n6 <= 44 && this.field_9.a(this.field_1.a().longValue())) {
                    this.field_10.d();
                    if (this.field_6 == -1) {
                        this.field_6 = Class336.k().aU().i();
                    }
                    Class336.k().aU().a(n6 - 36);
                }
                break block16;
            }
            for (int i = 44; i >= 9; --i) {
                float f13;
                Class424 class424 = class426.a(i).f();
                if (class424.e() || !((f13 = (float)Class255.c(class424)) > f10)) continue;
                f10 = f13;
                n = i;
            }
            if (n >= 36 && n <= 44 && this.field_9.a(this.field_1.a().longValue())) {
                this.field_10.d();
                if (this.field_6 == -1) {
                    this.field_6 = Class336.k().aU().i();
                }
                Class336.k().aU().a(n - 36);
            }
        }
        if (this.field_10.a(this.field_3.a().longValue()) && this.field_6 != -1) {
            if (this.field_2.u().booleanValue()) {
                Class336.k().aU().a(this.field_6);
            }
            this.field_6 = -1;
        }
        if (class507.d() && class507.g().equals(Class476.f())) {
            if (!this.field_8 && bl || this.field_11.a(this.field_5.a().longValue())) {
                this.field_7 = true;
            }
        } else {
            if (this.field_7 && !bl) {
                this.field_7 = false;
            }
            this.field_11.d();
        }
        this.field_8 = bl;
    }

    @Override
    public void s() {
        this.a(50L, true);
    }
}

