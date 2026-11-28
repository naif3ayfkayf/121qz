/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import manthe.Class106;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class154;
import manthe.Class193;
import manthe.Class255;
import manthe.Class28;
import manthe.Class336;
import manthe.Class363;
import manthe.Class394;
import manthe.Class396;
import manthe.Class441;
import manthe.Class444;
import manthe.Class458;
import manthe.Class464;
import manthe.Class762;
import manthe.Class768;
import manthe.Class774;
import manthe.Class938;

public class Class1502
extends Class1405 {
    private final Class137 field_0 = Class137.a(this, "Speed", "#.#", "", 3.0, 4.1, 5.0);
    private int field_1;
    private int field_2;
    private int field_3;
    private double field_4;
    private double field_5;
    private boolean field_6;
    private boolean field_7;
    private boolean field_8;
    private Queue<Object> field_9 = new ConcurrentLinkedQueue<Object>();
    private Class28 field_10 = new Class28();
    private double field_11 = Math.random();

    public Class1502() {
        super("FastFly", 11924545, Class106.field_4, "May not work on certain anti-cheats.");
        this.a(this.field_0);
        this.field_4 = 0.27999999999999997;
        this.field_7 = false;
        this.field_5 = 0.0;
    }

    @Override
    public boolean n() {
        return true;
    }

    public boolean U() {
        return !this.field_10.a(150L);
    }

    @Override
    public void s() {
        Class938.field_6.t().a(this);
        this.field_4 = 0.27999999999999997;
        this.field_7 = false;
        this.field_5 = 0.0;
        this.field_6 = false;
        this.field_2 = 0;
        this.field_11 = Math.random();
        this.field_1 = 7;
        this.field_3 = 50;
        this.method_0();
        Class396 class396 = Class336.k().a8();
        boolean bl = class396.i();
        boolean bl2 = class396.h();
        float f10 = class396.f();
        class396.c(true);
        class396.a(true);
        class396.b(class396.f() * 5.0f);
        class396.c(bl);
        class396.a(bl2);
        class396.b(f10);
    }

    @Override
    public void J() {
        this.field_2 = 0;
        if (this.field_9.size() > 0) {
            this.method_1();
        }
        Class336.O().a(1.0f);
    }

    @Override
    public void a(Class774 class774) {
        Class458 class458 = class774.getPacket();
        if (class458.a(Class15.field_215)) {
            this.method_2();
            this.z();
        }
        if (class458.a(Class15.field_191) && !this.field_8 && this.method_4(Class336.k()) && !Class336.k().J() && this.field_3 > 0) {
            this.field_9.add(class774.getPacketInstance());
            class774.a(true);
            class774.setPacket(null);
            this.field_10.d();
            Class938.a("Choking");
        }
    }

    @Override
    public void a(Class768 class768) {
        if (!class768.c()) {
            return;
        }
        Class363 class363 = Class336.k();
        if (class363.aF() == 0.0f && class363.ay() == 0.0f || class363.i().e() || class363.H()) {
            this.field_4 = 0.27999999999999997;
            return;
        }
        --this.field_1;
        if (this.field_1 > 4) {
            class768.setX(0.0);
            class768.setZ(0.0);
            return;
        }
        if (class363.J()) {
            if (this.field_7) {
                this.field_4 *= 1.83949644 + 9.238423E-6 * Math.random();
                double d3 = 0.42f;
                if (class363.a(Class441.k())) {
                    d3 += (double)((float)(class363.b(Class441.k()).h() + 1) * 0.1f);
                }
                class363.l(d3);
                class768.setY(d3);
            } else {
                double d4 = 0.27999999999999997;
                if (class363.a(Class441.q())) {
                    int n = class363.b(Class441.q()).h();
                    d4 *= 1.0 + 0.105 * (double)(n + 1);
                }
                this.field_4 = this.field_0.a() * d4;
            }
        } else if (this.field_7) {
            if (this.field_5 < 1.73949644) {
                this.field_5 = 1.73949644;
            }
            this.field_4 = this.field_5 - (double)((float)(0.66 * (this.field_5 - 0.27999999999999997)));
            this.field_6 = true;
        } else {
            this.field_4 = this.field_5 - this.field_5 / 159.0;
            Class336.O().a(0.85f + (float)((double)0.1f * Math.random()));
            class768.setY(0.0);
            class363.l(0.0);
            if (this.field_6) {
                this.field_6 = false;
            }
        }
        this.field_7 = class363.J();
        this.field_4 = Math.max(this.field_4, 0.27999999999999997);
        class768.setX(-(Math.sin(this.method_3(class363)) * this.field_4));
        class768.setZ(Math.cos(this.method_3(class363)) * this.field_4);
    }

    @Override
    public void a(Class762 class762) {
        if (class762.a() == Class154.field_0) {
            Class363 class363 = Class336.k();
            this.field_5 = Math.hypot(class363.z() - class363.aq(), class363.g() - class363.ap());
            if (!class363.J()) {
                --this.field_3;
            }
            if (this.field_9.size() > 0 && this.field_3 == 0) {
                this.method_1();
                this.field_3 = 50;
            }
            if (!class363.J() && this.field_1 <= 3) {
                ++this.field_2;
                double d3 = 0.0;
                if (this.field_2 == 1) {
                    d3 = 0.00883f + (float)Class193.a((double)(4.2E-6f * (float)this.field_11), 7);
                } else if (this.field_2 == 2) {
                    d3 = 0.0133f + (float)Class193.a((double)(2.8E-6f * (float)this.field_11), 6);
                } else if (this.field_2 == 3) {
                    d3 = 0.0179f + (float)Class193.a((double)(1.3E-6f * (float)this.field_11), 6);
                } else if (this.field_2 == 4) {
                    d3 = 0.0216f + (float)Class193.a((double)(6.2E-6f * (float)this.field_11), 6);
                } else if (this.field_2 == 5) {
                    this.field_2 = 0;
                    d3 = 0.0252f + (float)Class193.a((double)(2.1E-6f * (float)this.field_11), 6);
                }
                Class762.setY(class762.getY() + d3);
                Class762.setOnGround(false);
                class363.e(false);
            }
        }
    }

    private void method_0() {
        Class363 class363 = Class336.k();
        if (!class363.v() || !class363.J()) {
            return;
        }
        double d3 = 0.0;
        double d4 = 0.7 * Math.random();
        for (int i = 0; i < 50; ++i) {
            double d5 = 0.10234f + 3.9E-4f * ((float)Math.min(i, 39) / 39.0f);
            double d6 = 0.04093f;
            d3 += d5 - d6;
            Class464 class464 = Class255.field_1 ? Class464.a(class363.z(), class363.l() + d6 + (d5 - d6) * (double)0.65f, class363.g(), false) : Class464.a(class363.z(), class363.s().l() + d6 + (d5 - d6) * (double)0.65f, class363.l() + d6 + (d5 - d6) * (double)0.65f, class363.g(), false);
            Class464 class4642 = Class255.field_1 ? Class464.a(class363.z(), class363.l() + d5, class363.g(), false) : Class464.a(class363.z(), class363.s().l() + d5, class363.l() + d5, class363.g(), false);
            Class444 class444 = Class444.a(false);
            Class464 class4643 = Class255.field_1 ? Class464.a(class363.z(), class363.l() + d5, class363.g(), false) : Class464.a(class363.z(), class363.s().l() + d6, class363.l() + d6, class363.g(), false);
            this.field_8 = true;
            class363.bp().a(class464);
            class363.bp().a(class4642);
            class363.bp().a(class444);
            class363.bp().a(class4643);
            this.field_8 = false;
            if (130.0 >= 3.0 + d4) break;
        }
    }

    private void method_1() {
        Class938.a("Sent");
        while (true) {
            if (this.field_9.peek() == null) {
                this.method_2();
                return;
            }
            this.field_8 = true;
            Class336.k().bp().a(new Class458(this.field_9.poll()));
            this.field_8 = false;
        }
    }

    private void method_2() {
        this.field_9.clear();
    }

    private float method_3(Class363 class363) {
        float f10 = class363.U();
        if (class363.aF() < 0.0f) {
            f10 += 180.0f;
        }
        float f11 = class363.aF() < 0.0f ? -0.5f : (class363.aF() > 0.0f ? 0.5f : 1.0f);
        if (class363.ay() > 0.0f) {
            f10 -= 90.0f * f11;
        }
        if (class363.ay() < 0.0f) {
            f10 += 90.0f * f11;
        }
        return f10 *= (float)Math.PI / 180;
    }

    private boolean method_4(Class363 class363) {
        Class394 class394 = Class336.s();
        return class394.j().h() || class394.A().h() || class394.g().h() || class394.n().h() || class363.bg().j() != 0.0f || class363.bg().h() != 0.0f;
    }
}

