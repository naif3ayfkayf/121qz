/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Random;
import manthe.Class1199;
import manthe.Class1460;
import manthe.Class15;
import manthe.Class175;
import manthe.Class255;
import manthe.Class296;
import manthe.Class315;
import manthe.Class336;
import org.lwjgl.input.Keyboard;

class Class1233 {
    private final int field_0;
    private final boolean field_1;
    private final boolean field_2;
    private final Random field_3;
    private final Random field_4;
    private final Random field_5;
    private final Random field_6;
    private final Random field_7;
    private boolean field_8;
    private long field_9;
    private int field_10;
    private boolean field_11;
    private int field_12;
    private boolean field_13;
    private int field_14;
    private int field_15;
    private int field_16;
    private int field_17;
    private int field_18;
    private final boolean field_19;
    final Class1460 field_20;

    public Class1233(Class1460 class1460, int n, boolean bl, boolean bl2) {
        this.field_20 = class1460;
        this.field_3 = new Random();
        this.field_4 = new Random();
        this.field_5 = new Random();
        this.field_6 = new Random();
        this.field_7 = new Random();
        this.field_13 = true;
        this.field_0 = n;
        this.field_1 = bl;
        this.field_2 = bl2;
        int n6 = Class336.s().m().i();
        this.field_19 = n6 != -100;
    }

    private void method_0() {
        Class1199.b(this.field_19 ? 1 : 0);
    }

    private void method_1() {
        Class1199.a(this.field_19 ? 1 : 0);
    }

    private void method_2() {
        Class1199.b(this.field_19 ? 0 : 1);
    }

    private void method_3() {
        Class1199.a(this.field_19 ? 0 : 1);
    }

    private void method_4() {
        if (this.field_0 == 0) {
            this.method_0();
        } else {
            this.method_2();
        }
    }

    private void method_5() {
        if (this.field_0 == 0) {
            this.method_1();
        } else {
            this.method_3();
        }
    }

    public void e() throws Exception {
        boolean bl;
        Class315 class315 = Class336.x();
        boolean bl2 = bl = this.field_1 && Class1460.method_12(this.field_20).u() != false && class315.a(Class15.field_29);
        if (Class336.x().a() != null && !bl) {
            this.field_8 = true;
            return;
        }
        if (this.field_0 == 0 && !this.field_20.T() && !bl) {
            return;
        }
        if (this.field_0 == 1 && !Class1460.method_16(this.field_20)) {
            return;
        }
        if (this.field_0 == 1) {
            if (!Class255.d()) {
                this.field_8 = true;
                Thread.sleep(50L);
                return;
            }
        } else if (!Class255.f()) {
            this.field_8 = true;
            return;
        }
        if (this.field_8) {
            this.field_8 = false;
            Thread.sleep(50L);
            return;
        }
        long l = this.method_6() - 5L;
        if (l - 50L <= 0L) {
            l = 45L;
        }
        double d3 = (double)(100L - Math.min(l, 99L) + 45L) / 100.0;
        double d4 = 40.0 * d3;
        double d5 = ((double)(30 + this.field_7.nextInt(10)) + d4) / 100.0;
        long l6 = (long)((double)l * (1.0 - d5));
        long l10 = (long)((double)l * d5);
        if (this.field_0 == 1 ? !Class255.d() : !Class255.f()) {
            return;
        }
        if (bl && (Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54) && Class1460.method_17(this.field_20).size() > 0)) {
            Class1460.method_18(this.field_20, new Class296(class315.a()));
            return;
        }
        if (class315.e()) {
            this.method_4();
            if (this.field_2 && Class1460.method_19(this.field_20).u().booleanValue() && Class255.d()) {
                this.method_2();
            }
            Thread.sleep(l6);
            if (!this.field_20.N()) {
                return;
            }
            if (this.field_2 && Class336.k().aT() && Class1460.method_19(this.field_20).u().booleanValue()) {
                this.method_3();
            }
            this.method_5();
        }
        Thread.sleep(l10);
    }

    long method_6() {
        int n;
        Class175 class175 = Class1460.method_20(this.field_20);
        if (this.field_0 == 1) {
            class175 = Class1460.method_21(this.field_20);
        }
        int n6 = class175.v()[0].intValue();
        int n10 = class175.v()[1].intValue();
        int n11 = n10 - n6;
        int n12 = n = n11 <= 0 ? n6 : this.field_3.nextInt(n11) + n6 + 1;
        if (n == 0) {
            n = 1;
        }
        if (!this.field_11) {
            this.field_9 = 1000 / n;
            if (this.field_6.nextInt(4) == 1) {
                this.field_11 = true;
                this.field_12 = 1 + this.field_6.nextInt(5);
            } else if (this.field_6.nextInt(10) != 1 && this.field_6.nextInt(10) == 1) {
                this.field_11 = true;
                this.field_12 = 5 + this.field_6.nextInt(10);
            }
        }
        if (this.field_11) {
            ++this.field_10;
            if (this.field_10 >= this.field_12) {
                this.field_10 = 0;
                this.field_11 = false;
            }
        }
        if (this.field_13) {
            ++this.field_15;
            if (this.field_15 >= this.field_16) {
                this.field_17 = 75 + this.field_3.nextInt(125);
                this.field_13 = false;
                this.field_15 = 0;
            }
            int n13 = this.field_4.nextInt(5) == 3 ? 50 : 25;
            return this.field_9 + (long)n13;
        }
        ++this.field_14;
        if (this.field_14 >= this.field_17) {
            this.field_13 = true;
            this.field_16 = 7 + this.field_3.nextInt(8);
            this.field_14 = 0;
        }
        return this.field_9;
    }

    static void method_7(Class1233 class1233) {
        class1233.method_4();
    }

    static void method_8(Class1233 class1233) {
        class1233.method_5();
    }
}

