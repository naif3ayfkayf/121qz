/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import java.util.List;
import manthe.Class15;
import manthe.Class1515;
import manthe.Class192;
import manthe.Class193;
import manthe.Class28;
import manthe.Class301;
import manthe.Class336;
import manthe.Class341;
import manthe.Class356;
import manthe.Class366;
import manthe.Class384;
import manthe.Class422;
import manthe.Class424;
import manthe.Class441;
import manthe.Class473;
import manthe.Class938;
import manthe.Class971;

public class Class1155 {
    private Class356 field_0;
    private float field_1 = 20.0f;
    private int field_2;
    private int field_3 = 20;
    private float field_4 = 5.0f;
    private float field_5;
    private boolean field_6;
    private boolean field_7;
    private boolean field_8;
    private int field_9;
    private Class424 field_10;
    private final Class28 field_11 = new Class28();

    public Class1155(Class356 class356) {
        this.field_0 = class356;
    }

    public void a() {
        block3: {
            block7: {
                boolean bl;
                block5: {
                    Iterator<Class384> iterator;
                    block6: {
                        boolean bl2;
                        boolean bl3;
                        block4: {
                            List<Class384> list;
                            ++this.field_9;
                            this.field_11.d();
                            if (this.field_1 > 20.0f) {
                                this.field_1 = 20.0f;
                            }
                            bl3 = Class938.field_6.H().b(Class1515.class).T() && this.a(this.field_0.l() - this.field_0.R(), this.field_0.v());
                            boolean bl4 = bl2 = Class938.field_6.H().b(Class1515.class).S() && this.method_0();
                            if (!this.field_6) break block3;
                            this.field_5 += 0.3f;
                            if (!this.field_8 || this.field_9 > 11) break block4;
                            bl = false;
                            Class366 class366 = Class336.y();
                            if (!class366.d() || (list = class366.g()).size() <= 0) break block5;
                            iterator = list.iterator();
                            break block6;
                        }
                        if (!bl3 && !bl2 && this.field_0.ai()) {
                            this.field_1 -= Class1515.method_10(this.field_0, false, 1.0f);
                        }
                        break block7;
                    }
                    while (iterator.hasNext()) {
                        Class384 class384 = iterator.next();
                        if (!class384.at().f().equalsIgnoreCase("crit") || this.field_0.e() || !((double)this.field_0.a(class384) < 1.1) || !(class384.l() < this.field_0.l() + 2.5) || Class971.c(this.field_0, class384)) continue;
                        bl = true;
                        break;
                    }
                }
                float f10 = Class1515.method_9(this.field_10, this.field_0, this.field_7, bl);
                this.field_1 -= f10;
                this.field_8 = false;
            }
            this.field_6 = false;
            this.field_7 = false;
        }
    }

    public boolean a(double d3, boolean bl) {
        Class422 class422;
        float f10;
        int n;
        float f11 = (float)(this.field_0.l() - this.field_0.R());
        if (Class192.c() > 13) {
            Class341 class341;
            int n6 = Class193.c(this.field_0.z());
            int n10 = Class193.c(this.field_0.l() - (double)0.2f);
            n = Class193.c(this.field_0.g());
            Class473 class473 = Class473.a(n6, n10, n);
            Class341 class3412 = Class336.t().a(class473).f();
            if (class3412.h().equals(Class301.i()) && ((class341 = Class336.t().a(class473.l()).f()).a(Class15.field_58) || class341.a(Class15.field_59) || class341.a(Class15.field_60))) {
                class473 = class473.l();
                class3412 = Class336.t().a(class473).f();
            }
            f11 += this.field_0.t();
            this.field_0.a(d3, bl, class3412, class473);
        } else {
            this.field_0.a(d3, bl);
        }
        if (this.field_0.v() && f11 > 0.0f && (n = Class193.e(f11 - 3.0f - (f10 = (class422 = this.field_0.b(Class441.k())).d() ? (float)(class422.h() + 1) : 0.0f))) > 0) {
            this.field_1 -= (float)n;
            return true;
        }
        return false;
    }

    private boolean method_0() {
        boolean bl = false;
        if (this.field_1 >= 20.0f) {
            this.field_2 = 0;
        }
        if (this.field_1 > 0.0f && this.field_1 < 20.0f) {
            ++this.field_2;
            if (this.field_2 >= 80 && (!this.field_0.ai() || Class336.k().a(Class441.n()))) {
                this.field_1 += 1.0f;
                this.field_5 += 3.0f;
                this.field_2 = 0;
            }
        } else if (this.field_3 <= 0) {
            ++this.field_2;
            if (this.field_2 >= 80) {
                if (this.field_1 > 1.0f) {
                    this.field_1 -= 1.0f;
                    bl = true;
                }
                this.field_2 = 0;
            }
        } else {
            this.field_2 = 0;
        }
        return bl;
    }

    static float method_1(Class1155 class1155) {
        return class1155.field_1;
    }

    static float method_2(Class1155 class1155, float f10) {
        class1155.field_1 = f10;
        return class1155.field_1;
    }

    static boolean method_3(Class1155 class1155, boolean bl) {
        class1155.field_7 = bl;
        return class1155.field_7;
    }

    static int method_4(Class1155 class1155, int n) {
        class1155.field_9 = n;
        return class1155.field_9;
    }

    static boolean method_5(Class1155 class1155, boolean bl) {
        class1155.field_8 = bl;
        return class1155.field_8;
    }

    static Class424 method_6(Class1155 class1155, Class424 class424) {
        class1155.field_10 = class424;
        return class1155.field_10;
    }

    static Class356 method_7(Class1155 class1155, Class356 class356) {
        class1155.field_0 = class356;
        return class1155.field_0;
    }

    static Class28 method_8(Class1155 class1155) {
        return class1155.field_11;
    }

    static int method_9(Class1155 class1155, int n) {
        class1155.field_3 = n;
        return class1155.field_3;
    }

    static int method_10(Class1155 class1155, int n) {
        class1155.field_2 = n;
        return class1155.field_2;
    }

    static float method_11(Class1155 class1155, float f10) {
        class1155.field_5 = f10;
        return class1155.field_5;
    }

    static float method_12(Class1155 class1155, float f10) {
        class1155.field_4 = f10;
        return class1155.field_4;
    }

    static boolean method_13(Class1155 class1155, boolean bl) {
        class1155.field_6 = bl;
        return class1155.field_6;
    }
}

