/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class336;
import manthe.Class390;
import manthe.Class404;
import manthe.Class498;
import manthe.Class507;
import manthe.Class971;

public class Class113 {
    private final int field_0;
    private boolean field_1;
    private double field_2;
    private Class498 field_3;
    private int field_4;
    private int field_5;

    public Class113(int n) {
        this.field_0 = n;
    }

    public boolean a() {
        return this.field_1;
    }

    public void c() {
        this.field_1 = false;
        this.field_2 = -999.0;
        this.field_3 = Class336.t();
        this.field_5 = 0;
        this.field_4 = 0;
    }

    public void b() {
        this.field_1 = true;
        this.field_4 = this.field_0;
    }

    public void a(Class390 class390) {
        boolean bl;
        boolean bl2;
        double d3 = class390.aD();
        Class498 class498 = class390.i();
        if (class498.e() || this.field_3 != null && this.field_3.d() && !class498.equals(this.field_3)) {
            this.c();
            return;
        }
        if (this.field_1) {
            if (this.field_4 > 0) {
                --this.field_4;
            } else {
                bl2 = Class971.a((Class404)class390);
                if (bl2) {
                    ++this.field_5;
                    if (this.field_5 >= 5) {
                        this.c();
                        return;
                    }
                    if (!Class971.e(class390) && !Class971.b((Class404)class390)) {
                        this.c();
                        return;
                    }
                    this.b();
                } else {
                    this.field_5 = 0;
                    if (Class971.a((Class404)class390, 10) == 0) {
                        this.c();
                        return;
                    }
                }
            }
        }
        bl2 = 130.0 < this.field_2 || class390.F() == 20;
        Class507 class507 = Class336.I();
        boolean bl3 = bl = class507.d() && class507.h().d() && class390.aM();
        if (bl2 || bl) {
            this.b();
        }
        this.field_3 = class498;
        this.field_2 = 130.0;
    }
}

